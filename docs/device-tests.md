# Device Tests

1. Install the debug APK on the phone, next to Æ Shizuku. Expected: opens with the tool grid.
2. With Æ Shizuku installed but stopped: banner says it is not running and tool tiles are disabled.
3. Start Æ Shizuku and return: banner changes to the grant request.
4. Grant permission: banner disappears and tools enable.
5. Open the Server screen: API version, server version, and uid are shown, and uid reads 2000.
6. Run the diagnostic `id` check on the Server screen: prints `uid=2000(shell)`.
7. Revoke the grant in Æ Shizuku and return: banner returns without restarting.
8. Stop Æ Shizuku while a screen is open: banner appears and last data stays visible.
