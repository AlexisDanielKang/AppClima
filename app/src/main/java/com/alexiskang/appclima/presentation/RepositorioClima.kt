package com.alexiskang.appclima.presentation

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

class RepositorioClima {

    private val api = Retrofit.Builder()
        .baseUrl("https://api.openweathermap.org/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ServicoClima::class.java)

    suspend fun buscarClima(cidade: String, chaveApi: String): RespostaClima? {
        return try {
            api.obterClima(cidade, chaveApi)
        } catch (e: Exception) {
            null
        }
    }
}