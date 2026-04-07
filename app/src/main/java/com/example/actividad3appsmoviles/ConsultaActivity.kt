package com.example.actividad3appsmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.actividad3appsmoviles.Carrito
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.Alignment
import androidx.compose.foundation.layout.Arrangement

class ConsultaActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            LazyColumn {
                items(Carrito.listaProductos) { producto ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(8.dp),
                        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
                        colors = CardDefaults.cardColors(containerColor = Color.White) // Forzamos fondo blanco
                    ) {
                        Row(
                            modifier = Modifier.padding(16.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Image(
                                painter = painterResource(id = producto.obtenerIcono()),
                                contentDescription = null,
                                modifier = Modifier.size(60.dp)
                            )

                            Spacer(modifier = Modifier.width(16.dp))

                            Column {
                                // Nombre en negrita y negro
                                Text(
                                    text = producto.nombre,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = Color.Black,
                                    fontWeight = FontWeight.Bold
                                )

                                // Tipo en gris
                                Text(
                                    text = "Categoría: ${producto.tipo}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = Color.DarkGray
                                )

                                // Precio en un color que resalte (Verde)
                                Text(
                                    text = "Precio: $${producto.precio}",
                                    style = MaterialTheme.typography.bodyLarge,
                                    color = Color(0xFF388E3C), // Un verde oscuro
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}