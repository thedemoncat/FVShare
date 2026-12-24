# Mobile application distributions

**Language:** [Русский](README.md) | English

The original distributions of the FVShare v2.4.5 application (FreeVision VILTA)
are published in a **GitHub Release**: <https://github.com/thedemoncat/FVShare/releases/tag/v2.4.5>.

These binary files are **not stored in git** (the xapk exceeds 100 MB, GitHub's
per-file limit for normal git) and are listed in `.gitignore`. They may be kept
in this folder locally for work.

| File | Size | SHA-256 | What it is |
|---|---|---|---|
| `FVShare_v2.4.5_apkpure.com.xapk` | 174,817,947 bytes | `098863ee952f3b1d586ac2e853b59bdd64f4e005dcaf65cf24bb7bd6478b5e31` | Original bundle: apk + obb + manifest.json |
| `FVShare_2.4.5_APKPure.apk` | 67,587,668 bytes | `e7a0d9d4d6f46be9e051d7c7cc8d339375ac8e569c5e09f6c5bfdcf3c0c74b39` | APK extracted from the xapk |

## How to get them

- **GitHub Release (recommended):** <https://github.com/thedemoncat/FVShare/releases/tag/v2.4.5>
- Original link from the README: <https://yadi.sk/d/F_3RTUMEHJhHZw>
- APKPure mirror: <https://apkpure.com/fvshare/com.freevisiontech.fvmobile>

## Verification

```bash
sha256sum distributions/FVShare_2.4.5_APKPure.apk
sha256sum distributions/FVShare_v2.4.5_apkpure.com.xapk
```

## What is inside

- `FVShare_2.4.5_APKPure.apk` — unpacked APK (`com.freevisiontech.fvmobile`, v2.4.5).
- `FVShare_v2.4.5_apkpure.com.xapk` — APKPure bundle: APK, expansion file
  `main.245.com.freevisiontech.fvmobile.obb`, and `manifest.json`.

Analysis:

- first tree: `com.freevisiontech.fvmobile_source_from_JADX/`;
- second tree: `jadx_out/sources/`;
- extracted firmware: `firmware/`;
- working folder with reports and resources: `_work/` (not in git).
