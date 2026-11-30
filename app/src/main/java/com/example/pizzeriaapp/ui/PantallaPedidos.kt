package com.example.pizzeriaapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.EstadoPizzeria
import com.example.pizzeriaapp.model.Cliente
import com.example.pizzeriaapp.model.Producto
import com.example.pizzeriaapp.util.calcularDescuento
import com.example.pizzeriaapp.util.calcularImpuesto
import com.example.pizzeriaapp.util.calcularSubtotal
import com.example.pizzeriaapp.util.calcularTotalPedido
import com.example.pizzeriaapp.util.formatoPesos

@Composable
fun PantallaPedidos(
    estado: EstadoPizzeria,
    alCrear: (Cliente?, List<Producto>) -> Boolean,
    modifier: Modifier = Modifier
) {
    var clienteElegido by remember { mutableStateOf<Cliente?>(null) }
    val carrito = remember { mutableStateListOf<Producto>() }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Registrar pedido", style = MaterialTheme.typography.titleLarge)

        if (estado.cargando) {
            IndicadorCarga(mensaje = estado.mensajeCarga)
        } else {
            Text(text = "1. Elige el cliente", style = MaterialTheme.typography.titleMedium)
            for (cliente in estado.clientes) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    RadioButton(
                        selected = clienteElegido == cliente,
                        onClick = { clienteElegido = cliente }
                    )
                    Text(text = cliente.nombre)
                }
            }

            Text(text = "2. Agrega productos", style = MaterialTheme.typography.titleMedium)
            for (producto in estado.productos) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${producto.nombre} - ${formatoPesos(producto.precio)}",
                        modifier = Modifier.weight(1f)
                    )
                    OutlinedButton(onClick = { carrito.add(producto) }) {
                        Text("Agregar")
                    }
                }
            }

            Text(text = "3. Revisa y crea el pedido", style = MaterialTheme.typography.titleMedium)
            if (carrito.isEmpty()) {
                Text(text = "Todavía no hay productos en el pedido.")
            } else {
                val productos = carrito.toList()
                for (producto in productos.distinct()) {
                    val cantidad = productos.count { it == producto }
                    Text(text = "$cantidad x ${producto.nombre} = ${formatoPesos(producto.precio * cantidad)}")
                }
                Text(text = "Subtotal: ${formatoPesos(calcularSubtotal(productos))}")
                Text(text = "Descuento (10% con más de 3 productos): -${formatoPesos(calcularDescuento(productos))}")
                Text(text = "IVA (19%): ${formatoPesos(calcularImpuesto(productos))}")
                Text(
                    text = "Total: ${formatoPesos(calcularTotalPedido(productos))}",
                    style = MaterialTheme.typography.titleMedium
                )
            }

            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Button(onClick = {
                    val creado = alCrear(clienteElegido, carrito.toList())
                    if (creado) {
                        carrito.clear()
                    }
                }) {
                    Text("Crear pedido")
                }
                OutlinedButton(onClick = { carrito.clear() }) {
                    Text("Vaciar")
                }
            }

            estado.mensaje?.let { mensaje ->
                Text(text = mensaje, color = MaterialTheme.colorScheme.primary)
            }

            Text(text = "Pedidos creados", style = MaterialTheme.typography.titleMedium)
            if (estado.pedidos.isEmpty()) {
                Text(text = "Aún no hay pedidos.")
            }
            for (pedido in estado.pedidos) {
                Text(text = "Pedido #${pedido.id} - ${pedido.cliente.nombre} - ${formatoPesos(pedido.calcularTotal())}")
            }
        }
    }
}
