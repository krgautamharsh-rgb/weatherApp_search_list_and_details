package com.example.weatherapp.presentation.WeatherDetailsScreen

sealed class WeatherDetailsAction {
    data class GetWeatherDetails(val city: String) : WeatherDetailsAction()
}