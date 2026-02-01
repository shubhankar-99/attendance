# Attendance App

A clean, modern Android application for marking attendance using **NFC**, built with **MVVM + Clean Architecture**.
The app is generic by design and can be used by **any individual or organization** to record attendance — it is **not tied to students, teachers, or a specific domain**.

---

## ✨ Features

* User login using basic profile details
* Persistent login session (no re-login on app restart)
* NFC-based attendance exchange
* Clear separation of concerns using Clean Architecture
* Fully reactive UI using Jetpack Compose
* Dependency Injection using Hilt

---

## 🧱 Architecture Overview

The app follows **Clean Architecture** layered on top of **MVVM**:

```
Presentation (UI + ViewModels)
        ↓
Domain (UseCases + Models + Repository contracts)
        ↓
Data (Repository implementations, local storage, NFC)
```

### Why this architecture?

* UI is **independent of data sources**
* Business logic is **framework-agnostic**
* Easy to test and scale
* Future backend integration becomes trivial

---

## 📦 Package Structure

```
com.example.attendance
│
├── data
│   ├── local
│   │   ├── DeviceInfoProvider
│   │   └── UserPreference
│   │
│   ├── nfc
│   │   └── NfcAttendanceSender
│   │
│   └── repository
│       ├── UserRepositoryImpl
│       ├── DeviceRepositoryImpl
│       └── AttendanceRepositoryImpl
│
├── domain
│   ├── model
│   │   ├── User
│   │   └── Attendance
│   │
│   ├── repository
│   │   ├── UserRepository
│   │   ├── DeviceRepository
│   │   └── AttendanceRepository
│   │
│   └── usecase
│       ├── GetUserUseCase
│       ├── SaveUserUseCase
│       ├── LogoutUseCase
│       ├── GetAndroidIdUseCase
│       └── SendAttendanceUseCase
│
├── presentation
│   ├── login
│   │   ├── LoginScreen
│   │   ├── LoginViewModel
│   │   └── LoginUiState
│   │
│   ├── home
│   │   ├── HomeScreen
│   │   ├── HomeViewModel
│   │   ├── HomeUiState
│   │   └── AttendanceUiState
│   │
│   └── appstart
│       ├── AppEntry
│       ├── AppStartViewModel
│       └── AppStartState
│
├── di
│   └── AppModule
│
└── MainActivity
```

---

## 🔄 App Flow

1. **App Launch**

    * Checks if user data exists locally

2. **Logged Out**

    * Login screen is shown
    * User enters basic profile details

3. **Logged In**

    * Home screen is shown
    * User can tap NFC device to mark attendance

4. **Logout**

    * Clears local user data
    * Returns to login screen

---

## 📡 NFC Attendance Flow

* Attendance data is prepared in the **domain layer**
* NFC transmission is handled in the **data layer**
* UI only reacts to success or failure via state

```
HomeScreen → ViewModel → SendAttendanceUseCase
        → AttendanceRepository → NfcAttendanceSender
```

On successful NFC exchange:

* Attendance is marked as sent
* User is notified via UI feedback (Toast / UI state)

---

## 🔐 Local Storage Strategy

Currently, the app uses **local storage only**:

* `UserPreference`

    * Saves user profile
    * Maintains login session

* `DeviceInfoProvider`

    * Provides device-specific identifiers (Android ID)

No backend dependency exists at this stage.

---

## 🚀 Future Scope

This app is designed to scale cleanly.

### 🔮 Backend Integration

Once a backend is introduced:

* User login data can be synced with the server
* Attendance records can be uploaded automatically
* Device-to-device NFC exchange can be replaced or augmented by server confirmation

### 🔁 Seamless Multi-App Login

In the future:

* Login data stored locally can be **shared securely** with other apps (via backend or secure storage)
* Users will **not need to log in again** on companion apps
* Authentication becomes seamless across apps

### 📊 Additional Enhancements

* Attendance history
* Offline-first sync
* Role-based access
* Analytics & reporting

---

## 🛠 Tech Stack

* **Kotlin**
* **Jetpack Compose**
* **MVVM**
* **Clean Architecture**
* **Hilt (DI)**
* **Coroutines & StateFlow**
* **NFC (NDEF)**

---

## ✅ Summary

This app:

* Is **generic and reusable** for attendance use cases
* Follows **best-practice Android architecture**
* Is future-ready for backend and multi-app ecosystems
* Keeps UI, business logic, and data strictly separated

---


