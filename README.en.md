# FVShare

Decompiled Android application for the FreeVision VILTA stabilizer (FVShare v2.4.5).

**Language:** [Русский](README.md) | English

FVShare v2.4.5 — [download from GitHub Release](https://github.com/thedemoncat/FVShare/releases/tag/v2.4.5) (description — `distributions/README.en.md`).

Project documents:

| File | Language | Contents |
|---|---|---|
| **`PROTOCOL.md`** / **`PROTOCOL.en.md`** | RU / EN | **protocol manifest** — a complete description of how the phone talks to the device over Bluetooth |
| **`ESP32_EMULATOR_PLAN.md`** / **`ESP32_EMULATOR_PLAN.en.md`** | RU / EN | **test plan** — a phone emulator on the ESP32-S3 for working with a real VILTA-M Pro (FM210): stages, checks, precautions |
| `AGENTS.md` / `AGENTS.en.md` | RU / EN | technical summary: state of the code, work history, analysis of the device firmware |
| `README.md` / `README.en.md` | RU / EN | this file — a brief description of the task and next steps |

## Repository layout

```
distributions/        APK/XAPK distributions (not stored in git; download — GitHub Release; see distributions/README.en.md)
firmware/             device firmware: release builds in obb/, debug builds in the root
jadx_out/             second decompilation tree (sources/); raw resources are in _work/ (not in git)
com.freevisiontech.fvmobile_source_from_JADX/   first decompilation tree
esp32_tester/         phone emulator on the ESP32-S3 (PlatformIO)
_work/                working folder: Ghidra, reports, scripts, logs, snapshots (not in git)
```

---

## 1. What the task is

There is an Android application, **FVShare**, that controls the FreeVision
stabilizer (gimbal) over Bluetooth. The application has long been
unsupported, and the manufacturer has lost the source code.

We need to understand **exactly how the application talks to the device**, so
that we can later build our own controller. The work started with decompiled
code only, but now we also have a **live device — VILTA-M Pro (FM210)**, so the
protocol can be verified directly.

What has been done for this: the application has been decompiled back into
readable code (decompiled) and is stored in the folder
`com.freevisiontech.fvmobile_source_from_JADX`.

---

## 2. What the problem turned out to be

The decompilation went fine, but with three flaws:

1. **Some methods did not decompile.** Instead of code there is bytecode
   text and an error line. Out of 12 such places in the application code, the
   most important one was the parsing of device responses — the very thing
   this task depends on.

2. **Some numbers were replaced with unrelated names.** The decompiler
   substituted references to constants with the same value in place of numbers.
   For example, instead of the number `21` there is the name of an unrelated
   constant. As a result the code reads like nonsense, and it is easy to make
   wrong conclusions.

3. **Several classes went missing** — they are not in the decompiled output at
   all (`FVContentFragment$21`…`$26`).

Bottom line: the protocol could be worked out from that code, but there was a
risk of error.

---

## 3. What has been done

| File | What was done |
|---|---|
| `utils/BleNotifyDataUtil.java` | Restored the parsing of device responses. The unrelated names in place of numbers were removed. It was 1261 lines with a stub in the most important place — now it is 574 lines of clean code |
| `utils/BleUpgradeUtil.java` | Restored 2 methods (firmware file check and file reading) |
| `utils/BleUpgradeFromAssetsUtil.java` | Restored 2 methods (file reading and string reading) |

How it was restored: before each stub, the decompiler itself had saved the
bytecode text. The restoration was done from that bytecode — that is, from the
original data, with no guesswork.

It cannot be verified by building: there is neither a build system nor the
libraries. So correctness was checked line by line against the bytecode —
parameter numbers, number signs, byte order, checksum.

**Beyond the application code, three more things have been done:**

1. **The device firmware files were found and extracted.** They are not in the
   apk but in the expansion package. Now we have firmware for both boards —
   the Bluetooth module and the control board — for all three models, together
   with the version descriptions. Details are in `AGENTS.en.md`, section 10.

2. **The file checksums were verified.** They all matched the values in the
   application descriptions: the files are intact, and the protocol check is an
   ordinary CRC32 sum (the same as in zip archives).

3. **The Bluetooth module firmware was analyzed** in a separate program
   (Ghidra): the correct load address was found, along with functions for
   Bluetooth communication, firmware updates, and communication with the
   control board. Details are in `AGENTS.en.md`, section 12.

The main result of all this work is the **complete protocol description** in
`PROTOCOL.en.md`.

---

## 4. What has been established about communication with the device

In brief; details are in `AGENTS.en.md`, section 4.

1. **Link type** — Bluetooth Low Energy (BLE), not classic Bluetooth.

2. **Roles.** The phone is the central, the stabilizer is the peripheral.

3. **How to find the device.** Discovery is done by the service identifier (it
   is different for each model) or by a name containing `VILTA`.

4. **Command format.** All commands are frames of exactly **20 bytes**, padded
   with zeros, with no checksum. The first byte is the frame type, the second
   is the parameter number.

5. **Frame types:**
   - `0x3A` — parameter request,
   - `0xA3` — response to a request,
   - `0x5A` — parameter write or command,
   - `0xA5` — periodic status broadcast (the device sends it on its own),
   - `0x55` — status message,
   - `0x4A` — control stream (handle position),
   - `0x5B`, `0x5C`, `0x5E`, `0x4C` — firmware update.

6. **A special detail.** If the device sends a `0x5A` frame, the application
   must immediately send it back with the first byte replaced by `0xA5`.
   Without this, some actions behave incorrectly.

7. **Startup sequence.** Connect, subscribe to notifications, wait 500 ms, then
   request the versions, then poll a set of parameters with a 50 ms pause.

8. **Real-time control** runs on a 20 ms timer, while each write requires a
   confirmation from the device. So the application sends faster than it can
   complete, and some frames are lost. This matters: if you build your own
   control, wait for the confirmation instead of repeating on a timer.

9. **Device activation** is done through the manufacturer's server, which most
   likely no longer works. This is a separate topic that must be solved
   separately.

10. **How the stabilizer is built inside.** It has two computing nodes: the
    Bluetooth module and the control board (motors, sensors, battery). The
    Bluetooth module is an intermediary: it reads the board's state and passes
    it to the phone, and passes commands and firmware to the board. That is why
    the device **on its own**, without a request, broadcasts its status ten
    times a second in `0xA5` frames. Details are in `PROTOCOL.en.md`, section 14.

11. **What your own client must do from the first steps:** echo back the `0x5A`
    frame and do not send commands on a timer — wait for confirmation. Without
    this, some actions behave incorrectly. Details are in `PROTOCOL.en.md`,
    section 16.

---

## 5. Sequence of further steps

**Step 1. Close the gaps in the code analysis. DONE.**

The second decompilation has been done, and the result is in `jadx_out/sources`.
What came out of it:

- no unresolved methods remain in the application code (there were 12);
- the meaningless constants are gone and ordinary numbers are back;
- the lost nested classes were found: they are now `RunnableC077621` and the
  like, and each one notes which class it came from;
- the two large `receiveEvent` dispatcher methods were decompiled as well;
- across the whole tree only one method remains undecompiled, and it is in a
  third-party library (the GIF decoder) — unrelated to Bluetooth.

The key point: my manual parsing of device responses matched the machine output
completely, including both developer flaws (parameters 32 and 37). This means
the protocol is understood correctly.

The command to repeat it is in `AGENTS.en.md`, section 9.

**In addition, beyond the plan, we went further:** the **device firmware
itself** was found and analyzed. Summary in `AGENTS.en.md`, sections 10–12. This
gave a direct check of the protocol: parameter numbers, firmware update frames,
and response codes matched what had been worked out from the application.

**A check on a live FM210 (performed, read-only).** A BLE connection and `0x3A`
requests confirmed the protocol: the device answered all the numbers from the
analysis, and the hidden numbers stayed silent. We learned the versions: on the
device they are newer than in `firmware/obb/` (GMU `01.00.00.61`, IMU
`01.00.01.08`; in obb — `01.00.00.27` and `01.00.00.03`). Activation is
present, SN `FBDB192300292T`. Details are in `PROTOCOL.en.md`, section 17, and
`AGENTS.en.md`, section 13.1.

**The current firmware could not be dumped.** The manufacturer's update server
is unavailable, and the files are not on the phone. An attempt to read the
firmware over SWD (ST-Link, nRF52832) did not succeed: SWD does not respond
(probably APPROTECT is enabled; removing it erases flash). Details are in
`AGENTS.en.md`, section 13.2 and `PROTOCOL.en.md`, section 12.7.

**Step 2. Build an intermediary device for testing.**
There is a live device — **VILTA-M Pro (FM210)**. So the ESP32-S3 plays the
role of the **phone**: it discovers the stabilizer itself, connects to it, and
carries on the exchange. This gives live data instead of guesses.

The backup role is "playing the stabilizer" (answering instead of the device);
it will be useful later, for example to test the application's behavior
without risk to the live stabilizer. The protocol core is shared by both roles.

The hardware fits well: 20-byte frames fit the standard packet size, no packet
size increase is needed, and pairing and encryption are not used.

An FM210 detail: the characteristic addresses are not given in the application
code, so they must be found by scanning by properties, the way the
application itself does it. The board will do the same.

**The detailed plan is in a separate file, `ESP32_EMULATOR_PLAN.en.md`:** library
choices, PlatformIO project structure, thirteen sections — including eight
stages with acceptance criteria, live-device checks, and ten pitfalls. It also
contains **precautions**, because some commands actually move the motors.

**Step 3. First experiment.**
Connect, subscribe to notifications, send the version request `[0x3A][26]`, and
see whether a response `[0xA3][26]…` arrives. If it does, the protocol is
understood correctly.

**Step 4. Your own controller.**
Once the protocol is confirmed on a live device, build your own application or
program. In doing so, resolve the activation question (item 9 above).

---

## 6. What is already known for certain and can be used

- **Complete protocol description** — `PROTOCOL.en.md`, the main working document.
- Service identifiers for the three models and characteristics for the FM200 —
  `PROTOCOL.en.md`, section 2.
- The full list of parameter numbers, noting what was verified against the
  firmware — `PROTOCOL.en.md`, section 5.
- The checksum rule — `PROTOCOL.en.md`, section 6.
- The connection sequence with timings — `PROTOCOL.en.md`, section 7.
- The firmware update protocol: tags, response codes, memory regions —
  `PROTOCOL.en.md`, section 12.
- Firmware versions and their checksums — `PROTOCOL.en.md`, section 12.7.
- The three most common mistakes when reimplementing the protocol —
  `PROTOCOL.en.md`, section 16.
- Flaws in the developers' original code (parameters 32 and 37) — `AGENTS.en.md`,
  section 5.
- The finished code analysis, the state of the tree, the Ghidra firmware
  analysis — `AGENTS.en.md`, sections 6, 9, and 12.
- What is still unknown — `PROTOCOL.en.md`, section 15.
