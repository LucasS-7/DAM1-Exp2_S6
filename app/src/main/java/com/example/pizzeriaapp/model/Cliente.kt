package com.example.pizzeriaapp.model

class Cliente(val nombre: String, val correo: String, val telefono: String) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Cliente) return false
        return nombre.equals(other.nombre, ignoreCase = true) && correo.equals(other.correo, ignoreCase = true)
    }

    override fun hashCode(): Int {
        return 31 * nombre.lowercase().hashCode() + correo.lowercase().hashCode()
    }
}
