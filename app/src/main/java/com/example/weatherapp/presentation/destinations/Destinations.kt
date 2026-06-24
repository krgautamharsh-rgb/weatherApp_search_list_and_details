package com.example.weatherapp.presentation.destinations

import kotlinx.serialization.Serializable

sealed class Destinations {

    @Serializable
    object CitySearchScreen  : Destinations()

    @Serializable
    data class WeatherDetailsScreen(val name : String) : Destinations()
}