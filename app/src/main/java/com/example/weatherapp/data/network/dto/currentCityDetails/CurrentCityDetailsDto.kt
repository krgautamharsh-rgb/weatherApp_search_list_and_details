package com.example.weatherapp.data.network.dto.currentCityDetails

import com.google.gson.annotations.SerializedName

data class CurrentCityDetailsDto(
    @field:SerializedName("current")
    val current: CurrentDto?,
    @field:SerializedName("location")
    val location: LocationDto?
)