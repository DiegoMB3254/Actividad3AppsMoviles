package com.example.actividad3appsmoviles

import com.example.actividad3appsmoviles.RegistroActivity

data class Producto(
    val nombre: String,
    val precio: Double,
    val tipo: String
) {
    // Esta función elige el icono automáticamente
    fun obtenerIcono(): Int {
        return when (tipo) {
            "Tecnología" -> R.drawable.ic_tecnologia
            "Ropa" -> R.drawable.ic_ropa
            "Alimentos" -> R.drawable.ic_alimentos
            "Hogar" -> R.drawable.ic_hogar
            else -> R.drawable.ic_tecnologia
        }
    }
}