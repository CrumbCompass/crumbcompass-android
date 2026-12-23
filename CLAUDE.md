# crumbcompass-android

Android app for CrumbCompass: Kotlin, Jetpack Compose + MVVM, Hilt, Retrofit, talking to `crumbcompass-backend` over `/api/v1`.

@../crumbcompass-docs/claude/WORKFLOW.md

**Public repo: nothing attack-relevant.** Never put secrets, login details (usernames, login mechanics, lockout limits, code windows), internal IDs (Supabase, Render, Vercel, Cloudflare), the alert topic, database roles or hosts, or any config that maps out how to attack production in a file, commit message, PR or issue. Secret *names* are fine, values never. Details go in the private `crumbcompass-docs`; link to them by name. Full rule: `crumbcompass-docs/claude/WORKFLOW.md`.

## Status: out of scope until v1.0 launches

This is an early scaffold (models, API service, auth, theme). v1.0 is the website and backend only. **Don't start work here unless a human asks for it.** If a task elsewhere seems to need an Android change, note it in the PR instead.

## Layout

All code is under `app/src/main/java/com/crumbcompass/android/`:

| Path | Holds |
|---|---|
| `data/model/` | Data classes mirroring the backend schemas |
| `data/remote/` | Retrofit `ApiService` and the auth interceptor |
| `data/local/` | `TokenManager` (stored tokens) |
| `di/` | Hilt modules |
| `ui/` | Compose screens, view models and theme |

## Commands

JDK 17 and the Android SDK (Android Studio installs both).

- `./gradlew assembleDebug`: build a debug APK.
- `./gradlew testDebugUnitTest`: JVM unit tests (`app/src/test/`).
- `./gradlew lintDebug`: Android lint; errors fail.

**Checks before a PR:** `./gradlew lintDebug testDebugUnitTest assembleDebug assembleRelease` (CI runs the same in `.github/workflows/ci.yml`).

CI also runs `.github/workflows/security.yml` on every PR: `osv-scanner` (known vulnerabilities in the release dependencies), `mobsfscan` (MobSF's mobile security rules; ignored rules and why are in `.mobsf`) and `gitleaks` (secrets in the whole history). All must pass. `.gitleaks.toml` adds our own rules (hard-coded passwords, Supabase/Vercel/Render/Cloudflare ids, alert-topic URLs): a hit fails the PR. Move the value to a secret or repo variable; the rules are general patterns, so never put an exact value in one.

`.github/workflows/release-play.yml` uploads a signed bundle to Google Play. It is manual and stays off until the repo variable `ANDROID_RELEASE_ENABLED` is `true` (setup: crumbcompass-docs `CI.md`).

## Pitfalls

- Models must match `../crumbcompass-backend/app/schemas/`. The scaffold predates several backend changes, so expect drift.
- **Plain HTTP is debug-only** (`app/src/debug/res/xml/network_security_config.xml`, for the local backend at `10.0.2.2`). Staging and release builds are HTTPS only.
- **Release builds are minified (R8).** Gson maps JSON by field name, so keep `app/proguard-rules.pro` covering `data/model/`; CI's `assembleRelease` catches R8 errors, not runtime reflection bugs.
