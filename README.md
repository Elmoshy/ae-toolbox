# Æ Toolbox

A standalone Android client for a Shizuku-compatible privileged server (`moe.shizuku.privileged.api`).

## Requirements

- Android 11 (API 30) or later.
- Tested on Android 12 only (Galaxy M31).
- Æ Shizuku or a Shizuku-compatible server installed, running, and granting permission to this app.

## Install Order

1. Install Æ Shizuku (`moe.shizuku.privileged.api`) and start its server.
2. Install the signed Æ Toolbox APK from Releases or Actions artifacts.
3. Open Æ Toolbox and grant permission from the banner.

## Notes

- Sideloaded only (`QUERY_ALL_PACKAGES` is required for app lists).
- Builds run on GitHub Actions only with repository signing secrets.
- No bundled server, no `su` fallback, no analytics, no network traffic other than Private DNS hostname resolution.
