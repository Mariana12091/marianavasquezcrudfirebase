// Archivo: com/example/marianavasquezcrudfirebase/PantallaEditarProducto.kt
package com.example.marianavasquezcrudfirebase

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.marianavasquezcrudfirebase.FirebaseService.Producto


@Composable
fun PantallaEditarProducto(
    producto: Producto,
    onEditado: () -> Unit,
    onVolver: () -> Unit
) {
    // Estados inicializados con los valores del producto que se pasa
    var nombre by remember { mutableStateOf(producto.nombre) }
    var precio by remember { mutableStateOf(producto.precio) }
    val isEnabled = nombre.isNotBlank() && precio.isNotBlank()

    Column(Modifier.padding(20.dp)) {

        Text(
            text = "Editar Producto: ${producto.id}",
            style = MaterialTheme.typography.titleLarge
        )

        Spacer(Modifier.height(20.dp))

        // Campo nombre
        OutlinedTextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(16.dp))

        // Campo precio
        OutlinedTextField(
            value = precio,
            onValueChange = { newValue ->
                precio = newValue.filter { it.isDigit() || it == '.' }
            },
            label = { Text("Precio") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        // Botón guardar edición
        Button(
            onClick = {
                FirebaseService.editarProducto(
                    id = producto.id,
                    nombre = nombre,
                    precio = precio
                ) {
                    onEditado()
                }
            },
            enabled = isEnabled,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("💾 Guardar Cambios")
        }

        Spacer(Modifier.height(16.dp))

        // Volver
        OutlinedButton(
            onClick = onVolver,
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Cancelar")
        }
    }
}