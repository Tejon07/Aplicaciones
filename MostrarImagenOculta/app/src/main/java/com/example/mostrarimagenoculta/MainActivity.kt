package com.example.mostrarimagenoculta

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.dp
import com.example.mostrarimagenoculta.R

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            IntercambiarImagenesApp()
        }
    }
}

@Composable
fun IntercambiarImagenesApp() {
    var mostrarSegunda by remember { mutableStateOf(false) }

    // Obtener el ancho de la pantalla
    val screenWidth = LocalConfiguration.current.screenWidthDp.dp
    val imageHeight = screenWidth * 0.6f // altura proporcional

    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        // Contenedor que superpone las dos imágenes
        Box(
            modifier = Modifier
                .width(screenWidth)
                .height(imageHeight),
            contentAlignment = Alignment.Center
        ) {
            // Imagen 1 (de fondo)
            Image(
                painter = painterResource(id = R.drawable.imagen_1),
                contentDescription = "Imagen 1",
                modifier = Modifier.matchParentSize(),
                contentScale = ContentScale.Crop
            )

            // Imagen 2 (se muestra encima solo cuando está activa)
            if (mostrarSegunda) {
                Image(
                    painter = painterResource(id = R.drawable.imagen_2),
                    contentDescription = "Imagen 2",
                    modifier = Modifier.matchParentSize(),
                    contentScale = ContentScale.Crop
                )
            }
        }

        // Botón para alternar las imágenes
        Box(
            modifier = Modifier
                .align(Alignment.BottomCenter)
                .padding(bottom = 40.dp)
        ) {
            Button(onClick = { mostrarSegunda = !mostrarSegunda }) {
                Text(
                    if (mostrarSegunda)
                        "Mostrar imagen 1"
                    else
                        "Mostrar imagen 2"
                )
            }
        }
    }
}
