package com.example.cjem_integradora.ui.Recepcion

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ExitToApp
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

@Composable
fun PantallaRecepcion(
    viewModel: RecepcionViewModel,
    onAgregarVisita: () -> Unit,
    onCerrarSesion: () -> Unit
) {
    val visitas by viewModel.visitas.collectAsState()
    val error by viewModel.error.collectAsState()

    LaunchedEffect(Unit) {
        viewModel.inicializarUsuarios()
        viewModel.cargarVisitas()
    }


    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color(0xFFF5F3F9))
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.White)
                .padding(horizontal = 25.dp, vertical = 15.dp),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Text(
                text = "Recepción",
                fontSize = 20.sp,
                fontWeight = FontWeight.SemiBold,
                color = Color(0xFF4A2F7F)
            )
            Row {
                IconButton(
                    onClick = { viewModel.cargarVisitas() },
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, RoundedCornerShape(10.dp))
                        .border(BorderStroke(1.dp, Color(0xFFE3D9F7)), RoundedCornerShape(10.dp))
                ) {
                    Icon(
                        Icons.Default.Refresh,
                        contentDescription = "Recargar",
                        tint = Color(0xFF7B5FC1)
                    )
                }

                Spacer(modifier = Modifier.width(10.dp))

                IconButton(
                    onClick = {
                        viewModel.cerrarSesion()
                        onCerrarSesion()
                    },
                    modifier = Modifier
                        .size(40.dp)
                        .background(Color.White, RoundedCornerShape(10.dp))
                        .border(BorderStroke(1.dp, Color(0xFFE3D9F7)), RoundedCornerShape(10.dp))
                ) {
                    Icon(
                        Icons.Default.ExitToApp,
                        contentDescription = "Salir",
                        tint = Color(0xFF7B5FC1)
                    )
                }
            }
        }

        Spacer(modifier = Modifier.height(20.dp))

        Card(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(120.dp)
                .clickable { onAgregarVisita() },
            shape = RoundedCornerShape(20.dp),
            colors = CardDefaults.cardColors(containerColor = Color.White),
            elevation = CardDefaults.cardElevation(defaultElevation = 6.dp)
        ) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.fillMaxSize()) {
                Text(
                    text = "Agregar visita",
                    fontSize = 18.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF4A2F7F)
                )
            }
        }

        Spacer(modifier = Modifier.height(30.dp))

        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .height(450.dp),
            shape = RoundedCornerShape(20.dp),
            color = Color.White,
            shadowElevation = 6.dp
        ) {
            Column(modifier = Modifier.padding(20.dp)) {
                Text(
                    text = "Visitantes registrados diarios",
                    fontSize = 20.sp,
                    fontWeight = FontWeight.SemiBold,
                    color = Color(0xFF4A2F7F),
                    modifier = Modifier.padding(bottom = 18.dp)
                )

                error?.let {
                    Text(it, color = Color.Red, fontSize = 13.sp)
                }

                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color(0xFFF4EDFF), RoundedCornerShape(12.dp))
                        .padding(vertical = 10.dp, horizontal = 8.dp),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(
                        "Nombre",
                        modifier = Modifier.weight(1.2f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4A2F7F)
                    )
                    Text(
                        "Motivo",
                        modifier = Modifier.weight(1.2f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4A2F7F)
                    )
                    Text(
                        "Hora de entrada",
                        modifier = Modifier.weight(1.2f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4A2F7F)
                    )
                    Text(
                        "Registrado por",
                        modifier = Modifier.weight(1.2f),
                        fontSize = 11.sp,
                        fontWeight = FontWeight.Bold,
                        color = Color(0xFF4A2F7F)
                    )
                }

                Spacer(modifier = Modifier.height(10.dp))

                if (visitas.isEmpty()) {
                    Text("No hay visitantes registrados.", color = Color.Gray, fontSize = 14.sp)
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        items(visitas.reversed()) { visitante ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 8.dp)
                                    .background(Color(0xFFFDFBFF), RoundedCornerShape(12.dp))
                                    .padding(horizontal = 8.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween
                            ) {
                                Text(
                                    visitante.persona_quien_ingresa,
                                    modifier = Modifier.weight(1.2f),
                                    fontSize = 11.sp,
                                    color = Color(0xFF4A2F7F)
                                )
                                Text(
                                    visitante.motivo ?: "—",
                                    modifier = Modifier.weight(1.2f),
                                    fontSize = 11.sp,
                                    color = Color(0xFF4A2F7F)
                                )
                                Text(
                                    visitante.hora,
                                    modifier = Modifier.weight(1.5f),
                                    fontSize = 11.sp,
                                    color = Color(0xFF4A2F7F)
                                )
                                Text(
                                    visitante.recibido_por_nombre ?: "—",
                                    modifier = Modifier.weight(1.5f),
                                    fontSize = 11.sp,
                                    color = Color(0xFF4A2F7F)
                                )
                            }
                        }
                    }
                }


                Spacer(modifier = Modifier.weight(1f))

                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.White)
                        .padding(12.dp),
                    contentAlignment = Alignment.Center
                ) {
                    Text(
                        text = "© 2025 Centro de Justicia para la mujer. Todos los derechos reservados",
                        fontSize = 12.sp,
                        color = Color(0xFF6F5CA6),
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        }
    }
}

