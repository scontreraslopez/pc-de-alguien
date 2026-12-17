package net.iessochoa.sergiocontreras.pcdealguien.network

import retrofit2.http.GET
import retrofit2.http.Path

interface PokeApiService {
    // TODO 2: Definir los dos endpoints
    //  1. GET generation/       -> devuelve GenerationListResponse (lista de generaciones)
    //  2. GET generation/{id}/  -> devuelve GenerationResponse (pokemon de esa generación)
    //
    //  - Anotación de Retrofit para el verbo y la ruta: @GET("generation/{id}/")
    //  - @Path("id") para inyectar el parámetro en la ruta (solo en el segundo)
    //  - Deben ser funciones 'suspend' y devolver directamente el DTO
    //    (así se llaman desde una corrutina del ViewModel, sin Call ni callbacks)

    // suspend fun getGenerations...
    // suspend fun getGeneration...
    @GET("generation")
    suspend fun getGenerations(): GenerationListResponse

    @GET("generation/{id}")
    suspend fun getGeneration(@Path("id") id: Int): GenerationResponse

}
