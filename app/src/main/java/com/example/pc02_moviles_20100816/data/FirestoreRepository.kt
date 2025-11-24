package com.example.pc2_moviles_20100816.data

import com.google.firebase.firestore.FirebaseFirestore
import kotlinx.coroutines.tasks.await

class FirestoreRepository {

    private val db = FirebaseFirestore.getInstance()
    private val collection = db.collection("equipos")

    suspend fun agregarEquipo(equipo: Equipo) {
        collection.add(equipo).await()
    }

    suspend fun obtenerEquipos(): List<Equipo> {
        val snapshot = collection.get().await()
        return snapshot.toObjects(Equipo::class.java)
    }
}
