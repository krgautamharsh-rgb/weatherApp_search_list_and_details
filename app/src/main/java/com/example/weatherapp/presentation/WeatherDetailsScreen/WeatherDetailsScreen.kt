package com.example.weatherapp.presentation.WeatherDetailsScreen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weatherapp.domain.model.currentCityDetails.Current
import com.example.weatherapp.domain.model.currentCityDetails.CurrentCityDetails
import com.example.weatherapp.domain.model.currentCityDetails.Location
import com.example.weatherapp.util.Result

@Composable
fun WeatherDetailsScreen(cityName : String,modifier: Modifier = Modifier) {

    val viewModel = hiltViewModel<WeatherDetailsViewModel>()
    val state by viewModel.weatherDetailScreenState.collectAsStateWithLifecycle()

    LaunchedEffect(cityName) {
        viewModel.onEvent(WeatherDetailsAction.GetWeatherDetails(cityName))
    }

    WeatherDetailsComposable(state,viewModel::onEvent)

}


@Composable
fun WeatherDetailsComposable(state : WeatherScreenState, onEvent : (WeatherDetailsAction) -> Unit, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        when(val it = state.data){
            is Result.Error -> Text(it.message)
            Result.Loading -> CircularProgressIndicator()
            is Result.Success<*> -> {
                val data = it.data as? CurrentCityDetails
                data?.let{
                    Card(
                        modifier = modifier
                            .padding(10.dp)
                            .fillMaxWidth()
                    ) {
                        Text(it.location.name, fontSize = 50.sp,modifier = Modifier.padding(10.dp))
                        Text(it.location.region, fontSize = 40.sp,modifier = Modifier.padding(8.dp))
                        Text(it.location.country, fontSize = 30.sp,modifier = Modifier.padding(6.dp))
                        Text("${it.location.lat}, ${it.location.lon}", fontSize = 20.sp,modifier = Modifier.padding(10.dp))
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun prevWeatherDetailsComposablefun() {
    WeatherDetailsComposable(
        WeatherScreenState(
            data = Result.Success(
                CurrentCityDetails(
                    Current(0),
                    Location("sdfa",0.0,"af",0.0,"dsfaf","adfasf")
                )
            )
        ),
        {}
    )
}