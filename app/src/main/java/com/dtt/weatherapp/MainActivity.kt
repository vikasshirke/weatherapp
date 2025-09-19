package com.dtt.weatherapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import com.dtt.weatherapp.ui.WeatherScreen
import com.dtt.weatherapp.ui.theme.WeatherAppTheme
import com.dtt.weatherapp.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {

    private val vm: WeatherViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            // Use the correct theme you imported
            WeatherAppTheme {
                Surface(
                    modifier = androidx.compose.ui.Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    WeatherScreen(vm)
                }
            }
        }
    }
}
