package com.visualstudioex3.appprueba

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

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SemaforoVisual()
        }
    }
}

@Composable
fun SemaforoVisual() {
    // 1. Estado: Controla el color del fondo y el texto PARA MOSTRAR EN CLASE
    var colorFondo by remember { mutableStateOf(Color.Gray) }
    var estadoTexto by remember { mutableStateOf("Pulsa para iniciar") }

    // 2. Interfaz Visual
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo) // Cambia dinámicamente el color de toda la pantalla
            .padding(20.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = estadoTexto,
            style = MaterialTheme.typography.displaySmall,
            color = if (colorFondo == Color.Black) Color.White else Color.Black
        )

        Spacer(modifier = Modifier.height(40.dp))

        // Botones con lógica de cambio de estado
        Button(
            onClick = {
                colorFondo = Color.Green
                estadoTexto = "¡ADELANTE!"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Text("PONER VERDE")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                colorFondo = Color.Yellow
                estadoTexto = "¡ATENCION!"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Text("PONER AMARILLO")
        }

        Spacer(modifier = Modifier.height(10.dp))

        Button(
            onClick = {
                colorFondo = Color.Red
                estadoTexto = "¡ALTO!"
            },
            colors = ButtonDefaults.buttonColors(containerColor = Color.DarkGray)
        ) {
            Text("PONER ROJO")
        }
    }
}