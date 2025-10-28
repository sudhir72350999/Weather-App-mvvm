package com.example.myweatherapp

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.myweatherapp.viewmodel.WeatherViewModel

class MainActivity : AppCompatActivity() {

    private lateinit var viewModel: WeatherViewModel
    private lateinit var cityEditText : EditText
    private lateinit var searchBtn : Button
    private lateinit var cityName: TextView
    private lateinit var temp: TextView
    private lateinit var description: TextView
    private lateinit var  humadity : TextView

    private val apiKey = "YourApiKey"
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        cityEditText = findViewById(R.id.cityEditText)
        cityName = findViewById(R.id.cityName)
        searchBtn = findViewById(R.id.searchBtn)
        temp = findViewById(R.id.temp)
        description = findViewById(R.id.description)
        humadity = findViewById(R.id.humadity)


        searchBtn.setOnClickListener {
            val city = cityEditText.text.toString()
            if(city.isNotEmpty()){
                viewModel.fetchWeather(city,apiKey)
            }
        }

        viewModel.weather.observe(this){
            weatherResponse ->
            cityName.text = weatherResponse.name
            temp.text = "${weatherResponse.main.temp}"
            description.text = weatherResponse.weather.description

        }

        viewModel.error.observe(this){
            Toast.makeText(this,"ok", Toast.LENGTH_LONG).show()
        }


    }
}