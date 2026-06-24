package com.example.weatherapp.presentation.CitySearchScreen

import androidx.compose.runtime.Immutable
import com.example.weatherapp.domain.model.searchResult.SearchResultItem
import com.example.weatherapp.util.Result

@Immutable
data class CitySearchScreenState (
    val searchQuery : String,
    val searchResultsState : Result<List<SearchResultItem>>
){

    companion object {
        fun initialValue() = CitySearchScreenState(
            searchQuery = "",
            searchResultsState = Result.Success(emptyList())
        )
    }
}