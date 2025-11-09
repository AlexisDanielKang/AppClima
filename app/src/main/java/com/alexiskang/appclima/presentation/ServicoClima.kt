package com.alexiskang.appclima.presentation

import retrofit2.http.GET
import retrofit2.http.Query

interface ServicoClima {
    @GET("data/2.5/weather")
    suspend fun obterClima(
        @Query("q") cidade: String,
        @Query("appid") chaveApi: String,
        @Query("units") unidades: String = "metric",
        @Query("lang") idioma: String = "pt_br"
    ): RespostaClima
}