package com.example.cjem_integradora.ui.Sistemas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Person
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cjem_integradora.data.Usuario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaSistemas(
    viewModel: SistemasViewModel = viewModel(),
    onCerrarSesion: () -> Unit = {}
) {
    val usuarios by viewModel.usuarios.collectAsState()
    val usuarioSeleccionado by viewModel.usuarioSeleccionado.collectAsState()
    val mensaje by viewModel.mensaje.collectAsState()
    val error by viewModel.error.collectAsState()
    val cargando by viewModel.cargando.collectAsState()

    val snackbarHostState = remember { SnackbarHostState() }


    LaunchedEffect(mensaje) {
        mensaje?.let {
            snackbarHostState.showSnackbar(
                message = it,
                duration = SnackbarDuration.Short
            )
            viewModel.limpiarMensaje()
        }
    }


    error?.let {
        AlertDialog(
            onDismissRequest = { viewModel.limpiarError() },
            title = { Text("Error", fontWeight = FontWeight.Bold) },
            text = { Text(it) },
            confirmButton = {
                Button(
                    onClick = { viewModel.limpiarError() },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFF6D5A97))
                ) {
                    Text("OK")
                }
            }
        )
    }

    if (usuarioSeleccionado != null) {
        PantallaSistemasVer(
            usuario = usuarioSeleccionado!!,
            onVolver = { viewModel.limpiarSeleccion() },
            onEditar = { usuarioEditado ->
                viewModel.editarUsuario(usuarioEditado)
            },
            onEliminar = {
                viewModel.eliminarUsuario(usuarioSeleccionado!!.id ?: 0)
            }
        )
    } else {
        Scaffold(
            snackbarHost = { SnackbarHost(snackbarHostState) },
            topBar = {
                TopAppBar(
                    title = { Text("Gestión de Usuarios", fontWeight = FontWeight.Bold) },
                    colors = TopAppBarDefaults.topAppBarColors(
                        containerColor = Color(0xFF6D5A97),
                        titleContentColor = Color.White
                    )
                )
            },
            floatingActionButton = {
                FloatingActionButton(
                    onClick = { /* TODO: Navegar a pantalla de crear usuario */ },
                    containerColor = Color(0xFFC1ACF2),
                    contentColor = Color.White
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Agregar usuario")
                }
            }
        ) { paddingValues ->
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color(0xFFF5F3F9))
                    .padding(paddingValues)
            ) {
                if (cargando && usuarios.isEmpty()) {
                    // Indicador de carga inicial
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        CircularProgressIndicator(color = Color(0xFF6D5A97))
                    }
                } else if (usuarios.isEmpty()) {
                    // Lista vacía
                    Box(
                        modifier = Modifier.fillMaxSize(),
                        contentAlignment = Alignment.Center
                    ) {
                        Column(horizontalAlignment = Alignment.CenterHorizontally) {
                            Icon(
                                Icons.Default.Person,
                                contentDescription = null,
                                modifier = Modifier.size(64.dp),
                                tint = Color(0xFFB0A0C8)
                            )
                            Spacer(Modifier.height(16.dp))
                            Text(
                                "No hay usuarios registrados",
                                fontSize = 16.sp,
                                color = Color(0xFF6D5A97)
                            )
                        }
                    }
                } else {
                    // Lista de usuarios
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        items(usuarios) { usuario ->
                            UsuarioCard(
                                usuario = usuario,
                                onClick = { viewModel.seleccionarUsuario(usuario) }
                            )
                        }
                    }
                }

                if (cargando && usuarios.isNotEmpty()) {
                    LinearProgressIndicator(
                        modifier = Modifier
                            .fillMaxWidth()
                            .align(Alignment.TopCenter),
                        color = Color(0xFFC1ACF2)
                    )
                }
            }
        }
    }
}

@Composable
fun UsuarioCard(
    usuario: Usuario,
    onClick: () -> Unit
) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        border = BorderStroke(1.dp, Color(0xFFE9E0FB)),
        colors = CardDefaults.cardColors(containerColor = Color.White),
        elevation = CardDefaults.cardElevation(4.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {

            Box(
                modifier = Modifier
                    .size(56.dp)
                    .background(Color(0xFFE9E0FB), CircleShape),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = usuario.nombre?.firstOrNull()?.uppercase() ?: "U",
                    fontSize = 24.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF6D5A97)
                )
            }

            Spacer(Modifier.width(16.dp))

            // Información del usuario
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = usuario.nombre ?: "Sin nombre",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color(0xFF4A2F7F)
                )
                Spacer(Modifier.height(4.dp))
                Text(
                    text = usuario.email ?: "Sin email",
                    fontSize = 14.sp,
                    color = Color(0xFF6D5A97)
                )
                Spacer(Modifier.height(4.dp))
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    Chip(
                        text = usuario.puesto ?: "Sin puesto",
                        color = Color(0xFFE9E0FB)
                    )
                    Chip(
                        text = usuario.rol ?: "Sin rol",
                        color = Color(0xFFF6F1FF)
                    )
                }
            }
        }
    }
}

@Composable
fun Chip(text: String, color: Color) {
    Box(
        modifier = Modifier
            .background(color, RoundedCornerShape(8.dp))
            .padding(horizontal = 10.dp, vertical = 4.dp)
    ) {
        Text(
            text = text,
            fontSize = 12.sp,
            color = Color(0xFF6D5A97),
            fontWeight = FontWeight.Medium
        )
    }
}