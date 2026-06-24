package com.example.weatherapp.presentation.CitySearchScreen

sealed interface CitySearchScreenActions {

    data class onSearchQueryChange(val query : String) : CitySearchScreenActions
    data class onItemClicked(val name : String) : CitySearchScreenActions
}