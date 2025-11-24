package com.weatherapp.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import androidx.room.TypeConverters
import com.weatherapp.data.model.WeatherResponse

@Entity(tableName = "weather_cache")
@TypeConverters(Converters::class)
data class WeatherEntity(
    @PrimaryKey val cityName: String,
    val weatherResponse: WeatherResponse,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "forecast_cache")
@TypeConverters(Converters::class)
data class ForecastEntity(
    @PrimaryKey val cityName: String,
    val forecastResponse: com.weatherapp.data.model.ForecastResponse,
    val timestamp: Long = System.currentTimeMillis()
)

