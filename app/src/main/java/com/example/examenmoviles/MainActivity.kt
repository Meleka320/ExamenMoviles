package com.example.examenmoviles

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.viewModels
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import com.example.examenmoviles.ui.PostScreen
import com.example.examenmoviles.ui.PostViewModel

class MainActivity : ComponentActivity() {

    // Inicializamos el ViewModel usando el delegado 'viewModels()'
    // Esto requiere la dependencia: implementation "androidx.activity:activity-ktx:1.7.2"
    private val viewModel: PostViewModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            // Aplicamos el tema de tu aplicación
            MaterialTheme {
                // Surface es el contenedor base que aplica el color de fondo
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Llamamos a la pantalla que creamos anteriormente
                    PostScreen(viewModel = viewModel)
                }
            }
        }
    }
}