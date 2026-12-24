# Communication protocol for the FreeVision (VILTA) stabilizer

**Language:** [Русский](PROTOCOL.md) | English

Protocol manifest: how the phone talks to the device over Bluetooth.

**Where the information comes from.** The document is assembled from two independent sources:

| Source | What it provides | Reliability |
|---|---|---|
| Decompiled code of the FVShare v2.4.5 app | what and when the phone sends, how it parses responses | confirmed by code |
| Bluetooth module firmware (`firmware/gmu.bin`) | what and when the device sends, how it responds | confirmed by firmware code |

The main point: **both sources agree** — parameter numbers, frame size, tags and firmware update codes matched one-to-one. Where information comes only from the app and has not been verified against the firmware, that is marked separately.

---

## 1. Overall picture of the device

The stabilizer has two computing nodes:

```
   phone                       Bluetooth module                control board
  (app)                          (GMU)                          (MCU)
       |                            |                               |
       |  Bluetooth Low Energy      |   internal channel            |
       |<==========================>|  (I²C, and also UART)         |
       |                            |<=============================>|
       |                            |                               |
   central                   peripheral                       motors, sensors,
                              for the phone                     power, buttons
```

- **The Bluetooth module** is a separate microcontroller. It has a full Bluetooth stack, advertises itself over the air and holds the connection with the phone. Its firmware is the file `gmu.bin`.
- **The control board** is the second microcontroller: motors, gyroscope, battery, buttons. Its firmware is the file `imu.bin`.
- **The Bluetooth module is an intermediary.** It does not drive the motors itself: it reads the state of the control board and passes it to the phone, and passes commands and firmware from the phone to the board.

Consequences for someone building their own control:

1. The phone only needs to reproduce the external protocol (over Bluetooth). Knowing the internal exchange between the module and the board is not required.
2. Some data (angles, battery charge, temperature) is sent by the device **by itself**, without a request — see section 10.

---

## 2. Transport

| Property | Value |
|---|---|
| Link type | Bluetooth Low Energy, GATT profile |
| Classic Bluetooth (SPP) | not used |
| Roles | phone — central, stabilizer — peripheral |
| Pairing | **not performed** |
| Encryption | **not used** |
| Indication | not used, notifications (notify) only |
| Exchange packet size (MTU) | not increased — standard 23 bytes |
| Write type | write **with response** |

The absence of pairing and encryption is an important fact: no keys are needed to connect, so the protocol can be reproduced on any device (phone, ESP32, single-board computer).

### 2.1 Service identifiers

The service depends on the model. It is how the app knows which model it is connecting to.

| Model | Service UUID |
|---|---|
| VILTA-M (FM200) | `18A50001-11A1-49FC-B05B-BE7EDE642DC7` |
| VILTA-S / SE (FM300) | `1F050001-9AA7-4B28-A611-E20AF1F9DD79` |
| VILTA-M Pro (FM210) | `2DAA0001-B4BB-4D15-9778-54A69AFC8ECF` |

### 2.2 Characteristics

For **FM200**, the characteristic addresses are given directly in the app code:

| Purpose | UUID |
|---|---|
| Write | `18a50002-11a1-49fc-b05b-be7ede642dc7` |
| Notifications (notify) | `18a50003-11a1-49fc-b05b-be7ede642dc7` |

For **FM300** and **FM210**, the addresses are not given in the code. The app finds them by scanning properties:

- bit `0x08` in the properties — the characteristic for writing;
- bit `0x10` in the properties — the characteristic for notifications.

Someone building their own control must do the same: first enumerate the device's services, then inside the required service find the characteristics by these bits.

**For FM210 the characteristic numbers are not yet known** — they are to be discovered on the first connection. The verification procedure is described in `ESP32_EMULATOR_PLAN.en.md`; after the experiment these numbers will be recorded here.

### 2.3 Enabling notifications

Through the standard descriptor `00002902-0000-1000-8000-00805f9b34fb` (present on any characteristic with notifications): write the value "enable notifications" (`0x0001`) to it.

---

## 3. Frame format

| Property | Value |
|---|---|
| Length | **exactly 20 bytes** |
| Unused bytes | filled with zeros |
| Checksum | none, except responses 28, 29, 30, 37 (section 6) |
| Byte order in numbers | least significant byte first |
| Splitting of long data | not used: the app does not increase the packet size |

20 bytes is exactly the maximum payload size with the standard exchange packet size. This is convenient: to reproduce the protocol, nothing needs to be configured — neither increasing the packet size nor splitting data.

**The same 20 bytes in every direction.** Both phone requests and device responses are always 20 bytes with zero padding at the tail.

---

## 4. Tags (first byte of the frame)

| Tag | Number | Sender | Meaning |
|---|---|---|---|
| `0x3A` | 58 | phone | request for one parameter: `[0x3A][number]` |
| `0xA3` | 163 | device | response to a request: `[0xA3][number][data…]` |
| `0x5A` | 90 | both sides | write a parameter or a command; also a notification of a setting change |
| `0xA5` | 165 | device | periodic state broadcast (section 10) and response to a write |
| `0x55` | 85 | device | state message: `[0x55][1..14][value]` |
| `0x66` | 102 | phone | state command |
| `0x4A` | 74 | phone | control stream: `[0x4A][1][X][X][Y][Y][X][X][Y][Y]` |
| `0x5B` | 91 | phone/device | Bluetooth module firmware update (section 12) |
| `0x5C` | 92 | phone | Bluetooth module firmware data |
| `0x5E` | 94 | phone | control board firmware update |
| `0x4C` | 76 | phone | control board firmware data |

### 4.1 Mandatory echo response

If the device sends a frame whose first byte is `0x5A`, the phone must **immediately return the exact same frame back**, replacing the first byte with `0xA5`. The other 19 bytes do not change.

This is not a response to a command, but a separate protocol element. If the echo is not sent, some actions (panorama, frame-by-frame shooting) behave differently. This is the first thing to implement in your own client.

---

## 5. Parameter numbers (second byte)

The numbers are the same for the `0x3A` request, the `0x5A` write and the `0xA3` / `0xA5` responses.

| No. | Meaning | Verified on firmware |
|---|---|---|
| 4 | reset to factory settings | yes |
| 5 | follow mode | yes |
| 9 | follow speed, three axes (P, R, Y) | yes |
| 10 | follow dead zone, three axes | yes |
| 11 | fine angle adjustment, three axes, signed values | yes |
| 12 | handle dead zone, three axes | yes |
| 13 | handle speed, three axes | yes |
| 14 | handle sensitivity curve, three axes | yes |
| 15 | handle orientation (up-down, left-right) | yes |
| 16 | motor sleep | yes |
| 17 | quiet mode | yes |
| 18 | manual mode | yes |
| 19 | auto shutter | yes |
| 20 | reset position | not verified |
| 21 | selfie mode | yes |
| 22 | phone presence check | yes |
| 23 | calibration | yes |
| 24 | phone charging | yes |
| 25 | contextual mode | yes |
| 26 | node firmware versions (see section 11) | yes |
| 27 | protocol version, product code, MAC address | yes |
| 28 | basic settings in one frame | yes (`0x3A` read) |
| 29 | switches in one frame | yes (`0x3A` read) |
| 30 / 31 | detailed battery state | yes (`0x3A` read) |
| 32 | motor output, three axes | yes (`0xA5` notification; `0x3A` does not respond) |
| 33 | current angles, three axes, signed values | no (`0x3A` does not respond) |
| 37 | roll settings, FN option, wheel function | yes (`0x3A` read, `0x5A` write) |
| 49 | roll or kaleidoscope (for FM300) | yes (`0x3A` read, `0x5A` write) |
| 58 | activation state: 1 — activated, 2 — not, 3 — default | yes (`0x3A` read, `0x5A` write) |
| 59 | serial number | yes (`0x3A` read, `0x5A` write) |
| 86 | wheel or focus function | no (GMU FM210 ignores this number) |
| 87 | switch to default camera | no (GMU FM210 ignores this number) |

Numbers **34–48** and **50–57** are not parsed by the app. What they mean is unknown.

"Verified on firmware" means: in the module firmware a function was found that forms a frame with this number when a setting changes. This confirmed numbers 4, 5, 9–19, 21–25, 32.

### 5.1 Developer shortcomings (reproduce as is)

Found in the app code and confirmed by repeated decompilation:

- **parameter 32** — all three axes are read from the same byte; most likely a bug in the source code;
- **parameter 37** — fills the fields but returns `0` instead of its own number. Because of this, the calling code does not see this branch.

Both peculiarities are reproduced in the restored code as is and listed separately here so they are not lost.

### 5.2 Exact number sets from the GMU FM210 firmware

The handlers of frames received from the phone were analyzed in the production module firmware
`firmware/obb/gmu_fm210.bin` (base `0x1C000`):

| Tag | Handler | What it does | Numbers it actually handles |
|---|---|---|---|
| `0x3A` | `FUN_00020fa8` | response to a read request | 5, 9–31, 37, 49–51, 58, 59, 67, 68 |
| `0x5A` | `FUN_00021898` | parameter write | 4, 5, 9–25, 34–38, 40, 42, 43, 45, 49–52, 54, 55, 57–62, 65, 66, 68, 71, 85 |
| `0xA5` | `FUN_0002219c` | confirmation/echo of a setting change | 4, 5, 9–25, 34–37, 39, 40, 41, 45, 48, 52, 54, 57, 60–62, 65, 66, 70, 72 |

Other numbers in the corresponding handler fall into the "default" branch (silently
ignored; for `0x3A` there is no response).

**What the app does not send as separate commands, although the firmware accepts them:**

- `0x5A` write: **17, 20, 50, 51, 57, 59, 60, 61, 62, 65, 66, 68, 85**;
- `0xA5` confirmation: **39, 41, 43, 57, 60, 61, 62, 65, 66, 70, 72** (the app
  forms `0xA5` only as an echo of a received `0x5A` and for its own `actPTZSetting*`).

Although number **43** is not in the `setPTZParameters` list, the app still sends
it — as a "raw" frame `[0x5A][43][16 bytes]` in `BleByteUtil.sendMTLFreeStyleData`
(frame-by-frame shooting mode). The firmware accepts it and forwards it to the board.

The purpose of the remaining numbers is analyzed from the code in 5.3, but the meaning of the fields on a live
device has not yet been verified.

**Reverse discrepancy:** the app sends numbers **73** (FN option),
**86** (wheel/focus function) and **87** (default camera) via `0x5A`, but the handler
`FUN_00021898` in FM210 ignores them (73 — default branch, 86 and 87 outside
the 4…85 table). It has not been verified whether FM300/FM200 support them —
that would require their firmware.


### 5.3 Analysis of the hidden-number branches of the `0x5A` write handler (GMU FM210)

Below is what `FUN_00021898` (base `0x1C000`) actually does for numbers that the
app does not send as separate commands. Analysis from the disassembler,
cross-checked with Ghidra decompilation.

**RAM structures in the module that the handler works with:**

| What | Address | Where it comes from |
|---|---|---|
| Parameter block `P` | `0x20005F78` | `DAT_00021c94` |
| Flag block `F` (4 words = 16 bytes) | `0x20006060` | `DAT_00021c98` |
| State/buffer `S` | `0x20005EA8` | `DAT_00021ca0`, `DAT_000220a4` |
| Auxiliary block `A` | `0x20005FEA` | `DAT_000220e4`, `DAT_000213b4` |
| Status/flags `Q` | `0x20006078` | `DAT_000220e0`, `DAT_00022190` |
| Outgoing frame buffer `T` | `0x20006148` (payload part at `+0x23` = `0x2000616B`) | `DAT_000220e8`, `DAT_00021ca0` |
| Response tag byte | `0x200061DF` (`0x200061BE + 0x21`) | `DAT_00021c88` |
| State `0x41/0x42` | `0x20002524` | `DAT_00021c90` |

For every successfully handled `0x5A` frame, `0xA5` is written to byte `0x200061DF`
(this is the echo response), and in `T`, if needed, a service
`0xA7` block is formed: 15 bytes of the form
`A7 A7 A7 A7 <type> AA 01 00 00 00 00 00 00 03 <code>`.

| No. | What the `0x5A` branch does |
|---|---|
| **17** | `P[0x10] = b2`; sets bit `0x4000` (bit 14) in word `F0`. |
| **20** | `P[0x06] = b2`; sets bit `0x80` (bit 7) in `F0`. |
| **43** | Service command for frame-by-frame shooting (the app sends it as a raw frame via `sendMTLFreeStyleData`): checks the queue length (`FUN_0002a840`), counts hits in counters `0x20002634`/`0x20002636`, and if the queue is non-empty calls `FUN_0002af10` (forwarding the frame to the board), sets `1` in `S+0x15`. Does not change `P` fields. |
| **50** | `P[0x2A] = b2`; sets bit `0x02000000` (bit 25) in `F0`. |
| **51** | `P[0x2B] = b2`; sets bit `0x04000000` (bit 26) in `F0`. |
| **57** | Forms an `A7` block with type `5` and code `0x4C` (in `T+0x23`: `A7 A7 A7 A7 05 AA 01 00…00 03 4C`), `P[0x45] = b2`, sets response tag `0xA7`. |
| **59** | Copies 14 bytes from the frame (`b2`…`b15`) to `0x20005FC3` (serial number area), sets bit `0x10000` (bit 16) in `Q+8`. |
| **60** | Forms an `A7` block with type `2` and code `0x49`; `P[0x46] = b2`. |
| **61** | Forms an `A7` block with type `3` and code `0x4A`; `P[0x47] = b2`. |
| **62** | Forms an `A7` block with type `4` and code `0x4B`; `P[0x48] = b2`. |
| **65** | `P[0x49] = b2`; zeroes `0x20002525` and sets `0x20002524 = 4`. |
| **66** | `P[0x4A] = b2`; sets `0x20002524 = 5`. |
| **68** | Writes 4 bytes `b2`…`b5` (32-bit value) to `*(0x20005E7C) + 0x28`; sets bit `0x20000` (bit 17) in `Q+8`. |
| **85** | Changes bit 15 in word `Q+8` (`0x20006080`) according to the low bit of `b2`: `Q+8 = (Q+8 & 0xFFFF7FFF) \| ((b2 & 1) << 15)`. |

**Conclusions:**

- The hidden numbers are mostly **additional individual fields** of the
  parameter block `P` and flags `F`, which the app sets only "in bulk"
  via `0x3A` responses 28/29 or does not set at all.
- Numbers **57, 60, 61, 62** are not just fields: they form a service
  `0xA7` block (type 5/2/3/4, code `0x4C/0x49/0x4A/0x4B`) and set the response tag
  `0xA7`. This is a separate internal envelope; its purpose has not yet been clarified.
- **43** is a service command for frame-by-frame shooting (freestyle): the app sends it
  as a raw frame `[0x5A][43][16 bytes]` via `sendMTLFreeStyleData`; the firmware
  forwards the frame to the board.
- **59** writes 14 bytes (`b2`…`b15`) to `0x20005FC3` — the area from which the
  serial number is later read (parameter 59 via `0x3A`).
- **85** changes bit 15 in word `Q+8` (`0x20006080`) according to the low bit of `b2`;
  this is the same flags word that branches 57–62 and 68 work with.

Important: the values above are from the FM210 firmware code; behaviour on a live device
and what exactly these fields change still has to be verified by experiment.

---

## 6. Checksum

Applies **only** to responses with numbers **28, 29, 30, 37**.

Bytes `[18]` and `[19]` contain the sum of bytes `[0]`…`[17]`:

```
sum = byte[18] + byte[19] * 256
check: sum == (byte[0] + byte[1] + … + byte[17])
```

Each byte is taken as an unsigned number (0…255). If the sum does not match, the app requests the parameter again.

Other frames have no checksum.

---

## 7. Connection and startup scenario

The sequence the app performs. This is what must be repeated in your own client.

| Step | Action | Timing |
|---|---|---|
| 1 | Select the model — this sets the service UUID | — |
| 2 | Find the device by service UUID or by a name containing `VILTA` | scan 15–20 s |
| 3 | Connect | wait up to 15 s |
| 4 | Enumerate **all** device services, find characteristics by properties inside the required service | — |
| 5 | Enable notifications via the `00002902…` descriptor | — |
| 6 | Request versions: `[0x3A][26]` | **after 500 ms** after enabling notifications |
| 7 | Request the parameter set: `{28, 29, 30, 37, 58, 59}` | pause of **50 ms** between frames |
| 8 | Request `[0x3A][26]`, `[0x3A][27]` again, then send `[0x5A][87][0][0]` | — |
| 9 | Switch to continuous exchange mode | — |

The timings are not random: the device needs time to respond to the previous frame. If frames are sent without a pause, some responses are lost.

---

## 8. Real-time control (tag `0x4A`)

The main control channel is handle position and follow offset:

```
[0x4A][1][X lo][X hi][Y lo][Y hi][FX lo][FX hi][FY lo][FY hi]
```

| Field | Meaning |
|---|---|
| `X`, `Y` | handle position along two axes, 2 bytes each, least significant first |
| `FX`, `FY` | follow offset along two axes, 2 bytes each |

Variant for follow mode: the first two pairs are zero, only `FX` and `FY` are filled.

| Property | Value |
|---|---|
| Send rate in the app | every **20 ms** (up to 50 times per second) |
| Write type | with response |

**Important warning.** One "request — response" exchange takes more than 20 ms, so the app physically sends more often than the device can acknowledge, and some frames are lost. For your own client you should do the opposite: **send the next frame only after the previous one is acknowledged**. Otherwise the queue overflows and control becomes choppy.

---

## 9. State messages (tag `0x55`)

```
[0x55][code 1…14][value]
```

The device reports changes of its own state by itself. The app uses these messages for display (motor sleep, stabilization, errors, low battery).

The exact names for all 14 codes are not labelled in the code — only the general logic was recovered: these are short events, each reporting one change.

---

## 10. Periodic state broadcast (tag `0xA5`)

This is what the device does **by itself, without a request from the phone**.

Confirmed in the module firmware: the main loop of its program repeats every **100 ms** and each time:

1. reads the state of the control board;
2. recomputes what it received (for example, battery charge as a percentage by a formula, angles, temperatures);
3. sends the phone a frame in which **the setting of tag `0xA5` is visible right in the code**.

Hence the practical conclusion: the phone does not need to poll the device all the time — fresh data arrives by itself, ten times per second.

The app accepts `0xA5` on equal terms with `0x5A`, so both tags are handled the same way. The exact composition of fields inside these frames has not yet been analyzed.

---

## 11. Node versions (parameters 26 and 27)

### Parameter 26 — versions and identifiers

The response to `[0x3A][26]` contains the versions of both nodes:

| Frame bytes | What it contains |
|---|---|
| `[2]`…`[5]` | control board bootloader version |
| `[6]`…`[9]` | control board main program version |
| `[10]`…`[13]` | Bluetooth module bootloader version |
| `[14]`…`[17]` | Bluetooth module main program version |
| `[18]` | Bluetooth module identifier |
| `[19]` | control board identifier |

**Version format:** four bytes, **least significant component first**. Printed as four dot-separated numbers — from the last byte to the first. For example, bytes `09 01 00 01` give version `01.00.01.09`.

This is unusual (usually a version is written as text) — it is easy to make a mistake when parsing.

### Parameter 27 — protocol and identification

| Frame bytes | What it contains |
|---|---|
| `[2]`, `[3]` | exchange protocol version (2 bytes) |
| `[4]`…`[9]` | product code (6 bytes) |
| `[10]`…`[15]` | device MAC address (6 bytes) |

The same data may be useful for telling models apart without guessing.

---

## 12. Firmware update

This is a separate branch of the protocol: its own tags, its own response codes and its own check. The two nodes are updated independently.

| Node | Start and state tag | Data tag |
|---|---|---|
| Bluetooth module (GMU) | `0x5B` (91) | `0x5C` (92) |
| Control board (MCU) | `0x5E` (94) | `0x4C` (76) |

### 12.1 Start frame

```
[tag][1][file size, 4 bytes][CRC32, 4 bytes][version, 4 bytes][force][zeros]
```

| Field | How it is written |
|---|---|
| File size | 4 bytes, least significant first |
| File CRC32 | 4 bytes, least significant byte first |
| Version | 4 bytes, **least significant component first** (as in parameter 26) |
| Force | `1` — install even if the version is not newer; `0` — normal mode |

### 12.2 Data frames

```
[data tag][packet number][18 firmware bytes]
```

- 20 bytes in total: 2 header bytes and 18 payload bytes;
- packet number wraps around 0…255;
- the last incomplete packet is padded with `0xFF` bytes;
- module data — tag `0x5C`, control board data — tag `0x4C`.

### 12.3 Device response codes

| Frame | Meaning |
|---|---|
| `0x5B` + `2` | permission to start the update |
| `0x5B` + `6` | success for the Bluetooth module |
| `0x5B` + `7` | checksum mismatch |
| `0x5B` + `3`, `4`, `8` | other errors |
| `0x5E` + `11` | success for the control board |
| `0x5C` + `1` or `0x4C` + `1` | request to resend packets |

Format of the resend request:

```
[data tag][1][from which number][how many packets]
```

The device sends such a frame when it has not received a run of packets. The phone must send the specified range again.

**Confirmed on firmware.** In the module firmware, logic was found that forms `0x5B` frames with codes `2`, `6` and `7`, as well as a `0x5C` frame with code `1` and two packet numbers. So the description above is not a guess but a direct check against the device code.

### 12.4 Checksum

**Standard CRC32** is used (the same algorithm as in zip archives).

Verified practically: for all six firmware files, the computed checksum matched the value recorded in the version description. In the module firmware the same checksum is computed when the file is received — so the algorithm is the same on both sides.

### 12.5 Exchange rhythm

| Parameter | Value |
|---|---|
| Waiting for the device response | up to 10 s |
| Repeat of the start request | every 50 ms |
| Pause between data packets | 10 ms |
| Pause when resending | 3 ms |

### 12.6 Memory regions in the module

| Address | What is there |
|---|---|
| `0x49000` | firmware image, used for computing CRC32 |
| `0x6F000` | firmware header (28 bytes) |

### 12.7 Where the firmware files come from

| Folder | What is in it |
|---|---|
| `firmware/obb/` | **production** firmware and version descriptions — these are the ones to use |
| `firmware/` | debug builds from the app package (smaller in size) |

The files themselves are also in the local copy of the decompilation resources: `_work/jadx_out_resources/Android/obb/com.freevisiontech.fvmobile/main.245.com.freevisiontech.fvmobile.obb/assets/` (working folder, not tracked in git).

| Model | Node | Version | CRC32 |
|---|---|---|---|
| FM200 | control board | `01.00.01.09` | `9CD96CF1` |
| FM200 | Bluetooth module | `01.00.00.46` | `1F7B56F2` |
| FM300 | control board | `02.00.02.02` | `F914BE2D` |
| FM300 | Bluetooth module | `01.00.02.32` | `75708DF1` |
| FM210 | control board | `01.00.00.03` | `DD31FAC5` |
| FM210 | Bluetooth module | `01.00.00.27` | `FD7C1616` |

**Warning: `firmware/obb/` contains old versions.** A live FM210
(verified by reading `0x3A 26`, see section 17) runs newer firmware:

| Node | In `firmware/obb/` | On the live device |
|---|---|---|
| GMU (Bluetooth module) | `01.00.00.27` | **`01.00.00.61`** |
| IMU (control board) | `01.00.00.03` | **`01.00.01.08`** |

The manufacturer's update server is unavailable (`app.freevisiontech.com:8080`
accepts a connection but returns no data; the domain is for sale). It was **not possible**
to dump the current firmware from the device: SWD access to the nRF52832 cannot be established
(details in `AGENTS.en.md`, section 13.2). There are no files on the phone
that was used for updates. Therefore the analysis in sections 5, 12 and 14 is based on old images
from obb, and some details may differ on live versions.

### 12.8 File authenticity check

For the **control board** file, the app checks 5 bytes at offset **3584** (`0x0E00`): they must be `VILTA` (FM200), `FM300` or `FM210` — depending on the model.

For the Bluetooth module file there is no such check. This is a developer shortcoming; it does not have to be reproduced.

### 12.9 Restriction

For **FM300** and **FM210**, the app offers an update only if the device is activated (parameter 58 is not equal to `2`). For FM200 there is no check.

---

## 13. Device name over the air

The device advertises itself as:

```
VILTA-XXXXXXXX
```

where `XXXXXXXX` are eight hexadecimal characters taken from the module's hardware ID (a factory identifier, unique for each unit).

Practical meaning: this name is convenient for finding the device, but **the exact name is not known in advance** — each unit has its own. It is more reliable to search by service UUID.

---

## 14. Internal exchange between the module and the control board

The phone does not need to know this, but it is useful to understand why the device behaves the way it does.

| Property | Value |
|---|---|
| Channel on the module side | TWIS (I²C slave), block address `0x40003000` |
| Second channel | serial port (UARTE), block address `0x40002000` |
| Channel on the board side | I²C (master), block address `0x40005800` — from the IMU firmware analysis |
| Separate thread | a dedicated thread is created for the control board |
| Main loop | repeats every 100 ms |

The main loop does this in a cycle: read the board state → recompute (battery charge as a percentage, angles, temperatures) → send the phone a frame with tag `0xA5`.

Strings in the firmware confirming the exchange: `mcu_state_thread create!`, `mcu_fs_store error code`, `parameterRead[%d] = %d`, `parameter[%d] = %d`, `READ ERR:temp[0]=%d;temp[1]=%d`, `CHECK ERR!`.

**Clarification from the control board firmware (FM210, `firmware/obb/imu_fm210.bin`, base `0x0800C200`):**

- Communication with the Bluetooth module is **not over SPI**, but through I²C peripherals at address
  `0x40005800` (functions `FUN_08027D0A` — block write, `FUN_08027EC6` — block read,
  `FUN_08027930`, `FUN_0802775C`, `FUN_080277F8`, `vec_31`).
- They exchange a **`0x50` (80)-byte** block. At the end of the block, at offset `+0x4C`,
  is the signature **`0x5A5A`** (checked by `FUN_08024640`).
- The main loop (`FUN_08024BCE`), using flags `+0x2AC`/`+0x2AD`, calls the block write
  `FUN_08027DB4(0x20006748, 0, 0x50)` and a read with the check `FUN_08024640()`.
- SPI1 (`0x40013000`, chip select on GPIOA) is occupied by the **motion sensor
  (MPU-60x0-like)**: reading 14 bytes from register `0x3B` (`FUN_080273B0`),
  writing registers (`FUN_0802735E`), initialization from table `0x0802F8D0`
  (`FUN_0802741A`).
- UART4 (`0x40004C00`) with DMA2 (`0x40020400`) also appears — in
  `FUN_0802A924`; the purpose of this channel has not yet been clarified.

Conclusion: **the Bluetooth module is not a "transparent cable" but a full-fledged intermediary.** It polls the control board itself and broadcasts state to the phone itself.

Bottom line for a third-party developer: the external protocol over Bluetooth can be
reproduced without knowing the internal exchange. The internal `0x50`-byte block with
signature `0x5A5A` is needed only for your own control board firmware
or for emulating one of the nodes.

---

## 15. What is still unclear

| Question | Status |
|---|---|
| Exact names of all 14 state values of `0x55` | general logic only |
| Field composition inside `0xA5` / `0x5A` frames from the device | parameter numbers are known, but not the layout of all fields |
| Purpose of hidden numbers 43, 50, 51, 57, 60–62, 65, 66, 68, 85 | analyzed from code in 5.3; the meaning of the fields on a live device has not been verified |
| Purpose of the serial port inside the module | not uniquely determined |
| Device activation | performed via the manufacturer's server, which is probably no longer working |
| Internal I²C exchange between module and board (`0x50`-byte block, signature `0x5A5A`) | described by IMU functions, detailed format not yet analyzed |
| Current firmware of the live FM210 (GMU `01.00.00.61`, IMU `01.00.01.08`) | **dump could not be taken** (SWD does not respond); server is dead; obb has old versions |

---

## 16. Cheat sheet

**What is needed to connect and receive data**

1. Find the device by service UUID (different for each model) or by name `VILTA…`.
2. Connect. Pairing and encryption are not needed.
3. Find characteristics by properties: `0x08` — write, `0x10` — notifications.
4. Enable notifications via the `00002902…` descriptor.
5. After 500 ms request versions: `[0x3A][26]`.
6. Then just wait: the device sends state by itself in `0xA5` frames ten times per second.

**What is needed to control**

- Control frame: `[0x4A][1][X][X][Y][Y][QX][QX][QY][QY]` — four numbers of 2 bytes each, least significant first.
- Send **only after the previous frame is acknowledged**, not on a timer.
- For every received `0x5A` frame, reply with the same frame with the first byte `0xA5`.

**The three most common mistakes when reproducing the protocol**

| Mistake | Correct |
|---|---|
| Sending frames on a timer without waiting for acknowledgment | wait for the write acknowledgment |
| Not echoing a `0x5A` frame | reply with the same frame with tag `0xA5` |
| Looking for characteristics by addresses you do not know | look by properties `0x08` and `0x10` |


---

## 17. Verification on a live device (VILTA-M Pro, FM210)

Only a **read-only** check was performed: subscribing to notifications and `0x3A` requests.
Not a single `0x5A`/`0x4A` command was sent.

**Device:** `VILTA-M Pro EF1A6E7788D2`, address `EF:1A:6E:77:88:D2` (static).
Service `2daa0001-b4bb-4d15-9778-54a69afc8ecf`, write
`2daa0002-b4bb-4d15-9778-54a69afc8ecf` (write / write-without-response),
notifications `2daa0003-b4bb-4d15-9778-54a69afc8ecf` (notify).

**Versions and identification (responses `0x3A 26`, `0x3A 27`):**

| What | Value |
|---|---|
| Control board, bootloader | `02.00.00.04` |
| Control board, application | `01.00.01.08` |
| Bluetooth module, bootloader | `01.00.02.23` |
| Bluetooth module, application | `01.00.00.61` |
| Module ID / board ID | `01` / `01` |
| Protocol version (response 27) | bytes `06 00` |
| Product code (27) | bytes `06 05 04 03 02 01` |
| MAC in response 27 | `EF:1A:6E:77:88:D2` |

**Attention:** the device firmware is **newer** than in `firmware/obb/`
(there GMU `01.00.00.27`, IMU `01.00.00.03`). The analysis in `firmware/obb/` is
an older build; the live FM210 runs GMU `01.00.00.61`, IMU `01.00.01.08`.
Some commands (especially hidden numbers) may differ — this requires verification.

**State (read-only):**

| Parameter | Response (data after `A3 <number>`) |
|---|---|
| 5 (follow mode) | `01 …` — enabled |
| 9/10/11 | `1E 1E 1E` / `05 05 05` / `00 DE 0B` |
| 12/13/14 | `32 32 32` / `1E 1E 1E` / `3C 3C 3C` |
| 15 (orientation) | `00 00` |
| 16 (sleep) | `00` |
| 17 (quiet mode) | `00` — off |
| 18 (manual mode) | `01` |
| 21 (selfie) | `00` |
| 22 (phone check) | `01` |
| 25 (contextual mode) | `02` |
| 28 (settings in one frame) | `01 1E 1E 1E 05 05 00 DE 0B 32 32 1E 1E 3C 3C 00` |
| 29 (switches) | `00 00 00 00 01 00 00 00 01 00 00 02 00 00 00 00` |
| 30 (battery) | `00 D7 64 63 84 22 4C FF D0 07 D0 07 D0 07 06 00` |
| 31 (battery, variant) | `00 D7 64 63 84 22 4C FF D0 07 D0 07 D0 07 0D 00` |
| 37 (roll/FN/wheel) | `1E 05 32 1E 3C 00 01 00 00 00 00 00 30 31 32 4D` |
| 49 (roll/kaleidoscope) | `00` |
| 50 (hidden) | `00` |
| 51 (hidden) | `00` |
| 58 (activation) | **`01` — activated** |
| 59 (serial number) | `FBDB192300292T` |
| 67 (hidden) | `31 41 98 63 80 DF C2 80` |
| 68 (hidden) | `01 00 00 02 01` |

Battery decoding by the app code: charge (30/31) — `64` = 100 %,
health `63` = 99 %, voltage `84 22` = 8836 mV, temperature `D7` = −41,
capacities from `D0 07` = 2000 mAh, accumulation cycles: 6 (in response 30) and 13
(in response 31). The field `4C FF` in response 30/31 by the app's formula gives −180 —
what it means has not been clarified.

**Observations:**

- Requests `0x3A` for numbers the firmware does not handle (32–36, 38, 40,
  45, 52, 54, 55, 57, 60–62, 65, 66, 70–72, 85) received **no response** from the device —
  this matched the analysis of `FUN_00020fa8` (section 5.2).
- In one of the sessions, with frequent polling, an `A3 1F` frame (battery, parameter 31)
  arrived several times without an explicit request; in a control run, request 31 produced
  exactly one response and there were no repeats for 10 s. The reason for the discrepancy has not been clarified.
- In response 37 the last 4 bytes are `30 31 32 4D` (ASCII `012M`); the app
  does not read them.
- No passive stream of `0xA5`/`0x55` was observed during a simple connection for 20 s
  (perhaps the device starts broadcasting after the first `0x5A`
  or after a certain request — not verified, to avoid writing).
