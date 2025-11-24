    package com.weatherapp.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.weatherapp.data.local.WeatherDatabase
import com.weatherapp.data.model.ForecastResponse
import com.weatherapp.data.model.WeatherResponse
import com.weatherapp.data.repository.WeatherRepository
import com.weatherapp.util.LocationHelper
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

data class WeatherUiState(
    val currentWeather: WeatherResponse? = null,
    val forecast: ForecastResponse? = null,
    val isLoading: Boolean = false,
    val error: String? = null,
    val isOffline: Boolean = false
)

class WeatherViewModel(application: Application) : AndroidViewModel(application) {
    private val database = WeatherDatabase.getDatabase(application)
    private val repository = WeatherRepository(
        database.weatherDao(),
        database.forecastDao()
    )
    private val locationHelper = LocationHelper(application)

    private val _uiState = MutableStateFlow(WeatherUiState())
    val uiState: StateFlow<WeatherUiState> = _uiState.asStateFlow()

    fun loadWeatherByCity(cityName: String) {
        viewModelScope.launch {
            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            repository.getCurrentWeather(cityName = cityName).collect { result ->
                result.fold(
                    onSuccess = { weather ->
                        _uiState.value = _uiState.value.copy(
                            currentWeather = weather,
                            isLoading = false,
                            error = null,
                            isOffline = false
                        )
                        loadForecast(cityName = cityName)
                    },
                    onFailure = { error ->
                        _uiState.value = _uiState.value.copy(
                            isLoading = false,
                            error = error.message ?: "Failed to load weather",
                            isOffline = error.message?.contains("Unable to resolve host") == true
                        )
                    }
                )
            }
        }
    }

    fun loadWeatherByLocation() {
        viewModelScope.launch {
            if (!locationHelper.hasLocationPermission()) {
                _uiState.value = _uiState.value.copy(
                    error = "Location permission not granted"
                )
                return@launch
            }

            _uiState.value = _uiState.value.copy(isLoading = true, error = null)
            val location = locationHelper.getCurrentLocation()
            if (location != null) {
                repository.getCurrentWeather(
                    lat = location.latitude,
                    lon = location.longitude
                ).collect { result ->
                    result.fold(
                        onSuccess = { weather ->
                            _uiState.value = _uiState.value.copy(
                                currentWeather = weather,
                                isLoading = false,
                                error = null,
                                isOffline = false
                            )
                            loadForecast(lat = location.latitude, lon = location.longitude)
                        },
                        onFailure = { error ->
                            _uiState.value = _uiState.value.copy(
                                isLoading = false,
                                error = error.message ?: "Failed to load weather",
                                isOffline = error.message?.contains("Unable to resolve host") == true
                            )
                        }
                    )
                }
            } else {
                _uiState.value = _uiState.value.copy(
                    isLoading = false,
                    error = "Unable to get location"
                )
            }
        }
    }

    private fun loadForecast(cityName: String? = null, lat: Double? = null, lon: Double? = null) {
        viewModelScope.launch {
            repository.getForecast(cityName = cityName, lat = lat, lon = lon).collect { result ->
                result.fold(
                    onSuccess = { forecast ->
                        _uiState.value = _uiState.value.copy(forecast = forecast)
                    },
                    onFailure = {
                        // Forecast failure is not critical, just log it
                    }
                )
            }
        }
    }

    fun clearError() {
        _uiState.value = _uiState.value.copy(error = null)
    }
}

