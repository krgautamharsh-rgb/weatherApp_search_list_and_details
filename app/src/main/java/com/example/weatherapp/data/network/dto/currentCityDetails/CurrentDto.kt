package com.example.weatherapp.data.network.dto.currentCityDetails

import com.google.gson.annotations.SerializedName

data class CurrentDto(
    @field:SerializedName("cloud")
    val cloud: Int?,
)