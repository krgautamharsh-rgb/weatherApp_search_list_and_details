package com.example.weatherapp.domain.repo

import com.example.weatherapp.domain.model.currentCityDetails.CurrentCityDetails
import com.example.weatherapp.domain.model.searchResult.SearchResultItem
import com.example.weatherapp.util.Result

interface WeatherRepository {

    suspend fun getCurrentCityWeather(city: String): Result<CurrentCityDetails>

    suspend fun getCitySearchResults(city: String): Result<List<SearchResultItem>>
}