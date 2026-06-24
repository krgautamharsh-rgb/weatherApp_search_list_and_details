package com.example.weatherapp.data.network.dto.searchResult

import com.google.gson.annotations.SerializedName

data class SearchResultItemDto(
    @field:SerializedName("country")
    val country: String?,
    @field:SerializedName("id")
    val id: Int?,
    @field:SerializedName("lat")
    val lat: Double?,
    @field:SerializedName("lon")
    val lon: Double?,
    @field:SerializedName("name")
    val name: String?,
    @field:SerializedName("region")
    val region: String?,
    @field:SerializedName("url")
    val url: String?
)