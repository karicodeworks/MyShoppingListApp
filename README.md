# 🛒 My Shopping List

A simple, fast, and offline-first **Android shopping list app** built
with **Jetpack Compose** and **Material 3**.

My Shopping List helps you keep track of items, quantities, and prices
with a clean UI and persistent local storage.

------------------------------------------------------------------------

## ✨ Features

-   ✅ Add, edit, and delete shopping items
-   🔢 Track quantity and estimated price per item
-   💰 Automatically calculates total cost
-   💾 Persistent local storage (offline support)
-   🎨 Modern Material 3 design
-   🚀 Built entirely with Jetpack Compose

------------------------------------------------------------------------

## 📦 Download APK

Download the latest release directly from GitHub:

👉 **[Download latest APK](../../releases/latest)**

------------------------------------------------------------------------

## 🔐 SHA-256 Checksum

Verify the APK before installing:

    2d670af14d7e0623fa9ad8171c13a56c9322c3316b192b073a4710c5b0ebaac7

### Verify on Linux / macOS

``` bash
sha256sum -c MyShoppingList-v1.0.0.apk.sha256
```

### Verify on Windows (PowerShell)

``` powershell
Get-FileHash MyShoppingList-v1.0.0.apk -Algorithm SHA256
```

------------------------------------------------------------------------

## 🧠 Tech Stack

-   **Language:** Kotlin
-   **UI:** Jetpack Compose
-   **Design:** Material 3
-   **Architecture:** MVVM
-   **State Management:** ViewModel + State
-   **Persistence:** Room (SQLite)
-   **Build System:** Gradle

------------------------------------------------------------------------

## 📂 Project Structure

    com.example.myshoppinglist
    │
    ├── data
    │   ├── local
    │   │   ├── ShoppingItemEntity.kt
    │   │   ├── ShoppingDao.kt
    │   │   └── ShoppingDatabase.kt
    │   │
    │   ├── repository
    │   │   └── ShoppingRepository.kt
    │   │
    │   └── mapper
    │       └── ShoppingItemMapper.kt
    │
    ├── domain
    │   └── model
    │       └── ShoppingItem.kt
    │
    ├── ui
    │   ├── screens
    │   │   └── shoppinglist
    │   │       ├── ShoppingListScreen.kt
    │   │       ├── ShoppingListViewModel.kt
    │   │       └── ShoppingListState.kt
    │   │
    │   ├── components
    │   │   └── ShoppingItemRow.kt
    │   │
    │   └── theme
    │       └── Theme.kt
    | 
    └── MainActivity.kt

------------------------------------------------------------------------

## 🚀 Getting Started (Developers)

### Prerequisites

-   Android Studio (latest stable)
-   Android SDK 26+
-   Kotlin enabled

### Run Locally

1.  Clone the repository:

    ``` bash
    git clone https://github.com/karicodeworks/MyShoppingListApp.git
    ```

2.  Open the project in Android Studio

3.  Sync Gradle

4.  Run on an emulator or physical device

------------------------------------------------------------------------

## 🔐 Releases & Security

-   Release APKs are **signed**
-   Distributed via **GitHub Releases**
-   SHA-256 checksums are provided for integrity verification

------------------------------------------------------------------------

## 🧭 Roadmap

-   🗂 Item categories
-   ☁️ Optional cloud sync
-   🌍 Multi-language support
-   📊 Spending insights
-   🌓 Advanced theming

------------------------------------------------------------------------

## 🤝 Contributing

Contributions are welcome!

1.  Fork the repository
2.  Create a feature branch
3.  Commit your changes
4.  Open a pull request

------------------------------------------------------------------------

## 📄 License

This project is licensed under the **MIT License**.

------------------------------------------------------------------------

## ⭐ Support

If you find this project useful, please consider giving it a **star**
⭐\
It really helps!
