package com.example.pc2_moviles_20100816

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.navigation.compose.rememberNavController
import com.example.pc2_moviles_20100816.navigation.AppNavigation
import com.example.pc2_moviles_20100816.ui.theme.PC2_MOVILES_20100816Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Firebase se inicializa automáticamente al inicio de la app.
        // La llamada explícita a initializeApp(this) ya no es necesaria.

        setContent {
            PC2_MOVILES_20100816Theme {
                val navController = rememberNavController()
                AppNavigation(navController)
            }
        }
    }
}
