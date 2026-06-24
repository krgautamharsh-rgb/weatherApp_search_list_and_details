package com.example.weatherapp.data.repo

import com.example.weatherapp.data.network.ApiInterface
import com.example.weatherapp.data.network.mapper.toCurrentCityDetails
import com.example.weatherapp.data.network.mapper.toSearchResultItem
import com.example.weatherapp.domain.model.currentCityDetails.CurrentCityDetails
import com.example.weatherapp.domain.model.searchResult.SearchResultItem
import com.example.weatherapp.domain.repo.WeatherRepository
import com.example.weatherapp.util.Result
import javax.inject.Inject

class WeatherRepositoryImpl @Inject constructor(private val api: ApiInterface) : WeatherRepository {

    override suspend fun getCurrentCityWeather(city: String): Result<CurrentCityDetails> {
        return try {
            val response = api.getCurrentCityDetails(city = city)
            if (response.isSuccessful) {
                response.body()?.let{
                    Result.Success(it.toCurrentCityDetails())
                } ?: Result.Error("No result found")
            } else {
                Result.Error(response.message())
            }
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown Error")
        }
    }

    override suspend fun getCitySearchResults(city: String): Result<List<SearchResultItem>> {
        return try {
            val response = api.searchCities(city = city)
            if (response.isSuccessful) {
                Result.Success(response.body()?.map { it.toSearchResultItem() } ?: emptyList())
            } else Result.Error(response.message())
        } catch (e: Exception) {
            Result.Error(e.message ?: "Unknown Error")
        }

    }

}