package com.victor.climacompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.victor.weathermvvm.ui.WeatherUiState
import com.victor.weathermvvm.viewmodel.WeatherViewModel

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {

            MaterialTheme {

                WeatherScreen()
            }
        }
    }
}

@Composable
fun WeatherScreen(
    viewModel: WeatherViewModel = viewModel()
) {

    var city by remember {
        mutableStateOf("")
    }

    val uiState by viewModel.uiState.collectAsState()

    val backgroundColor by animateColorAsState(

        targetValue = when (uiState) {

            is WeatherUiState.Success -> {

                val weather =
                    (uiState as WeatherUiState.Success)
                        .data.weather[0].main

                when (weather) {

                    "Rain" -> Color(0xFF1565C0)

                    "Clear" -> Color(0xFFFF9800)

                    else -> Color(0xFF7B1FA2)
                }
            }

            else -> Color(0xFF512DA8)
        },

        label = ""
    )

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    listOf(
                        backgroundColor,
                        Color.Black
                    )
                )
            )
    ) {

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),

            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            Spacer(modifier = Modifier.height(30.dp))

            Text(
                text = "App del Clima",
                fontSize = 30.sp,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )

            Spacer(modifier = Modifier.height(20.dp))

            OutlinedTextField(
                value = city,
                onValueChange = {
                    city = it
                },
                label = {
                    Text("Ciudad")
                },
                singleLine = true
            )

            Spacer(modifier = Modifier.height(10.dp))

            Button(
                onClick = {

                    if (city.isNotEmpty()) {

                        viewModel.loadWeather(city)
                    }
                }
            ) {

                Icon(
                    Icons.Default.Search,
                    contentDescription = null
                )

                Spacer(modifier = Modifier.width(8.dp))

                Text("Buscar")
            }

            Spacer(modifier = Modifier.height(30.dp))

            when (uiState) {

                is WeatherUiState.Loading -> {

                    CircularProgressIndicator(
                        color = Color.White
                    )
                }

                is WeatherUiState.Success -> {

                    val data =
                        (uiState as WeatherUiState.Success).data

                    Card(
                        shape = RoundedCornerShape(20.dp)
                    ) {

                        Column(
                            modifier = Modifier
                                .padding(20.dp),

                            horizontalAlignment =
                                Alignment.CenterHorizontally
                        ) {

                            Text(
                                text = data.name,
                                fontSize = 28.sp,
                                fontWeight = FontWeight.Bold
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            Text(
                                text = "${data.main.temp}°C",
                                fontSize = 50.sp
                            )

                            Text(
                                text = data.weather[0].description
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            AssistChip(
                                onClick = {},
                                label = {
                                    Text(
                                        "Humedad: ${data.main.humidity}%"
                                    )
                                }
                            )

                            Spacer(
                                modifier = Modifier.height(10.dp)
                            )

                            AssistChip(
                                onClick = {},
                                label = {
                                    Text(
                                        "Viento: ${data.wind.speed} m/s"
                                    )
                                }
                            )
                        }
                    }
                }

                is WeatherUiState.Error -> {

                    Text(
                        text = (uiState as WeatherUiState.Error).message,
                        color = Color.Red
                    )
                }
            }
        }
    }
}