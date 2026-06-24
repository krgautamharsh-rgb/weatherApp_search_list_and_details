package com.example.weatherapp.data.network.dto.currentCityDetails

import com.google.gson.annotations.SerializedName

data class LocationDto(
    @field:SerializedName("country")
    val country: String?,
    @field:SerializedName("lat")
    val lat: Double?,
    @field:SerializedName("localtime")
    val localtime: String?,
    @field:SerializedName("lon")
    val lon: Double?,
    @field:SerializedName("name")
    val name: String?,
    @field:SerializedName("region")
    val region: String?,
)