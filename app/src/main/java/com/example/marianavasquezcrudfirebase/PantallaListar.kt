// Archivo: com/example/marianavasquezcrudfirebase/NavegadorPrincipal.kt
package com.example.marianavasquezcrudfirebase

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

// Usamos el Producto de FirebaseService.kt
import com.example.marianavasquezcrudfirebase.FirebaseService.Producto

/**
 * 🗺️ Componente principal que gestiona la navegación entre todas las pantallas.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun NavegadorPrincipal() {

    // 1. Estado para la pantalla actual: "listar", "agregar", "ver", "editar"
    var pantalla by remember { mutableStateOf("listar") }

    // 2. Estado para almacenar el producto seleccionado para "ver" o "editar"
    var productoSeleccionado by remember { mutableStateOf<Producto?>(null) }

    // 3. Lista de productos para la pantalla principal
    val lista = remember { mutableStateListOf<Producto>() }

    // 🔁 Efecto para recargar la lista de productos de Firebase
    val recargarLista: () -> Unit = {
        FirebaseService.getProductos { productosObtenidos ->
            lista.clear()
            lista.addAll(productosObtenidos)
        }
    }

    // Se ejecuta al inicio y cada vez que volvemos a la pantalla "listar"
    LaunchedEffect(pantalla) {
        if (pantalla == "listar") {
            recargarLista()
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("CRUD Firebase Compose") })
        }
    ) { paddingValues ->
        Box(Modifier.padding(paddingValues)) {
            when (pantalla) {
                "listar" -> PantallaListar(
                    lista = lista,
                    onAgregarClick = { pantalla = "agregar" },
                    onProductoClick = { producto ->
                        productoSeleccionado = producto
                        pantalla = "ver"
                    }
                )

                "agregar" -> AgregarProducto(
                    onProductoGuardado = {
                        pantalla = "listar"
                    }
                )

                "ver" -> productoSeleccionado?.let { producto ->
                    PantallaVerProducto(
                        producto = producto,
                        onEditar = {
                            productoSeleccionado = it
                            pantalla = "editar"
                        },
                        onEliminar = {
                            FirebaseService.eliminarProducto(it) {
                                // Al eliminar, volvemos a listar
                                pantalla = "listar"
                            }
                        },
                        onVolver = { pantalla = "listar" }
                    )
                }

                "editar" -> productoSeleccionado?.let { producto ->
                    PantallaEditarProducto(
                        producto = producto,
                        onEditado = {
                            pantalla = "listar"
                        },
                        onVolver = {
                            pantalla = "ver" // Volver a la vista de detalle
                        }
                    )
                }
            }
        }
    }
}

// -----------------------------------------------------------------
// ⬇️ COMPOSABLES ESPECÍFICOS DE PANTALLA
// -----------------------------------------------------------------

@Composable
fun PantallaListar(
    lista: List<Producto>,
    onAgregarClick: () -> Unit,
    onProductoClick: (Producto) -> Unit
) {
    Column(Modifier.padding(16.dp)) {
        Button(
            onClick = onAgregarClick,
            modifier = Modifier.fillMaxWidth()
        ) { Text("➕ Agregar Producto") }

        Spacer(Modifier.height(20.dp))

        // Si la lista está vacía, muestra un mensaje
        if (lista.isEmpty()) {
            Text("No hay productos. ¡Agrega uno!", Modifier.padding(top = 20.dp))
        } else {
            LazyColumn {
                items(lista) { item ->
                    Card(
                        Modifier
                            .padding(vertical = 8.dp)
                            .fillMaxWidth()
                            .clickable { onProductoClick(item) }
                    ) {
                        Column(Modifier.padding(12.dp)) {
                            Text("Nombre: **${item.nombre}**", style = MaterialTheme.typography.titleMedium)
                            Text("Precio: $${item.precio}", style = MaterialTheme.typography.bodyMedium)
                        }
                    }
                }
            }
        }
    }
}