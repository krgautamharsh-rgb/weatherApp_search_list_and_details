package com.example.weatherapp.data.network.mapper

import com.example.weatherapp.data.network.dto.currentCityDetails.CurrentCityDetailsDto
import com.example.weatherapp.data.network.dto.searchResult.SearchResultItemDto
import com.example.weatherapp.domain.model.currentCityDetails.Current
import com.example.weatherapp.domain.model.currentCityDetails.CurrentCityDetails
import com.example.weatherapp.domain.model.currentCityDetails.Location
import com.example.weatherapp.domain.model.searchResult.SearchResultItem


fun CurrentCityDetailsDto.toCurrentCityDetails() = CurrentCityDetails(
    current = Current(
        cloud = this.current?.cloud ?: 0
    ),
    location = this.location?.run {
        Location(
            country = country ?: "",
            lat = lat ?: 0.0,
            localtime = localtime ?: "",
            lon = lon ?: 0.0,
            name = name ?: "",
            region = region ?: ""
        )
    } ?: Location(
        country = "",
        lat = 0.0,
        localtime = "",
        lon = 0.0,
        name = "",
        region = ""
    )
)


fun SearchResultItemDto.toSearchResultItem() = SearchResultItem(
    country = this.country ?: "",
    id = this.id ?: 0,
    lat = this.lat ?: 0.0,
    lon = this.lon ?: 0.0,
    name = this.name ?: "",
    region = this.region ?: "",
    url = this.url ?: ""
)