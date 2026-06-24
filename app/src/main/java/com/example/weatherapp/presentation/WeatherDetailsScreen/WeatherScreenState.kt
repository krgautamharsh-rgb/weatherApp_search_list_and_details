package com.example.weatherapp.presentation.WeatherDetailsScreen

import androidx.compose.runtime.Immutable
import com.example.weatherapp.domain.model.currentCityDetails.Current
import com.example.weatherapp.domain.model.currentCityDetails.CurrentCityDetails
import com.example.weatherapp.domain.model.currentCityDetails.Location
import com.example.weatherapp.util.Result

@Immutable
data class WeatherScreenState(
    val data: Result<CurrentCityDetails>
) {
    companion object {
        fun initial() = WeatherScreenState(
            data = com.example.weatherapp.util.Result.Success(
                CurrentCityDetails(
                    Current(0),
                    Location("",0.0,"",0.0,"","")
                )
            )
        )
    }
}