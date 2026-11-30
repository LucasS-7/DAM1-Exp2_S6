package com.example.pizzeriaapp.model

enum class Categoria(val texto: String) {
    PIZZA("Pizza"),
    BEBIDA("Bebida"),
    INGREDIENTE("Ingrediente")
}

class Producto(val nombre: String, val categoria: Categoria, val precio: Int) {

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is Producto) return false
        return nombre.equals(other.nombre, ignoreCase = true) && categoria == other.categoria
    }

    override fun hashCode(): Int {
        return 31 * nombre.lowercase().hashCode() + categoria.ordinal
    }
}
