package com.example.weatherapp.domain.model.currentCityDetails

data class Location(
    val country: String,
    val lat: Double,
    val localtime: String,
    val lon: Double,
    val name: String,
    val region: String,
)