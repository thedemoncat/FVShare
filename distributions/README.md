# Дистрибутивы мобильных приложений

**Язык:** Русский | [English](README.en.md)

Исходные дистрибутивы приложения FVShare v2.4.5 (FreeVision VILTA) опубликованы
в **GitHub Release**: <https://github.com/thedemoncat/FVShare/releases/tag/v2.4.5>.

В git эти бинарные файлы **не хранятся** (xapk больше 100 МБ — предел GitHub на
один файл в обычном git) и перечислены в `.gitignore`. В этой папке они могут
лежать локально для работы.

| Файл | Размер | SHA-256 | Что это |
|---|---|---|---|
| `FVShare_v2.4.5_apkpure.com.xapk` | 174 817 947 байт | `098863ee952f3b1d586ac2e853b59bdd64f4e005dcaf65cf24bb7bd6478b5e31` | Исходный бандл: apk + obb + manifest.json |
| `FVShare_2.4.5_APKPure.apk` | 67 587 668 байт | `e7a0d9d4d6f46be9e051d7c7cc8d339375ac8e569c5e09f6c5bfdcf3c0c74b39` | APK, извлечённый из xapk |

## Как получить

- **GitHub Release (рекомендуется):** <https://github.com/thedemoncat/FVShare/releases/tag/v2.4.5>
- Оригинальная ссылка из README: <https://yadi.sk/d/F_3RTUMEHJhHZw>
- Зеркало APKPure: <https://apkpure.com/fvshare/com.freevisiontech.fvmobile>

## Проверка

```bash
sha256sum distributions/FVShare_2.4.5_APKPure.apk
sha256sum distributions/FVShare_v2.4.5_apkpure.com.xapk
```

## Что внутри

- `FVShare_2.4.5_APKPure.apk` — распакованный APK (`com.freevisiontech.fvmobile`, v2.4.5).
- `FVShare_v2.4.5_apkpure.com.xapk` — бандл APKPure: APK, файл расширения
  `main.245.com.freevisiontech.fvmobile.obb` и `manifest.json`.

Разбор:

- первое дерево: `com.freevisiontech.fvmobile_source_from_JADX/`;
- второе дерево: `jadx_out/sources/`;
- извлечённые прошивки: `firmware/`;
- рабочая папка с отчётами и ресурсами: `_work/` (не в git).
