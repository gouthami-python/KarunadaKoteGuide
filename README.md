# Karunada Kote Guide 🏰

A modern Android application built using Kotlin and Jetpack Compose that helps users explore the historical forts of Karnataka with AI-powered guidance, audio narration, quizzes, maps, and interactive fort details.

---

## ✨ Features

- 🏰 Explore famous Karnataka forts 
- 🤖 AI-powered Fort Guide using Gemini AI
- 🔊 Audio narration for fort history
- 🧠 Interactive quiz/challenge section
- 📍 Google Maps integration
- 🔎 Search forts by name/location
- 🎨 Modern royal-themed UI using Jetpack Compose
- 📱 Responsive and smooth Android experience

---

## 🛠 Tech Stack

- Kotlin
- Jetpack Compose
- Material 3
- Navigation Compose
- Gemini AI API
- Android SDK
- MediaPlayer API
- Google Maps Intent

---

## 📸 Screenshots

<p align="center">
  <img src="screenshots/splashscreen.png" width="220"/>
  <img src="screenshots/homescreen.png" width="220"/>
</p>

<p align="center">
  <img src="screenshots/fort_detailsscreen.png" width="220"/>
  <img src="screenshots/audioguide_screen.png" width="220"/>
</p>

<p align="center">
  <img src="screenshots/quiz_screen.png" width="220"/>
  <img src="screenshots/aiguide_screen.png" width="220"/>
</p>

---

## ▶ How to Run the Project

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/gouthami-python/KarunadaKoteGuide.git
```

---

### 2️⃣ Open in Android Studio

Open Android Studio and select:

```text
File → Open
```

Choose the `KarunadaKoteGuide` project folder.

---

### 3️⃣ Add Gemini API Key

Open:

```text
gradle.properties
```

Add your Gemini API key:

```properties
GEMINI_API_KEY=YOUR_API_KEY
```

---

### 4️⃣ Sync Gradle

Click:

```text
Sync Project with Gradle Files
```

Wait for Gradle sync to complete.

---

### 5️⃣ Run the Application

- Connect an Android device or start an emulator
- Click the ▶ Run button

OR use shortcut:

```text
Shift + F10
```

---

### 6️⃣ Build Verification (Optional)

Run these commands in terminal:

```bash
./gradlew clean
./gradlew build
```

If build succeeds, the project is properly configured.

## 👩‍💻 Developer

Gouthami
