package com.example.cjem_integradora.ui.Sistemas

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cjem_integradora.data.Usuario

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaSistemasVer(
    usuario: Usuario,
    onVolver: () -> Unit,
    onEditar: (Usuario) -> Unit,
    onEliminar: () -> Unit
) {
    var modoEdicion by remember { mutableStateOf(false) }
    var mostrarDialogoEliminar by remember { mutableStateOf(false) }

    var nombre by remember { mutableStateOf(usuario.nombre ?: "") }
    var email by remember { mutableStateOf(usuario.email ?: "") }
    var password by remember { mutableStateOf(usuario.password ?: "") }
    var puesto by remember { mutableStateOf(usuario.puesto ?: "") }
    var rol by remember { mutableStateOf(usuario.rol ?: "") }

    val puestos = listOf("coordinador", "administrador", "trabajador")
    val departamentos = listOf("recepcion", "trabajo_social", "psicologia", "medico", "sistemas", "ludoteca")

    // Diálogo de confirmación para eliminar
    if (mostrarDialogoEliminar) {
        AlertDialog(
            onDismissRequest = { mostrarDialogoEliminar = false },
            title = { Text("Confirmar eliminación", fontWeight = FontWeight.Bold) },
            text = { Text("¿Estás seguro de que deseas eliminar a ${usuario.nombre}?") },
            confirmButton = {
                Button(
                    onClick = {
                        mostrarDialogoEliminar = false
                        onEliminar()
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC1425E))
                ) {
                    Text("Eliminar", color = Color.White)
                }
            },
            dismissButton = {
                TextButton(onClick = { mostrarDialogoEliminar = false }) {
                    Text("Cancelar", color = Color(0xFF6D5A97))
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9)),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Spacer(Modifier.height(40.dp))

        Card(
            modifier = Modifier
                .padding(20.dp)
                .fillMaxWidth(0.90f),
            shape = RoundedCornerShape(20.dp),
            border = BorderStroke(1.dp, Color(0xFFE9E0FB)),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(8.dp)
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Usuario", fontSize = 22.sp, fontWeight = FontWeight.Bold, color = Color(0xFF4A2F7F))
                    Row(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
                        IconButton(onClick = { modoEdicion = !modoEdicion }) {
                            Icon(Icons.Default.Edit, contentDescription = "Editar", tint = Color(0xFF6D5A97))
                        }
                        IconButton(onClick = { mostrarDialogoEliminar = true }) {
                            Icon(Icons.Default.Delete, contentDescription = "Eliminar", tint = Color(0xFFC1425E))
                        }
                    }
                }

                Spacer(Modifier.height(25.dp))

                if (modoEdicion) {
                    TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Nombre") })
                    Spacer(Modifier.height(10.dp))
                    TextField(value = email, onValueChange = { email = it }, label = { Text("Email") })
                    Spacer(Modifier.height(10.dp))
                    TextField(value = password, onValueChange = { password = it }, label = { Text("Password") })
                    Spacer(Modifier.height(10.dp))

                    var expandedPuesto by remember { mutableStateOf(false) }
                    ExposedDropdownMenuBox(expanded = expandedPuesto, onExpandedChange = { expandedPuesto = it }) {
                        TextField(
                            value = puesto,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Puesto") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedPuesto) },
                            modifier = Modifier.menuAnchor()
                        )
                        ExposedDropdownMenu(expanded = expandedPuesto, onDismissRequest = { expandedPuesto = false }) {
                            puestos.forEach { opcion ->
                                DropdownMenuItem(
                                    text = { Text(opcion) },
                                    onClick = {
                                        puesto = opcion
                                        expandedPuesto = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(10.dp))

                    var expandedRol by remember { mutableStateOf(false) }
                    ExposedDropdownMenuBox(expanded = expandedRol, onExpandedChange = { expandedRol = it }) {
                        TextField(
                            value = rol,
                            onValueChange = {},
                            readOnly = true,
                            label = { Text("Departamento") },
                            trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expandedRol) },
                            modifier = Modifier.menuAnchor()
                        )
                        ExposedDropdownMenu(expanded = expandedRol, onDismissRequest = { expandedRol = false }) {
                            departamentos.forEach { opcion ->
                                DropdownMenuItem(
                                    text = { Text(opcion) },
                                    onClick = {
                                        rol = opcion
                                        expandedRol = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(Modifier.height(16.dp))
                    Button(
                        onClick = {
                            val usuarioEditado = usuario.copy(
                                nombre = nombre,
                                email = email,
                                password = password,
                                puesto = puesto,
                                rol = rol
                            )
                            onEditar(usuarioEditado)
                            modoEdicion = false
                        },
                        modifier = Modifier.fillMaxWidth().height(50.dp),
                        colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC1ACF2), contentColor = Color.White),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Text("Guardar cambios", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                    }
                } else {
                    Campo("Nombre", nombre)
                    Campo("Email", email)
                    Campo("Password", password)
                    Campo("Puesto", puesto)
                    Campo("Departamento", rol)
                }

                Spacer(Modifier.height(16.dp))
                Button(
                    onClick = onVolver,
                    modifier = Modifier.fillMaxWidth().height(50.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF4EDFF), contentColor = Color(0xFF6D5A97)),
                    shape = RoundedCornerShape(12.dp),
                    border = BorderStroke(2.dp, Color(0xFFD8C9FF))
                ) {
                    Text("Volver", fontSize = 18.sp, fontWeight = FontWeight.Bold)
                }
            }
        }
    }
}

@Composable
fun Campo(label: String, valor: String) {
    Column(Modifier.fillMaxWidth()) {
        Text(label, color = Color(0xFF6D5A97), fontWeight = FontWeight.SemiBold, fontSize = 14.sp)
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color(0xFFF6F1FF), RoundedCornerShape(12.dp))
                .border(1.dp, Color(0xFFD9C8FB), RoundedCornerShape(12.dp))
                .padding(12.dp)
        ) {
            Text(valor, color = Color(0xFF4A2F7F), fontSize = 16.sp)
        }
        Spacer(Modifier.height(14.dp))
    }
}