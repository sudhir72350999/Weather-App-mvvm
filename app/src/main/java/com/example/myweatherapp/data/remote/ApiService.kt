package com.example.myweatherapp.data.remote

import com.example.myweatherapp.data.model.WeatherResponse
import retrofit2.http.GET
import retrofit2.http.Query

interface ApiService {

    @GET("weather")
    suspend fun getWeather(
        @Query("q")city: String,
        @Query("appid")apiKey: String,
         @Query("units")units: String="metric"
    ): WeatherResponse
}