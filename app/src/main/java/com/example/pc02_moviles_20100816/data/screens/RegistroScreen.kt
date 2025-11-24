package com.example.pc2_moviles_20100816.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import com.example.pc2_moviles_20100816.data.Equipo
import com.example.pc2_moviles_20100816.data.FirestoreRepository
import kotlinx.coroutines.launch

@Composable
fun RegistroScreen(navController: NavController) {

    var nombre by remember { mutableStateOf("") }
    var anio by remember { mutableStateOf("") }
    var campeonatos by remember { mutableStateOf("") }
    var urlEscudo by remember { mutableStateOf("") }

    val repo = FirestoreRepository()
    val scope = rememberCoroutineScope()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp)
    ) {

        TextField(
            value = nombre,
            onValueChange = { nombre = it },
            label = { Text("Nombre del equipo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        TextField(
            value = anio,
            onValueChange = { anio = it },
            label = { Text("Año de fundación") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        TextField(
            value = campeonatos,
            onValueChange = { campeonatos = it },
            label = { Text("Número de campeonatos") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(10.dp))

        TextField(
            value = urlEscudo,
            onValueChange = { urlEscudo = it },
            label = { Text("URL del escudo") },
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(20.dp))

        Button(
            onClick = {
                scope.launch {
                    repo.agregarEquipo(
                        Equipo(
                            nombre,
                            anio.toIntOrNull() ?: 0,
                            campeonatos.toIntOrNull() ?: 0,
                            urlEscudo
                        )
                    )
                    navController.navigate("listado")
                }
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Guardar")
        }
    }
}
