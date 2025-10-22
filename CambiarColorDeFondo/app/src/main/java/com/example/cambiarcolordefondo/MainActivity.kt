package com.example.cambiarcolordefondo

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Brightness2 // Luna
import androidx.compose.material.icons.filled.WbSunny // Sol

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CambiarColorApp()
        }
    }
}

@Composable
fun CambiarColorApp() {
    var modoOscuro by remember { mutableStateOf(false) }

    // Colores del fondo y del texto según el modo
    val colorFondo = if (modoOscuro) Color(0xFF121212) else Color.White
    val colorTexto = if (modoOscuro) Color.White else Color.Black

    // Ícono del botón según el modo
    val icono = if (modoOscuro) Icons.Filled.WbSunny else Icons.Filled.Brightness2
    val textoModo = if (modoOscuro) "Modo Nocturno" else "Modo Dia"

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo),
        contentAlignment = Alignment.Center
    ) {
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = textoModo,
                color = colorTexto
            )

            Spacer(modifier = Modifier.height(20.dp))

            Button(
                onClick = { modoOscuro = !modoOscuro },
                colors = ButtonDefaults.buttonColors(
                    containerColor = if (modoOscuro) Color.White else Color.DarkGray
                )
            ) {
                Icon(
                    imageVector = icono,
                    contentDescription = null,
                    tint = if (modoOscuro) Color.Yellow else Color.White
                )
            }
        }
    }
}