package com.example.lab13animaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.lab13animaciones.ui.theme.Lab13AnimacionesTheme
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.runtime.*
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.animation.animateColorAsState
import androidx.compose.animation.core.tween
import androidx.compose.material3.MaterialTheme
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.ui.unit.dp
import androidx.compose.ui.Alignment
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Arrangement

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Lab13AnimacionesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Ejercicio4(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

enum class Estado { Cargando, Contenido, Error }

@Composable
fun Ejercicio4(modifier: Modifier = Modifier) {
    var estado by remember { mutableStateOf(Estado.Cargando) }

    Column(
        modifier = modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
            Button(onClick = { estado = Estado.Cargando }) {
                Text("Cargando")
            }
            Button(onClick = { estado = Estado.Contenido }) {
                Text("Contenido")
            }
            Button(onClick = { estado = Estado.Error }) {
                Text("Error")
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        AnimatedContent(
            targetState = estado,
            transitionSpec = {
                fadeIn(animationSpec = tween(600)) togetherWith
                        fadeOut(animationSpec = tween(600))
            },
            label = "contentAnimation"
        ) { targetState ->
            when (targetState) {
                Estado.Cargando -> Text(
                    text = "⏳ Cargando...",
                    style = MaterialTheme.typography.headlineMedium
                )
                Estado.Contenido -> Text(
                    text = "✅ ¡Contenido listo!",
                    style = MaterialTheme.typography.headlineMedium
                )
                Estado.Error -> Text(
                    text = "❌ Error al cargar",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
    }
}