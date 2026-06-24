package com.example.weatherapp.presentation.CitySearchScreen

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Card
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.weatherapp.domain.model.searchResult.SearchResultItem
import com.example.weatherapp.util.Result
import kotlin.String

@Composable
fun CityScreenScreen(modifier: Modifier = Modifier, onItemClicked :( city : String) -> Unit) {
    val viewModel = hiltViewModel<CitySearchScreenViewModel>()

    val searchResultState by viewModel.searchScreenState.collectAsStateWithLifecycle()

    CityScreenComponent(searchResultState,viewModel::onEvent,onItemClicked)

}


@Composable
fun CityScreenComponent(state: CitySearchScreenState, onEvent : (CitySearchScreenActions) -> Unit,onItemClicked :( city : String) -> Unit) {

    Column(
        modifier = Modifier
            .fillMaxSize()
            .systemBarsPadding(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top
    ) {
        OutlinedTextField(
            value = state.searchQuery,
            onValueChange = { onEvent(CitySearchScreenActions.onSearchQueryChange(it)) },
            modifier = Modifier
                .fillMaxWidth()
                .padding(10.dp)
        )
       when(val it = state.searchResultsState){
           is Result.Error -> Text(it.message)
           Result.Loading -> CircularProgressIndicator()
           is Result.Success -> {
               val data = it.data
               data.let {
                   LazyColumn(
                       modifier = Modifier.weight(1f)
                   ) {
                       items(
                           count = data.size
                       ) { item->
                           val data = data[item]
                            CityListItem(data,modifier = Modifier.clickable(
                                onClick = { onItemClicked(data.name) }
                            ))
                       }
                   }
               }
           }
       }
    }

}

@Composable
fun CityListItem(searchResultItem: SearchResultItem, modifier: Modifier = Modifier) {
    Card(
        modifier = modifier
            .padding(10.dp)
            .fillMaxWidth()
    ) {
        Text(searchResultItem.name, fontSize = 50.sp,modifier = Modifier.padding(10.dp))
    }
}

@Preview(showBackground = true)
@Composable
private fun prevCitySearchScreenState() {
    CityScreenComponent(
        CitySearchScreenState(
            "", Result.Success(
                listOf(
                    SearchResultItem(
                        country = "afad",
                        id = 0,
                        lat = 0.0,
                        lon = 0.0,
                        name = "asdfa",
                        region = "afaf",
                        url = "afaffa"
                    ),
                    SearchResultItem(
                        country = "afad",
                        id = 0,
                        lat = 0.0,
                        lon = 0.0,
                        name = "asdfa",
                        region = "afaf",
                        url = "afaffa"
                    ),
                    SearchResultItem(
                        country = "afad",
                        id = 0,
                        lat = 0.0,
                        lon = 0.0,
                        name = "asdfa",
                        region = "afaf",
                        url = "afaffa"
                    )
                )
            ),

        ),{},{}
    )
}
