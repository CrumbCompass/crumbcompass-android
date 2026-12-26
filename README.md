# CrumbCompass Android

Native Android app for CrumbCompass bakery review system built with Jetpack Compose.

**Status**: 🏗️ **In Development** - Phase 4 scaffolding complete

---

## 📱 Tech Stack

### Core
- **Kotlin 1.9+**
- **Jetpack Compose** - Modern declarative UI framework
- **Android SDK 26+ (API 26+)** - Minimum Android 8.0 Oreo

### Architecture
- **MVVM Pattern** - Clean separation of concerns
- **Kotlin Coroutines** - Asynchronous programming
- **StateFlow** - Reactive state management
- **Hilt** - Dependency injection

### Networking
- **Retrofit 2** - Type-safe HTTP client
- **OkHttp** - HTTP client with interceptors
- **Gson** - JSON serialization/deserialization

### Storage
- **DataStore** - Secure token storage (replaces SharedPreferences)

---

## 🏗️ Project Structure

```
app/src/main/java/com/crumbcompass/android/
├── CrumbCompassApplication.kt      # Application class with Hilt
├── MainActivity.kt                  # Single activity with Compose
│
├── data/                           # Data layer
│   ├── local/
│   │   └── TokenManager.kt         # DataStore for token management
│   ├── model/                      # Data models matching backend API
│   │   ├── Auth.kt                 # Login/Register requests
│   │   ├── Bakery.kt               # Bakery model + CRUD requests
│   │   ├── Product.kt              # Product model + CRUD requests
│   │   ├── Review.kt               # Review models (Bakery + Product)
│   │   ├── User.kt                 # User model + update requests
│   │   └── Category.kt             # Category + Subcategory models
│   └── remote/
│       ├── ApiService.kt           # Retrofit interface
│       └── AuthInterceptor.kt      # JWT token injection
│
├── domain/                         # Business logic layer (repositories)
│   └── (TODO - Phase 5)
│
├── di/                             # Dependency injection
│   └── NetworkModule.kt            # Retrofit, OkHttp, Hilt modules
│
├── ui/                             # Presentation layer
│   ├── CrumbCompassApp.kt          # Root composable with navigation
│   ├── auth/
│   │   └── AuthViewModel.kt        # Authentication state management
│   └── theme/
│       ├── Theme.kt                # Material 3 theme
│       └── Type.kt                 # Typography
│
└── utils/                          # Helper classes
    └── (TODO - Phase 5)
```

---

## 🚀 Getting Started

### Prerequisites
- **Android Studio Hedgehog (2023.1.1) or newer**
- **JDK 17**
- **Android SDK 26+ (Oreo)**
- **Backend API running** (see [crumbcompass-backend](../crumbcompass-backend))

### Setup

1. **Clone the repository**
   ```bash
   git clone https://github.com/CrumbCompass/crumbcompass-android.git
   cd crumbcompass-android
   ```

2. **Open in Android Studio**
   - File → Open → Select `crumbcompass-android` folder
   - Wait for Gradle sync to complete

3. **Configure API Endpoint**

   By default, the app uses:
   - **Debug**: `http://10.0.2.2:8000` (Android emulator localhost)
   - **Staging**: `https://staging-api.crumbcompass.com`
   - **Release**: `https://api.crumbcompass.com`

   To change this, edit [app/build.gradle.kts](app/build.gradle.kts):
   ```kotlin
   buildTypes {
       debug {
           buildConfigField("String", "API_BASE_URL", "\"http://10.0.2.2:8000\"")
       }
   }
   ```

   **Note**: `10.0.2.2` is the Android emulator's special alias for `localhost` on your host machine.

4. **Build and Run**
   - Select an emulator or connected device
   - Click Run (▶️) or press `Shift + F10`

---

## 📋 Features Implemented

### ✅ Phase 4 Scaffolding (Current)
- [x] Project structure with Gradle Kotlin DSL
- [x] MVVM architecture with Hilt DI
- [x] Retrofit API client with authentication interceptor
- [x] All data models matching backend schemas
- [x] Token management with DataStore
- [x] Authentication ViewModel
- [x] Material 3 theming
- [x] Build variants (debug/staging/release)
- [x] OkHttp logging interceptor

### 🔜 Phase 5 - Full Implementation (Planned)
- [ ] Complete UI with Jetpack Compose
- [ ] Bakery list screen with search/filters
- [ ] Bakery detail screen with reviews
- [ ] Product browsing and details
- [ ] Create/edit/delete reviews
- [ ] User profile management
- [ ] Navigation with Compose Navigation
- [ ] Image loading with Coil
- [ ] Pull-to-refresh with accompanist
- [ ] Pagination for lists
- [ ] Error handling UI
- [ ] Loading states
- [ ] Offline support with Room

---

## 🔐 Authentication

Uses **Supabase Auth** via the FastAPI backend:

### Flow
1. User enters credentials in Login/Register screen
2. `AuthViewModel` calls `apiService.login()` or `apiService.register()`
3. Retrofit sends request to backend `/api/v1/auth/login` or `/api/v1/auth/register`
4. Backend validates with Supabase and returns JWT tokens
5. Tokens stored securely in DataStore via `TokenManager`
6. `AuthInterceptor` automatically adds `Authorization` header to all API requests
7. `AuthViewModel` updates StateFlow
8. UI observes state and navigates to main screen

### Token Management
- **Access Token**: Stored in DataStore, injected via `AuthInterceptor`
- **Refresh Token**: Stored in DataStore, used to get new access tokens
- **DataStore**: Encrypted key-value storage (more secure than SharedPreferences)

---

## 🌐 API Integration

All backend communication goes through `ApiService.kt`:

### Example Usage

```kotlin
// In ViewModel
viewModelScope.launch {
    try {
        val response = apiService.getBakeries(page = 1, limit = 20)
        if (response.isSuccessful && response.body() != null) {
            _bakeries.value = response.body()!!.items
        }
    } catch (e: Exception) {
        _errorMessage.value = e.localizedMessage
    }
}
```

### Dependency Injection

```kotlin
@HiltViewModel
class BakeryListViewModel @Inject constructor(
    private val apiService: ApiService
) : ViewModel() {
    // ViewModel implementation
}
```

---

## 🎨 Design Patterns

### MVVM Architecture

**Model** → Data classes (in `data/model/`)
- `Bakery`, `Product`, `Review`, etc.
- Match backend Pydantic schemas exactly

**View** → Composable functions (in `ui/`)
- Pure UI with no business logic
- Observe ViewModel StateFlows

**ViewModel** → Business logic (in `ui/*ViewModel.kt`)
- Fetch data from API
- Manage UI state with StateFlow
- Handle errors and loading states

### Dependency Injection with Hilt

```kotlin
@HiltAndroidApp
class CrumbCompassApplication : Application()

@AndroidEntryPoint
class MainActivity : ComponentActivity()

@HiltViewModel
class AuthViewModel @Inject constructor(
    private val apiService: ApiService,
    private val tokenManager: TokenManager
) : ViewModel()
```

---

## 🔧 Development

### Build Variants

The app has 3 build variants:

1. **Debug** (`app-debug.apk`)
   - API: `http://10.0.2.2:8000`
   - Debuggable, logging enabled
   - Package: `com.crumbcompass.android.debug`

2. **Staging** (`app-staging.apk`)
   - API: `https://staging-api.crumbcompass.com`
   - Semi-production environment
   - Package: `com.crumbcompass.android.staging`

3. **Release** (`app-release.apk`)
   - API: `https://api.crumbcompass.com`
   - Minified, obfuscated
   - Package: `com.crumbcompass.android`

To switch variants:
```
Android Studio → Build Variants panel → Select variant
```

### Gradle Tasks

```bash
# Build debug APK
./gradlew assembleDebug

# Build release APK
./gradlew assembleRelease

# Run tests
./gradlew test

# Run lint checks
./gradlew lint

# Clean build
./gradlew clean
```

### Code Style

- **Kotlin Coding Conventions**: Follow [official Kotlin style guide](https://kotlinlang.org/docs/coding-conventions.html)
- **Formatting**: Use built-in Android Studio formatter (`Ctrl + Alt + L`)

---

## 🧪 Testing

### Unit Tests (Planned)
```bash
./gradlew test
```

### Instrumentation Tests (Planned)
```bash
./gradlew connectedAndroidTest
```

---

## 📦 Dependencies

### Core
- **Jetpack Compose** - Modern declarative UI
- **Material 3** - Material Design components
- **Hilt** - Dependency injection
- **Navigation Compose** - Type-safe navigation
- **ViewModel** - Lifecycle-aware state management
- **Kotlin Coroutines** - Asynchronous programming

### Networking
- **Retrofit** - Type-safe HTTP client
- **OkHttp** - HTTP client with interceptors
- **Gson** - JSON serialization

### Storage
- **DataStore** - Key-value storage

### Image Loading (Planned)
- **Coil** - Image loading library for Compose

See [app/build.gradle.kts](app/build.gradle.kts) for exact versions.

---

## 🚢 Deployment

### Play Store Preparation (Future)

1. **Create Play Console Account**
   - Register at [Google Play Console](https://play.google.com/console)
   - Pay $25 one-time registration fee

2. **Generate Signing Key**
   ```bash
   keytool -genkey -v -keystore crumbcompass-release.jks \
     -alias crumbcompass -keyalg RSA -keysize 2048 -validity 10000
   ```

3. **Configure Signing in Gradle**
   ```kotlin
   // app/build.gradle.kts
   signingConfigs {
       create("release") {
           storeFile = file("../crumbcompass-release.jks")
           storePassword = System.getenv("KEYSTORE_PASSWORD")
           keyAlias = "crumbcompass"
           keyPassword = System.getenv("KEY_PASSWORD")
       }
   }
   ```

4. **Build Release APK/AAB**
   ```bash
   ./gradlew bundleRelease  # Android App Bundle (AAB)
   # OR
   ./gradlew assembleRelease  # APK
   ```

5. **Upload to Play Console**
   - Create app listing
   - Add screenshots and description
   - Upload AAB file
   - Submit for review

6. **Internal Testing Track**
   - Test with internal testers first
   - Fix bugs, iterate
   - Promote to open beta

7. **Production Release**
   - Submit for review
   - Wait 1-3 days for approval
   - Release to Play Store

---

## 🔗 Related Repositories

- **Backend**: [crumbcompass-backend](https://github.com/CrumbCompass/crumbcompass-backend) - FastAPI + PostgreSQL
- **Web**: [crumbcompass-web](https://github.com/CrumbCompass/crumbcompass-web) - React + Vite
- **iOS**: [crumbcompass-ios](https://github.com/CrumbCompass/crumbcompass-ios) - SwiftUI

---

## 📧 Contact

- **Email**: support@crumbcompass.dk
- **GitHub**: [@MortenBeck](https://github.com/MortenBeck)
- **Organization**: [CrumbCompass](https://github.com/CrumbCompass)

---

## 📝 Notes for Developers

### Backend API Changes
If the backend API changes, update:
1. Data models in `data/model/` to match new schemas
2. API endpoints in `ApiService.kt` if paths change
3. Update error handling if new error codes added

### Adding New Features
1. Create data model in `data/model/` (if needed)
2. Add API endpoint to `ApiService.kt`
3. Create ViewModel in `ui/*ViewModel.kt`
4. Create Composable UI in `ui/`
5. Wire up with Hilt DI

### Debugging Network Calls

Network logs are automatically enabled in debug builds via `HttpLoggingInterceptor`.

To view logs:
```
Android Studio → Logcat → Filter by "OkHttp"
```

---

**Last Updated**: 2025-12-25
**Version**: 0.1.0 (Phase 4 - Scaffolding)
**Next Milestone**: Phase 5 - Full Implementation
