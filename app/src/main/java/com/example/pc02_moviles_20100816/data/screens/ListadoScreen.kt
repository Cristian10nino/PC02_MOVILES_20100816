package com.example.pc2_moviles_20100816.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.pc2_moviles_20100816.components.EquipoItem
import com.example.pc2_moviles_20100816.data.Equipo
import com.example.pc2_moviles_20100816.data.FirestoreRepository
import kotlinx.coroutines.launch

@Composable
fun ListadoScreen(navController: NavController) {

    val repo = FirestoreRepository()
    var equipos by remember { mutableStateOf(listOf<Equipo>()) }
    val scope = rememberCoroutineScope()

    LaunchedEffect(true) {
        scope.launch {
            equipos = repo.obtenerEquipos()
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {

        Text(
            text = "Equipos",
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.padding(15.dp)
        )

        LazyColumn(modifier = Modifier.weight(1f)) {
            items(equipos) { equipo ->
                EquipoItem(equipo)
            }
        }

        Button(
            onClick = { navController.navigate("registro") },
            modifier = Modifier
                .fillMaxWidth()
                .padding(15.dp)
        ) {
            Text("Nuevo Registro")
        }
    }
}
