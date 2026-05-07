package com.victor.weathermvvm.data

import com.victor.weathermvvm.model.WeatherResponse
import com.victor.weathermvvm.network.RetrofitInstance

class WeatherRepository {

    private val apiKey = "2bf753501d3338052c7ba2d20c01bbec"

    suspend fun getWeather(city: String): WeatherResponse {
        return RetrofitInstance.api.getWeather(city, apiKey)
    }
}