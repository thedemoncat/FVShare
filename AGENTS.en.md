# AGENTS.md — working notes for the FVShare (FreeVision) project

**Language:** [Русский](AGENTS.md) | English

A file for both the agent and the human: what this project is, what has already
been analysed, where the important information lives, and what has not been
done yet.
All technical facts below have been verified against the code, not taken from
general reasoning.

---

## 1. What this project is

A decompiled Android application **FVShare v2.4.5**,
`package com.freevisiontech.fvmobile`, `minSdk 21`, `targetSdk 28`.

The app controls a FreeVision electronic stabilizer (gimbal) over
Bluetooth Low Energy (BLE). The app has not been maintained for a long time.

Three models are supported:

| Model | Internal type in code |
|---|---|
| VILTA-M | `FM_200` |
| VILTA-S / SE | `FM_300` |
| VILTA-M Pro | `FM_210` |

---

## 2. Repository layout

```
distributions/                          application distributions (local, not in git; see README)
├── FVShare_v2.4.5_apkpure.com.xapk     original bundle (apk + obb + manifest.json)
└── FVShare_2.4.5_APKPure.apk           apk extracted from the xapk
com.freevisiontech.fvmobile_source_from_JADX/
├── sources/                            decompiled Java code (3366 files)
│   └── com/freevisiontech/fvmobile/    the application code itself (372 files)
└── resources/                          package resources and data
    ├── AndroidManifest.xml
    ├── classes.dex … classes53.dex      53 files — original bytecode (for re-decompilation)
    ├── res/, lib/
    └── assets/                          empty (data lives in the obb)
jadx_out/sources/                       second decompilation tree (section 9); raw resources — in _work
firmware/                               firmware: working ones in obb/, debug ones in the root
esp32_tester/                           phone emulator on ESP32-S3 (PlatformIO)
PROTOCOL.md / PROTOCOL.en.md            device communication protocol manifest — main document
ESP32_EMULATOR_PLAN.md / .en.md         phone emulator plan; target device — FM210
AGENTS.md / AGENTS.en.md                these notes
README.md / README.en.md                brief project description
_work/                                  working folder (not in git): Ghidra reports, Ghidra projects,
                                        analysis scripts, logs, snapshots, local copies of resources
```

The `.xapk` bundle is an archive: inside are `com.freevisiontech.fvmobile.apk`
(~67 MB), the expansion file `main.245….obb` (~107 MB) and `manifest.json`.

The working firmware files are absent from the apk itself — they are in the obb
(more in section 10).

Separation of documents: the **protocol** is described in `PROTOCOL.en.md`, while
this file describes the project itself, the course of work and the state of the
analysis. English versions sit next to the Russian ones (`*.en.md`).

---

## 3. State of decompilation

The tree is complete: all 53 `classes*.dex` files have been decompiled, the
application class names are unchanged. But there are three peculiarities worth
remembering:

1. **Some methods were not decompiled.** Instead of the method body, text in
   bytecode language (smali) and the line
   `throw new UnsupportedOperationException(...)` were inserted.
   There are 139 such places in the whole tree, 12 of them in the application code.

2. **Substituted constants.** The decompiler put references to unrelated
   constants with the same value in place of numeric literals. It reads as
   nonsense. The correspondence:

   | What was in the code | Real number |
   |---|---|
   | `C0217dk.f721k` | 13 |
   | `C0217dk.f722l` | 14 |
   | `C0217dk.f723m` | 15 |
   | `C0217dk.f724n` | 16 |
   | `ClosedCaptionCtrl.MID_ROW_CHAN_1` | 17 |
   | `ClosedCaptionCtrl.MISC_CHAN_1` | 20 |
   | `ClosedCaptionCtrl.MISC_CHAN_2` | 28 |
   | `ClosedCaptionCtrl.TAB_OFFSET_CHAN_1` | 23 |
   | `ClosedCaptionCtrl.MID_ROW_CHAN_2` | 25 |
   | `ClosedCaptionCtrl.ROLL_UP_CAPTIONS_2_ROWS` | 37 |
   | `ClosedCaptionCtrl.ROLL_UP_CAPTIONS_3_ROWS` | 38 |
   | `ClosedCaptionCtrl.ROLL_UP_CAPTIONS_4_ROWS` | 39 |
   | `MotionEventCompat.ACTION_POINTER_INDEX_MASK` | 0xFF00 |

   An example of why this matters: the polling queue at startup is
   `{28, 29, 30, 37, 58, 59}`, not “20, 29, 30, …” as it looks in the source
   text. Verified against the bytecode of `initSet` in `classes33.dex`
   (`const/16` 0x1c, 0x1d, 0x1e, 0x25, 0x3a, 0x3b).

3. **Classes `FVContentFragment$21`…`$26` are absent** from the tree entirely.
   Because of this, one method cannot be restored from the current text.

All three peculiarities belong to the **first** tree
(`com.freevisiontech.fvmobile_source_from_JADX`). The second tree — `jadx_out` —
was made afresh and does not have these shortcomings (section 9).

The project **does not build**: there are no build files (Gradle), no libraries
(`android.support.*`, `com.lzy.okgo`, Umeng). This is reference material, not a
working project.

---

## 4. Bluetooth communication — how it works

### 4.1 Transport

Ordinary BLE (GATT). There is no classic Bluetooth (SPP): neither
`BluetoothSocket` nor `createRfcommSocket` occurs in the project.

The app acts as the **central** device and connects to the stabilizer
(peripheral).

**Services (the choice depends on the model):**

| Model | Service UUID |
|---|---|
| FM200 | `18A50001-11A1-49FC-B05B-BE7EDE642DC7` |
| FM300 | `1F050001-9AA7-4B28-A611-E20AF1F9DD79` |
| FM210 | `2DAA0001-B4BB-4D15-9778-54A69AFC8ECF` |

**Characteristics.** For FM200 they are given directly in the code:

| Purpose | UUID |
|---|---|
| Write (write) | `18a50002-11a1-49fc-b05b-be7ede642dc7` |
| Notifications (notify) | `18a50003-11a1-49fc-b05b-be7ede642dc7` |

For FM300 and FM210 the UUIDs are not given in the code — the characteristics
are found by iterating over properties: bit `0x08` — write, bit `0x10` —
notifications.

Notification setup is done through the standard descriptor
`00002902-0000-1000-8000-00805f9b34fb`.
There are no indications, only notifications (notify).

### 4.2 Frame format

A frame is **exactly 20 bytes**, unused bytes are padded with zeros. There is no
checksum (except for responses 28/29/30/37, see below). Multi-byte numbers are
little-endian.

20 bytes is exactly the maximum payload size with the standard exchange packet
size (MTU 23). The app does not increase the packet size and does not split
long data.

### 4.3 Tags (first byte of the frame)

| Tag | Meaning |
|---|---|
| `0x3A` (58) | request for a single parameter: `[0x3A][number]` |
| `0xA3` (163) | response to a request: `[0xA3][number][data…]` |
| `0x5A` (90) | writing a parameter or a command; also a notification that a setting has changed |
| `0xA5` (165) | **periodic state broadcast** by the device (confirmed by firmware, see section 12) and the response to a write |
| `0x55` (85) | state message: `[0x55][1..14][value]` |
| `0x66` (102) | state command |
| `0x4A` (74) | control stream: `[0x4A][1][4 values of 2 bytes each]` |
| `0x5B`, `0x5C`, `0x5E`, `0x4C` | firmware update (section 10) |

Separately: if the device sends a frame whose first byte is `0x5A`, the app
**immediately sends the same frame back** with the first byte `0xA5`. This is a
mandatory element of the protocol; without it some scenarios behave differently.

The full protocol description is in the separate file `PROTOCOL.en.md`. Here is
a brief summary for context.

### 4.4 Parameter numbers (second byte)

| No. | Meaning |
|---|---|
| 4 | reset to factory settings |
| 5 | follow mode |
| 9 | follow speed (3 axes) |
| 10 | follow deadband (3 axes) |
| 11 | fine angle adjustment (3 axes, signed values) |
| 12 | handle dead zone (3 axes) |
| 13 | handle speed (3 axes) |
| 14 | handle sensitivity curve (3 axes) |
| 15 | handle orientation (up-down, left-right) |
| 16 | motor sleep |
| 17 | quiet mode |
| 18 | manual mode |
| 19 | auto-release (self-timer) |
| 20 | position reset |
| 21 | selfie mode |
| 22 | phone presence check |
| 23 | calibration |
| 24 | phone charging |
| 25 | context mode |
| 26 | IMU and GMU firmware versions (boot and app) and their identifiers |
| 27 | protocol version, product code, MAC address |
| 28 | main settings in a single frame |
| 29 | switches in a single frame |
| 30 / 31 | detailed battery state |
| 32 | motor output (3 axes; in the code all three are read from one byte — probably a developer mistake) |
| 33 | current angles (3 axes, signed values) |
| 37 | roll settings, FN option, wheel function |
| 49 | roll or kaleidoscope (for FM300) |
| 58 | activation state: 1 — activated, 2 — not, 3 — default |
| 59 | serial number |
| 86 | wheel/focus function |
| 87 | switch to the default camera |

Numbers 34–48 and 50–57 are partly not handled by the app.

**Verified against the firmware.** In the module firmware a function was found
that builds frames with numbers 4, 5, 9–19, 21–25 and 32. The numbers matched
exactly — which means the table is correct not only from the app but also from
the device itself.

The full table with the “verified on firmware” mark is in `PROTOCOL.en.md`,
section 5.

**Exact number sets in the working GMU FM210 firmware (`firmware/obb/gmu_fm210.bin`,
base `0x1C000`, analysed from jump tables in the disassembler):**

- `0x3A` (read, `FUN_00020fa8`): 5, 9–31, 37, 49–51, 58, 59, 67, 68;
- `0x5A` (write, `FUN_00021898`): 4, 5, 9–25, 34–38, 40, 42, 43, 45, 49–52,
  54, 55, 57–62, 65, 66, 68, 71, 85;
- `0xA5` (acknowledgement, `FUN_0002219c`): 4, 5, 9–25, 34–37, 39, 40, 41, 45,
  48, 52, 54, 57, 60–62, 65, 66, 70, 72.

The app does not send, although the firmware accepts: write `0x5A` — 17, 20,
43, 50, 51, 57, 59, 60–62, 65, 66, 68, 85; `0xA5` — 39, 41, 43, 57, 60–62,
65, 66, 70, 72. The other way round: the app sends `0x5A` with numbers 73, 86,
87, while FM210 ignores them (73 is the default branch, 86/87 are outside the
4…85 table). More in `PROTOCOL.en.md`, section 5.2.

### 4.5 Checksum

Only for responses 28, 29, 30, 37: bytes `[18]` and `[19]` contain the sum of
bytes `[0]`…`[17]` (low byte first). If the sum does not match, the app requests
the parameter again.

### 4.6 App operation order

1. Model selection is set by the service UUID.
2. Searching for the device by service UUID (or by a name containing `VILTA`).
3. Connecting.
4. Full discovery of the device's services, then finding the characteristics
   by properties.
5. Subscribing to notifications.
6. 500 ms after subscribing — a version request: `[0x3A][26]`.
7. On the main screen: request the queue `{28, 29, 30, 37, 58, 59}` with a
   50 ms pause, plus `[0x3A][26]` and `[0x3A][27]`, then `[0x5A][87][0][0]`.
8. Then — constant exchange: parameter polling, control stream, state messages.

### 4.7 Real-time control

Frame `[0x4A][1][X][X][Y][Y][X][X][Y][Y]` — four values of 2 bytes each
(low byte first): the handle position along two axes and the follow offset
along two axes. Sent on a timer every 20 ms (that is, up to 50 times per second).

Important: write with acknowledgement is used. One “request — response”
exchange takes more than 20 ms, so the app in fact sends more often than it can
complete, and some frames are lost.

### 4.8 Activation

The activation state is parameter 58. The activation itself is performed
**through the manufacturer's server** (OkGo library, `URL_ACTIVATE_STEP_TWO`,
`activation_id`). The server is probably no longer working. If the device is
not activated, the app may block operation; a workaround needs to be thought
out separately.

### 4.9 Firmware file check

The `isRightOffset` method in `BleUpgradeUtil` reads 5 bytes at offset 3584
(`0x0E00`) and compares them with the text `VILTA` (FM200), `FM300`, `FM210` —
depending on the connected model. This is the mark of a correct firmware file.

Note: the check is applied only to the IMU file, for the GMU there is none —
looks like a developer oversight.

---

## 5. What has already been restored

| File | What was done |
|---|---|
| `.../fvmobile/utils/BleNotifyDataUtil.java` | The parsing of device responses (the main protocol file) has been fully restored. Bytecode text and substituted constants removed. There were 1261 lines with stubs instead of parsing — now 574 lines of clean code |
| `.../fvmobile/utils/BleUpgradeUtil.java` | Methods `isRightOffset` and `ReadSDCardBinaryResource` restored, the necessary library imports added, names like `r9` removed |
| `.../fvmobile/utils/BleUpgradeFromAssetsUtil.java` | Methods `ReadSDCardBinaryResource` and `GetStringFromInputStream` restored |

The logic was restored from the bytecode text that the decompiler itself
embedded in the file before the stub — that is, from the original data rather
than from guesses.

A caveat: in the two `BleUpgrade*` files the bytecode text is left as a comment
inside the method — as a reference for verification. It can be deleted if needed.

In `BleNotifyDataUtil.java` two oddities were found and reproduced as they are:
- parameter 37 fills the fields but returns `0`, not `37` — the calling code
  will not see this branch;
- parameter 32 reads all three axes from a single byte.

---

## 6. State of analysis: what it was and what it became

Re-decompilation has been performed (section 9). There are no undecompiled
methods left in the application code.

| Metric | First tree | `jadx_out` tree |
|---|---|---|
| Stubs in the application code | 12 | 0 |
| Stubs in the whole tree | 139 | 1 (Glide library, GIF decoder) |
| Substituted constants | yes | no |
| Classes `FVContentFragment$21`…`$26` | absent | present as `RunnableC077621`… |
| `MoveTimelapseUtil.receiveEvent` | stub, ~1120 lines of bytecode | decompiled |
| `FVBottomBarFragment.receiveEvent` | stub, ~2300 lines of bytecode | decompiled |

Verification: the manual analysis of `BleNotifyDataUtil` matched the machine one
— including both quirks (parameters 32 and 37). This means they are features of
the original source code, not a decompiler error, and my text can be considered
verified.

For work, use the **second** tree. The first is left as it is: it contains my
manually restored code and the bytecode text for verification.

---

## 7. Environment

| Tool | State |
|---|---|
| Java (JDK) | 27 — `D:\Programs\Java\jdk-27\bin\java.exe` |
| jadx | 1.5.6 — `D:\Programs\jadx-gui-1.5.6-win\lib\jadx-gui-1.5.6-all.jar` |
| Python | 3.13 — present |
| `jadx_out` tree | present, obtained by re-decompilation |

Two launch peculiarities:

- **Java is not in PATH** — invoke it by the full path to `java.exe`.
- The jadx build **has no command script** (it is marked as gui): the command
  part is launched from the shared jar via the `jadx.cli.JadxCLI` class.

The build cannot be verified: there is neither a build system nor the libraries.

---

## 8. Rules for the agent working with this repository

1. This is reference material, not a buildable project. Do not suggest “building”
   or “running” the app.
2. When restoring a method, take the bytecode text from the file itself and check
   the values against the table of substituted constants (section 3.2).
3. Do not change behaviour while restoring: preserve the width and sign of
   numbers (`& 255` vs. a signed value), the byte order and the checksum check.
4. Reproduce found flaws of the original code as they are and list them
   separately in the answer — do not “fix” them silently.
5. Do not rewrite large methods by hand. Re-decompilation has already been done
   (section 9) — take the ready code from the `jadx_out` tree.
6. The language of communication with the repository owner is Russian, in simple
   words, without special jargon.
7. Before modifying files, check the state in git: the working tree is branch
   `master`, the application source code is fixed in commit `b6e3108`.

---

## 9. Re-decompilation (done)

The second tree is `jadx_out/sources/` in the project root. The raw resources of
the analysis (contents of apk and obb) have been moved to the local working
folder `_work/jadx_out_resources/` and are not in git — they are not needed for
working with the code and weigh hundreds of megabytes.

The command in full (Java is not in PATH, hence the full path):

```
& "D:\Programs\Java\jdk-27\bin\java.exe" -Xmx4g -cp "D:\Programs\jadx-gui-1.5.6-win\lib\jadx-gui-1.5.6-all.jar" jadx.cli.JadxCLI -d jadx_out --deobf --no-replace-consts --no-inline-anonymous --show-bad-code -j 8 "FVShare_v2.4.5_apkpure.com.xapk"
```

What each key does:

| Key | Meaning |
|---|---|
| `-d jadx_out` | output folder |
| `--deobf` | meaningful names instead of short ones |
| `--no-replace-consts` | do not substitute unrelated constants in place of numbers |
| `--no-inline-anonymous` | do not inline anonymous classes into the method — this way they are visible separately |
| `--show-bad-code` | show badly decompiled code instead of hiding it |
| `-j 8` | number of threads |
| `-Xmx4g` | allocate more memory than usual: the package is large |

The `.xapk` itself can be given as input — there is no need to unpack the apk.

Result: 4264 classes. The report mentioned two errors, but the only file marked
with an error is `com/bumptech/glide/gifdecoder/GifDecoder.java` from a
third-party library. It is unrelated to the application code and to Bluetooth.

---

## 10. Device firmware (found and extracted)

The working firmware files are **not in the apk but in the expansion package** —
that is, in the obb. Discovered while analysing the bundle.

| Where they are | What it is |
|---|---|
| `firmware/obb/` | working firmware and version descriptions — take from here |
| `firmware/` | debug builds from the apk (smaller in size) |
| `_work/jadx_out_resources/Android/obb/…/assets/` | the original location inside the unpacked obb (local, not in git) |

Contents (working): `imu*.bin` — control board, `gmu*.bin` — Bluetooth module,
one file per model (FM200, FM300, FM210), plus `updateinfo*.json` with versions.

| Model | Control board | Bluetooth module |
|---|---|---|
| FM200 | `01.00.01.09`, CRC32 `9CD96CF1` | `01.00.00.46`, CRC32 `1F7B56F2` |
| FM300 | `02.00.02.02`, CRC32 `F914BE2D` | `01.00.02.32`, CRC32 `75708DF1` |
| FM210 | `01.00.00.03`, CRC32 `DD31FAC5` | `01.00.00.27`, CRC32 `FD7C1616` |

The computed checksums of the files **matched** the values from the
descriptions — that is, the files are intact, and the checksum in the protocol
is an ordinary CRC32.

Authenticity check: in the control board file, 5 bytes at offset 3584 must be
`VILTA` (FM200), `FM300` or `FM210`. For the Bluetooth module there is no such
check — a developer oversight.

The update protocol in full (tags, codes, memory areas, timing) is in
`PROTOCOL.en.md`, section 12.

---

## 11. Architecture: the Bluetooth module is an intermediary

There are two computing nodes in the stabilizer, and this is important to
understand:

- the **Bluetooth module** — a separate microcontroller with its own Bluetooth
  stack;
- the **control board** — the second microcontroller: motors, gyroscope, battery.

The Bluetooth module does not drive the motors itself. It is connected to the
control board by **two internal channels** (the main one is I²C: on the module
side it is TWIS (slave) with block `0x40003000`, on the board side it is the
I²C master with block `0x40005800`; the second is a serial port, block
`0x40002000`) and works as an intermediary: it reads the board's state and
passes it to the phone, and passes commands and firmware from the phone to the
board.

The phone does not need to know about the internal exchange — it is enough to
repeat the external protocol. But understanding the device explains the
behaviour: **the device itself, without a request, broadcasts its state** in
`0xA5` frames ten times per second.

Separately, the firmware creates its own thread for working with the control
board (`mcu_state_thread create!`), there are the strings
`mcu_fs_store error code`, `parameterRead[%d] = %d`,
`READ ERR:temp[0]=%d;temp[1]=%d`.

---

## 12. Analysis of the module firmware in Ghidra (done)

| What | Value |
|---|---|
| Program | Ghidra 12.1.4, installed in `D:\Programs\ghidra_12.1.4_PUBLIC` |
| Required Java version | 25 or newer; 27 is installed — suitable |
| Language | `ARM:LE:32:Cortex` |
| Compiler | `default` |
| File base address | **`0x1C000`** (not 0 and not `0x10000`!) |
| Analysed file | `firmware/gmu.bin` (43536 bytes, debug build from the apk) |

**How to launch.** Java is not in PATH, so the Ghidra script cannot find it.
Solution: the `JAVA_HOME` variable is set for the user, but new programs pick it
up only after the session is restarted. Launch from a terminal:

```
$env:JAVA_HOME="D:\Programs\Java\jdk-27"; & "D:\Programs\ghidra_12.1.4_PUBLIC\ghidraRun.bat"
```

**About the base address.** It was determined precisely, from the code: with
base `0x1C000` the reset address decompiles into a meaningful startup (loading a
pointer to the main function and jumping), and the infinite loops of the
exception handlers stand exactly at the addresses written in the vector table
with a step of 2 bytes. With other bases you get garbage. The initial
assumption of `0x10000` was wrong.

**Found functions** (addresses are for the file `firmware/gmu.bin`, base `0x1C000`):

| Address | What it does |
|---|---|
| `0x1C32C` | reset point |
| `0x1F424` | Bluetooth event handler: `0x10` connect, `0x11` disconnect, `0x12` link parameters, `0x50` data write from the phone |
| `0x1F85C` | builds `0x5A` frames when settings change (numbers 4, 5, 9–19, 21–25) |
| `0x1F6EC` | frame sending (checks that it is not more than 20 bytes) |
| `0x1DED0` | firmware update: `0x5B` frames with codes 2, 6, 7; CRC32 calculation |
| `0x258D0` | firmware file reception: `0x5C` frame with code 1 and packet numbers |
| `0x259B0` | writing the firmware header into memory at address `0x6F000` |
| `0x20824` | builds the device name `VILTA-XXXXXXXX` |
| `0x24C40` | main loop (100 ms): read board → recalculate → broadcast `0xA5` frames |
| `0x1D028` | reading control board parameters |
| `0x1D190` | recalculating data (battery charge into percent, angles) |
| `0x25DCC` | sending `0xA5` frames |
| `0x2201C`, `0x22058` | SPI exchange (peripheral block `0x40003000`) |
| `0x229FC`, `0x22A90`, `0x22C60`, `0x24724`, `0x250B4` | serial port (block `0x40002000`) |
| `0x23030`, `0x203A4` | processing data received from the phone |

**Analysis reports** are in `_work/`: `ghidra_report.txt` (clue strings and code),
`ghidra_cmds.txt` (all functions with command tags), `ghidra_handlers.txt`
(handlers and callers), `ghidra_callers.txt`, `ghidra_uart.txt`,
`ghidra_bridge.txt` (references to internal interfaces). The analysis was run
by the `Find*.java` scripts from the same folder through Ghidra in headless
mode.

Note: Python scripts in Ghidra 12 do not work without additional configuration
— they must be written in Java.

---

## 12.1. Analysis of the control board (IMU) firmware in Ghidra

| What | Value |
|---|---|
| File | `firmware/obb/imu_fm210.bin` (146644 bytes) |
| Language | `ARM:LE:32:Cortex:default` |
| Base address | **`0x0800C200`** — NOT `0x08000000` |
| Vector table | the first `0x130` bytes of the file |
| Reset point | `0x08010678` (vector 1) |
| Main function | `FUN_08024BCE` (`__main`) |
| Functions found | 304 (auto-analysis) |
| Ghidra project | `_work/ghidra_proj/imu_fm210_app.gpr` |

**Why base `0x0800C200`.** When the file is loaded with base `0x08000000`, the
reset point `0x08010678` lands at offset `0x10678`, where data sits (FPU
computation code), not code. With base `0x0800C200`, offset `0x4478` contains a
correct startup `ldr r0, [pc, #24]; blx r0`, the default handler `0x08010692`
→ `fe e7` (infinite loop), and all 70 unique vectors fit into the image. For
FM300 the vector table matches, the base is probably the same.

**Key functions:**

| Address | What it does |
|---|---|
| `0x08024BCE` | main loop: initialisation, SysTick, an endless loop with a ~2 ms tick; on flag `+0x2AC` it writes a `0x50`-byte block, on `+0x2AD` it reads and checks it |
| `0x08027DB4` | writing a block to the GMU module in 16-byte chunks (`FUN_08027D0A`) |
| `0x08027EC6` | reading a block from the GMU (`FUN_08027D0A`/`0800E8xx`) |
| `0x08024640` | parsing and checking the read block: signature `0x5A5A` at offset `+0x4C` |
| `0x080273B0` / `0x0802735E` | reading/writing the motion sensor registers over SPI1 (`0x40013000`) |
| `0x0802741A` | sensor initialisation from the table `0x0802F8D0` (registers `0x6B`, `0x1A`–`0x1D`, `0x6C`) |
| `0x08027558` | reading 14 bytes of the sensor (called from `vec_0F` `0x08024D54`) |
| `0x0802775C` | reset/initialisation of the channel with the GMU (19 pulses), structures in RAM `0x20000964`–`0x20000970` |
| `0x08028C0E` (`vec_42`) | a large state machine (~6.5 KB) — calibration/axis processing |
| `0x0802A924` | work with UART4 (`0x40004C00`) + DMA2 (`0x40020400`) |

**What matters for the protocol:**

- The internal exchange of the board with the GMU is **I²C (block `0x40005800`),
  a `0x50`-byte block with the signature `0x5A5A` at offset `+0x4C`**, not SPI
  (SPI1 is occupied by the sensor).
- Motors/PWM — TIM1/TIM8 (`0x40012C00` / `0x40013400`), ADC — `0x40012400`,
  DMA1/DMA2 — `0x40020000` / `0x40020400`, GPIOA/B/C — `0x40010800` / `0x40010C00` / `0x40011000`.

---

## 13. What still remains open

| Question | Where to look |
|---|---|
| Exact names of all 14 values of state `0x55` | `PROTOCOL.en.md`, section 15 |
| Layout of fields inside the `0xA5` / `0x5A` frames from the device | function `0x25DCC` |
| Hidden numbers 17, 20, 50, 51, 57, 59–62, 65, 66, 68, 85 | branches of `FUN_00021898` analysed in `PROTOCOL.en.md` 5.3; it remains to check the meaning of the fields on a live device |
| Purpose of the serial port inside the module | functions `0x229FC` and neighbours |
| Device activation through the manufacturer's server | section 4.8 |
| Internal I²C exchange of the board and GMU (`0x50`-byte block) | `FUN_0802775C`, `FUN_08027DB4`, `FUN_08027EC6`, `FUN_08024640` |
| **Dump of the current firmware from the live device** | **failed to obtain** — see 13.2; the device has newer versions than in `firmware/obb/` |

---

## 13.1. Check on a live FM210 (done, read-only)

Connection via bleak (`_work/ble_read.py`, `_work/ble_read_all.py`,
`_work/ble_listen.py`), notifications and `0x3A` requests — without a single
write.

| What | Value |
|---|---|
| Device | `VILTA-M Pro EF1A6E7788D2`, address `EF:1A:6E:77:88:D2` |
| Service / write / notify | `2daa0001…8ecf` / `2daa0002…8ecf` / `2daa0003…8ecf` |
| GMU app / bootloader | `01.00.00.61` / `01.00.02.23` |
| IMU app / bootloader | `01.00.01.08` / `02.00.00.04` |
| Activation (58) | `01` — activated |
| Serial number (59) | `FBDB192300292T` |

**Important:** the firmware on the device is **newer** than in `firmware/obb/`
(there GMU is `01.00.00.27`, IMU is `01.00.00.03`). The analysis of hidden
numbers in 5.3 was done on `firmware/obb/gmu_fm210.bin` — on the live firmware
some behaviour may differ.

Confirmed on the live device:

- the numbers that `FUN_00020fa8` does not handle stay silent (32–36, 38, 40, 45,
  52, 54, 55, 57, 60–62, 65, 66, 70–72, 85) — matched the analysis in 5.2;
- responses 28/29/30/31/37/58/59/67/68 were received and decoded (`PROTOCOL.en.md`, 17);
- no passive broadcast of `0xA5`/`0x55` was observed over 20 s without a write.

Questions left after the check: why in one session `A3 1F` (31) arrived several
times (there were no repeats in the control experiment), what the field `4C FF`
in response 30/31 means, and from what moment the device starts broadcasting
`0xA5`.

## 13.2. Attempt to dump the firmware over SWD (ST-Link) — failed

Prior work: the update server `app.freevisiontech.com:8080` is dead (the port is
open, no response), the domain is for sale (port 80 is a stub); there are no
firmware files on the phone. Only reading over SWD remained.

**Hardware:**

- On the board there is a **Nordic nRF52832** (QFN48, marking
  `nRF52832 QIAAE1 1727CF`) — this is the Bluetooth module (GMU). Next to it
  are 4 pads **J4** (top to bottom in the photo):
  1 — SWDIO (MCU pin 26, through a ~1 kΩ resistor), 2 — SWDCLK (pin 25, ~1 kΩ),
  3 — GND (rings through to board ground), 4 — +3.3 V.
- ST-Link: `SN 070034000900004A4735544E`, FW `V2J46S7`, VID:PID `0483:3748`;
  visible in Windows, the target voltage shows 3.30 V.
- Pads/pins verified: **nRF52832 QFN48: 25 = SWDCLK, 26 = SWDIO** (according to
  Nordic documentation).

**Result:** all SWD attempts — `STLINK_JTAG_GET_IDCODE_ERROR` /
`init mode failed (unable to connect to the target)` (OpenOCD 10–1000 kHz,
ST-Link utilities, a loop of 484 attempts). Not even the core ID (DP level) is
readable. An oscilloscope showed no pulses on SWCLK/SWDIO. The device is powered
on at the same time and advertises over BLE (`VILTA-M Pro EF1A6E7788D2`).

**Probable cause:** **APPROTECT** is enabled on the nRF52832 (then SWD is fully
locked, and the error looks exactly like this), or there is a fault in the line
(cold joint/broken wire/wrong pins). Removing the protection (`nrf52_recover` /
`nrfjprog --recover`) **erases the flash** — it was not done without the owner's
decision. Recovery needs a J-Link or nRF52-DK (ST-Link cannot do CTRL-AP).

**Bottom line: dumping the current firmware from the live device over SWD failed.**
The firmware is newer than what is in `firmware/obb/` (GMU `01.00.00.61`,
IMU `01.00.01.08`) and remains only inside the device; there is no backup. The
reason is that SWD access cannot be established (probably APPROTECT; removing
the protection will erase the firmware). To continue, a J-Link or nRF52-DK is
needed, along with the owner's decision about the risk of erasure.

**Scripts/logs:** `_work/swd_loop.sh`, `_work/swd_attempts.log`.

---

A plan for practical verification of the protocol is in the separate file
`ESP32_EMULATOR_PLAN.en.md`: an ESP32-S3 in the role of the **phone** connects
to a real **VILTA-M Pro (FM210)** (PlatformIO environment). It also describes
which observations need to be entered into `PROTOCOL.en.md` after the first
experiments, and the precautions when working with a live device.
