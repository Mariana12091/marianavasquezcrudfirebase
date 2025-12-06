// Archivo: com/example/marianavasquezcrudfirebase/PantallaVerProducto.kt
package com.example.marianavasquezcrudfirebase

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.* // Incluye todas las utilidades de Compose
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.marianavasquezcrudfirebase.FirebaseService.Producto
// NOTA: Las importaciones redundantes de Compose se eliminaron.

@Composable
fun PantallaVerProducto(
    producto: Producto,
    onEditar: (Producto) -> Unit,
    onEliminar: (String) -> Unit,
    onVolver: () -> Unit
) {
    Column(Modifier.padding(20.dp)) {
        // ... (resto del código)

        // Botón Eliminar (rojo)
        Button(
            onClick = {
                // Usa producto.id directamente, que ya no es nullable en la data class
                onEliminar(producto.id) // Llama a la función de eliminación en el navegador
            },
            modifier = Modifier.fillMaxWidth(),
            colors = ButtonDefaults.buttonColors(MaterialTheme.colorScheme.error)
        ) {
            Text("🗑️ Eliminar")
        }

        // ... (resto del código)
    }
}