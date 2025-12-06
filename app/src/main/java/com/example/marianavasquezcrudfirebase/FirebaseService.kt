// Archivo: com/example/marianavasquezcrudfirebase/FirebaseService.kt
package com.example.marianavasquezcrudfirebase

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.SetOptions

object FirebaseService {

    private val db = FirebaseFirestore.getInstance()
    private const val COLLECTION_NAME = "productos"

    // --- Data Class (Mapeo de Firestore) ---
    // Mantenemos precio como String para simplificar el TextField de Compose
    data class Producto(
        val id: String = "",
        val nombre: String = "",
        val precio: String = ""
    )

    // 1. OBTENER / LEER (Read)
    fun getProductos(onComplete: (List<Producto>) -> Unit) {
        db.collection(COLLECTION_NAME)
            .get()
            .addOnSuccessListener { result ->
                val listaProductos = result.documents.map { document ->
                    Producto(
                        id = document.id,
                        nombre = document.getString("nombre") ?: "",
                        precio = document.getString("precio") ?: "0"
                    )
                }
                onComplete(listaProductos)
            }
            .addOnFailureListener {
                // Manejar error de lectura
                onComplete(emptyList())
            }
    }

    // 2. AGREGAR (Create)
    fun agregarProducto(nombre: String, precio: String, onComplete: () -> Unit) {
        val nuevoProducto = hashMapOf(
            "nombre" to nombre,
            "precio" to precio
        )
        // Firestore generará un ID automáticamente
        db.collection(COLLECTION_NAME)
            .add(nuevoProducto)
            .addOnSuccessListener { onComplete() }
            .addOnFailureListener { onComplete() } // Manejo simple del error
    }

    // 3. EDITAR / ACTUALIZAR (Update)
    fun editarProducto(id: String, nombre: String, precio: String, onComplete: () -> Unit) {
        val datosActualizados = hashMapOf(
            "nombre" to nombre,
            "precio" to precio
        )
        // Usa SetOptions.merge() para actualizar solo los campos proporcionados
        db.collection(COLLECTION_NAME).document(id)
            .set(datosActualizados, SetOptions.merge())
            .addOnSuccessListener { onComplete() }
            .addOnFailureListener { onComplete() }
    }

    // 4. ELIMINAR (Delete)
    fun eliminarProducto(id: String, onComplete: () -> Unit) {
        db.collection(COLLECTION_NAME).document(id)
            .delete()
            .addOnSuccessListener { onComplete() }
            .addOnFailureListener { onComplete() }
    }
}