package com.victor.weathermvvm.ui

import com.victor.weathermvvm.model.WeatherResponse

sealed class WeatherUiState {

    object Loading : WeatherUiState()

    data class Success(
        val data: WeatherResponse
    ) : WeatherUiState()

    data class Error(
        val message: String
    ) : WeatherUiState()
}