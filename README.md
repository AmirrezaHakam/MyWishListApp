# MyWishListApp

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF?logo=kotlin&logoColor=white)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose&logoColor=white)](https://developer.android.com/compose)
[![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84?logo=android&logoColor=white)](https://developer.android.com/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

An Android wishlist application built with **Jetpack Compose**, **Material 3**, and **Room** persistence, featuring MVVM architecture, two-step swipe-to-delete interactions, and a custom Earthy color palette.

## Screenshots

<p align="center">
  <img src="https://github.com/user-attachments/assets/756fb7ae-baa9-4e4a-9c02-a72c133e6ba1" width="30%" alt="Home Screen" />
  <img src="https://github.com/user-attachments/assets/3115f9e5-4d2c-4461-8fd6-2caaac60e0df" width="30%" alt="Add Wish Screen" />
  <img src="https://github.com/user-attachments/assets/b8193e05-b674-409e-b5b8-20db9ff139bc" width="30%" alt="Delete Action" />
</p>

## Key Features

- **MVVM Architecture:** Unidirectional state management with `WishListViewModel` and `WishRepository`.
- **Local Room Persistence:** Offline CRUD storage backed by `WishDatabase`, `WishDao`, and KSP annotation processing.
- **Material 3 Earthy Theme:** Custom palette (`#606C38` Olive Drab, `#283618` Dark Green, `#FEFAE0` Cornsilk, `#DDA15E` Earth Yellow, `#BC6C25` Tiger Eye).
- **Compose Navigation:** Screen transitions between `HomeView` and `AddEditDetailView`.
- **Two-Step Swipe-to-Delete & Interactive Forms:** Swipe left to reveal actions with explicit delete confirmation, plus keyboard focus actions.

## Tech Stack & Architecture

- **Language:** Kotlin (`2.2.10`), JVM Target 11
- **UI:** Jetpack Compose (BOM `2024.09.00`), Material 3, Compose Navigation (`2.8.5`)
- **Persistence:** AndroidX Room (`2.6.1`) with KSP (`2.3.2`)
- **Async & DI:** Kotlin Coroutines & Flow, manual dependency graph (`Graph.kt`)
- **SDK:** `minSdk = 24`, `compileSdk = 36`, `targetSdk = 36`

## Prerequisites

- **JDK 11+**
- **Android Studio** (Ladybug or newer recommended) with **Android SDK 36**

## Installation & Quick Start

1. **Clone the repository:**
   ```bash
   git clone https://github.com/AmirrezaHakam/MyWishListApp.git
   cd MyWishListApp
   ```
2. **Open in Android Studio** (`File > Open`), let Gradle sync, and click **Run** on an emulator or physical device.
3. **Or build and test from the command line** (use `.\gradlew.bat` on Windows PowerShell):
   ```bash
   # Build debug APK
   ./gradlew assembleDebug

   # Run unit tests
   ./gradlew testDebugUnitTest

   # Run Android lint
   ./gradlew lintDebug
   ```

## Project Structure

```text
.
├── app/
│   ├── build.gradle.kts
│   └── src/main/java/com/example/mywishlistapp/
│       ├── data/                # Wish entity, WishDao, WishDatabase, WishRepository
│       ├── ui/theme/            # Color.kt, Theme.kt, Type.kt
│       ├── Graph.kt             # Manual dependency container
│       ├── HomeView.kt          # Main wishlist screen
│       ├── AddEditDetailView.kt # Create / edit wish screen
│       ├── Navigation.kt        # Compose Navigation host
│       └── WishListViewModel.kt # UI state & repository coordination
├── gradle/                      # Version catalog (libs.versions.toml) & wrapper
├── build.gradle.kts
├── settings.gradle.kts
└── LICENSE
```

## Contributing & Security

- Please read [CONTRIBUTING.md](CONTRIBUTING.md) before opening a pull request.
- To report a security issue, see [SECURITY.md](SECURITY.md).
- Release history is tracked in [CHANGELOG.md](CHANGELOG.md).

## License

This project is licensed under the [MIT License](LICENSE).
