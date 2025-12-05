package com.example.inisiosesion.repository

import com.example.cjem_integradora.data.*
import com.example.cjem_integradora.network.RetrofitClient
import retrofit2.Response

class UsuarioRepository {

    suspend fun login(email: String, password: String): Response<LoginResponse> {
        return RetrofitClient.api.login(LoginRequest(email, password))
    }

    suspend fun obtenerUsuarios(): Response<List<Usuario>> {
        return RetrofitClient.api.getUsuarios()
    }

    suspend fun registrarUsuario(usuario: UsuarioRegistro): Response<UsuarioResponse> {
        return RetrofitClient.api.registrarUsuario(usuario)
    }

    suspend fun actualizarUsuario(id: Int, usuario: Usuario): Response<Usuario> {
        return RetrofitClient.api.updateUsuario(id, usuario)
    }

    suspend fun eliminarUsuario(id: Int): Response<Void> {
        return RetrofitClient.api.deleteUsuario(id)
    }

    companion object {
        private val usuariosCache = mutableListOf<Usuario>()

        fun setUsuarios(lista: List<Usuario>) {
            usuariosCache.clear()
            usuariosCache.addAll(lista)
        }

        fun getNombrePorId(id: Int): String? {
            return usuariosCache.find { it.id == id }?.nombre
        }
    }
}