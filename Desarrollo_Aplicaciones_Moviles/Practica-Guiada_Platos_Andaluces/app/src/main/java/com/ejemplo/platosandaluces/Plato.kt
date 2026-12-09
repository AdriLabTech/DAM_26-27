package com.ejemplo.platosandaluces

import android.os.Bundle

data class Plato(
    val id: Int,
    val nombre: String,
    val ciudad: String,
    val tipo: String
) {
    fun aBundle() = Bundle().apply {
        putInt("id", id)
        putString("nombre", nombre)
        putString("ciudad", ciudad)
        putString("tipo", tipo)
    }

    companion object {
        const val ID_NUEVO = 0
        const val EXTRA_PLATO = "com.ejemplo.platosandaluces.PLATO"

        fun desdeBundle(datos: Bundle?): Plato? {
            val nombre = datos?.getString("nombre") ?: return null
            val ciudad = datos.getString("ciudad") ?: return null
            val tipo = datos.getString("tipo") ?: return null
            return Plato(datos.getInt("id"), nombre, ciudad, tipo)
        }
    }
}

fun platosDeEjemplo() = listOf(
    Plato(1, "Salmorejo cordobés", "Córdoba", "Primero"),
    Plato(2, "Flamenquín cordobés", "Córdoba", "Segundo"),
    Plato(3, "Pipirrana", "Jaén", "Primero"),
    Plato(4, "Espeto de sardinas", "Málaga", "Segundo"),
    Plato(5, "Cazuela de fideos a la malagueña", "Málaga", "Plato único"),
    Plato(6, "Pionono", "Santa Fe (Granada)", "Postre")
)
