package com.example.pizzeriaapp.ui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.pizzeriaapp.EstadoPizzeria

@Composable
fun PantallaClientes(
    estado: EstadoPizzeria,
    alRegistrar: (String, String, String) -> Unit,
    modifier: Modifier = Modifier
) {
    var nombre by remember { mutableStateOf("") }
    var correo by remember { mutableStateOf("") }
    var telefono by remember { mutableStateOf("") }

    LaunchedEffect(estado.clientes.size) {
        nombre = ""
        correo = ""
        telefono = ""
    }

    Column(
        modifier = modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        Text(text = "Registrar cliente", style = MaterialTheme.typography.titleLarge)

        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = correo,
            onValueChange = { correo = it },
            label = { Text("Correo (nombre@dominio.com)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = telefono,
            onValueChange = { telefono = it },
            label = { Text("Teléfono (10 dígitos)") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Button(onClick = { alRegistrar(nombre, correo, telefono) }) {
            Text("Registrar")
        }

        estado.mensaje?.let { mensaje ->
            Text(text = mensaje, color = MaterialTheme.colorScheme.primary)
        }

        Text(text = "Clientes registrados", style = MaterialTheme.typography.titleLarge)

        if (estado.cargando) {
            IndicadorCarga(mensaje = estado.mensajeCarga)
        } else {
            for (cliente in estado.clientes) {
                Text(text = cliente.nombre, style = MaterialTheme.typography.titleMedium)
                Text(text = "${cliente.correo} | ${cliente.telefono}")
            }
        }
    }
}
