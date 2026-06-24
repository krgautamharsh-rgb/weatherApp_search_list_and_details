package com.example.weatherapp.data.network

import com.example.weatherapp.data.network.dto.currentCityDetails.CurrentCityDetailsDto
import com.example.weatherapp.data.network.dto.searchResult.SearchResultItemDto
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Query


interface ApiInterface {

    @GET("current.json")
    suspend fun getCurrentCityDetails(
        @Query("key") key : String = API_KEY,
        @Query("q") city : String
    ) : Response<CurrentCityDetailsDto>


    @GET("search.json")
    suspend fun searchCities(
        @Query("key") key : String = API_KEY,
        @Query("q") city  : String
    ) : Response<List<SearchResultItemDto>>

    companion object {
        const val API_KEY = "476302893bf4421a8c950000262804"
        const val BASE_URL = "https://api.weatherapi.com/v1/"
    }
}

//https://api.weatherapi.com/v1/search.json?key=476302893bf4421a8c950000262804&q=L