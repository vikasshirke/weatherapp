package com.dtt.weatherapp.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.dtt.weatherapp.BuildConfig
import com.dtt.weatherapp.network.RetrofitClient
import com.dtt.weatherapp.repository.WeatherRepository
import com.dtt.weatherapp.ui.WeatherUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import retrofit2.HttpException
import java.io.IOException

class WeatherViewModel(application: Application) : AndroidViewModel(application) {
    private val repository = WeatherRepository(RetrofitClient.weatherApi)

    private val _uiState = MutableStateFlow<WeatherUiState>(WeatherUiState.Idle)
    val uiState: StateFlow<WeatherUiState> = _uiState

    fun searchCityWeather(city: String) {
        if (city.isBlank()) {
            _uiState.value = WeatherUiState.Error("Enter city name")
            return
        }
        _uiState.value = WeatherUiState.Loading

        viewModelScope.launch {
            try {
                val response = repository.fetchCurrentWeather(city.trim(), BuildConfig.OPENWEATHER_API_KEY)
                if (response.isSuccessful) {
                    val body = response.body()
                    if (body != null) {
                        _uiState.value = WeatherUiState.Success(body)
                    } else {
                        _uiState.value = WeatherUiState.Error("Empty response")
                    }
                } else {
                    // try to provide a friendly message
                    val msg = response.errorBody()?.string()?.take(200) ?: response.message()
                    _uiState.value = WeatherUiState.Error("API error: $msg")
                }
            } catch (e: IOException) {
                _uiState.value = WeatherUiState.Error("Network error: ${e.message ?: "No Internet?"}")
            } catch (e: HttpException) {
                _uiState.value = WeatherUiState.Error("HTTP error: ${e.message ?: e.code()}")
            } catch (e: Exception) {
                _uiState.value = WeatherUiState.Error("Unexpected error: ${e.localizedMessage ?: e.message}")
            }
        }
    }
}
