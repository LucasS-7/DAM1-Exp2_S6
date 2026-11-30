package com.example.pizzeriaapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.EstadoPizzeria
import com.example.pizzeriaapp.util.formatoPesos

@Composable
fun PantallaProductos(estado: EstadoPizzeria, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Carta de productos", style = MaterialTheme.typography.titleLarge)

        if (estado.cargando) {
            IndicadorCarga(mensaje = estado.mensajeCarga)
        } else {
            for (producto in estado.productos) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Text(text = "${producto.nombre} (${producto.categoria.texto})")
                    Text(text = formatoPesos(producto.precio))
                }
            }
        }
    }
}
