package com.example.myweatherapp.data.repository

import com.example.myweatherapp.data.model.WeatherResponse
import com.example.myweatherapp.data.remote.RetrofitInstance

class WeatherRepository {
    suspend fun getWeather(city: String,apiKey: String): WeatherResponse{
        return RetrofitInstance.api.getWeather(city,apiKey)
//        return RetrofitInstance.api.getWeather(city,apiKey,"oktest")
    }
}