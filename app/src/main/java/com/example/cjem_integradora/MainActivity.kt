package com.example.cjem_integradora

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.graphics.Color
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.cjem_integradora.data.Usuario
import com.example.cjem_integradora.ui.InicioSesion.InicioSesionViewModel
import com.example.cjem_integradora.ui.InicioSesion.PantallaInicioSesion
import com.example.cjem_integradora.ui.Recepcion.PantallaRecepcion
import com.example.cjem_integradora.ui.Recepcion.PantallaRecepcionRegistro
import com.example.cjem_integradora.ui.Recepcion.RecepcionRegistroViewModel
import com.example.cjem_integradora.ui.Recepcion.RecepcionViewModel
import com.example.cjem_integradora.ui.Sistemas.PantallaSistemas
import com.example.cjem_integradora.ui.Sistemas.PantallaSistemasRegistro
import com.example.cjem_integradora.ui.Sistemas.PantallaSistemasVer
import com.example.cjem_integradora.ui.Sistemas.UsuariosViewModel
import com.example.cjem_integradora.ui.theme.CJEMIntegradoraTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CJEMIntegradoraTheme {
                val navController = rememberNavController()

                val loginViewModel: InicioSesionViewModel = ViewModelProvider(
                    this,
                    object : ViewModelProvider.Factory {
                        override fun <T : androidx.lifecycle.ViewModel> create(modelClass: Class<T>): T {
                            return InicioSesionViewModel(applicationContext) as T
                        }
                    }
                )[InicioSesionViewModel::class.java]

                val usuariosViewModel: UsuariosViewModel = viewModel()

                val recepcionViewModel: RecepcionViewModel = viewModel()

                val recepcionRegistroViewModel: RecepcionRegistroViewModel = viewModel()


                NavHost(
                    navController,
                    startDestination = if (loginViewModel.isLoggedIn()) {
                        when (loginViewModel.getRol()) {
                            "recepcion" -> "recepcion"
                            "sistemas" -> "sistemas"
                            else -> "login"
                        }
                    } else {
                        "login"
                    }
                ) {
                    composable("login") {
                        PantallaInicioSesion(
                            viewModel = loginViewModel,
                            onLoginSuccess = { usuario ->
                                when (usuario.rol) {
                                    "recepcion" -> navController.navigate("recepcion") {
                                        popUpTo("login") { inclusive = true }
                                    }

                                    "sistemas" -> navController.navigate("sistemas") {
                                        popUpTo("login") { inclusive = true }
                                    }

                                    else -> navController.navigate("login")
                                }
                            }
                        )
                    }

                    composable("recepcion") {
                        PantallaRecepcion(
                            viewModel = recepcionViewModel,
                            onAgregarVisita = { navController.navigate("recepcionRegistro") },
                            onCerrarSesion = { navController.navigate("login") }
                        )
                    }

                    composable("recepcionRegistro") {
                        PantallaRecepcionRegistro(
                            onVolver = { navController.popBackStack() },
                            viewModel = recepcionRegistroViewModel,
                            InicioSesionViewModel = loginViewModel
                        )
                    }

                    composable("sistemas") {
                        PantallaSistemas(
                            viewModel = usuariosViewModel,
                            onAgregarUsuario = { navController.navigate("registro") },
                            onVerUsuario = { usuario: Usuario ->
                                usuariosViewModel.seleccionarUsuario(usuario)
                                navController.navigate("detalle")
                            },
                            onCerrarSesion = {
                                loginViewModel.logout()
                                navController.navigate("login") {
                                    popUpTo(0) { inclusive = true }
                                }
                            }
                        )
                    }
                    composable("detalle") {
                        val usuarioSeleccionado by usuariosViewModel.usuarioSeleccionado.collectAsState()

                        usuarioSeleccionado?.let { usuario ->
                            PantallaSistemasVer(
                                usuario = usuario,
                                onVolver = { navController.popBackStack() },
                                onEditar = { usuarioEditado ->
                                    usuariosViewModel.editarUsuario(usuarioEditado)
                                    navController.popBackStack()
                                },
                                onEliminar = {
                                    usuariosViewModel.eliminarUsuario(usuario.id ?: 0)
                                    navController.popBackStack()
                                }
                            )
                        }
                    }

                    composable("registro") {
                        PantallaSistemasRegistro(
                            onVolver = { navController.popBackStack() }
                        )
                    }

                }
            }
        }
    }
}



