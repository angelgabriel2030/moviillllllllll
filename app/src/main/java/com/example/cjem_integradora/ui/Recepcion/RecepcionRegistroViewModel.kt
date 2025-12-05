package com.example.cjem_integradora.ui.Recepcion

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cjem_integradora.data.VisitaRegistro
import com.example.cjem_integradora.data.VisitaResponse
import com.example.cjem_integradora.repository.RecepcionRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class RecepcionRegistroViewModel(
    private val repository: RecepcionRepository = RecepcionRepository()
) : ViewModel() {

    private val _mensaje = MutableStateFlow<String?>(null)
    val mensaje: StateFlow<String?> = _mensaje

    fun registrarVisita(nombre: String, motivo: String, hora: String, recibidoPorId: Int) {
        viewModelScope.launch {
            try {
                val visita = VisitaRegistro(
                    persona_quien_ingresa = nombre,
                    motivo = motivo,
                    hora = hora,
                    recibido_por = recibidoPorId
                )
                val response = repository.registrarVisita(visita)
                if (response.isSuccessful) {
                    _mensaje.value = "Visita registrada correctamente"
                } else {
                    _mensaje.value = "Error al registrar: ${response.code()} - ${response.errorBody()?.string()}"
                }
            } catch (e: Exception) {
                _mensaje.value = "No se pudo conectar con el servidor"
            }
        }
    }
}
