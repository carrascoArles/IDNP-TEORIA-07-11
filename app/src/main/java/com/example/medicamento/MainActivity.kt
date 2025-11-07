package com.example.medicamento

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

import android.content.Context
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.text.input.KeyboardType
import com.example.medicamento.ui.theme.MedicamentoTheme

// Modelo de datos
data class Medicamento(
    val nombre: String,
    val hora: String,
    val dosis: String,
    val frecuencia: String
)

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val sharedPreferences = getSharedPreferences("config", Context.MODE_PRIVATE)
        val savedFontSize = sharedPreferences.getFloat("font_size", 18f)

        setContent {
            MedicamentoTheme {
                AppContent(sharedPreferences, savedFontSize)
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AppContent(sharedPreferences: android.content.SharedPreferences, initialFontSize: Float) {
    var nombre by remember { mutableStateOf("") }
    var hora by remember { mutableStateOf("") }
    var dosis by remember { mutableStateOf("") }
    var frecuencia by remember { mutableStateOf("") }
    var fontSize by remember { mutableFloatStateOf(initialFontSize) }

    val medicamentos = remember { mutableStateListOf<Medicamento>() }

    // Guardar en SharedPreferences cada vez que se cambia el tamaño
    LaunchedEffect(fontSize) {
        sharedPreferences.edit().putFloat("font_size", fontSize).apply()
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recordatorio de Medicamentos", fontSize = fontSize.sp) }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .padding(padding)
                .padding(16.dp)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // ---------- Entradas ----------
            OutlinedTextField(
                value = nombre,
                onValueChange = { nombre = it },
                label = { Text("Nombre del medicamento", fontSize = fontSize.sp) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = hora,
                onValueChange = { hora = it },
                label = { Text("Hora", fontSize = fontSize.sp) },
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = dosis,
                onValueChange = { dosis = it },
                label = { Text("Dosis", fontSize = fontSize.sp) },
                modifier = Modifier.fillMaxWidth()
            )

            OutlinedTextField(
                value = frecuencia,
                onValueChange = { frecuencia = it },
                label = { Text("Frecuencia (ej. cada 8h)", fontSize = fontSize.sp) },
                modifier = Modifier.fillMaxWidth()
            )

            Spacer(modifier = Modifier.height(12.dp))

            // ---------- Botón ----------
            Button(onClick = {
                if (nombre.isNotEmpty() && hora.isNotEmpty()) {
                    medicamentos.add(Medicamento(nombre, hora, dosis, frecuencia))
                    nombre = ""
                    hora = ""
                    dosis = ""
                    frecuencia = ""
                }
            }) {
                Text("Registrar", fontSize = fontSize.sp)
            }

            Spacer(modifier = Modifier.height(24.dp))

            // ---------- Slider de tamaño ----------
            Text("Ajustar tamaño de texto: ${fontSize.toInt()} sp", fontSize = fontSize.sp)
            Slider(
                value = fontSize,
                onValueChange = { fontSize = it },
                valueRange = 12f..36f,
                modifier = Modifier.padding(horizontal = 16.dp)
            )

            Spacer(modifier = Modifier.height(20.dp))

            // ---------- Lista ----------
            Text("Medicamentos Registrados", fontSize = fontSize.sp)
            LazyColumn {
                items(medicamentos) { med ->
                    Card(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 6.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surfaceVariant)
                    ) {
                        Column(modifier = Modifier.padding(8.dp)) {
                            Text("💊 ${med.nombre}", fontSize = fontSize.sp)
                            Text("⏰ Hora: ${med.hora}", fontSize = fontSize.sp)
                            Text("💧 Dosis: ${med.dosis}", fontSize = fontSize.sp)
                            Text("🔁 Frecuencia: ${med.frecuencia}", fontSize = fontSize.sp)
                        }
                    }
                }
            }
        }
    }
}
