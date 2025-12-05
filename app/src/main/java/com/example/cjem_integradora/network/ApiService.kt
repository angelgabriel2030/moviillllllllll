package com.example.cjem_integradora.network

import com.example.cjem_integradora.data.*
import retrofit2.Response
import retrofit2.http.*

interface ApiService {
    @POST("login")
    suspend fun login(@Body request: LoginRequest): Response<LoginResponse>

    @GET("usuarios")
    suspend fun getUsuarios(): Response<List<Usuario>>

    @POST("usuarios")
    suspend fun registrarUsuario(@Body usuario: UsuarioRegistro): Response<UsuarioResponse>

    @GET("usuarios/{id}")
    suspend fun getUsuarioPorId(@Path("id") id: Int): Response<Usuario>

    @PUT("usuarios/{id}")
    suspend fun updateUsuario(
        @Path("id") id: Int,
        @Body usuario: Usuario
    ): Response<Usuario>

    @DELETE("usuarios/{id}")
    suspend fun deleteUsuario(@Path("id") id: Int): Response<Void>

    @GET("recepcion")
    suspend fun obtenerVisitas(): Response<List<Visita>>

    @POST("recepcion")
    suspend fun registrarVisita(@Body visita: VisitaRegistro): Response<VisitaResponse>
}
