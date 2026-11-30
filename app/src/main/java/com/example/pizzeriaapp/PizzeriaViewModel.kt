package com.example.pizzeriaapp

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.pizzeriaapp.data.RepositorioPizzeria
import com.example.pizzeriaapp.model.Cliente
import com.example.pizzeriaapp.model.Pedido
import com.example.pizzeriaapp.model.Producto
import com.example.pizzeriaapp.util.correoValido
import com.example.pizzeriaapp.util.formatearTelefono
import com.example.pizzeriaapp.util.formatoPesos
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch

enum class Pantalla(val titulo: String) {
    INICIO("Luigi's Pizza"),
    CLIENTES("Clientes"),
    PRODUCTOS("Productos"),
    PEDIDOS("Pedidos"),
    RESUMEN("Resumen")
}

data class EstadoPizzeria(
    val pantalla: Pantalla = Pantalla.INICIO,
    val cargando: Boolean = false,
    val mensajeCarga: String = "",
    val progreso: Float = 0f,
    val clientes: List<Cliente> = emptyList(),
    val productos: List<Producto> = emptyList(),
    val pedidos: List<Pedido> = emptyList(),
    val resumen: List<String> = emptyList(),
    val mensaje: String? = null
)

class PizzeriaViewModel : ViewModel() {

    private val repositorio = RepositorioPizzeria()

    private val _estado = MutableLiveData(EstadoPizzeria())
    val estado: LiveData<EstadoPizzeria> = _estado

    init {
        cargarDatos("Cargando datos...")
    }

    private fun actual(): EstadoPizzeria {
        return _estado.value ?: EstadoPizzeria()
    }

    private fun avisar(texto: String) {
        _estado.value = actual().copy(mensaje = texto)
    }

    fun irA(pantalla: Pantalla) {
        _estado.value = actual().copy(pantalla = pantalla, mensaje = null)
        when (pantalla) {
            Pantalla.CLIENTES -> cargarDatos("Cargando clientes...")
            Pantalla.PRODUCTOS -> cargarDatos("Cargando productos...")
            Pantalla.PEDIDOS -> cargarDatos("Cargando datos...")
            Pantalla.RESUMEN -> generarResumen()
            Pantalla.INICIO -> {
            }
        }
    }

    private fun cargarDatos(mensajeCarga: String) {
        _estado.value = actual().copy(cargando = true, mensajeCarga = mensajeCarga, progreso = 0f)
        viewModelScope.launch {
            val clientes = repositorio.obtenerClientes()
            val productos = repositorio.obtenerProductos()
            val pedidos = repositorio.obtenerPedidos()
            _estado.value = actual().copy(
                clientes = clientes,
                productos = productos,
                pedidos = pedidos,
                cargando = false,
                mensajeCarga = ""
            )
        }
    }

    fun generarResumen() {
        _estado.value = actual().copy(
            cargando = true,
            mensajeCarga = "Generando resumen...",
            progreso = 0f,
            resumen = emptyList()
        )
        viewModelScope.launch {
            for (paso in 1..5) {
                delay(400)
                _estado.value = actual().copy(progreso = paso / 5f)
            }

            val e = actual()
            val lineas = mutableListOf<String>()
            lineas.add("Clientes registrados: ${e.clientes.size}")
            lineas.add("Productos en la carta: ${e.productos.size}")
            lineas.add("Pedidos creados: ${e.pedidos.size}")

            var ventas = 0
            for (pedido in e.pedidos) {
                val total = pedido.calcularTotal()
                ventas += total
                lineas.add("Pedido #${pedido.id} - ${pedido.cliente.nombre} - ${pedido.productos.size} productos - ${formatoPesos(total)}")
            }
            lineas.add("Ventas totales: ${formatoPesos(ventas)}")

            _estado.value = e.copy(cargando = false, mensajeCarga = "", progreso = 0f, resumen = lineas)
        }
    }

    fun registrarCliente(nombre: String, correo: String, telefono: String) {
        if (nombre.isBlank()) {
            avisar("Escribe el nombre del cliente.")
            return
        }
        if (!correoValido(correo.trim())) {
            avisar("El correo debe tener el formato nombre@dominio.com")
            return
        }
        val telefonoFormateado = formatearTelefono(telefono)
        if (telefonoFormateado == null) {
            avisar("El teléfono debe tener 10 dígitos, por ejemplo 9531746208")
            return
        }

        val nuevo = Cliente(nombre.trim(), correo.trim(), telefonoFormateado)
        if (actual().clientes.contains(nuevo)) {
            avisar("Ese cliente ya está registrado.")
            return
        }

        repositorio.guardarCliente(nuevo)
        _estado.value = actual().copy(
            clientes = actual().clientes + nuevo,
            mensaje = "Cliente registrado: ${nuevo.nombre}"
        )
    }

    fun crearPedido(cliente: Cliente?, elegidos: List<Producto>): Boolean {
        if (cliente == null) {
            avisar("Elige un cliente para el pedido.")
            return false
        }
        if (elegidos.isEmpty()) {
            avisar("Agrega al menos un producto.")
            return false
        }

        val e = actual()
        val pedido = Pedido(e.pedidos.size + 1, cliente, elegidos)
        repositorio.guardarPedido(pedido)
        _estado.value = e.copy(
            pedidos = e.pedidos + pedido,
            mensaje = "Pedido #${pedido.id} creado. Total: ${formatoPesos(pedido.calcularTotal())}"
        )
        return true
    }
}
