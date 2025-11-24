package com.weatherapp.data.repository

import com.weatherapp.data.local.ForecastDao
import com.weatherapp.data.local.ForecastEntity
import com.weatherapp.data.local.WeatherDao
import com.weatherapp.data.local.WeatherEntity
import com.weatherapp.data.model.ForecastResponse
import com.weatherapp.data.model.WeatherResponse
import com.weatherapp.data.remote.RetrofitClient
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import java.io.IOException

class WeatherRepository(
    private val weatherDao: WeatherDao,
    private val forecastDao: ForecastDao
) {
    private val apiService = RetrofitClient.weatherApiService

    fun getCurrentWeather(
        cityName: String? = null,
        lat: Double? = null,
        lon: Double? = null
    ): Flow<Result<WeatherResponse>> = flow {
        try {
            val response = apiService.getCurrentWeather(cityName, lat, lon)
            if (response.isSuccessful && response.body() != null) {
                val weatherResponse = response.body()!!
                // Cache the response
                val cacheKey = cityName ?: "${lat}_${lon}"
                weatherDao.insertWeather(
                    WeatherEntity(
                        cityName = cacheKey,
                        weatherResponse = weatherResponse
                    )
                )
                emit(Result.success(weatherResponse))
            } else {
                // Try to get from cache
                val cacheKey = cityName ?: "${lat}_${lon}"
                val cached = weatherDao.getWeather(cacheKey)
                if (cached != null) {
                    emit(Result.success(cached.weatherResponse))
                } else {
                    emit(Result.failure(Exception("Failed to fetch weather: ${response.message()}")))
                }
            }
        } catch (e: IOException) {
            // Network error - try cache
            val cacheKey = cityName ?: "${lat}_${lon}"
            val cached = weatherDao.getWeather(cacheKey)
            if (cached != null) {
                emit(Result.success(cached.weatherResponse))
            } else {
                emit(Result.failure(e))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    fun getForecast(
        cityName: String? = null,
        lat: Double? = null,
        lon: Double? = null
    ): Flow<Result<ForecastResponse>> = flow {
        try {
            val response = apiService.getForecast(cityName, lat, lon)
            if (response.isSuccessful && response.body() != null) {
                val forecastResponse = response.body()!!
                // Cache the response
                val cacheKey = cityName ?: "${lat}_${lon}"
                forecastDao.insertForecast(
                    ForecastEntity(
                        cityName = cacheKey,
                        forecastResponse = forecastResponse
                    )
                )
                emit(Result.success(forecastResponse))
            } else {
                // Try to get from cache
                val cacheKey = cityName ?: "${lat}_${lon}"
                val cached = forecastDao.getForecast(cacheKey)
                if (cached != null) {
                    emit(Result.success(cached.forecastResponse))
                } else {
                    emit(Result.failure(Exception("Failed to fetch forecast: ${response.message()}")))
                }
            }
        } catch (e: IOException) {
            // Network error - try cache
            val cacheKey = cityName ?: "${lat}_${lon}"
            val cached = forecastDao.getForecast(cacheKey)
            if (cached != null) {
                emit(Result.success(cached.forecastResponse))
            } else {
                emit(Result.failure(e))
            }
        } catch (e: Exception) {
            emit(Result.failure(e))
        }
    }

    suspend fun getCachedWeather(cityName: String): WeatherResponse? {
        return weatherDao.getWeather(cityName)?.weatherResponse
    }

    suspend fun getCachedForecast(cityName: String): ForecastResponse? {
        return forecastDao.getForecast(cityName)?.forecastResponse
    }
}

