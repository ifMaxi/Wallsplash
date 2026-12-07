<img width="90" height="90" alt="ic_launcher" src="https://github.com/user-attachments/assets/7c8c8bef-9f1e-4e2b-aab4-956a558ec9b4" />

# Wallsplash
[![](https://img.shields.io/badge/android-000000.svg?style=for-the-badge&logo=android)](https://)

An Android app built with Kotlin and Jetpack Compose that uses the [Unsplash](https://unsplash.com/developers) API.

It's a simple project that displays images and their information, along with a search feature, and lets you download and share photos and set them as your wallpaper.

The app was built following recommended development practices.

> [!IMPORTANT]
> An API key is required to use the app. You can get one on the ***[Unsplash](https://unsplash.com/developers)*** developer page. Once you have it, add it to the `local.properties` file under the name `apiKey`.

## Features

- Search and download photos using DownloadManager.
- Set images as your device's wallpaper.
- Enable and disable basic notifications, such as download complete or wallpaper set.
- A search bar with suggestions.
- Switch between light/dark themes or a dynamic theme.
- Share images or links using Intents.

## Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- ***Jetpack libraries***
  - DataStore
  - Splash Screen API
  - Navigation 3
  - Paging 3
  - Room Database
- Hilt
- Coil
- BlurHash
- Kotlin Serialization
- Kotlin Coroutines
- OkHttp/Retrofit

## Architecture

### MVVM (Model-View-ViewModel)

This project uses the **MVVM (Model-View-ViewModel)** architectural pattern, a widely adopted structure in modern Android development. MVVM encourages **separation of concerns**, improves **scalability**, enables **easier testing**, and promotes better **maintainability** of the codebase.

The architecture is divided into three main components:

### 1. Model## MVVM (Model-View-ViewModel)

This project uses the MVVM (Model-View-ViewModel) architectural pattern, a structure widely adopted in modern Android development. MVVM encourages separation of concerns, improves scalability, makes testing easier, and promotes a more maintainable codebase.

The architecture is divided into three main components:

### 1. Model

The Model represents the data layer and the business logic. Its responsibilities include:

- Fetching, storing, and processing data.
- Interacting with external data sources, such as local databases (e.g., Room) or web services (REST APIs).
- Containing elements such as:
  - Data classes
  - Repositories
  - Data sources (remote or local)

### 2. View

The View, implemented with Jetpack Compose, is responsible for rendering the user interface. Key characteristics:

- It is built with composable functions that define the UI declaratively.
- It updates reactively when the underlying observed data changes.
- It contains no business logic and does not access the data layer directly.

### 3. ViewModel

The ViewModel acts as a bridge between the Model and the View. Its main role is to:

- Expose UI-ready data through StateFlow, LiveData, or other observable mechanisms.
- Handle user interactions and UI events.
- Be lifecycle-aware, which allows it to survive configuration changes such as screen rotations.

## Benefits of MVVM

- **Clear separation of concerns:** improves readability, maintainability, and scalability of the code.
- **Reactive, decoupled UI:** the View observes data without knowing where it comes from.
- **Easier testing:** ViewModels and Models can be tested independently.
- **Compose-friendly:** it aligns naturally with the declarative, reactive approach of Jetpack Compose.

![Mvvm arch](https://github.com/user-attachments/assets/011add8b-cd32-4ae7-b78e-60a2ca578a59)

## Screenshots
<img width="190" height="400" alt="Screenshot_20251104_173246" src="https://github.com/user-attachments/assets/12c8f773-9cb5-40e0-8f9f-f3fa6d6f29cc" />
<img width="190" height="400" alt="Screenshot_20251104_173344" src="https://github.com/user-attachments/assets/5f0e0c9c-1e6f-458f-b81e-074a3ed01b7e" />
<img width="190" height="400" alt="Screenshot_20251104_173407" src="https://github.com/user-attachments/assets/16070eae-ca76-4cac-9ac3-333ccf2786c9" />
<img width="190" height="400" alt="Screenshot_20251104_175615" src="https://github.com/user-attachments/assets/562abac6-287c-4734-973f-4bb834d82bff" />
<img width="190" height="400" alt="Screenshot_20251104_173416" src="https://github.com/user-attachments/assets/a29e5e85-2e31-40e7-8291-fd37bdcdcb10" />
<img width="190" height="400" alt="Screenshot_20251104_173442" src="https://github.com/user-attachments/assets/427d57d1-8ee9-46b3-963f-dd0e318065b1" />
<img width="190" height="400" alt="Screenshot_20251104_175013" src="https://github.com/user-attachments/assets/90286c9d-bda0-452a-a404-66b4d2d9e0b6" />
<img width="190" height="400" alt="Screenshot_20251104_173454" src="https://github.com/user-attachments/assets/4b641280-2a13-4eea-b93c-eff1b99b159a" />
<img width="190" height="400" alt="Screenshot_20251104_173502" src="https://github.com/user-attachments/assets/c242e38a-8409-44a8-b9e7-48edc69d4e3c" />
<img width="190" height="400" alt="Screenshot_20251104_173527" src="https://github.com/user-attachments/assets/8a5b69e4-18ce-4e86-a0e6-ffa8d1f76593" />
<img width="190" height="400" alt="Screenshot_20251104_173514" src="https://github.com/user-attachments/assets/ca20ec94-90e6-41b7-9a95-e284f81dd200" />
<img width="190" height="400" alt="Screenshot_20251104_173539" src="https://github.com/user-attachments/assets/2c9a78df-d52b-431c-b2b7-b0c1b5cda509" />
<img width="190" height="400" alt="Screenshot_20251104_173559" src="https://github.com/user-attachments/assets/f159f13b-4917-45c6-8510-7d2c2b3e1ac8" />
<img width="190" height="400" alt="Screenshot_20251104_173757" src="https://github.com/user-attachments/assets/b7aba662-f474-4c7b-a432-12ec54898e84" />
<img width="190" height="400" alt="Screenshot_20251104_174008" src="https://github.com/user-attachments/assets/0e53a5ab-e751-4091-bf12-e4bd5a2c0d65" />

## Video demo

<video src="https://github.com/user-attachments/assets/97411c73-d12a-43ae-829a-e6e908d6f3ee" width="300" />
