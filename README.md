# Weather App

A modern Android weather application built with Jetpack Compose that provides real-time weather information, 5-day forecasts, and weather animations. This project demonstrates best practices in Android development using current technologies and architectural patterns.

## Features

### Core Features

Current Weather Display
- Real-time temperature with feels-like temperature
- Detailed weather descriptions with icons
- Complete atmospheric data including humidity and pressure
- Wind speed and direction information
- Dynamic weather condition icons from OpenWeatherMap API

City Search
- Search for any city worldwide
- Real-time search with immediate feedback
- Graceful error handling for invalid city names
- Input validation with clear error messages

Location-Based Weather
- Automatic location detection using GPS
- Smart permission requests with user-friendly prompts
- High accuracy location services for precise results

Error Handling
- Handles network connection issues gracefully
- Clear error messages for invalid city names
- Automatic fallback to cached data when API fails
- User-friendly feedback through toast messages and error cards

Offline Support
- Persistent local storage using Room database
- Automatic caching of weather data
- Clear indication when showing cached data
- Works seamlessly even without internet connection

### Additional Features

Light and Dark Mode
- Automatically follows system theme settings
- Modern Material Design 3 components
- Adaptive color schemes based on Android version
- Smooth theme transitions

5-Day Forecast
- Detailed hourly and daily weather predictions
- Visual representation of temperature trends
- Weather conditions for each time period
- Forecast organized by day
- Additional metrics like humidity, wind, and pressure for each forecast item

Weather Animations
- Animated rain effects for rainy weather
- Falling snow particles for snowy conditions
- Rotating sun with rays for clear weather
- Moving clouds for cloudy weather
- Optimized for smooth performance

Offline Cache
- Efficient local data storage using Room database
- JSON serialization for complex objects using type converters
- Automatic caching of weather data
- Data persists across app restarts

## Architecture

This app follows the MVVM (Model-View-ViewModel) architecture pattern with clean architecture principles.

The architecture is structured in layers:

UI Layer - Jetpack Compose screens and components that display the weather information to users.

ViewModel Layer - Manages UI state using StateFlow, handles business logic, and coordinates between the UI and data layers.

Repository Layer - Aggregates data from multiple sources and implements caching strategies. Acts as a single source of truth for the app.

Data Layer - Consists of two sources:
- Remote Data Source: Uses Retrofit to fetch weather data from OpenWeatherMap API
- Local Data Source: Uses Room database to store cached weather data for offline access

The ViewModel observes data from the Repository, which in turn fetches from either the remote API or local database based on availability. This separation ensures the app works offline and provides a smooth user experience.

## Tech Stack

Core Technologies
- Language: Kotlin 1.9.20
- UI Framework: Jetpack Compose with Material 3
- Architecture: MVVM with Clean Architecture principles
- Minimum SDK: 24 (Android 7.0)
- Target SDK: 34 (Android 14)
- Compile SDK: 36

Libraries and Dependencies

UI and Compose
- androidx.compose.ui:ui - Core Compose UI components
- androidx.compose.material3:material3 - Material Design 3 components
- androidx.compose.material:material-icons-extended - Extended icon set
- androidx.navigation:navigation-compose - Navigation component for Compose
- io.coil-kt:coil-compose - Image loading library optimized for Compose

Architecture and State Management
- androidx.lifecycle:lifecycle-viewmodel-compose - ViewModel support for Compose
- androidx.lifecycle:lifecycle-runtime-compose - Lifecycle-aware components
- kotlinx.coroutines - Coroutines for asynchronous operations
- kotlinx.coroutines-android - Android-specific coroutines support

Networking
- com.squareup.retrofit2:retrofit - HTTP client for API calls
- com.squareup.retrofit2:converter-gson - JSON converter for Retrofit
- com.squareup.okhttp3:okhttp - HTTP client implementation
- com.squareup.okhttp3:logging-interceptor - Request and response logging

Database
- androidx.room:room-runtime - Room database runtime
- androidx.room:room-ktx - Kotlin extensions for Room
- androidx.room:room-compiler - Room annotation processor using KSP

Location Services
- com.google.android.gms:play-services-location - Google Play Services Location API
- kotlinx.coroutines-play-services - Coroutines support for Play Services

Data Storage
- androidx.datastore:datastore-preferences - DataStore for preferences storage

Testing
- junit:junit - Unit testing framework
- androidx.test.ext:junit - Android JUnit extensions
- androidx.test.espresso:espresso-core - UI testing framework

## Project Structure

The project is organized following clean architecture principles:

app/src/main/java/com/weatherapp/
- data/ - Contains all data-related code
  - model/ - Data classes representing API responses (WeatherResponse.kt)
  - remote/ - Retrofit API service and client setup
  - local/ - Room database entities, DAOs, and type converters
  - repository/ - Data repository that aggregates remote and local sources

- ui/ - Contains all UI-related code
  - screens/ - Main Compose screens (HomeScreen, SearchScreen, ForecastScreen)
  - components/ - Reusable UI components (WeatherAnimation)
  - theme/ - App theming (colors, typography, theme configuration)
  - viewmodel/ - ViewModels that manage UI state

- util/ - Utility classes
  - LocationHelper.kt - Location services helper
  - WeatherUtils.kt - Weather-related utility functions

- MainActivity.kt - Main activity that sets up the app

## Setup Instructions

Prerequisites

Before starting, make sure you have the following installed:

1. Android Studio
   - Version Hedgehog (2023.1.1) or later
   - Download from the Android Studio official website
   - Install Android SDK 24 or higher

2. JDK (Java Development Kit)
   - Version JDK 17 or later
   - Usually included with Android Studio installation

3. Android Device or Emulator
   - Physical device with USB debugging enabled, or
   - Android Emulator with API 24 or higher

Step 1: Clone or Download the Project

Clone the repository or download the project as a ZIP file. If downloaded as ZIP, extract it. Open the project in Android Studio.

Step 2: Get OpenWeatherMap API Key

Visit the OpenWeatherMap website and sign up for a free account. After creating your account, verify your email address by clicking the verification link sent to your inbox.

Once verified, navigate to the API Keys section in your OpenWeatherMap dashboard. You'll see a default API key, or you can create a new one. Copy this API key - you'll need it in the next step.

Important: The API key may take 10 to 15 minutes to activate after creation, so be patient if it doesn't work immediately.

Step 3: Configure API Key

You have two options for configuring the API key:

Option A: Direct Configuration (Quick Setup)

Open the app/build.gradle.kts file in Android Studio. Find the line that contains:
```kotlin
buildConfigField("String", "WEATHER_API_KEY", "\"YOUR_API_KEY_HERE\"")
```

Replace YOUR_API_KEY_HERE with your actual API key from OpenWeatherMap. Save the file.

Option B: Using local.properties (Recommended for Security)

Create or edit the local.properties file in the project root directory. Add your API key:
```
WEATHER_API_KEY=your_actual_api_key_here
```

Then update the build.gradle.kts file to read from local.properties. This method keeps your API key out of version control.

Security Note: Never commit your API key to version control. The local.properties file is already included in .gitignore.

Step 4: Sync Gradle Files

After adding your API key, Android Studio will show a notification that Gradle files have changed. Click Sync Now, or manually sync by clicking the elephant icon in the toolbar, or go to File menu and select Sync Project with Gradle Files.

Wait for the sync to complete. The first time may take a few minutes as it downloads all dependencies. Make sure there are no errors in the Build tab.

Step 5: Set Up Device or Emulator

For Physical Android Device:

Enable Developer Options by going to Settings, then About Phone, and tapping Build Number seven times. You'll see a message confirming you're now a developer.

Then go to Settings, Developer Options, and enable USB Debugging. Connect your device via USB and allow USB debugging when prompted on the device.

For Android Emulator:

Open Device Manager from the Tools menu in Android Studio. Click Create Device, select a device like Pixel 5, download a system image with API 24 or higher, and finish the setup. Start the emulator by clicking the Play button.

Step 6: Build and Run

Select your device or emulator from the device dropdown in the top toolbar. Click the Run button (green play icon) or press Shift + F10. Wait for the app to build and install, then it will launch automatically.

Step 7: Grant Permissions

When the app launches, it will prompt you for location permission. Allow this permission to enable location-based weather features. You can still use the app with city search if you deny location permission.

## Usage Guide

Getting Weather by City

Open the app and tap the search icon in the top-left corner. Enter a city name in the search field - you can try cities like London, New York, or Tokyo. Tap the Search button and the current weather and details will display.

Tips for better results: Use full city names when possible. If a city name is ambiguous, include the country name, like "London, UK". Double-check spelling if a city isn't found.

Getting Weather by Location

Tap the location icon in the top-right corner of the home screen. If this is the first time, you'll be prompted to allow location permission. Grant the permission and the weather for your current location will load automatically.

Note that location services require GPS or network location to be enabled on your device.

Viewing 5-Day Forecast

First, load weather for a city or location. Then tap the "View 5-Day Forecast" button at the bottom of the weather display. You can scroll through the detailed forecast, which shows time and date, current and feels-like temperature, weather condition with icon, and additional metrics like humidity, wind speed, and pressure for each forecast item.

Refreshing Weather Data

Tap the refresh icon in the top-right corner to reload the current weather data. This fetches fresh data from the API.

Offline Mode

The app automatically uses cached data when you're offline. You'll see an "Offline Mode" indicator when showing cached data. The app remembers the last time data was fetched, so you can still view weather information even without an internet connection.

## Permissions

The app requires the following permissions:

Required Permissions

Internet permission is required to fetch weather data from the OpenWeatherMap API. Without this, the app cannot function.

Network State permission is used to check network connectivity and provide appropriate error messages when the network is unavailable.

Optional Permissions

Fine Location permission is used to get precise location for location-based weather. This is optional - you can still use the app with city search if you deny this permission.

Coarse Location permission is a fallback if fine location is unavailable. Also optional.

## API Information

This app uses the OpenWeatherMap API for weather data. The free tier includes:

- Rate limit of 60 calls per minute
- Monthly limit of 1,000,000 calls
- Current weather data
- 5-day forecast with 3-hour intervals
- Weather icons
- Basic weather maps

The app uses two main API endpoints:

Current Weather endpoint provides real-time weather data for a given city or location. The 5-Day Forecast endpoint provides weather predictions for the next five days in 3-hour intervals.

API Key Management

The API key is stored in BuildConfig for easy access throughout the app. Never commit your API key to version control. You can update it in the build.gradle.kts file or use local.properties for better security.

## Troubleshooting

Build Errors

If you see "Could not resolve all dependencies", check your internet connection, invalidate caches by going to File menu, selecting Invalidate Caches, then Invalidate and Restart, sync Gradle files again, and ensure you're using the latest Gradle version.

For "Unresolved reference" errors, clean the project by going to Build menu and selecting Clean Project, then rebuild by selecting Rebuild Project, sync Gradle files, and restart Android Studio if needed.

If you see "Compose Compiler version mismatch", ensure the kotlinCompilerExtensionVersion matches your Kotlin version. Check the compatibility matrix on the Android developer website.

Runtime Errors

If you see "Invalid API key", verify your API key is correct in build.gradle.kts, ensure the API key is activated (wait 10-15 minutes after creation), check the API key on your OpenWeatherMap dashboard, and verify it hasn't been revoked.

For "Location permission not granted", go to device Settings, then Apps, find Weather App, go to Permissions, enable Location permission, restart the app, and ensure location services are enabled on your device.

If you see "Unable to resolve host", check your internet connection, verify the device can access the internet, check if OpenWeatherMap API is down on their status page, and remember the app will show cached data if available.

For "City not found" errors, check the city name spelling, try the full city name with country like "London, UK", use English city names, and verify the city exists in the OpenWeatherMap database.

Performance Issues

If the app is slow or laggy, close other apps to free up memory, use a physical device instead of emulator if possible, reduce animation complexity if needed, and check that your device has sufficient RAM.

If weather animations are stuttering, ensure your device meets minimum requirements (API 24+), close background apps, restart the app, and check device performance settings.

Database Issues

For Room database errors, clear app data by going to Settings, then Apps, find Weather App, and select Clear Data. You can also uninstall and reinstall the app, check the database version in WeatherDatabase.kt, and verify type converters are properly configured.

## Testing

Manual Testing Checklist

Test that the app launches without crashing, location permission request works, location-based weather loads correctly, city search works with valid cities, error handling works for invalid cities, 5-day forecast displays correctly, weather animations appear for different conditions, offline mode works when you turn off internet, cached data displays when offline, dark and light theme switches correctly, the app doesn't crash on invalid input, refresh button works, and navigation between screens works properly.

Unit Testing

Run unit tests using the command line:
```
./gradlew test
```

Instrumented Testing

Run instrumented tests on a connected device or emulator:
```
./gradlew connectedAndroidTest
```

## Building for Release

Step 1: Generate Signed APK or AAB

Go to Build menu and select Generate Signed Bundle or APK. Choose Android App Bundle (recommended for Play Store) or APK. Create a new keystore or use an existing one, fill in the keystore information, select release build variant, and click Finish.

Step 2: Configure ProGuard (Optional)

ProGuard rules are already configured in app/proguard-rules.pro for Retrofit, Gson, and Room. You can modify these if needed for your specific use case.

Step 3: Test Release Build

Install the release APK on a device, test all features thoroughly, verify performance is acceptable, and check for any crashes or issues.

## Performance Considerations

The app implements several optimizations:

Room Database provides efficient local caching. Coroutines handle non-blocking asynchronous operations. StateFlow manages state efficiently. Coil optimizes image loading with built-in caching. LazyColumn provides efficient list rendering for large datasets.

Best Practices

Network calls are cached to reduce API usage. Memory is managed properly with lifecycle awareness. Background work uses coroutines for async operations. UI updates use StateFlow for reactive updates.

## Future Enhancements

Planned Features

Weather alerts with push notifications for severe weather conditions. Favorites system to save multiple cities. Weather maps with interactive displays. Hourly forecast with detailed predictions. Weather widgets for home screen. Air quality index information. UV index levels. Historical weather data. Multiple language support. Custom themes for user preferences. Weather sharing via social media. Voice search for cities.

Technical Improvements

Dependency injection using Hilt or Koin. Modularization by splitting into feature modules. CI/CD pipeline for automated testing and deployment. Analytics integration for user behavior. Crash reporting with Crashlytics.

## Code Examples

Fetching Weather Data

In the ViewModel, you can fetch weather data like this:

```kotlin
fun loadWeatherByCity(cityName: String) {
    viewModelScope.launch {
        repository.getCurrentWeather(cityName = cityName).collect { result ->
            result.fold(
                onSuccess = { weather ->
                    _uiState.value = _uiState.value.copy(
                        currentWeather = weather,
                        isLoading = false
                    )
                },
                onFailure = { error ->
                    _uiState.value = _uiState.value.copy(
                        error = error.message,
                        isLoading = false
                    )
                }
            )
        }
    }
}
```

Displaying Weather in Compose

Here's how to display weather information in a Compose screen:

```kotlin
@Composable
fun WeatherContent(weather: WeatherResponse) {
    Column {
        Text(text = weather.name, fontSize = 32.sp)
        Text(text = "${weather.main.temp}°C", fontSize = 72.sp)
        Text(text = weather.weather.first().description)
    }
}
```

## Contributing

Contributions are welcome. If you'd like to contribute:

1. Fork the repository
2. Create a feature branch (git checkout -b feature/AmazingFeature)
3. Commit your changes (git commit -m 'Add some AmazingFeature')
4. Push to the branch (git push origin feature/AmazingFeature)
5. Open a Pull Request

Code Style

Follow Kotlin coding conventions. Use meaningful variable and function names. Add comments for complex logic. Keep functions small and focused. Write unit tests for new features.

## License

This project is created for educational purposes. Feel free to use it as a learning resource or as a starting point for your own projects.

## Acknowledgments

OpenWeatherMap for providing the weather data API. Material Design team for UI components and guidelines. Jetpack Compose team for the modern UI toolkit. Android developer community for inspiration and support.

## Support

If you encounter any issues or have questions:

1. Check the Troubleshooting section above
2. Review SETUP_GUIDE.md for detailed setup instructions
3. Check MANUAL_TASKS.md for manual setup steps
4. Open an issue on the repository if available

## Additional Resources

Jetpack Compose Documentation - Official Compose documentation
OpenWeatherMap API Docs - API documentation and guides
Room Database Guide - Room database tutorials
Retrofit Documentation - Retrofit usage guide
Kotlin Coroutines Guide - Coroutines overview and tutorials

Made with Jetpack Compose and Kotlin

Remember to replace YOUR_API_KEY_HERE with your actual OpenWeatherMap API key before running the app.
