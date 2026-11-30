package com.example.pizzeriaapp.util

import com.example.pizzeriaapp.model.Producto

const val IVA = 19
const val DESCUENTO = 10
const val MINIMO_PIZZAS_DESCUENTO = 3

val regexCorreo = Regex("""[A-Za-z0-9+_.-]+@[A-Za-z0-9-]+(\.[A-Za-z0-9-]+)+""")
val regexNoDigitos = Regex("""\D""")
val regexTelefono = Regex("""(\d{2})(\d{3})(\d{3})(\d{4})""")

fun formatoPesos(monto: Int): String {
    return "\$" + "%,d".format(monto)
}

fun correoValido(correo: String): Boolean {
    return regexCorreo.matches(correo)
}

fun formatearTelefono(texto: String): String? {
    var digitos = regexNoDigitos.replace(texto, "")
    if (digitos.length == 10) {
        digitos = "56" + digitos
    }
    val partes = regexTelefono.matchEntire(digitos) ?: return null
    val (pais, zona, primeros, ultimos) = partes.destructured
    return "+$pais ($zona) $primeros-$ultimos"
}

fun calcularSubtotal(productos: List<Producto>): Int {
    var subtotal = 0
    for (producto in productos) {
        subtotal += producto.precio
    }
    return subtotal
}

fun calcularDescuento(productos: List<Producto>): Int {
    if (productos.size > MINIMO_PIZZAS_DESCUENTO) {
        return calcularSubtotal(productos) * DESCUENTO / 100
    }
    return 0
}

fun calcularImpuesto(productos: List<Producto>): Int {
    val valorConDescuento = calcularSubtotal(productos) - calcularDescuento(productos)
    return valorConDescuento * IVA / 100
}

fun calcularTotalPedido(productos: List<Producto>): Int {
    return calcularSubtotal(productos) - calcularDescuento(productos) + calcularImpuesto(productos)
}
