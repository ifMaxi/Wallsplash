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
<img width="190" height="400" alt="Screenshot_20261207_175627" src="https://github.com/user-attachments/assets/71effd18-b132-47eb-962c-0812cc123edb" />
<img width="190" height="400" alt="Screenshot_20261207_175556" src="https://github.com/user-attachments/assets/b13d3870-315e-4acb-9d2a-329298dafe0d" />
<img width="190" height="400" alt="Screenshot_20261207_175535" src="https://github.com/user-attachments/assets/8018f8c7-8b65-45f3-a22d-5a5beb047429" />
<img width="190" height="400" alt="Screenshot_20261207_175508" src="https://github.com/user-attachments/assets/2ce49a66-8425-42fe-9b16-8d984805fe6e" />
<img width="190" height="400" alt="Screenshot_20261207_175353" src="https://github.com/user-attachments/assets/04fbcedd-acc0-4e18-98ac-0ba389094daf" />
<img width="190" height="400" alt="Screenshot_20261207_175346" src="https://github.com/user-attachments/assets/53c9924b-3cf1-474c-a079-0ebdcc16a3eb" />
<img width="190" height="400" alt="Screenshot_20261207_175233" src="https://github.com/user-attachments/assets/a291cce5-28e5-493f-82ad-523ae15f3d44" />

## Video demo

<video src="https://github.com/user-attachments/assets/97411c73-d12a-43ae-829a-e6e908d6f3ee" width="300" />
