package com.weatherapp.data.local

import androidx.room.TypeConverter
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken
import com.weatherapp.data.model.ForecastResponse
import com.weatherapp.data.model.WeatherResponse

class Converters {
    private val gson = Gson()

    @TypeConverter
    fun fromWeatherResponse(weatherResponse: WeatherResponse?): String? {
        return weatherResponse?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toWeatherResponse(weatherResponseString: String?): WeatherResponse? {
        return weatherResponseString?.let {
            gson.fromJson(it, WeatherResponse::class.java)
        }
    }

    @TypeConverter
    fun fromForecastResponse(forecastResponse: ForecastResponse?): String? {
        return forecastResponse?.let { gson.toJson(it) }
    }

    @TypeConverter
    fun toForecastResponse(forecastResponseString: String?): ForecastResponse? {
        return forecastResponseString?.let {
            gson.fromJson(it, ForecastResponse::class.java)
        }
    }
}

