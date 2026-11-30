package com.example.pizzeriaapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.livedata.observeAsState
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.pizzeriaapp.ui.BarraSuperior
import com.example.pizzeriaapp.ui.PantallaClientes
import com.example.pizzeriaapp.ui.PantallaInicio
import com.example.pizzeriaapp.ui.PantallaPedidos
import com.example.pizzeriaapp.ui.PantallaProductos
import com.example.pizzeriaapp.ui.PantallaResumen
import com.example.pizzeriaapp.ui.theme.PizzeriaAppTheme
import kotlinx.coroutines.delay

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            PizzeriaAppTheme {
                AppPizzeria()
            }
        }
    }
}

@Composable
fun AppPizzeria(pizzeriaViewModel: PizzeriaViewModel = viewModel()) {
    val estado by pizzeriaViewModel.estado.observeAsState(EstadoPizzeria())

    var pantallaMostrada by remember { mutableStateOf(estado.pantalla) }
    var visible by remember { mutableStateOf(false) }

    LaunchedEffect(estado.pantalla) {
        if (estado.pantalla != pantallaMostrada) {
            visible = false
            delay(300)
            pantallaMostrada = estado.pantalla
        }
        visible = true
    }

    Scaffold(
        modifier = Modifier.fillMaxSize(),
        topBar = {
            BarraSuperior(
                titulo = pantallaMostrada.titulo,
                alElegir = pizzeriaViewModel::irA
            )
        }
    ) { innerPadding ->
        Box(modifier = Modifier.fillMaxSize().padding(innerPadding)) {
            AnimatedVisibility(
                visible = visible,
                enter = fadeIn(animationSpec = tween(400)),
                exit = fadeOut(animationSpec = tween(300))
            ) {
                when (pantallaMostrada) {
                    Pantalla.INICIO -> PantallaInicio(estado = estado)
                    Pantalla.CLIENTES -> PantallaClientes(
                        estado = estado,
                        alRegistrar = pizzeriaViewModel::registrarCliente
                    )
                    Pantalla.PRODUCTOS -> PantallaProductos(estado = estado)
                    Pantalla.PEDIDOS -> PantallaPedidos(
                        estado = estado,
                        alCrear = pizzeriaViewModel::crearPedido
                    )
                    Pantalla.RESUMEN -> PantallaResumen(
                        estado = estado,
                        alGenerar = pizzeriaViewModel::generarResumen
                    )
                }
            }
        }
    }
}
