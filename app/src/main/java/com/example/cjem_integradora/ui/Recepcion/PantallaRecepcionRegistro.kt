package com.example.cjem_integradora.ui.Recepcion

import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.cjem_integradora.ui.InicioSesion.InicioSesionViewModel
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaRecepcionRegistro(
    onVolver: () -> Unit,
    viewModel: RecepcionRegistroViewModel = viewModel(),
    InicioSesionViewModel: InicioSesionViewModel
) {

    var nombre by remember { mutableStateOf("") }
    var motivo by remember { mutableStateOf("") }
    var entrada by remember { mutableStateOf("") }

    val context = LocalContext.current
    val mensaje by viewModel.mensaje.collectAsState()

    LaunchedEffect(mensaje) {
        mensaje?.let {
            Toast.makeText(context, it, Toast.LENGTH_SHORT).show()

            if (it.contains("correctamente")) {
                onVolver()
            }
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
                    text = "Recepción – Registro de Visitantes",
                    fontSize = 18.sp,
                    color = Color(0xFF4A2F7F),
                    fontWeight = FontWeight.Bold
                )
            }
        }

        Box(
            modifier = Modifier
                .weight(1f)
                .padding(25.dp),
            contentAlignment = Alignment.Center
        ) {
            Card(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(22.dp),
                colors = CardDefaults.cardColors(containerColor = Color.White),
                border = BorderStroke(1.dp, Color(0xFFE9E0FB)),
                elevation = CardDefaults.cardElevation(10.dp)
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

                    Spacer(modifier = Modifier.height(20.dp))

                    Text("Nombre del visitante",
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

                    Text("Motivo de visita",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextField(
                        value = motivo,
                        onValueChange = { motivo = it },
                        placeholder = { Text("Ej. Consulta") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(15.dp))

                    Text("Hora de entrada",
                        fontWeight = FontWeight.SemiBold,
                        fontSize = 14.sp,
                        color = Color(0xFF6D5A97),
                        modifier = Modifier.fillMaxWidth()
                    )

                    TextField(
                        value = entrada,
                        onValueChange = { entrada = it },
                        placeholder = { Text("00:00") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth(),
                        colors = textFieldColors()
                    )

                    Spacer(modifier = Modifier.height(20.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Button(
                            onClick = {
                                val fechaActual = LocalDate.now()
                                val formatoFecha = DateTimeFormatter.ofPattern("yyyy-MM-dd")
                                val fechaFormateada = fechaActual.format(formatoFecha)

                                val horaIngresada = entrada

                                val fechaHoraCompleta = "$fechaFormateada $horaIngresada"

                                val recibidoPorId = InicioSesionViewModel.getUsuarioId()

                                viewModel.registrarVisita(nombre, motivo, fechaHoraCompleta, recibidoPorId)

                                Toast.makeText(context, "Visitante registrado", Toast.LENGTH_SHORT).show()
                            },
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFC1ACF2)
                            )
                        ) {
                            Text("Registrar", color = Color.White)
                        }

                        Button(
                            onClick = onVolver,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFFF4EDFF)
                            )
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
            shadowElevation = 10.dp,
            border = BorderStroke(1.dp, Color(0xFFE9E0FB))
        ) {
            Box(
                modifier = Modifier.padding(15.dp),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = "© 2025 CJEM | Recepción",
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
    focusedIndicatorColor = Color(0xFFA074F7),
    unfocusedIndicatorColor = Color(0xFFD8C5FF),
    cursorColor = Color(0xFFA074F7),
    focusedTextColor = Color.Black,
    unfocusedTextColor = Color.Black,
    focusedContainerColor = Color.White,
    unfocusedContainerColor = Color(0xFFFBF9FF),
    focusedPlaceholderColor = Color(0xFF9B8FCB),
    unfocusedPlaceholderColor = Color(0xFFBDB9CF)
)
