package com.example.pizzeriaapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.EstadoPizzeria

@Composable
fun PantallaResumen(
    estado: EstadoPizzeria,
    alGenerar: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Resumen de la pizzería", style = MaterialTheme.typography.titleLarge)

        if (estado.cargando) {
            IndicadorCarga(mensaje = estado.mensajeCarga, progreso = estado.progreso)
        } else {
            for (linea in estado.resumen) {
                Text(text = linea)
            }
            Button(onClick = alGenerar) {
                Text("Generar de nuevo")
            }
        }
    }
}
