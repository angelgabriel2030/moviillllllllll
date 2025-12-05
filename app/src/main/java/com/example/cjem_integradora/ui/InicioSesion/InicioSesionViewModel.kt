package com.example.cjem_integradora.ui.InicioSesion

import android.content.Context
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.cjem_integradora.data.Usuario
import com.example.inisiosesion.repository.UsuarioRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class InicioSesionViewModel(private val context: Context) : ViewModel() {
    private val repository = UsuarioRepository()
    private val prefs = context.getSharedPreferences("cjem_prefs", Context.MODE_PRIVATE)

    private val _usuario = MutableStateFlow<Usuario?>(null)
    val usuario: StateFlow<Usuario?> = _usuario

    private val _error = MutableStateFlow<String?>(null)
    val error: StateFlow<String?> = _error

    fun login(email: String, password: String) {
        viewModelScope.launch {
            try {
                val response = repository.login(email, password)
                if (response.isSuccessful) {
                    val loginResponse = response.body()
                    if (loginResponse?.success == true) {
                        val usuario = loginResponse.usuario
                        _usuario.value = usuario
                        prefs.edit()
                            .putBoolean("isLoggedIn", true)
                            .putString("rol", usuario?.rol)
                            .putInt("usuarioId", usuario?.id ?: 0)
                            .putString("usuarioNombre", usuario?.nombre ?: "") // 🔹 guardar nombre
                            .apply()
                    } else {
                        _error.value = "Credenciales inválidas"
                    }
                } else {
                    _error.value = "Error en la respuesta del servidor"
                }
            } catch (e: Exception) {
                _error.value = "Error de conexión: ${e.message}"
            }
        }
    }

    fun getUsuarioNombre(): String? = prefs.getString("usuarioNombre", null)

    fun logout() {
        prefs.edit().clear().apply()
        _usuario.value = null
    }

    fun isLoggedIn(): Boolean = prefs.getBoolean("isLoggedIn", false)

    fun getRol(): String? = prefs.getString("rol", null)

    fun getUsuario(): Usuario? = _usuario.value

    fun getUsuarioId(): Int = prefs.getInt("usuarioId", 0)

}