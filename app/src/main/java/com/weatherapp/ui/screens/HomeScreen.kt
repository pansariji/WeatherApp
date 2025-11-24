package com.weatherapp.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.CalendarToday
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.weatherapp.data.model.WeatherResponse
import com.weatherapp.ui.components.WeatherAnimationBackground
import com.weatherapp.ui.viewmodel.WeatherViewModel
import com.weatherapp.util.WeatherUtils

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(
    viewModel: WeatherViewModel,
    onSearchClick: () -> Unit,
    onForecastClick: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val weather = uiState.currentWeather

    Box(modifier = modifier.fillMaxSize()) {
        // Weather Animation Background
        weather?.let {
            val animationType = WeatherUtils.getWeatherAnimation(it.weather.firstOrNull()?.main ?: "")
            WeatherAnimationBackground(
                animationType = animationType,
                modifier = Modifier.fillMaxSize()
            )
        }

        // Gradient Overlay
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    Brush.verticalGradient(
                        colors = listOf(
                            Color.Black.copy(alpha = 0.3f),
                            Color.Transparent,
                            Color.Black.copy(alpha = 0.5f)
                        )
                    )
                )
        )

        // Content
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            // Top Bar
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(top = 16.dp),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                IconButton(onClick = onSearchClick) {
                    Icon(
                        imageVector = Icons.Default.Search,
                        contentDescription = "Search",
                        tint = Color.White
                    )
                }
                IconButton(onClick = { viewModel.loadWeatherByLocation() }) {
                    Icon(
                        imageVector = Icons.Default.LocationOn,
                        contentDescription = "Use Location",
                        tint = Color.White
                    )
                }
                IconButton(onClick = {
                    weather?.let {
                        viewModel.loadWeatherByCity(it.name)
                    }
                }) {
                    Icon(
                        imageVector = Icons.Default.Refresh,
                        contentDescription = "Refresh",
                        tint = Color.White
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Weather Content
            if (uiState.isLoading) {
                CircularProgressIndicator(color = Color.White)
            } else if (uiState.error != null) {
                ErrorCard(
                    error = uiState.error!!,
                    isOffline = uiState.isOffline,
                    onDismiss = { viewModel.clearError() }
                )
            } else if (weather != null) {
                WeatherContent(
                    weather = weather,
                    isOffline = uiState.isOffline,
                    onForecastClick = onForecastClick
                )
            } else {
                EmptyState(onLocationClick = { viewModel.loadWeatherByLocation() })
            }

            Spacer(modifier = Modifier.weight(1f))
        }
    }
}

@Composable
fun WeatherContent(
    weather: WeatherResponse,
    isOffline: Boolean,
    onForecastClick: () -> Unit = {}
) {
    val weatherInfo = weather.weather.firstOrNull()
    val main = weather.main

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(16.dp)
    ) {
        // City Name
        Text(
            text = weather.name,
            fontSize = 32.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        if (isOffline) {
            Text(
                text = "Offline Mode",
                fontSize = 12.sp,
                color = Color.White.copy(alpha = 0.7f),
                modifier = Modifier.padding(top = 4.dp)
            )
        }

        Spacer(modifier = Modifier.height(16.dp))

        // Weather Icon
        weatherInfo?.let {
            AsyncImage(
                model = WeatherUtils.getWeatherIcon(it),
                contentDescription = it.description,
                modifier = Modifier.size(120.dp)
            )
        }

        // Temperature
        Text(
            text = WeatherUtils.formatTemperature(main.temp),
            fontSize = 72.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )

        // Description
        weatherInfo?.let {
            Text(
                text = it.description.replaceFirstChar { char -> char.uppercaseChar() },
                fontSize = 20.sp,
                color = Color.White.copy(alpha = 0.9f),
                modifier = Modifier.padding(top = 8.dp)
            )
        }

        Spacer(modifier = Modifier.height(32.dp))

        // Weather Details Card
        WeatherDetailsCard(
            feelsLike = main.feelsLike,
            humidity = main.humidity,
            windSpeed = weather.wind.speed,
            pressure = main.pressure
        )

        Spacer(modifier = Modifier.height(16.dp))

        // Forecast Button
        Button(
            onClick = onForecastClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White.copy(alpha = 0.3f),
                contentColor = Color.White
            ),
            modifier = Modifier.fillMaxWidth()
        ) {
            Icon(
                imageVector = Icons.Default.CalendarToday,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text("View 5-Day Forecast")
        }
    }
}

@Composable
fun WeatherDetailsCard(
    feelsLike: Double,
    humidity: Int,
    windSpeed: Double,
    pressure: Int
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(24.dp),
        colors = CardDefaults.cardColors(
            containerColor = Color.White.copy(alpha = 0.2f)
        )
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            WeatherDetailItem("Feels Like", WeatherUtils.formatTemperature(feelsLike))
            WeatherDetailItem("Humidity", "$humidity%")
            WeatherDetailItem("Wind", WeatherUtils.formatWindSpeed(windSpeed))
            WeatherDetailItem("Pressure", "$pressure hPa")
        }
    }
}

@Composable
fun WeatherDetailItem(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 16.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Text(
            text = label,
            fontSize = 12.sp,
            color = Color.White.copy(alpha = 0.7f),
            modifier = Modifier.padding(top = 4.dp)
        )
    }
}

@Composable
fun ErrorCard(error: String, isOffline: Boolean, onDismiss: () -> Unit) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.errorContainer
        )
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = if (isOffline) "No Internet Connection" else "Error",
                fontSize = 18.sp,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = if (isOffline) "Showing cached data" else error,
                fontSize = 14.sp,
                color = MaterialTheme.colorScheme.onErrorContainer
            )
            Spacer(modifier = Modifier.height(8.dp))
            TextButton(onClick = onDismiss) {
                Text("Dismiss")
            }
        }
    }
}

@Composable
fun EmptyState(onLocationClick: () -> Unit) {
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = Modifier.padding(32.dp)
    ) {
        Text(
            text = "Welcome to Weather App",
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = Color.White
        )
        Spacer(modifier = Modifier.height(16.dp))
        Text(
            text = "Search for a city or use your location to get started",
            fontSize = 16.sp,
            color = Color.White.copy(alpha = 0.8f),
            modifier = Modifier.padding(horizontal = 16.dp)
        )
        Spacer(modifier = Modifier.height(24.dp))
        Button(
            onClick = onLocationClick,
            colors = ButtonDefaults.buttonColors(
                containerColor = Color.White,
                contentColor = Color.Black
            )
        ) {
            Icon(
                imageVector = Icons.Default.LocationOn,
                contentDescription = null,
                modifier = Modifier.padding(end = 8.dp)
            )
            Text("Use My Location")
        }
    }
}

