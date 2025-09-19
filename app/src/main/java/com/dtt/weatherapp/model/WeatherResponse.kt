package com.dtt.weatherapp.model

data class WeatherResponse(
    val name: String?,
    val sys: Sys?,
    val weather: List<Weather> = emptyList(),
    val main: Main?,
    val wind: Wind?
)

data class Sys(val country: String?)
data class Weather(val main: String?, val description: String?, val icon: String?)
data class Main(val temp: Float?, val humidity: Int?)
data class Wind(val speed: Float?)
