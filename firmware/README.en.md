# Device firmware

**Language:** [Русский](README.md) | English

The firmware binaries are stored in the repository. Source: the expansion
package (obb) and apk of the FVShare v2.4.5 application (`distributions/`).

## Release firmware — `obb/`

These are the files the application offers during an update; they live in the
obb. Two nodes per model: the control board (IMU) and the Bluetooth module (GMU).

| Model | Node | File | Size | CRC32 | Version |
|---|---|---|---|---|---|
| FM200 | control board | `obb/imu.bin` | 160,876 | `9CD96CF1` | `01.00.01.09` |
| FM200 | Bluetooth module | `obb/gmu.bin` | 63,028 | `1F7B56F2` | `01.00.00.46` |
| FM300 | control board | `obb/imu_fm300.bin` | 146,704 | `F914BE2D` | `02.00.02.02` |
| FM300 | Bluetooth module | `obb/gmu_fm300.bin` | 58,528 | `75708DF1` | `01.00.02.32` |
| FM210 | control board | `obb/imu_fm210.bin` | 146,644 | `DD31FAC5` | `01.00.00.03` |
| FM210 | Bluetooth module | `obb/gmu_fm210.bin` | 64,884 | `FD7C1616` | `01.00.00.27` |

Version descriptions — `obb/updateinfo.json`, `obb/updateinfo_fm210.json`,
`obb/updateinfo_fm300.json`.

**Important:** the live FM210 runs newer versions — GMU `01.00.00.61`,
IMU `01.00.01.08`. The files in `obb/` are older (see `AGENTS.en.md`, 13.2).

## Debug builds — root `firmware/`

These come from the application apk; they are smaller and are not used for
updates. They were used for the Ghidra analysis (`gmu.bin` — base `0x1C000`).

| File | Size | CRC32 |
|---|---|---|
| `gmu.bin` | 43,536 | `3AE92F46` |
| `gmu_test.bin` | 32,560 | `32B81585` |
| `gmu_test2.bin` | 50,688 | `7D9510C2` |
| `gmu_test3.bin` | 50,876 | `55A5DC9F` |
| `gmu_test4.bin` | 50,892 | `B2819C0B` |
| `gmu_test5.bin` | 52,312 | `D41E5038` |
| `imu_test.bin` | 134,032 | `2B9997AE` |
| `imu_test2.bin` | 144,520 | `D8BBFC6E` |
| `imu_test3.bin` | 143,788 | `52DB631A` |
| `imu_test4.bin` | 4,704 | `61ED37A4` |
| `imu_test5.bin` | 143,196 | `977B0F7D` |
| `imu_test6.bin` | 143,196 | `977B0F7D` |

Firmware update protocol — `PROTOCOL.en.md`, section 12.
