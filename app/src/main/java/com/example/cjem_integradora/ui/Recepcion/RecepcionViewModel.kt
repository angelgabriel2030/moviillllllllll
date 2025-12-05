package com.example.cjem_integradora.ui.Recepcion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cjem_integradora.data.Visita
import com.example.cjem_integradora.repository.RecepcionRepository
import com.example.inisiosesion.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecepcionViewModel(
    private val repository: RecepcionRepository = RecepcionRepository()
) : ViewModel() {

    private val _visitas = MutableStateFlow<List<Visita>>(emptyList())
    val visitas: StateFlow<List<Visita>> = _visitas

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    var isLoggedIn = true
        private set

    fun inicializarUsuarios() {
        viewModelScope.launch {
            try {
                val response = UsuarioRepository().obtenerUsuarios()
                if (response.isSuccessful) {
                    response.body()?.let { usuarios ->
                        UsuarioRepository.setUsuarios(usuarios)
                        cargarVisitas() 
                    }
                }
            } catch (e: Exception) {
                _error.value = "No se pudo cargar la información de usuarios"
            }
        }
    }

    fun cargarVisitas() {
        viewModelScope.launch {
            try {
                val response = repository.obtenerVisitas()
                if (response.isSuccessful) {
                    val lista = response.body() ?: emptyList()
                    val visitasConNombre = lista.map { visita ->
                        val nombreUsuario = UsuarioRepository.getNombrePorId(visita.recibido_por)
                        visita.copy(
                            persona_quien_ingresa = visita.persona_quien_ingresa,
                            motivo = visita.motivo,
                            hora = visita.hora,
                            recibido_por_nombre = nombreUsuario ?: "—"
                        )
                    }
                    _visitas.value = visitasConNombre
                }
            } catch (e: Exception) {
                _error.value = "No se pudo conectar con el servidor"
            }
        }
    }


    fun cerrarSesion() {
        isLoggedIn = false
        _visitas.value = emptyList()
    }
}
