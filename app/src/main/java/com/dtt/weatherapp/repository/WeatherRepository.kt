package com.dtt.weatherapp.repository

import com.dtt.weatherapp.api.WeatherApi
import com.dtt.weatherapp.model.WeatherResponse
import retrofit2.Response

class WeatherRepository(private val api: WeatherApi) {
    suspend fun fetchCurrentWeather(city: String, apiKey: String): Response<WeatherResponse> {
        return api.getCurrentWeather(city, apiKey)
    }
}
