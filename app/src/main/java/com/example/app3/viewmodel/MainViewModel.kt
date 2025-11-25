package com.example.app3.viewmodel

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import com.example.app3.data.api.RetrofitClient
import com.example.app3.data.model.WeatherResponse
import com.example.app3.data.api.WeatherService
import retrofit2.Call
import retrofit2.Callback
import retrofit2.Response


class MainViewModel : ViewModel(){

    private val _weatherData = MutableLiveData<WeatherResponse>()
    val weatherData : LiveData<WeatherResponse> = _weatherData

    private val _errorMessage = MutableLiveData<String>()
    val errorMessage: LiveData<String> = _errorMessage

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading: LiveData<Boolean> = _isLoading

    fun getWeather(cityName: String) {
        val service = RetrofitClient.createService(WeatherService::class.java)

        val call = service.getWeather(cityName, "52cfd82c48bf5d726ca8512bd40fb314")

        call.enqueue(object : Callback<WeatherResponse> {
            override fun onResponse(call: Call<WeatherResponse>, response: Response<WeatherResponse>) {
                _isLoading.value = false
                if (response.isSuccessful) {
                    _weatherData.value = response.body()
                }else{
                    _errorMessage.value = "Erro: ${response.code()}"
                }
            }

            override fun onFailure(call: Call<WeatherResponse>, t: Throwable) {
                _isLoading.value = false
                _errorMessage.value = "Falha na rede: ${t.message}"
            }
        })

    }


}