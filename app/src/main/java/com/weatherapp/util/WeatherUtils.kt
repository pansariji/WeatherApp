package com.weatherapp.util

import com.weatherapp.data.model.Weather

object WeatherUtils {
    fun getWeatherIcon(weather: Weather): String {
        return "https://openweathermap.org/img/wn/${weather.icon}@2x.png"
    }

    fun getWeatherAnimation(weatherMain: String): WeatherAnimation {
        return when (weatherMain.lowercase()) {
            "rain", "drizzle", "thunderstorm" -> WeatherAnimation.RAIN
            "snow" -> WeatherAnimation.SNOW
            "clear" -> WeatherAnimation.SUN
            "clouds" -> WeatherAnimation.CLOUDS
            else -> WeatherAnimation.CLEAR
        }
    }

    fun formatTemperature(temp: Double): String {
        return "${temp.toInt()}°C"
    }

    fun formatWindSpeed(speed: Double): String {
        return "${speed.toInt()} km/h"
    }
}

enum class WeatherAnimation {
    RAIN, SNOW, SUN, CLOUDS, CLEAR
}

