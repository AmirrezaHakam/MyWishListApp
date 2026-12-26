# Contributing to MyWishListApp

Thank you for contributing to **MyWishListApp**.

## Prerequisites

- JDK 11+
- Android SDK 36 (Android Studio Ladybug or newer recommended)

## Workflow

1. Fork the repository and create a branch from `main` (e.g. `feat/your-feature` or `fix/your-bug`).
2. Never commit `local.properties`, keystores, or build artifacts.
3. Verify your changes before opening a pull request (use `.\gradlew.bat` on Windows PowerShell):

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
./gradlew lintDebug
```

## Pull Requests

- Complete the PR template and attach screenshots for UI changes.
- Keep diffs focused and use LF line endings.
