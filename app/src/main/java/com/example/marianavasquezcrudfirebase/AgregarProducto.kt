package com.example.marianavasquezcrudfirebase

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshots.SnapshotStateList
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

// --- DEFINICIONES DE DATOS Y SERVICIOS (simuladas) ---
// Estas son clases de ejemplo para que el código no dé error.
// Debes asegurarte de tener tus propias clases 'Producto' y 'FirebaseService' definidas correctamente en tu proyecto.
data class Producto(val nombre: String = "", val precio: Double = 0.0)



// --- COMPOSABLE DE LA PANTALLA PRINCIPAL ---
// Esta función gestiona la navegación entre la lista y el formulario de agregar.
@Composable
fun PantallaPrincipal() { // Cambiado de PantallaListar a un nombre más general

    // 'pantalla' controla qué Composable se muestra: "listar" o "agregar"
    var pantalla by remember { mutableStateOf("listar") }

    // 'lista' almacena los productos obtenidos de Firebase
    val lista = remember { mutableStateListOf<Producto>() }

    // LaunchedEffect se usa para cargar los datos de forma segura una sola vez o cuando sea necesario
    LaunchedEffect(pantalla) {
        // Recarga la lista solo cuando volvemos a la pantalla "listar"
        if (pantalla == "listar") {
            FirebaseService.getProductos { productosObtenidos ->
                lista.clear()
                lista.addAll(productosObtenidos)
            }
        }
    }

    // Navegación básica usando un 'when'
    when (pantalla) {
        "listar" -> PantallaListar(
            listaDeProductos = lista,
            onAgregarProductoClick = { pantalla = "agregar" }
        )
        "agregar" -> AgregarProducto(
            onProductoGuardado = {
                // Cuando se guarda un producto, volvemos a la pantalla de la lista
                pantalla = "listar"
                // El LaunchedEffect se encargará de recargar la lista
            }
        )
    }
}

private fun SnapshotStateList<Producto>.addAll(elements: List<FirebaseService.Producto>) {}

// --- COMPOSABLE PARA MOSTRAR LA LISTA ---
// Este Composable solo se preocupa de mostrar la lista y el botón de agregar.
@Composable
fun PantallaListar(
    listaDeProductos: List<Producto>,
    onAgregarProductoClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.padding(16.dp)) {

        Button(
            onClick = onAgregarProductoClick, // Llama a la función que cambia de pantalla
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Agregar Producto")
        }

        Spacer(Modifier.height(20.dp))

        LazyColumn {
            items(listaDeProductos) { item ->
                Card(
                    Modifier
                        .padding(vertical = 8.dp)
                        .fillMaxWidth()
                ) {
                    Column(Modifier.padding(12.dp)) {
                        Text("Nombre: ${item.nombre}")
                        Text("Precio: ${item.precio}")
                    }
                }
            }
        }
    }
}

// --- COMPOSABLE PARA EL FORMULARIO DE AGREGAR ---
// Este es un esqueleto. Deberías añadir aquí los TextField para el nombre y el precio.
@Composable
fun AgregarProducto(
    onProductoGuardado: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(modifier.padding(16.dp)) {
        Text("Aquí va el formulario para agregar un nuevo producto.")
        Spacer(Modifier.height(20.dp))
        Button(
            onClick = {
                // Aquí iría la lógica para guardar el producto en Firebase
                // Y una vez guardado, se llama a la función de callback.
                onProductoGuardado()
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar Producto")
        }
    }
}


// --- VISTA PREVIA (Preview) ---
// Esto te permite ver cómo luce tu `PantallaPrincipal` en Android Studio sin ejecutar la app.
@Preview(showBackground = true)
@Composable
fun PreviewPantallaPrincipal() {
    PantallaPrincipal()
}
