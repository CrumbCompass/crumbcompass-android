# crumbcompass-android

Android app for CrumbCompass: Kotlin, Jetpack Compose + MVVM, Hilt, Retrofit, talking to `crumbcompass-backend` over `/api/v1`.

@../crumbcompass-docs/claude/WORKFLOW.md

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

## Pitfalls

- **There is no Gradle wrapper in the repo** (`gradlew`, `gradle/wrapper/`), so `./gradlew build` doesn't work from a clone yet. Adding the wrapper is the first task when Android work starts.
- Models must match `../crumbcompass-backend/app/schemas/`. The scaffold predates several backend changes, so expect drift.
- Checks: none yet. Once the wrapper exists: `./gradlew lint test assembleDebug`, here and in CI.
