package com.example.app3.ui

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.ViewModelProvider
import com.example.app3.R
import com.example.app3.databinding.ReportScreenBinding
import com.example.app3.viewmodel.MainViewModel
import java.util.Locale

class ReportActivity : AppCompatActivity() {

    private lateinit var binding: ReportScreenBinding
    private lateinit var viewModel: MainViewModel

    override fun onCreate(savedInstanceState: Bundle?) {
        supportActionBar?.hide()
        super.onCreate(savedInstanceState)
        binding = ReportScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)

        viewModel = ViewModelProvider(this).get(MainViewModel::class.java)

        val cityName = intent.getStringExtra("EXTRA_CITY_NAME") ?: ""

        binding.root.findViewById<View>(R.id.button_back)?.setOnClickListener {
            finish()
        }

        setupObservers()

        if (cityName.isNotEmpty()) {
            viewModel.getWeather(cityName)
        }
    }

    private fun setupObservers() {
        viewModel.weatherData.observe(this) { weather ->
            binding.cityName.text = weather.cityName

            val tempAtual = weather.main.temp.toInt()
            val descricao = weather.weather.firstOrNull()?.description ?: ""
            binding.resultWeather.text = "$tempAtual°C, $descricao"

            binding.maxTemp.text = "Temperatura máx: ${weather.main.tempMax.toInt()} °C"
            binding.minTemp.text = "Temperatura mín: ${weather.main.tempMin.toInt()} °C"
            binding.feelsLike.text = "Sensação térmica: ${weather.main.feelsLike.toInt()} °C"
            binding.windSpeed.text = "Velocidade do vento: ${weather.wind.speed} km/h"
            binding.humidity.text = "Umidade do ar: ${weather.main.humidity}%"

            updateWeatherIcon(weather.weather.firstOrNull()?.main ?: "")
        }

    }

    private fun updateWeatherIcon(condition: String) {

        val iconRes = when (condition.lowercase(Locale.ROOT)) {
            "clear" -> R.drawable.sun
            "clouds" -> R.drawable.cloudy
            "rain", "drizzle" -> R.drawable.rain
            "thunderstorm" -> R.drawable.rain
            else -> R.drawable.cloudy
        }

        binding.imageWeather.setImageResource(iconRes)
    }
}