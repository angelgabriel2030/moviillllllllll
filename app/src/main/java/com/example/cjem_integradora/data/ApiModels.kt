package com.example.cjem_integradora.data

data class LoginRequest(
    val email: String,
    val password: String
)

data class LoginResponse(
    val success: Boolean,
    val usuario: Usuario?
)


data class Usuario(
    val id: Int,
    val nombre: String,
    val email: String,
    val password: String? = null,
    val puesto: String,
    val rol: String,
    val created_at: String,
    val updated_at: String
)

data class UsuarioResponse(
    val id: Int,
    val nombre: String,
    val email: String,
    val puesto: String,
    val rol: String
)

data class UsuarioRegistro(
    val nombre: String,
    val email: String,
    val password: String,
    val puesto: String,
    val rol: String
)

data class Visita(
    val persona_quien_ingresa: String,
    val motivo: String?,
    val hora: String,
    val recibido_por: Int,
    val recibido_por_nombre: String? = null
)

data class VisitaRegistro(
    val persona_quien_ingresa: String,
    val motivo: String?,
    val hora: String,
    val recibido_por: Int
)



data class VisitaResponse(
    val id: Int,
    val persona_quien_ingresa: String,
    val motivo: String?,
    val hora: String?,
    val recibido_por: Int
)
