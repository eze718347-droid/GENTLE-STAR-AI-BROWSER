# GENTLE STAR AI BROWSER — Android starter

This is source code for Android Studio, not an installed APK.

## Included
- Two isolated WebView profiles (separate Android processes/data directories and cookies).
- Per-profile URL field and reload interval (15 seconds to 5 minutes).
- Start/stop auto-refresh controls.
- Foreground notification service while refresh is enabled.
- Safe-mode assistant placeholder.
- No send/reply/post/chat-submit automation.

## Build
1. Install Android Studio.
2. Open this folder as a project.
3. Let Gradle sync.
4. Connect an Android phone with USB debugging or use an emulator.
5. Press Run.

## Honest limitations
- Background WebView reload is experimental. The foreground service keeps a service notification/process alive but does not guarantee Android will run WebView reloads while another app is foregrounded or the screen is off. Device battery management may throttle or stop it.
- Each account must be logged in separately in its own profile.
- The assistant is currently a placeholder, not connected to an AI model. A real assistant needs a backend/API and a strict allowlist of safe actions.
- This prototype intentionally does not implement message sending, replying, posting, or form submission.
- Use reasonable refresh intervals and follow the website's terms and rate limits.
