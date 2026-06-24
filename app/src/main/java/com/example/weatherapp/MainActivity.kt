package com.example.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.toRoute
import com.example.weatherapp.presentation.CitySearchScreen.CityScreenScreen
import com.example.weatherapp.presentation.WeatherDetailsScreen.WeatherDetailsScreen
import com.example.weatherapp.presentation.destinations.Destinations
import com.example.weatherapp.ui.theme.WeatherAppTheme
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            WeatherAppTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    val navController = rememberNavController()
                    NavHost(
                        navController = navController,
                        startDestination = Destinations.CitySearchScreen) {
                        composable<Destinations.CitySearchScreen>() {
                            CityScreenScreen(onItemClicked = {
                                navController.navigate(Destinations.WeatherDetailsScreen(it))})
                        }
                        composable<Destinations.WeatherDetailsScreen>() { backStackEntry ->
                            val data = backStackEntry.toRoute<Destinations.WeatherDetailsScreen>()
                            WeatherDetailsScreen(data.name)
                        }
                    }
                }
            }
        }
    }
}
