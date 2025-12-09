# PW Assignment - Student Dashboard Android App

A modern Android application built with Jetpack Compose that displays student performance data, quiz statistics, and weekly overviews with Firebase Authentication.

## 📱 Features

- **Firebase Authentication** - Secure login with School ID and Student ID
- **Student Dashboard** - View performance metrics, quiz attempts, and accuracy
- **Today's Summary** - Daily performance insights and recommended videos
- **Weekly Overview** - Quiz streak tracking, accuracy trends, and topic performance
- **Notifications & Settings** - Manage notifications and app settings
- **Auto-Login** - Seamless session management with automatic login


## 🔧 Tech Stack

- **Language**: Kotlin
- **UI Framework**: Jetpack Compose
- **Architecture**: MVVM with Clean Architecture
- **Dependency Injection**: Koin
- **Networking**: Retrofit + OkHttp
- **Authentication**: Firebase Auth
- **Async**: Kotlin Coroutines + Flow
- **Navigation**: Jetpack Navigation Compose

## 🚀 Setup Instructions

### Prerequisites

- Android Studio Hedgehog (2023.1.1) or later
- JDK 17 or higher
- Android SDK with minimum API 24 (Android 7.0)
- Firebase project (see Firebase Setup below)

### 1. Clone the Repository

```bash
git clone <repository-url>
cd PW_Assignment
```

### 2. Open in Android Studio

1. Open Android Studio
2. Select **File → Open**
3. Navigate to the project directory and click **OK**
4. Wait for Gradle sync to complete


> **Note**: The app maps School ID to email format. For example, School ID `test` becomes `test@gmail.com`

### 3. Build and Run

1. Connect an Android device or start an emulator
2. Click **Run** (▶️) in Android Studio
3. Wait for the app to build and install

## 🔐 Test Credentials

Use these credentials to test the app:

| Field | Value |
|-------|-------|
| **School ID** | `test` |
| **Student ID** | `test@1234` |

> **Important**: Make sure you've created the Firebase user `test@gmail.com` with password `test@1234` as described in the Firebase Setup section.

## 📂 Project Structure

```
app/
├── data/
│   ├── model/          # Data models and DTOs
│   ├── remote/         # API service and network layer
│   ├── repository/     # Repository implementations
│   └── utils/          # Utility classes (AuthPrefs, etc.)
├── domain/
│   ├── repository/     # Repository interfaces
│   └── usecases/       # Business logic use cases
├── presentation/
│   ├── Navigation/     # Navigation graph
│   ├── theme/          # App theme and styling
│   ├── ui/
│   │   ├── activities/ # MainActivity
│   │   └── Screens/    # Composable screens
│   └── viewmodels/     # ViewModels
└── di/                 # Dependency injection modules
```

## 🎯 Key Features Explained

### Authentication Flow

1. **School ID Mapping**: The app converts School ID to email format (e.g., `test` → `test@gmail.com`)
2. **Firebase Auth**: Uses Firebase Email/Password authentication
3. **Session Persistence**: Stores login state in SharedPreferences
4. **Auto-Login**: Automatically logs in users on app restart if session is valid
5. **Secure Logout**: Clears both Firebase session and local SharedPreferences

### Dashboard Features

- **Availability Status**: Shows student's current availability
- **Quiz Attempts**: Displays total quiz attempts
- **Accuracy Metrics**: Shows current accuracy percentage
- **Daily Summary**: Personalized mood-based insights
- **Weekly Streak**: Visual representation of daily quiz completion
- **Performance Tracking**: Topic-wise performance with trend indicators

## 🔥 Firebase Configuration

The app uses Firebase BOM (Bill of Materials) version 34.6.0 with the following services:

- Firebase Authentication (v23.1.0)
- Firebase Analytics

## 🛠️ Development

### Running Tests

```bash
./gradlew test
```

### Building APK

```bash
./gradlew assembleDebug
```

### Building Release APK

```bash
./gradlew assembleRelease
```



## 🎨 UI/UX Highlights

- **Material Design 3**: Modern Material You design system
- **Edge-to-Edge**: Full-screen experience with proper insets
- **System UI Control**: White status bar with dark icons
- **Consistent Scaffolding**: Proper padding management across screens
- **Smooth Animations**: Polished user interactions
- **Custom Fonts**: Reddit Sans font family for consistent typography

## 🐛 Troubleshooting

### Build Errors

If you encounter build errors:

1. **Clean and Rebuild**:
   ```bash
   ./gradlew clean build
   ```

2. **Invalidate Caches**:
   - Android Studio → File → Invalidate Caches → Invalidate and Restart

3. **Check Firebase Configuration**:
   - Ensure `google-services.json` is in the `app/` directory
   - Verify Firebase Auth is enabled in console

### Login Issues

If login fails:

1. Verify the test user exists in Firebase Console
2. Check internet connection
3. Ensure credentials match exactly: `test` / `test@1234`
4. Check Firebase Auth is enabled

## 📄 License

This project is created as an assignment for Physics Wallah.

