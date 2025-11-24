package com.example.pc2_moviles_20100816.components

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.pc2_moviles_20100816.data.Equipo

@Composable
fun EquipoItem(equipo: Equipo) {

    Row(modifier = Modifier.padding(10.dp)) {

        Image(
            painter = rememberAsyncImagePainter(equipo.urlEscudo),
            contentDescription = null,
            modifier = Modifier.size(60.dp),
            contentScale = ContentScale.Crop
        )

        Spacer(Modifier.width(15.dp))

        Column {
            Text(text = equipo.nombre)
            Text(text = "Campeonatos: ${equipo.campeonatos}")
        }
    }
}
