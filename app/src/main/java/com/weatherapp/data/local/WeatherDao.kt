package com.weatherapp.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query

@Dao
interface WeatherDao {
    @Query("SELECT * FROM weather_cache WHERE cityName = :cityName")
    suspend fun getWeather(cityName: String): WeatherEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWeather(weather: WeatherEntity)

    @Query("DELETE FROM weather_cache WHERE timestamp < :timestamp")
    suspend fun deleteOldCache(timestamp: Long)
}

@Dao
interface ForecastDao {
    @Query("SELECT * FROM forecast_cache WHERE cityName = :cityName")
    suspend fun getForecast(cityName: String): ForecastEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertForecast(forecast: ForecastEntity)

    @Query("DELETE FROM forecast_cache WHERE timestamp < :timestamp")
    suspend fun deleteOldCache(timestamp: Long)
}

