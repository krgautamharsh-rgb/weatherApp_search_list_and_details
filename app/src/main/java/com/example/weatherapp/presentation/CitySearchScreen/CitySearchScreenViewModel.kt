package com.example.weatherapp.presentation.CitySearchScreen

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.weatherapp.data.repo.WeatherRepositoryImpl
import com.example.weatherapp.domain.repo.WeatherRepository
import com.example.weatherapp.util.Result
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.launchIn
import kotlinx.coroutines.flow.onEach
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import javax.inject.Inject


@HiltViewModel
class CitySearchScreenViewModel @Inject constructor(private val repository: WeatherRepository) : ViewModel(){

    private val _searchScreenState = MutableStateFlow<CitySearchScreenState>(CitySearchScreenState.initialValue())
    val searchScreenState = _searchScreenState.asStateFlow()

    private val _searchQuery = MutableStateFlow("")

    init {
        _searchQuery.debounce(300).distinctUntilChanged().onEach {
            if(it.isNotEmpty()){
                getCities(it)
            }
        }.launchIn(viewModelScope)
    }


    fun getCities(city: String) {
        viewModelScope.launch {
            _searchScreenState.update {
                it.copy(
                    searchQuery = city,
                    searchResultsState = Result.Loading
                )
            }
            val list = repository.getCitySearchResults(city)
            _searchScreenState.update {
                it.copy(
                    searchQuery = city,
                    searchResultsState = list
                )
            }
        }
    }

    fun onEvent(citySearchScreenActions: CitySearchScreenActions) {
        when(citySearchScreenActions){
            is CitySearchScreenActions.onSearchQueryChange -> {
                _searchQuery.value = citySearchScreenActions.query
                _searchScreenState.update { it.copy(searchQuery = citySearchScreenActions.query) }
            }
            else -> {}
        }
    }



}