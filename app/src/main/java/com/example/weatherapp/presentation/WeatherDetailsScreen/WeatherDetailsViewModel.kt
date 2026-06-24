package com.example.weatherapp.presentation.WeatherDetailsScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.domain.repo.WeatherRepository
import com.example.weatherapp.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class WeatherDetailsViewModel @Inject constructor(
    private val repo: WeatherRepository
) : ViewModel() {

    private val _weatherDetailScreenState =
        MutableStateFlow<WeatherScreenState>(WeatherScreenState.initial())
    val weatherDetailScreenState = _weatherDetailScreenState.asStateFlow()

    fun fetchCityWeatherDetails(city: String) {
        viewModelScope.launch {
            _weatherDetailScreenState.update {
                it.copy(
                    data = Result.Loading
                )
            }
            val details = repo.getCurrentCityWeather(city)
            _weatherDetailScreenState.update {
                it.copy(
                    data = details
                )
            }
        }
    }

    fun onEvent(weatherDetailsAction: WeatherDetailsAction) {
        when (weatherDetailsAction) {
            is WeatherDetailsAction.GetWeatherDetails -> {
                fetchCityWeatherDetails(weatherDetailsAction.city)
            }
        }
    }
}