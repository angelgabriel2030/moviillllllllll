package com.example.cjem_integradora.ui.Sistemas

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cjem_integradora.data.Usuario
import com.example.inisiosesion.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class SistemasViewModel : ViewModel() {
    private val repository = UsuarioRepository()

    private val _usuarios = MutableStateFlow<List<Usuario>>(emptyList())
    val usuarios: StateFlow<List<Usuario>> = _usuarios

    private val _usuarioSeleccionado = MutableStateFlow<Usuario?>(null)
    val usuarioSeleccionado: StateFlow<Usuario?> = _usuarioSeleccionado

    private val _mensaje = MutableStateFlow<String?>(null)
    val mensaje: StateFlow<String?> = _mensaje

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    private val _cargando = MutableStateFlow(false)
    val cargando: StateFlow<Boolean> = _cargando

    init {
        cargarUsuarios()
    }

    fun cargarUsuarios() {
        viewModelScope.launch {
            _cargando.value = true
            try {
                val response = repository.obtenerUsuarios()
                if (response.isSuccessful) {
                    val listaUsuarios = response.body() ?: emptyList()
                    _usuarios.value = listaUsuarios
                    UsuarioRepository.setUsuarios(listaUsuarios)
                    _error.value = null
                } else {
                    _error.value = "Error al cargar usuarios: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = "Error de conexión: ${e.message}"
            } finally {
                _cargando.value = false
            }
        }
    }

    fun seleccionarUsuario(usuario: Usuario) {
        _usuarioSeleccionado.value = usuario
    }

    fun limpiarSeleccion() {
        _usuarioSeleccionado.value = null
    }

    fun editarUsuario(usuario: Usuario) {
        viewModelScope.launch {
            _cargando.value = true
            try {
                val response = repository.actualizarUsuario(usuario.id ?: 0, usuario)
                if (response.isSuccessful) {
                    _mensaje.value = "Usuario actualizado correctamente"
                    cargarUsuarios()
                    limpiarSeleccion()
                } else {
                    _error.value = "Error al actualizar usuario: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = "Error de conexión: ${e.message}"
            } finally {
                _cargando.value = false
            }
        }
    }

    fun eliminarUsuario(id: Int) {
        viewModelScope.launch {
            _cargando.value = true
            try {
                val response = repository.eliminarUsuario(id)
                if (response.isSuccessful) {
                    _mensaje.value = "Usuario eliminado correctamente"
                    cargarUsuarios()
                    limpiarSeleccion()
                } else {
                    _error.value = "Error al eliminar usuario: ${response.code()}"
                }
            } catch (e: Exception) {
                _error.value = "Error de conexión: ${e.message}"
            } finally {
                _cargando.value = false
            }
        }
    }

    fun limpiarMensaje() {
        _mensaje.value = null
    }

    fun limpiarError() {
        _error.value = null
    }

    fun cerrarSesion() {
        _usuarios.value = emptyList()
        _usuarioSeleccionado.value = null
        _mensaje.value = null
        _error.value = null
        _cargando.value = false
    }
}
