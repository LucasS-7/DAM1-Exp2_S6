package com.example.pizzeriaapp.model

import com.example.pizzeriaapp.util.calcularTotalPedido

class Pedido(val id: Int, val cliente: Cliente, val productos: List<Producto>) {

    fun calcularTotal(): Int {
        return calcularTotalPedido(productos)
    }
}
