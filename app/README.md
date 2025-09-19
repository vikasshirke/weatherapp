# 🌦️ WeatherComposeApp

A modern Weather App built with Jetpack Compose, Retrofit, Coroutines, and MVVM architecture.  
The app fetches real-time weather data for any city using the OpenWeatherMap API and displays it with a clean and responsive Compose UI.

---

## 🚀 Features

- Search current weather by city name.
- Shows temperature, humidity, wind speed, and weather description.
- Displays dynamic weather icons based on API data.
- Implements MVVM + Repository pattern.
- Uses Jetpack Compose for modern, declarative UI.
- Handles loading and error states gracefully.
- Stores API key securely using BuildConfig or local.properties.

---

## 📦 Tools & Technologies

- Kotlin
- Jetpack Compose
- Android Jetpack Components
    - ViewModel
    - StateFlow
- Retrofit + Gson (API calls)
- Coil Compose (Image loading)
- Coroutines (Asynchronous operations)
- Material3 Design Components

---

## 🏗️ Project Structure

         com.example.weatherapp
         ├─ api/
         │ └─ WeatherApi.kt
         ├─ model/
         │ └─ WeatherResponse.kt
         ├─ network/
         │ └─ RetrofitClient.kt
         ├─ repository/
         │ └─ WeatherRepository.kt
         ├─ ui/
         │ ├─ WeatherScreen.kt
         │ └─ WeatherUiState.kt
         ├─ viewmodel/
         │ └─ WeatherViewModel.kt
         ├─ MainActivity.kt
         └─ AndroidManifest.xml


---

## ⚡ Setup & Run

### 1. Get OpenWeatherMap API Key
- Sign up at [OpenWeatherMap](https://openweathermap.org/).
- Go to **Profile → API keys** → copy your key.

### 2. Add API key

**Option 1: BuildConfig (quick)**

In `app/build.gradle.kts`:

```kotlin
buildConfigField("String", "OPENWEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
