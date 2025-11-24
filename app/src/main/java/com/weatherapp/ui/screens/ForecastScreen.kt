package com.weatherapp.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import coil.compose.AsyncImage
import com.weatherapp.data.model.ForecastItem
import com.weatherapp.ui.viewmodel.WeatherViewModel
import com.weatherapp.util.WeatherUtils
import java.text.SimpleDateFormat
import java.util.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ForecastScreen(
    viewModel: WeatherViewModel,
    onBackClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val uiState by viewModel.uiState.collectAsState()
    val forecast = uiState.forecast

    Column(modifier = modifier.fillMaxSize()) {
        TopAppBar(
            title = { Text("5-Day Forecast") },
            navigationIcon = {
                IconButton(onClick = onBackClick) {
                    Icon(Icons.Default.ArrowBack, contentDescription = "Back")
                }
            },
            colors = TopAppBarDefaults.topAppBarColors(
                containerColor = MaterialTheme.colorScheme.primaryContainer
            )
        )

        if (forecast == null) {
            Box(
                modifier = Modifier.fillMaxSize(),
                contentAlignment = Alignment.Center
            ) {
                Text("No forecast data available")
            }
        } else {
            // Group forecast by date
            val groupedForecast = forecast.list.groupBy { forecastItem ->
                SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
                    .format(Date(forecastItem.dt * 1000))
            }

            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                groupedForecast.entries.forEach { entry ->
                    item {
                        ForecastDayHeader(entry.key)
                    }
                    items(entry.value) { item ->
                        ForecastItemCard(item)
                    }
                }
            }
        }
    }
}

@Composable
fun ForecastDayHeader(date: String) {
    Text(
        text = formatDate(date),
        fontSize = 18.sp,
        fontWeight = FontWeight.Bold,
        modifier = Modifier.padding(vertical = 8.dp),
        color = MaterialTheme.colorScheme.primary
    )
}

@Composable
fun ForecastItemCard(item: ForecastItem) {
    val weather = item.weather.firstOrNull()
    val time = SimpleDateFormat("HH:mm", Locale.getDefault())
        .format(Date(item.dt * 1000))

    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = time,
                    fontSize = 16.sp,
                    fontWeight = FontWeight.Bold
                )
                weather?.let {
                    Text(
                        text = it.description.replaceFirstChar { char -> char.uppercaseChar() },
                        fontSize = 14.sp,
                        color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f)
                    )
                }
            }

            weather?.let {
                AsyncImage(
                    model = WeatherUtils.getWeatherIcon(it),
                    contentDescription = it.description,
                    modifier = Modifier.size(50.dp)
                )
            }

            Column(horizontalAlignment = Alignment.End) {
                Text(
                    text = WeatherUtils.formatTemperature(item.main.temp),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "Feels like ${WeatherUtils.formatTemperature(item.main.feelsLike)}",
                    fontSize = 12.sp,
                    color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
                )
            }
        }

        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            ForecastDetail("Humidity", "${item.main.humidity}%")
            ForecastDetail("Wind", WeatherUtils.formatWindSpeed(item.wind.speed))
            ForecastDetail("Pressure", "${item.main.pressure} hPa")
        }
    }
}

@Composable
fun ForecastDetail(label: String, value: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(
            text = value,
            fontSize = 12.sp,
            fontWeight = FontWeight.Medium
        )
        Text(
            text = label,
            fontSize = 10.sp,
            color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.6f)
        )
    }
}

private fun formatDate(dateString: String): String {
    return try {
        val inputFormat = SimpleDateFormat("yyyy-MM-dd", Locale.getDefault())
        val outputFormat = SimpleDateFormat("EEEE, MMMM dd", Locale.getDefault())
        val date = inputFormat.parse(dateString)
        outputFormat.format(date ?: Date())
    } catch (e: Exception) {
        dateString
    }
}

