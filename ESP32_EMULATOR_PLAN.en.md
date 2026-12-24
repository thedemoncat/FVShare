# Plan: a phone emulator on ESP32-S3 (PlatformIO)

**Language:** [Русский](ESP32_EMULATOR_PLAN.md) | English

This document describes how to build an ESP32-S3 device that plays the role of
a **phone** and connects to a real gimbal, in order to capture live traffic and
verify the protocol.

Device availability: **VILTA-M Pro (FM210), internal type `FM_210`, is physically
present and ready for testing.**

The protocol itself is described in `PROTOCOL.en.md`. Here — only the work plan.

---

## 1. Why this is needed

The protocol was reconstructed from two sources: the app and the Bluetooth
module firmware. But **live traffic has not been observed yet**. Now there is a
real device, and it can be seen "in action".

A board acting as a phone solves three tasks:

1. **Capture real traffic.** See what the device actually sends: which parameter
   numbers respond, which stay silent, what arrives on its own.
2. **Verify the protocol description.** Compare `PROTOCOL.en.md` with live
   responses and remove the "not verified" marks from it.
3. **Get a tool for experiments.** After that it will be convenient to test
   commands through it without touching the app or the phone.

---

## 2. What exactly we are doing

The main role is **central** (like the app on the phone): the board finds the
device itself, connects to it and runs the exchange.

| Role | Who is who | Status |
|---|---|---|
| **Central** — main | ESP32-S3 imitates the phone, the device is real | **we are building this now** |
| Peripheral — backup | ESP32-S3 imitates the device, the real app runs | later, if needed |

The backup role is useful, for example, to test the app's behavior without risk
to the real device. But we start with the main one: a real gimbal gives more
truth than any emulator.

The common part of both roles is the same — the protocol core (frame assembly
and parsing). Only the "radio" differs: who initiates the connection and who
answers.

---

## 3. What is needed

| Item | Requirement |
|---|---|
| Board | ESP32-S3, any module with USB (for example, `ESP32-S3-DevKitC-1`) |
| Power | From USB — no separate power source needed |
| **Gimbal** | **VILTA-M Pro (FM210)** — available |
| Computer | Windows, PlatformIO (traces of an installation have already been found on the system) |

The board connects to the computer over USB: it is used both for flashing and
as the channel for the log — all frames are printed as text in a readable form.

**To confirm with the owner:** the exact ESP32-S3 board model. Only one line in
the build settings depends on it.

---

## 4. Precautions (we are working with live hardware)

Before, everything was safe — code only. Now the connection goes to a real
gimbal, and some commands actually move the motors.

**Safety order — from safe to dangerous:**

| Level | What we do | Risk |
|---|---|---|
| Reading | `0x3A` requests — "read a parameter" | safe |
| Listening | receiving what the device sends on its own (`0xA5`, `0x55`) | safe |
| Writing settings | `0x5A` with numbers 16–19, 21, 22, 24, 25, 86, 87 | changes behavior, reversible |
| **Motion** | `0x4A` stream — handle position | **motors move** |
| **Do not touch** | calibration (23), factory reset (4), position reset (20) | may disrupt settings |
| **Separately** | firmware update (`0x5B`, `0x5C`, `0x5E`, `0x4C`) | risk to the device |

Rules we follow:

1. We start **with reading only**. The first experiments must not change anything.
2. Anything we change, we **record before and after** — so it can be restored.
3. **The `0x4A` stream is a separate stage.** Before it, secure the gimbal, put it
   on a flat surface, do not clamp anything. Operate only after making sure it is safe.
4. **Do not touch the firmware** until a separate decision. There is only one device,
   there is no spare.
5. Before experiments, check and record the **activation state** (number 58) —
   this is important for further work as well.

---

## 5. Software foundation

| Item | Choice | Why |
|---|---|---|
| Build environment | **PlatformIO** | Building, flashing and logging with one command; a separate environment for tests on the computer |
| Development environment | **Arduino for ESP32** | Quick start, many ready-made examples |
| Bluetooth stack | **NimBLE-Arduino** (`h2zero/NimBLE-Arduino`) | Less memory and more reliable than the standard library; has everything needed for the central role: scanning, connecting, service discovery, subscribing, reading and writing |
| Logic tests | **Unity** on the `native` environment | The protocol core is tested on the computer, without the board |

Key decision: **the protocol core is written as plain C++ with no dependency on
Arduino.** It is built and tested on the computer. The board is responsible only
for the radio and the log. This makes it possible to test frame assembly and the
checksum without flashing and without the device.

Verified capabilities of the library used (according to its documentation):
creating a client, scanning for devices, connecting, discovering services and
characteristics, subscribing to notifications, reading and writing a
characteristic, notification handler.

---

## 6. Project structure

```
esp32_tester/
├── platformio.ini              build settings: board, computer tests
├── include/
│   ├── protocol.h              frames, tags, parameter numbers, checksum
│   ├── session.h               exchange scenario: what we ask and in what order
│   └── notes.h                 log descriptions (number → readable name)
├── src/
│   ├── protocol.cpp            frame assembly and parsing (no Arduino!)
│   ├── session.cpp             request queue and response parsing
│   ├── link_central.cpp        central role: scanning, connecting, subscribing
│   ├── link_peripheral.cpp     device role (backup, a separate stage)
│   ├── logger.cpp              log: as text and in hexadecimal form
│   └── main.cpp                startup: initialization, role selection, main loop
└── test/
    ├── test_protocol.cpp       tests for frame assembly and checksum
    └── test_session.cpp        tests for the request queue and response parsing
```

A note on the split: `protocol.cpp` and `session.cpp` know nothing about
Bluetooth or the board — they can be built and run on the computer. The file
`link_central.cpp` is the only place where the Bluetooth stack lives in the
central role.

---

## 7. Build settings (draft)

```ini
[env]
monitor_speed = 115200
build_flags = -DCORE_DEBUG_LEVEL=3

[env:esp32-s3]
platform = espressif32
board = esp32-s3-devkitc-1
framework = arduino
lib_deps = h2zero/NimBLE-Arduino

[env:native]
platform = native
test_framework = unity
build_flags = -std=gnu++17
```

Explanations:

| Line | Purpose |
|---|---|
| `[env]` | common settings: log speed and debug message level |
| `board = esp32-s3-devkitc-1` | **replace with your own board** if it is named differently |
| `lib_deps` | pulls in the Bluetooth library, the version is resolved automatically |
| `[env:native]` | a separate environment for tests on the computer — without the board |

Working commands (from the project folder):

```
pio run                      build the firmware
pio run -t upload            flash the board
pio device monitor           view the log
pio test -e native           run the logic tests on the computer
```

---

## 8. Firmware architecture

Four layers, each with its own task.

### 8.1 Protocol core (`protocol.cpp`)

No dependency on hardware. Responsible for:

- **frame assembly**: 20 bytes, the first byte is the tag, the second is the
  number, the rest is data, the remainder is padded with zeros;
- **frame parsing**: length check, extracting the tag and the number;
- **checksum** for responses 28, 29, 30, 37 — the sum of bytes `[0]`…`[17]`
  into bytes `[18]` and `[19]`;
- **the parameter number table** — the single source of truth, verified against
  `PROTOCOL.en.md`, section 5.

### 8.2 Exchange scenario (`session.cpp`)

Repeats the app's behavior so the device behaves in a familiar way:

- **request queue**: first `[0x3A][26]` and `[0x3A][27]`, then
  `{28, 29, 30, 37, 58, 59}` with a 50 ms pause between requests;
- **full dump mode**: on command, go through all numbers from the table and
  record the responses;
- **waiting for a response with a timeout** and a retry if no response arrived;
- **response parsing**: `0xA3` — response to a request, `0xA5` and `0x5A` — what
  the device reports on its own, `0x55` — state.

Separately, everything that arrives **without a request** is recorded — this is
the most valuable part of the observations.

### 8.3 Radio in the central role (`link_central.cpp`)

Here the app's behavior is repeated, and this is the most important place in the
whole plan.

1. **Scanning.** The device is searched by the service UUID for FM210:
   `2DAA0001-B4BB-4D15-9778-54A69AFC8ECF`. A fallback is by name containing
   `VILTA`.
2. **Connecting.**
3. **Full service discovery** of the device and search for the service with this UUID.
4. **Selecting characteristics — by iterating over properties, not by known UUIDs:**

   | Characteristic property | What it is |
   |---|---|
   | `properties & 8` (bit 3) | **write** characteristic — we send frames through it |
   | `properties & 16` (bit 4) | **notification** characteristic — we subscribe to it |

   This is exactly how the app does it: verified in the code
   (`ViseBluetooth.getGattSerAndChaAndNotify`). **For FM210 the characteristic
   UUIDs are unknown in advance** — they are to be discovered in the very first
   experiment, and this is already new knowledge for `PROTOCOL.en.md`.
5. **Subscription** to the notification characteristic via the descriptor
   `00002902-0000-1000-8000-00805f9b34fb`.
6. **Exchange** according to the scenario from 8.2.

### 8.4 Log (`logger.cpp`)

This is what it is all for. Prints to the port:

- incoming and outgoing frames: time, tag, number, all 20 bytes in hexadecimal form;
- decoding by the number table: instead of "`5A 09 3C 3C 3C`" —
  "follow speed changed";
- **at startup — discovered services, characteristics and their properties** (exactly
  what we do not know about FM210);
- a summary table "number → raw data" after the full dump, convenient for
  transferring into the document.

---

## 9. Work stages

Each stage ends with a verifiable result. You can move to the next one only when
the acceptance criterion is met.

| Stage | What we do | Acceptance criterion |
|---|---|---|
| **M0** | Environment: project, build, log | Firmware flashes, a startup line is visible in the port |
| **M1** | Scanning: find FM210 by service UUID or by name `VILTA` | In the log — name, address and signal level of the found device |
| **M2** | Connecting and discovery: print all services and characteristics with properties, find write and notifications, subscribe | **Subscription succeeded, UUIDs of both characteristics recorded** |
| **M3** | Versions: `[0x3A][26]` and `[0x3A][27]` | `0xA3` responses, versions decoded and **compared with expected ones** |
| **M4** | Queue `{28, 29, 30, 37, 58, 59}`, then a full dump of all numbers | Table "number → response" for FM210; it is visible which numbers are silent |
| **M5** | Receiving what arrives on its own: listen to `0xA5` and `0x55` for 5 minutes | Broadcast period and frame contents recorded |
| **M6** | Reaction test: send `[0x5A]`, observe responses and behavior | Clear whether the device responds and whether the `0xA5` echo is needed |
| **M7** | Writing (carefully): change one safe parameter — 17 "quiet mode" — and restore it | The device accepted the command, the state changed and returned |
| **M8** | `0x4A` stream — **only by separate decision and with safety measures** | Motors responded predictably, values and rate recorded |

Expected versions for comparison (from the app's descriptions):

| Model | Control board | Bluetooth module |
|---|---|---|
| **FM210** | `01.00.00.03` | `01.00.00.27` |

### Logic tests on the computer (before connecting to the device)

The `native` environment makes it possible to test the core without flashing
the firmware:

| Test | What it should show |
|---|---|
| Frame assembly | Length exactly 20 bytes, unused bytes padded with zeros |
| Checksum | For a valid sum — "matches", for a corrupted one — "does not match" |
| Frame parsing | A short frame, an empty frame and a wrong tag are not accepted |
| Request queue | The order of requests and the 50 ms pause are respected |
| Response parsing | A `0xA3` response is decomposed into number and data using the table |

---

## 10. What we consider success

| No. | What we do | What we consider success |
|---|---|---|
| T1 | Scan for the device | FM210 found by service UUID `2DAA0001…` |
| T2 | Connect and subscribe | Subscription succeeded, **characteristic UUIDs recorded in the log** |
| T3 | Request versions | Responses match the expected ones for FM210 |
| T4 | Full dump | Most numbers respond; discrepancies recorded |
| T5 | Listen to the broadcast | `0xA5` frames arrive on their own, period about 100 ms |
| T6 | Send `[0x5A]` | Device behavior and the role of the `0xA5` echo are clear |
| T7 | Change a parameter and restore it | The change is reversible, the state returned |
| T8 | Try the `0x4A` stream | Motors react predictably (only if we decide to do it) |

**Any discrepancy** between a live response and `PROTOCOL.en.md` is also a
result: it must be recorded and the document corrected.

---

## 11. Pitfalls

Everything below follows from our analysis of the protocol and firmware. These
places break testing most often.

1. **Do not guess characteristic UUIDs.** For FM210 they are unknown. Select
   strictly by properties (`& 8` — write, `& 16` — notifications), as the app does.

2. **Subscription first, exchange second.** The device starts broadcasting state
   immediately after connecting; if you subscribe later, the first frames will be lost.

3. **Write with confirmation only.** The app uses exactly this kind of write;
   with "without response" the device may not accept the frame.

4. **Frame size 20 bytes.** The app sends exactly 20 bytes and does not increase
   the exchange size. We repeat the same — otherwise the device behavior will be different.

5. **50 ms pause between requests.** The app keeps it for a reason: without the
   pause the device may not have time to respond.

6. **The `0xA5` broadcast comes on its own.** There is no need to "ask" for it
   with requests — it arrives periodically. Listening is enough.

7. **The `0xA5` echo in response to `0x5A`.** The app has a mandatory return of
   the frame. We need it too: first check what the device does, then decide.

8. **Service cache.** The set of services and characteristics is cached. If after
   experiments the device "is not found" — try clearing the cache in the library
   or power-cycling the board and the device.

9. **Silent numbers are normal.** Some parameters may not be provided by the
   device (they do not exist for this model). We record them and do not count
   them as an error.

10. **Activation (number 58).** Record the state before experiments: if the device
    considers itself not activated, some capabilities may be locked.

---

## 12. Open questions

| Question | When we decide |
|---|---|
| Exact ESP32-S3 board model | before M0 — one line in the settings |
| Whether the `0x4A` stream is needed (it really moves the motors) | after M7 |
| Full dump to a file or is the log enough | at M4 |
| Whether the backup role — a device emulator — is needed | after M5 |
| Whether the device firmware needs to be touched | separately, taking the risk into account |

---

## 13. What next

1. **Now:** M0–M2. Already at this step we learn the FM210 characteristic UUIDs —
   something that is in neither the app nor the firmware.
2. **Then:** M3–M5 — versions, full dump, watching the broadcast.
   Based on the results we correct `PROTOCOL.en.md`.
3. **Carefully:** M6–M7 — the device's behavior in response to our frames and
   a reversible parameter write.
4. **Separately:** M8 — motion. Only by a deliberate decision.
5. **Result:** `PROTOCOL.en.md` stops being theoretical — it becomes a
   description verified on a live device.

Order of documents: `PROTOCOL.en.md` (what the protocol is) → this file (how to
verify it) → `AGENTS.en.md` (project state and firmware analysis).
