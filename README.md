# JetpackPizza

JetpackPizza is a sample desktop application that demonstrates building a modern mobile UI and app architecture using Android Jetpack libraries (Kotlin, Jetpack Compose, ViewModel, LiveData/StateFlow, Navigation, and more). The app provides a simple pizza menu and an order flow — useful as a learning resource or starter template for Jetpack-based apps.

## Table of Contents
- [Features](#features)
- [Tech Stack](#tech-stack)
- [Prerequisites](#prerequisites)
- [Getting Started](#getting-started)
- [Build & Run](#build--run)
- [Project Structure](#project-structure)
- [Contributing](#contributing)
- [License](#license)
- [Contact](#contact)

## Features
- Modern Kotlin codebase
- UI built with Jetpack Compose (or Jetpack UI components)
- Clean architecture patterns with ViewModel-based state handling
- Navigation between screens (menu, details, cart/checkout)
- Simple local data layer for menu and order management
- Easy to extend with new menu items, toppings, and order rules

> Note: If your code uses XML UI instead of Compose, treat the "Compose" mentions above as references to the Jetpack UI approach used in your project.

## Tech Stack
- Kotlin
- Android SDK / Gradle
- Jetpack libraries (Compose, ViewModel, Navigation, LiveData/StateFlow)
- Gradle Kotlin DSL (build.gradle.kts)
- Optional: Hilt / Dagger, Room (depending on the code in this repo)

## Prerequisites
- JDK 11 or later
- IntelliJ IDEA (recommended: latest stable)
- Android SDKs for target and compile versions configured in the project

## Getting Started

1. Clone the repository:
   git clone https://github.com/ferhatsanli/JetpackPizza.git
   cd JetpackPizza

2. Open the project:
   - Prefer: Open the project in IntelliJ IDEA (File → Open).
   - Or from the command line: ./gradlew :app:assembleDebug

3. Run:
   - Use IntelliJ IDEA Run/Debug to launch on the current desktop environment.
   - Or from the command line:
     ./gradlew installDebug

## Build & Run (commands)
- Assemble debug:
  ./gradlew assembleDebug
- Install debug build on a connected device:
  ./gradlew installDebug
- Clean project:
  ./gradlew clean

If your environment needs a specific Java home or Gradle properties, update `gradle.properties` or set JAVA_HOME accordingly.

## Project Structure
- /app (or root module) — Application module
- /src/main/java — Kotlin source files (UI, ViewModels, models)
- /src/main/res — resources (layouts, drawables, strings)
- build.gradle.kts — build configuration (Kotlin DSL)
- settings.gradle.kts — Gradle settings

Adjust the above to match the actual modules and package names in the repository.

## Contributing
Contributions are welcome. Suggested workflow:
1. Fork the repository
2. Create a feature branch: git checkout -b feat/my-feature
3. Commit changes and open a Pull Request describing the change
4. Ensure the code builds and, if applicable, add/update tests

Please follow Kotlin and Android style guidelines and keep changes focused and well-documented.

## License
Add a license to the project root (for example, `LICENSE` with the MIT License). If you want, I can add a recommended license file.

Example (update as needed):
MIT License — see LICENSE file.

## Contact
Maintainer: ferhatsanli (GitHub)
Repository: https://github.com/ferhatsanli/JetpackPizza

---

If you want, I can:
- Commit this README.md to the repository,
- Adjust the README to match exact package names, screenshots, or the real UI technology used (Compose vs XML),
- Add a LICENSE file or example screenshots and badges.
Tell me which you'd like me to do next and I will create the pull/commit accordingly.
