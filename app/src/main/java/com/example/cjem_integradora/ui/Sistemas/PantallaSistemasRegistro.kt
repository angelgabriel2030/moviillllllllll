package com.example.cjem_integradora.ui.Sistemas

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.cjem_integradora.data.UsuarioRegistro

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaSistemasRegistro(
    viewModel: SistemasRegistroViewModel = androidx.lifecycle.viewmodel.compose.viewModel(),
    onVolver: () -> Unit
) {
    var nombre by remember { mutableStateOf("") }
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }
    var puesto by remember { mutableStateOf("") }
    var departamento by remember { mutableStateOf("") }

    var expandedPuesto by remember { mutableStateOf(false) }
    var expandedDepto by remember { mutableStateOf(false) }

    val puestos = listOf("coordinador", "administrador", "trabajador")
    val departamentos = listOf("recepcion", "trabajo_social", "psicologia", "medico", "sistemas", "ludoteca")

    val context = LocalContext.current
    val mensaje = viewModel.mensaje

    LaunchedEffect(mensaje) {
        mensaje?.let {
            Toast.makeText(context, it, Toast.LENGTH_LONG).show()
            if (it.contains("Usuario registrado correctamente")) onVolver()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9)),
        verticalArrangement = Arrangement.SpaceBetween
    ) {
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 10.dp,
            border = BorderStroke(1.dp, Color(0xFFE9E0FB))
        ) {
            Box(
                Modifier
                    .fillMaxWidth()
                    .padding(20.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "Sistemas – Registro de Usuarios",
                    fontSize = 20.sp,
                    color = Color(0xFF4A2F7F),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Spacer(modifier = Modifier.height(25.dp))

        Box(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 25.dp),
            contentAlignment = Alignment.TopCenter
        ) {
            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .verticalScroll(rememberScrollState())
                    .padding(bottom = 25.dp),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                elevation = CardDefaults.cardElevation(10.dp),
                border = BorderStroke(1.dp, Color(0xFFE9E0FB))
            ) {
                Column(
                    modifier = Modifier.padding(25.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        "Formulario de Registro",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4A2F7F)
                    )

                    Spacer(modifier = Modifier.height(25.dp))

                    Text("Nombre del usuario",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextField(
                        value = nombre,
                        onValueChange = { nombre = it },
                        placeholder = { Text("Ej. Arturo Pérez") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Email",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextField(
                        value = email,
                        onValueChange = { email = it },
                        placeholder = { Text("Ej. usuario@cjem.mx") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Password",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextField(
                        value = password,
                        onValueChange = { password = it },
                        placeholder = { Text("********") },
                        visualTransformation = PasswordVisualTransformation(),
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Puesto",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    ExposedDropdownMenuBox(
                        expanded = expandedPuesto,
                        onExpandedChange = { expandedPuesto = it }
                    ) {
                        TextField(
                            value = puesto,
                            onValueChange = {},
                            readOnly = true,
                            placeholder = { Text("Seleccione un puesto") },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            colors = textFieldColors()
                        )

                        ExposedDropdownMenu(
                            expanded = expandedPuesto,
                            onDismissRequest = { expandedPuesto = false }
                        ) {
                            puestos.forEach {
                                DropdownMenuItem(
                                    text = { Text(it) },
                                    onClick = {
                                        puesto = it
                                        expandedPuesto = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Departamento",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    ExposedDropdownMenuBox(
                        expanded = expandedDepto,
                        onExpandedChange = { expandedDepto = it }
                    ) {
                        TextField(
                            value = departamento,
                            onValueChange = {},
                            readOnly = true,
                            placeholder = { Text("Seleccione un departamento") },
                            modifier = Modifier
                                .menuAnchor()
                                .fillMaxWidth(),
                            colors = textFieldColors()
                        )

                        ExposedDropdownMenu(
                            expanded = expandedDepto,
                            onDismissRequest = { expandedDepto = false }
                        ) {
                            departamentos.forEach {
                                DropdownMenuItem(
                                    text = { Text(it) },
                                    onClick = {
                                        departamento = it
                                        expandedDepto = false
                                    }
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(25.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(
                            onClick = {
                                val usuario = UsuarioRegistro(nombre, email, password, puesto, departamento)
                                viewModel.registrarUsuario(usuario)
                            },
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFC8B3FF))
                        ) {
                            Text("Registrar", color = Color.White)
                        }

                        Button(
                            onClick = onVolver,
                            colors = ButtonDefaults.buttonColors(containerColor = Color(0xFFF4EDFF))
                        ) {
                            Text("Volver", color = Color(0xFF6D5A97))
                        }
                    }
                }
            }
        }

        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = Color.White,
            shadowElevation = 10.dp
        ) {
            Box(
                modifier = Modifier.padding(15.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "© 2025 CJEM | Sistemas",
                    fontSize = 13.sp,
                    color = Color(0xFF6F5CA6),
                    textAlign = TextAlign.Center
                )
            }
        }
    }
}

@Composable
private fun textFieldColors() = TextFieldDefaults.colors(
    focusedIndicatorColor = Color(0xFF6A4BC3),
    unfocusedIndicatorColor = Color(0xFFBBA7F5),
    cursorColor = Color(0xFF6A4BC3),
    focusedTextColor = Color.Black,
    unfocusedTextColor = Color.Black,
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color.White,
    focusedPlaceholderColor = Color(0xFF9B8FCB),
    unfocusedPlaceholderColor = Color(0xFFBDB9CF)
)
