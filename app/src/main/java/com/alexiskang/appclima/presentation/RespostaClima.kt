package com.alexiskang.appclima.presentation

data class RespostaClima(
    val name: String,
    val main: Principal,
    val weather: List<Clima>
)

data class Principal(
    val temp: Float,
    val humidity: Int
)

data class Clima(
    val description: String,
    val icon: String
)