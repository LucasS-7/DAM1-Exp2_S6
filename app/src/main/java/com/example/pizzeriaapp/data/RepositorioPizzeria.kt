package com.example.pizzeriaapp.data

import com.example.pizzeriaapp.model.Categoria
import com.example.pizzeriaapp.model.Cliente
import com.example.pizzeriaapp.model.Pedido
import com.example.pizzeriaapp.model.Producto
import kotlinx.coroutines.delay

class RepositorioPizzeria {

    private val clientes = mutableListOf(
        Cliente("Alex Muñoz", "alex.munoz@gmail.com", "+56 (942) 817-3560"),
        Cliente("Leticia Vidal", "leticia.vidal@outlook.com", "+56 (968) 205-4731")
    )

    private val productos = listOf(
        Producto("Pizza Napolitana", Categoria.PIZZA, 8500),
        Producto("Pizza Pepperoni", Categoria.PIZZA, 9900),
        Producto("Pizza Hawaiana", Categoria.PIZZA, 10490),
        Producto("Pizza Cuatro Quesos", Categoria.PIZZA, 11500),
        Producto("Coca-Cola 1.5 L", Categoria.BEBIDA, 2500),
        Producto("Extra queso", Categoria.INGREDIENTE, 1200)
    )

    private val pedidos = mutableListOf<Pedido>()

    suspend fun obtenerClientes(): List<Cliente> {
        delay(1000)
        return clientes.toList()
    }

    suspend fun obtenerProductos(): List<Producto> {
        delay(1000)
        return productos
    }

    fun obtenerPedidos(): List<Pedido> {
        return pedidos.toList()
    }

    fun guardarCliente(cliente: Cliente) {
        clientes.add(cliente)
    }

    fun guardarPedido(pedido: Pedido) {
        pedidos.add(pedido)
    }
}
