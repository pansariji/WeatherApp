# Detailed Setup Guide

This guide provides step-by-step instructions for setting up the Weather App.

## Table of Contents
1. [Prerequisites](#prerequisites)
2. [OpenWeatherMap API Setup](#openweathermap-api-setup)
3. [Project Configuration](#project-configuration)
4. [Running the App](#running-the-app)
5. [Troubleshooting](#troubleshooting)

---

## Prerequisites

### Required Software
1. **Android Studio**
   - Download from: https://developer.android.com/studio
   - Version: Hedgehog (2023.1.1) or later
   - Install Android SDK 24 or higher

2. **JDK (Java Development Kit)**
   - Version: JDK 17 or later
   - Usually included with Android Studio

3. **Android Device or Emulator**
   - Physical device with USB debugging enabled, OR
   - Android Emulator (API 24 or higher)

---

## OpenWeatherMap API Setup

### Step 1: Create Account
1. Go to https://openweathermap.org/
2. Click **Sign Up** (top right)
3. Fill in your details:
   - Username
   - Email
   - Password
4. Accept terms and conditions
5. Click **Create Account**

### Step 2: Verify Email
1. Check your email inbox
2. Click the verification link from OpenWeatherMap
3. Complete email verification

### Step 3: Get API Key
1. Log in to your OpenWeatherMap account
2. Navigate to: https://home.openweathermap.org/api_keys
3. You'll see a default API key (or create a new one)
4. **Important**: The API key may take 10-15 minutes to activate
5. Copy your API key (you'll need it in the next step)

### Step 4: API Key Limits (Free Tier)
- **60 calls per minute**
- **1,000,000 calls per month**
- Includes: Current weather, 5-day forecast, weather maps

---

## Project Configuration

### Step 1: Open Project in Android Studio
1. Launch Android Studio
2. Select **Open** or **File → Open**
3. Navigate to the project folder
4. Click **OK**

### Step 2: Configure API Key

**Option A: Direct Configuration (Quick)**
1. Open `app/build.gradle.kts`
2. Find this line (around line 20):
   ```kotlin
   buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
   ```
3. Replace `YOUR_API_KEY_HERE` with your actual API key:
   ```kotlin
   buildConfigField("String", "WEATHER_API_KEY", "\"abc123def456ghi789\"")
   ```
4. Save the file

**Option B: Using local.properties (Recommended for Security)**
1. Create/Edit `local.properties` in the project root (if it doesn't exist)
2. Add your API key:
   ```properties
   WEATHER_API_KEY=your_actual_api_key_here
   ```
3. Update `app/build.gradle.kts`:
   ```kotlin
   val apiKey = providers.gradleProperty("WEATHER_API_KEY").orNull 
       ?: "\"YOUR_API_KEY_HERE\""
   buildConfigField("String", "WEATHER_API_KEY", apiKey)
   ```
4. Add `local.properties` to `.gitignore` (if using Git)

### Step 3: Sync Gradle
1. Android Studio will prompt: **"Gradle files have changed"**
2. Click **Sync Now**
   - OR click the elephant icon in the toolbar
   - OR go to **File → Sync Project with Gradle Files**
3. Wait for sync to complete (may take a few minutes on first run)

### Step 4: Verify Dependencies
1. Check the **Build** tab at the bottom
2. Ensure no errors are shown
3. If errors occur, see [Troubleshooting](#troubleshooting)

---

## Running the App

### Step 1: Set Up Device/Emulator

**Option A: Physical Device**
1. Enable **Developer Options** on your Android device:
   - Go to **Settings → About Phone**
   - Tap **Build Number** 7 times
2. Enable **USB Debugging**:
   - Go to **Settings → Developer Options**
   - Enable **USB Debugging**
3. Connect device via USB
4. Allow USB debugging when prompted on device

**Option B: Android Emulator**
1. Open **Device Manager** (Tools → Device Manager)
2. Click **Create Device**
3. Select a device (e.g., Pixel 5)
4. Download a system image (API 24 or higher)
5. Click **Finish**
6. Click **Play** button to start emulator

### Step 2: Build and Run
1. Select your device/emulator from the device dropdown (top toolbar)
2. Click the **Run** button (green play icon) or press **Shift + F10**
3. Wait for the app to build and install
4. The app will launch automatically

### Step 3: Grant Permissions
1. When prompted, allow **Location** permission
2. This enables location-based weather

### Step 4: Test the App
1. **Test Location Weather**:
   - Tap the location icon (top-right)
   - Weather should load for your current location

2. **Test City Search**:
   - Tap the search icon (top-left)
   - Enter a city name (e.g., "London", "New York")
   - Tap **Search**
   - Weather should display

3. **Test Forecast**:
   - After loading weather, tap **View 5-Day Forecast**
   - Browse through forecast details

4. **Test Offline Mode**:
   - Turn off Wi-Fi/Mobile data
   - Try to refresh weather
   - Cached data should display

---

## Troubleshooting

### Build Errors

**Error: "Could not resolve all dependencies"**
- **Solution**: 
  1. Check internet connection
  2. Go to **File → Invalidate Caches → Invalidate and Restart**
  3. Sync Gradle again

**Error: "Unresolved reference: BuildConfig"**
- **Solution**: 
  1. Ensure `buildFeatures { buildConfig = true }` is in `build.gradle.kts`
  2. Rebuild project: **Build → Rebuild Project**

**Error: "KSP plugin not found"**
- **Solution**: 
  1. Ensure KSP plugin is in `build.gradle.kts`:
     ```kotlin
     id("com.google.devtools.ksp") version "1.9.20-1.0.14" apply false
     ```
  2. Sync Gradle

### Runtime Errors

**Error: "Invalid API key"**
- **Solution**:
  1. Verify API key is correct in `build.gradle.kts`
  2. Ensure API key is activated (wait 10-15 minutes after creation)
  3. Check API key on OpenWeatherMap dashboard

**Error: "Location permission not granted"**
- **Solution**:
  1. Go to device **Settings → Apps → Weather App → Permissions**
  2. Enable **Location** permission
  3. Restart the app

**Error: "Unable to resolve host"**
- **Solution**:
  1. Check internet connection
  2. Verify device can access the internet
  3. App will show cached data if available

**App crashes on launch**
- **Solution**:
  1. Check Logcat for error messages
  2. Ensure minimum SDK is 24 or lower
  3. Clean and rebuild: **Build → Clean Project**, then **Build → Rebuild Project**

### API Issues

**"401 Unauthorized"**
- API key is invalid or not activated
- Wait 10-15 minutes after creating API key

**"429 Too Many Requests"**
- You've exceeded the rate limit (60 calls/minute)
- Wait a minute and try again

**"404 Not Found"**
- City name is invalid or misspelled
- Try a different city name

### Performance Issues

**App is slow**
- Close other apps
- Use a physical device instead of emulator
- Reduce animation complexity (if needed)

---

## Additional Configuration

### Changing API Base URL
If you want to use a different weather API:
1. Update `BASE_URL` in `app/src/main/java/com/weatherapp/data/remote/RetrofitClient.kt`
2. Update data models in `app/src/main/java/com/weatherapp/data/model/`
3. Update API service interface in `app/src/main/java/com/weatherapp/data/remote/WeatherApiService.kt`

### Customizing Theme
1. Edit colors in `app/src/main/java/com/weatherapp/ui/theme/Color.kt`
2. Modify typography in `app/src/main/java/com/weatherapp/ui/theme/Type.kt`
3. Update theme in `app/src/main/java/com/weatherapp/ui/theme/Theme.kt`

### Adjusting Cache Duration
1. Edit cache expiration logic in `app/src/main/java/com/weatherapp/data/repository/WeatherRepository.kt`
2. Currently, cache persists until app is uninstalled

---

## Testing Checklist

Before submitting or deploying:
- [ ] API key is configured correctly
- [ ] App builds without errors
- [ ] Location permission works
- [ ] City search works
- [ ] Forecast displays correctly
- [ ] Offline mode works (cached data)
- [ ] Error messages display properly
- [ ] Weather animations work
- [ ] Dark/Light theme switches correctly
- [ ] App doesn't crash on invalid input

---

## Support

If you encounter issues not covered here:
1. Check Android Studio's **Logcat** for detailed error messages
2. Verify all dependencies are correctly installed
3. Ensure your Android SDK is up to date
4. Check OpenWeatherMap API status: https://status.openweathermap.org/

---

**Happy Coding! 🌤️**

