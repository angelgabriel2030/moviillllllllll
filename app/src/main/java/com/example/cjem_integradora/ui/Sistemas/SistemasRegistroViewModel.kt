package com.example.cjem_integradora.ui.Sistemas

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cjem_integradora.data.UsuarioRegistro
import com.example.inisiosesion.repository.UsuarioRepository
import kotlinx.coroutines.launch

class SistemasRegistroViewModel : ViewModel() {
    private val repository = UsuarioRepository()

    var mensaje by mutableStateOf<String?>(null)
        private set

    fun registrarUsuario(usuario: UsuarioRegistro) {
        viewModelScope.launch {
            try {
                val response = repository.registrarUsuario(usuario)
                mensaje = if (response.isSuccessful) {
                    "Usuario registrado correctamente: ${response.body()?.nombre}"
                } else {
                    "Error al registrar usuario: ${response.code()}"
                }
            } catch (e: Exception) {
                mensaje = "No se pudo conectar con el servidor"
            }
        }
    }
}