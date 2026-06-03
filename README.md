# WishList App

A modern, professional Android application built with **Jetpack Compose** and **Material 3**. This app allows users to create, manage, and track their personal wishes with a beautiful, earthy design and intuitive interactions.

## ✨ Features

- **MVVM Architecture**: Clean and scalable project structure.
- **Room Database**: Local data persistence for storing your wishes safely.
- **Material 3 Design**: Utilizing a custom earthy color palette for a unique and warm user experience.
- **Smart Navigation**: Seamless transition between screens using Jetpack Compose Navigation.
- **Advanced Interactions**:
  - **Two-Step Swipe-to-Delete**: Swipe an item left to reveal actions, then confirm deletion with a tap.
  - **Interactive Forms**: Smooth focus management and keyboard actions (Next/Done).
- **Responsive UI**: Fully optimized for various screen sizes and orientations.

## 🎨 Color Palette

The app features a curated "Earthy" theme:
- **Olive Drab** (`#606C38`): Primary accents and FAB.
- **Dark Green** (`#283618`): Headers and secondary elements.
- **Cornsilk** (`#FEFAE0`): Main background and text fields.
- **Earth Yellow** (`#DDA15E`): Wish item cards.
- **Tiger Eye** (`#BC6C25`): Action areas and highlights.

## 🚀 Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Design System**: Material 3
- **Local Database**: Room
- **Asynchronous Work**: Kotlin Coroutines & Flow
- **Dependency Injection**: Manual injection via `Graph` singleton pattern.

## 📸 Screenshots

<p align="center">
  <img src="https://github.com/user-attachments/assets/756fb7ae-baa9-4e4a-9c02-a72c133e6ba1" width="30%" alt="Home Screen" />
  <img src="https://github.com/user-attachments/assets/3115f9e5-4d2c-4461-8fd6-2caaac60e0df" width="30%" alt="Add Wish Screen" />
  <img src="https://github.com/user-attachments/assets/b8193e05-b674-409e-b5b8-20db9ff139bc" width="30%" alt="Delete Action" />
</p>

## 🛠️ Setup & Installation

1. **Clone the repository**:
   ```bash
   git clone https://github.com/AmirrezaHakam/MyWishListApp.git
   ```
2. **Open in Android Studio**:
   - Open Android Studio (Ladybug or newer recommended).
   - Select `File > Open` and navigate to the project directory.
3. **Build & Run**:
   - Let Gradle sync complete.
   - Select an emulator or physical device.
   - Click the **Run** button.

## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.
