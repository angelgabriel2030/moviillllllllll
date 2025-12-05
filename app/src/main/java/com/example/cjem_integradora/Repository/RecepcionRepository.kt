package com.example.cjem_integradora.repository

import com.example.cjem_integradora.data.Visita
import com.example.cjem_integradora.data.VisitaRegistro
import com.example.cjem_integradora.data.VisitaResponse
import com.example.cjem_integradora.network.RetrofitClient
import retrofit2.Response
class RecepcionRepository {

    suspend fun registrarVisita(visita: VisitaRegistro): Response<VisitaResponse> {
        return RetrofitClient.api.registrarVisita(visita)
    }

    suspend fun obtenerVisitas(): Response<List<Visita>> {
        return RetrofitClient.api.obtenerVisitas()
    }
}
