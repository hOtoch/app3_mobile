package com.example.app3.data.model

import com.google.gson.annotations.SerializedName

data class WeatherResponse(
    @SerializedName("name") val cityName: String,
    @SerializedName("main") val main: MainStats,
    @SerializedName("weather") val weather: List<WeatherDescription>,
    @SerializedName("wind") val wind: Wind,
    @SerializedName("sys") val sys: Sys
)

// Detalhes de temperatura e humidade
data class MainStats(
    @SerializedName("temp") val temp: Float,
    @SerializedName("feels_like") val feelsLike: Float,
    @SerializedName("temp_min") val tempMin: Float,
    @SerializedName("temp_max") val tempMax: Float,
    @SerializedName("humidity") val humidity: Int
)

// Descrição do tempo (céu limpo, chuva, etc) e ícone
data class WeatherDescription(
    @SerializedName("description") val description: String,
    @SerializedName("icon") val icon: String,
    @SerializedName("main") val main: String // Ex: "Rain", "Clear"
)

// Vento
data class Wind(
    @SerializedName("speed") val speed: Float
)

// Sistema (para pegar o país, se quiser)
data class Sys(
    @SerializedName("country") val country: String
)