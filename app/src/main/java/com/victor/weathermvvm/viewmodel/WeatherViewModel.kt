package com.victor.weathermvvm.viewmodel



import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.victor.weathermvvm.data.WeatherRepository
import com.victor.weathermvvm.ui.WeatherUiState
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class WeatherViewModel : ViewModel() {

    private val repository = WeatherRepository()

    private val _uiState =
        MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)

    val uiState: StateFlow<WeatherUiState> = _uiState

    fun loadWeather(city: String) {

        viewModelScope.launch {

            _uiState.value = WeatherUiState.Loading

            try {

                val result = repository.getWeather(city)

                _uiState.value =
                    WeatherUiState.Success(result)

            } catch (e: Exception) {

                _uiState.value =
                    WeatherUiState.Error(
                        e.message ?: "Error desconocido"
                    )
            }
        }
    }
}