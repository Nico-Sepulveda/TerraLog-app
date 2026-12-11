package com.example.terralog.datos

import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import retrofit2.http.GET
import retrofit2.http.Query

class ClimaActual(val temperature_2m: Double, val relative_humidity_2m: Double)

class RespuestaClima(val current: ClimaActual)

interface ApiClima {
    @GET("v1/forecast")
    suspend fun actual(
        @Query("latitude") latitud: Double,
        @Query("longitude") longitud: Double,
        @Query("current") campos: String = "temperature_2m,relative_humidity_2m"
    ): RespuestaClima
}

object Clima {
    private val api: ApiClima = Retrofit.Builder()
        .baseUrl("https://api.open-meteo.com/")
        .addConverterFactory(GsonConverterFactory.create())
        .build()
        .create(ApiClima::class.java)

    suspend fun obtener(): ClimaActual? = try {
        api.actual(-33.45, -70.67).current
    } catch (e: Exception) {
        null
    }
}