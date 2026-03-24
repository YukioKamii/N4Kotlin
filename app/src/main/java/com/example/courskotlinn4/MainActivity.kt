package com.example.courskotlinn4

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.courskotlinn4.ui.theme.CoursKotlinN4Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CoursKotlinN4Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    VueStatique(modifier = Modifier.padding(innerPadding))
                }
            }
        }
    }
}

@Composable
fun VueStatique(modifier: Modifier = Modifier) {
    var nom by remember { mutableStateOf("") }
    var message by remember { mutableStateOf("Aucun nom validé pour le moment") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Bienvenue sur mon app Kotlin",
            style = MaterialTheme.typography.headlineSmall
        )

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = "Saisissez votre nom puis cliquez sur Valider",
            style = MaterialTheme.typography.bodyMedium
        )

        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = nom,
            onValueChange = { nom = it },
            label = { Text("Votre nom") }
        )

        Spacer(modifier = Modifier.height(16.dp))

        Button(
            onClick = {
                message = if (nom.isNotBlank()) {
                    "Bonjour $nom 👋"
                } else {
                    "Veuillez entrer un nom"
                }
                nom = ""
            }
        ) {
            Text("Valider")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Text(
            text = message,
            style = MaterialTheme.typography.bodyLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun VueStatiquePreview() {
    CoursKotlinN4Theme {
        VueStatique()
    }
}