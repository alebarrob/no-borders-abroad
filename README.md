# No Borders Abroad 🌍✈️

**No Borders Abroad** is an Android application designed to help students and researchers find scholarship opportunities worldwide. This project serves as a showcase of modern Android development practices, demonstrating a deep understanding of architecture, modularization, and the latest Jetpack libraries.

## 🚀 Key Features

- **Scholarship Discovery:** Browse scholarships categorized by country, field of study, and deadline.
- **Offline First:** Full offline support using Room database, ensuring data availability without an active connection.
- **Adaptive UI:** Built with Material 3 Adaptive, providing a seamless experience across different screen sizes (phones, foldables, tablets).
- **Background Sync:** Reliable data synchronization using WorkManager.
- **Real-time Updates:** Integration with Firebase Firestore for the latest scholarship information.

---

## 🏗 Architecture & Design Patterns

The project follows **Clean Architecture** principles and a strictly **Modularized** structure to ensure scalability, testability, and maintainability.

### Architecture Layers
- **Domain:** Pure Kotlin module containing Business Logic, Models, and Use Cases. Completely independent of Android frameworks.
- **Data:** Implementation of repositories, local (Room) and remote (Firestore) data sources. Handles data mapping and synchronization logic.
- **UI/Feature:** Jetpack Compose-based UI following the **MVI (Model-View-Intent)** pattern for predictable state management.
- **DI:** Dependency injection managed by **Hilt**.

### Modularization Strategy
- **Layer-based core modules:** `:core:domain`, `:core:data`, `:core:ui`, `:core:di`.
- **Feature-based modules:** `:feature:scholarships` (and more to come), enabling independent development and faster build times.
- **Build Logic:** Custom **Gradle Convention Plugins** in `build-logic` to share build configuration across modules, reducing boilerplate and ensuring consistency.

---

## 🛠 Tech Stack

- **Language:** [Kotlin](https://kotlinlang.org/) + [Coroutines](https://kotlinlang.org/docs/coroutines-overview.html) & [Flow](https://kotlinlang.org/docs/flow.html).
- **UI:** [Jetpack Compose](https://developer.android.com/jetpack/compose) (Material 3).
- **Navigation:** [Navigation 3](https://developer.android.com/guide/navigation/navigation-3) + Adaptive Navigation.
- **Dependency Injection:** [Hilt](https://developer.android.com/training/dependency-injection/hilt-android).
- **Local Storage:** [Room](https://developer.android.com/training/data-storage/room) & [DataStore](https://developer.android.com/topic/libraries/architecture/datastore).
- **Remote Data:** [Firebase Firestore](https://firebase.google.com/docs/firestore).
- **Background Tasks:** [WorkManager](https://developer.android.com/topic/libraries/architecture/workmanager).
- **Testing:**
    - Unit Tests: JUnit 4, [Turbine](https://github.com/cashapp/turbine) (for Flow validation).
    - UI Tests: Jetpack Compose UI testing framework with Hilt test setup.
- **Code Quality:** [KtLint](https://pinterest.github.io/ktlint/) for consistent code style.
- **CI/CD:** GitHub Actions for automated linting and testing.

---

## 📸 Screenshots

### Phone

| Calendar                                                | Scholarships                                        | Details                                               |
|---------------------------------------------------------|-----------------------------------------------------|-------------------------------------------------------|
| <img src="screenshots/calendar-phone.png" width="230"/> | <img src="screenshots/list-phone.png" width="230"/> | <img src="screenshots/detail-phone.png" width="230"/> |

### Tablet

| Calendar                                                 | Scholarships                                         | Details                                                |
|----------------------------------------------------------|------------------------------------------------------|--------------------------------------------------------|
| <img src="screenshots/calendar-tablet.png" width="450"/> | <img src="screenshots/list-tablet.png" width="450"/> | <img src="screenshots/detail-tablet.png" width="450"/> |

---
*Developed with ❤️ by [Alejandro Barrera](https://www.linkedin.com/in/alejandro-barrera-robles/)*
