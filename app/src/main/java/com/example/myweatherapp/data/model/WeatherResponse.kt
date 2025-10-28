package com.example.myweatherapp.data.model

data class WeatherResponse(
    val weather : Weather,
    val main: Main,
    val name : String
)
