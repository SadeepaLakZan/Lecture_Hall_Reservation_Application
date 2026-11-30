<div align="center">

# Lecture Hall Reservation Application

### Smart University & Campus Resource Management.

**Eliminate double-booking. Streamline lab schedules. Empower every department.**

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.0-7F52FF?logo=kotlin)](https://kotlinlang.org/)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4?logo=jetpackcompose)](https://developer.android.com/jetpack/compose)
[![Room Database](https://img.shields.io/badge/Room-SQLite-4169E1?logo=sqlite)](https://developer.android.com/training/data-storage/room)
[![Firebase Crashlytics](https://img.shields.io/badge/Firebase-Crashlytics-FFCA28?logo=firebase)](https://firebase.google.com/)
[![Platform](https://img.shields.io/badge/Platform-Android%2014%2B-3DDC84?logo=android)](https://developer.android.com/)

**[Explore Features ↓](#key-features)**

</div>

---

## Table of Contents

- [Overview](#overview)
- [Key Features](#key-features)
- [App Workflows & Architecture](#app-workflows--architecture)
- [Tech Stack](#tech-stack)
- [Quick Start](#quick-start)
- [Project Structure](#project-structure)
- [Design System & Brand Palette](#design-system--brand-palette)
- [Demo Accounts](#demo-accounts)
- [Roadmap](#roadmap)
- [Contributing](#contributing)
- [License](#license)

---

## Overview

**Lecture Hall Reservation Application** is a modern, high-performance Android application built with Jetpack Compose and Material 3, designed to help universities, colleges, and academic institutions efficiently manage, check, and reserve lecture halls and computer laboratories across departments.

It solves common campus scheduling challenges by providing real-time availability tracking, department-based filtering, instant booking status toggles, integration with device calendars, and an offline-first Room database architecture—all wrapped in a sleek, professional dark and light theme UI styled in royal navy and vibrant orange.

---

## Key Features

- **Custom Animated Splash Screen** — Branded startup loading screen featuring the official auditorium logo with a pulse scale animation.
- **Secure Authentication** — Role-based user login, registration, password recovery, "Remember Me" persistence, and instant seed account sign-in.
- **Interactive Dashboard** — Real-time summary metrics ("Total Listed", "Confirmed"), search bar for quick hall lookup, and department filter chips (*Computer Science*, *Electrical Eng*, *Mechanical Eng*).
- **Schedule Calendar View** — Horizontal date selector strip with daily session counts and detailed time-slot cards.
- **Reservation History** — Comprehensive booking logs with status filters (*Confirmed* vs *Cancelled*).
- **Venue Details & Calendar Sync** — Deep-dive schedule metadata view with one-tap status toggles (Cancel / Re-confirm) and direct export to Android Device Calendar (`ACTION_INSERT`).
- **Profile & Settings** — User faculty badge, real-time **Dark Mode** / Light Mode toggle switch, system information, and secure logout.
- **Robust Offline Storage** — Local SQLite persistence via Jetpack Room with pre-populated demo schedules.
- **Crash Reporting** — Integrated Firebase Crashlytics & Analytics for crash monitoring and stability assurance.

---

## App Workflows & Architecture

```mermaid
flowchart TD
    A[App Launch: Splash Screen] --> B{Authenticated?}
    B -->|No| C[Welcome Screen]
    B -->|Yes| D[Dashboard Screen]

    C --> E[Login Screen]
    C --> F[Register Screen]
    E -->|Success| D
    F -->|Success| E

    D --> G{Bottom Navigation}
    G -->|Home / Dashboard| D
    G -->|History Log| H[History Screen]
    G -->|Calendar View| I[Calendar Screen]
    G -->|Settings & Profile| J[Settings Screen]

    D -->|Tap 'Check Details'| K[Details Screen]
    I -->|Tap 'View Details'| K
    H -->|Tap 'Check Details'| K

    K -->|Toggle Status| L[(Room Database SQLite)]
    K -->|Add to Device Calendar| M[Android Calendar Contract]
    J -->|Toggle Dark Mode| N[Theme Engine]
    J -->|Log Out| C
```

---

## Tech Stack

| Layer | Technology |
|-------|------------|
| Language | Kotlin 2.2.0 |
| UI Framework | Jetpack Compose (Material 3) |
| Architecture | MVVM (Model-View-ViewModel) + Kotlin Coroutines & StateFlow |
| Local Database | Room SQLite (`androidx.room`) |
| Navigation | Jetpack Navigation Compose (`androidx.navigation`) |
| Observability | Firebase Crashlytics & Analytics (`com.google.firebase.crashlytics`) |
| Build System | Android Gradle Plugin (AGP 9.5.3) + Gradle Kotlin DSL (`.kts`) |
| Target & Compile SDK | API 37 (Android 14/15+) |

---

## Quick Start

### Prerequisites

- Android Studio Koala / Ladybug or newer
- Android SDK (compileSdk 37, minSdk 24)
- Android Emulator or physical device (API 24+)
- JDK 11 or JDK 17 / 21

### Installation & Run

1. **Clone the repository:**
   ```bash
   git clone https://github.com/itspsb2/Lecture_Hall_Reservation_Application.git
   cd Lecture_Hall_Reservation_Application
   ```

2. **Open in Android Studio:**
   - Open Android Studio and select **Open**, then choose the project root folder.
   - Let Gradle sync dependencies automatically.

3. **Run on Emulator / Device:**
   - Ensure an Android Virtual Device (AVD) is running (e.g. API 37).
   - Click the **Run** ▶ button in Android Studio or run via terminal:
     ```bash
     ./gradlew app:assembleDebug
     ```

---

## Project Structure

```
Lecture_Hall_Reservation_Application/
├── app/
│   ├── src/main/java/com/example/lecturehallreservationapplication/
│   │   ├── MainActivity.kt          # Entry point & Theme setup
│   │   ├── data/                    # Room Database, DAOs, Entities, Preferences
│   │   ├── ui/
│   │   │   ├── AppNavGraph.kt       # Navigation host & bottom bar
│   │   │   ├── LoadingScreen.kt     # Animated splash screen
│   │   │   ├── WelcomeScreen.kt     # Landing intro screen
│   │   │   ├── LoginScreen.kt       # Secure sign-in
│   │   │   ├── RegisterScreen.kt    # New account registration
│   │   │   ├── ForgotScreen.kt      # Password recovery
│   │   │   ├── DashboardScreen.kt   # Main home & search
│   │   │   ├── CalendarScreen.kt    # Date picker & schedules
│   │   │   ├── HistoryScreen.kt     # Booking history logs
│   │   │   ├── SettingsScreen.kt    # Profile & dark mode toggle
│   │   │   ├── DetailsScreen.kt     # Reservation details & calendar sync
│   │   │   ├── components/          # Reusable AppLogo vector view
│   │   │   └── theme/               # Material 3 Theme & Brand Palette
│   │   ├── util/                    # Security utils & validators
│   │   └── viewmodel/               # AppViewModel (State management)
│   └── src/main/res/                # Drawables, XML vectors, values
├── gradle/                          # Version catalogs (libs.versions.toml)
└── build.gradle.kts                 # Project build config
```

---

## Design System & Brand Palette

The app follows a custom **Royal Navy & Vibrant Orange** brand color scheme matching the official institution logo:

| Color Token | Hex Code | Purpose |
|-------------|----------|---------|
| `BrandNavy` | `#082042` | Primary brand color, headers, primary buttons, and title text |
| `BrandOrange` | `#FF7A00` | Accent color, reservation badges, highlights, and swoosh highlights |
| `SoftIceBlue` | `#E8F2FC` | Surface container tint for cards and category boxes |
| `DarkBackground` | `#061224` | Rich dark slate background in dark mode |
| `LightBackground` | `#F8FAFC` | Crisp off-white background in light mode |

---

## Demo Accounts

You can sign in immediately using the pre-seeded student account:

| User ID | Password | Department | Role |
|---------|----------|------------|------|
| `student1` | `password123` | Computer Science | Student / Faculty |

---

## Roadmap

- [ ] Push Notifications for booking reminders 24 hours prior
- [ ] QR Code Check-in scanner for lecture hall entry
- [ ] Room capacity heatmaps and peak utilization analytics
- [ ] Multi-language support (English, Sinhala, Tamil)
- [ ] Export booking reports to PDF / Excel for administrators

---

## Contributing

Contributions, feature requests, and UI/UX improvements are welcome!

1. Fork the repository.
2. Create your feature branch (`git checkout -b feature/NewFeature`).
3. Commit your changes (`git commit -m 'Add NewFeature'`).
4. Push to the branch (`git origin push feature/NewFeature`).
5. Open a Pull Request.

---

## License

This project is developed for educational and institutional resource management purposes.

<div align="center">

**Built to eliminate scheduling conflicts and empower modern campus learning.**

</div>
