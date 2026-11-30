package com.example.pizzeriaapp.ui

import androidx.compose.foundation.layout.Box
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.res.painterResource
import com.example.pizzeriaapp.Pantalla

class OpcionMenu(val texto: String, val icono: Int, val pantalla: Pantalla)

val opcionesMenu = listOf(
    OpcionMenu("Inicio", android.R.drawable.ic_menu_revert, Pantalla.INICIO),
    OpcionMenu("Clientes", android.R.drawable.ic_menu_agenda, Pantalla.CLIENTES),
    OpcionMenu("Productos", android.R.drawable.ic_menu_gallery, Pantalla.PRODUCTOS),
    OpcionMenu("Pedidos", android.R.drawable.ic_menu_edit, Pantalla.PEDIDOS),
    OpcionMenu("Resumen", android.R.drawable.ic_menu_info_details, Pantalla.RESUMEN)
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BarraSuperior(titulo: String, alElegir: (Pantalla) -> Unit) {
    var menuAbierto by remember { mutableStateOf(false) }

    TopAppBar(
        title = { Text(titulo) },
        actions = {
            Box {
                IconButton(onClick = { menuAbierto = true }) {
                    Icon(
                        painter = painterResource(android.R.drawable.ic_menu_more),
                        contentDescription = "Abrir menú"
                    )
                }

                DropdownMenu(
                    expanded = menuAbierto,
                    onDismissRequest = { menuAbierto = false }
                ) {
                    for (opcion in opcionesMenu) {
                        DropdownMenuItem(
                            text = { Text(opcion.texto) },
                            leadingIcon = {
                                Icon(
                                    painter = painterResource(opcion.icono),
                                    contentDescription = null
                                )
                            },
                            onClick = {
                                menuAbierto = false
                                alElegir(opcion.pantalla)
                            }
                        )
                    }
                }
            }
        }
    )
}
