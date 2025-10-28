package com.example.myweatherapp.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.myweatherapp.data.model.WeatherResponse
import com.example.myweatherapp.data.repository.WeatherRepository
import kotlinx.coroutines.launch

class WeatherViewModel: ViewModel() {
    private val repository = WeatherRepository()

    private val _weather  = MutableLiveData<WeatherResponse>()
    val weather : LiveData<WeatherResponse> = _weather


    private val _error = MutableLiveData<String>()
    val error : LiveData<String> = _error



    fun fetchWeather(city: String,apiKey: String){
        viewModelScope.launch {
            try {
                val  response = repository.getWeather(city,apiKey)
                _weather.value = response

            }
            catch (e: Exception){
                _error.value = e.message
            }
        }
    }
}