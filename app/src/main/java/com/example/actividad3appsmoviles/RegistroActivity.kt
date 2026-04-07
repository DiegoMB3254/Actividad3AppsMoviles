package com.example.actividad3appsmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.actividad3appsmoviles.Producto
import com.example.actividad3appsmoviles.Carrito
class RegistroActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { FormularioRegistro() }
    }
}

@Composable
fun FormularioRegistro() {
    var nombre by remember { mutableStateOf("") }
    var precio by remember { mutableStateOf("") }
    val tipos = listOf("Tecnología", "Ropa", "Alimentos", "Hogar")
    var tipoSeleccionado by remember { mutableStateOf(tipos[0]) }

    Column(modifier = Modifier.padding(16.dp)) {
        TextField(value = nombre, onValueChange = { nombre = it }, label = { Text("Producto") })
        TextField(value = precio, onValueChange = { precio = it }, label = { Text("Precio") })

        Text("Selecciona Tipo:")
        tipos.forEach { tipo ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                RadioButton(selected = tipo == tipoSeleccionado, onClick = { tipoSeleccionado = tipo })
                Text(tipo)
            }
        }

        // Dentro del botón Guardar de tu RegistroActivity:
        Button(onClick = {
            val nuevoProducto = Producto(
                nombre = nombre,
                precio = precio.toDoubleOrNull() ?: 0.0,
                tipo = tipoSeleccionado // Solo pasas el String, la clase hace el resto
            )
            Carrito.listaProductos.add(nuevoProducto)

            // Limpiar campos
            nombre = ""
            precio = ""
        }) {
            Text("Guardar Producto")
        }
    }
}