package com.dtt.weatherapp.ui

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.dtt.weatherapp.R
import com.dtt.weatherapp.model.WeatherResponse
import com.dtt.weatherapp.viewmodel.WeatherViewModel
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.ui.text.input.ImeAction

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun WeatherScreen(vm: WeatherViewModel) {
    val state by vm.uiState.collectAsStateWithLifecycle()
    var city by remember { mutableStateOf("") }

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {

        OutlinedTextField(
            value = city,
            onValueChange = { city = it },
            modifier = Modifier.fillMaxWidth(),
            label = { Text("City name") },
            singleLine = true,
            trailingIcon = {
                IconButton(onClick = { vm.searchCityWeather(city) }) {
                    Icon(imageVector = Icons.Default.Search, contentDescription = "Search")
                }
            },
            keyboardOptions = KeyboardOptions.Default.copy(
                imeAction = ImeAction.Search
            ),
            keyboardActions = KeyboardActions(
                onSearch = { vm.searchCityWeather(city) }
            ),
            shape = RoundedCornerShape(8.dp)
        )

        Spacer(modifier = Modifier.height(16.dp))

        when (state) {
            is WeatherUiState.Idle -> {
                InfoPlaceholder()
            }
            is WeatherUiState.Loading -> {
                Box(Modifier.fillMaxWidth(), contentAlignment = Alignment.Center) {
                    CircularProgressIndicator()
                }
            }
            is WeatherUiState.Error -> {
                val msg = (state as WeatherUiState.Error).message
                Text(text = msg, color = MaterialTheme.colorScheme.error)
            }
            is WeatherUiState.Success -> {
                val data = (state as WeatherUiState.Success).data
                WeatherCard(data)
            }
        }
    }
}

@Composable
fun InfoPlaceholder() {
    Column(modifier = Modifier.fillMaxWidth(), horizontalAlignment = Alignment.CenterHorizontally) {
        // you can replace with an image
        Image(
            painter = painterResource(id = R.drawable.weather_icon),
            contentDescription = null,
            modifier = Modifier.size(120.dp)
        )
        Spacer(modifier = Modifier.height(12.dp))
        Text("Search weather by city name", style = MaterialTheme.typography.bodyLarge)
    }
}

@Composable
fun WeatherCard(data: WeatherResponse) {
    Card(modifier = Modifier.fillMaxWidth(), shape = RoundedCornerShape(12.dp), elevation = CardDefaults.cardElevation(6.dp)) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text(text = "${data.name ?: "Unknown"}, ${data.sys?.country ?: ""}", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(8.dp))
            Text(text = data.weather.getOrNull(0)?.description ?: "-", style = MaterialTheme.typography.bodyMedium)
            Spacer(modifier = Modifier.height(12.dp))
            Text(text = "Temperature: ${data.main?.temp?.toString() ?: "-"} °C", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Humidity: ${data.main?.humidity ?: "-"}%", style = MaterialTheme.typography.bodyLarge)
            Text(text = "Wind speed: ${data.wind?.speed ?: "-"} m/s", style = MaterialTheme.typography.bodyLarge)
        }
    }
}
