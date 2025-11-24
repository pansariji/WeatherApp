# Manual Tasks Checklist ✅

This document lists all the manual steps you need to complete to get the Weather App running.

## Required Manual Tasks

### 1. Get OpenWeatherMap API Key ⚠️ **REQUIRED**

**Why**: The app needs an API key to fetch weather data from OpenWeatherMap.

**Steps**:
1. Visit: https://openweathermap.org/api
2. Click **Sign Up** (create free account)
3. Verify your email address
4. Go to: https://home.openweathermap.org/api_keys
5. Copy your API key
6. **Wait 10-15 minutes** for the key to activate

**Time Required**: ~5 minutes (plus activation wait)

---

### 2. Configure API Key in Project ⚠️ **REQUIRED**

**Why**: The app needs to know your API key to make API calls.

**Steps**:
1. Open `app/build.gradle.kts` in Android Studio
2. Find line ~20:
   ```kotlin
   buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
   ```
3. Replace `YOUR_API_KEY_HERE` with your actual API key:
   ```kotlin
   buildConfigField("String", "WEATHER_API_KEY", "\"abc123yourkey456\"")
   ```
4. Save the file (Ctrl+S / Cmd+S)

**Time Required**: ~1 minute

**⚠️ Important**: 
- Never commit your API key to Git
- Consider using `local.properties` for better security (see SETUP_GUIDE.md)

---

### 3. Sync Gradle Files ⚠️ **REQUIRED**

**Why**: Android Studio needs to download dependencies and configure the project.

**Steps**:
1. After adding API key, Android Studio will show a notification
2. Click **Sync Now**
   - OR click the elephant icon in toolbar
   - OR go to **File → Sync Project with Gradle Files**
3. Wait for sync to complete (first time may take 2-5 minutes)

**Time Required**: 2-5 minutes

---

### 4. Set Up Android Device/Emulator ⚠️ **REQUIRED**

**Why**: You need a device to run the app.

**Option A: Physical Device**
1. Enable Developer Options:
   - Settings → About Phone → Tap "Build Number" 7 times
2. Enable USB Debugging:
   - Settings → Developer Options → USB Debugging
3. Connect via USB
4. Allow USB debugging when prompted

**Option B: Android Emulator**
1. Open Device Manager (Tools → Device Manager)
2. Click **Create Device**
3. Select device (e.g., Pixel 5)
4. Download system image (API 24+)
5. Click **Finish** and start emulator

**Time Required**: 5-10 minutes

---

### 5. Grant Location Permission (Optional but Recommended)

**Why**: To get weather for your current location.

**Steps**:
1. Run the app
2. When prompted, tap **Allow** for location permission
3. OR manually: Settings → Apps → Weather App → Permissions → Location → Allow

**Time Required**: ~30 seconds

---

## Optional Tasks

### 6. Customize App Icon (Optional)

**Why**: Personalize your app.

**Steps**:
1. Replace icons in `app/src/main/res/mipmap-*/`
2. Use Android Asset Studio: https://romannurik.github.io/AndroidAssetStudio/

**Time Required**: 5-10 minutes

---

### 7. Configure ProGuard Rules (Optional - For Release Builds)

**Why**: To optimize and obfuscate your release APK.

**Steps**:
1. Edit `app/proguard-rules.pro` if needed
2. Already configured for Retrofit, Gson, and Room

**Time Required**: Only if you modify the rules

---

### 8. Set Up Git Repository (Optional)

**Why**: Version control for your project.

**Steps**:
1. Initialize Git: `git init`
2. Add files: `git add .`
3. Commit: `git commit -m "Initial commit"`
4. Create `.gitignore` (already included)

**Time Required**: 2 minutes

---

## Quick Checklist

Before running the app, ensure:

- [ ] ✅ OpenWeatherMap account created
- [ ] ✅ API key obtained and activated (wait 10-15 min)
- [ ] ✅ API key added to `app/build.gradle.kts`
- [ ] ✅ Gradle files synced successfully
- [ ] ✅ Android device/emulator ready
- [ ] ✅ Location permission granted (optional)

---

## Testing Checklist

After setup, test these features:

- [ ] App launches without crashing
- [ ] Location-based weather loads
- [ ] City search works
- [ ] 5-day forecast displays
- [ ] Weather animations appear
- [ ] Offline mode works (turn off internet)
- [ ] Error messages show for invalid cities
- [ ] Dark/Light theme switches

---

## Common Issues & Quick Fixes

| Issue | Quick Fix |
|-------|-----------|
| "Invalid API key" | Wait 10-15 min after creating key, verify it's correct |
| "Sync failed" | Check internet, invalidate caches (File → Invalidate Caches) |
| "Location not working" | Grant location permission in device settings |
| "App crashes" | Check Logcat, ensure minSdk is 24 or lower |

---

## Time Estimate

**Minimum Setup Time**: ~10 minutes
- API key: 5 min
- Configuration: 1 min
- Gradle sync: 2-5 min
- Device setup: 2-5 min

**Total**: 10-15 minutes

---

## Need Help?

- **Detailed Setup**: See [SETUP_GUIDE.md](SETUP_GUIDE.md)
- **Quick Start**: See [QUICK_START.md](QUICK_START.md)
- **Project Info**: See [README.md](README.md)

---

**You're all set! Happy coding! 🌤️**

