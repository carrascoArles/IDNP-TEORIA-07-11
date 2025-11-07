package com.example.medicamento

import android.content.Context
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.medicamento.data.local.Medication
import com.example.medicamento.ui.viewmodel.MedicationViewModel

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MedicationApp(this)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MedicationApp(context: Context, viewModel: MedicationViewModel = viewModel()) {
    var fontSize by remember {
        mutableFloatStateOf(getSavedFontSize(context))
    }

    var name by remember { mutableStateOf("") }
    var dose by remember { mutableStateOf("") }
    var day by remember { mutableStateOf("") }
    var time by remember { mutableStateOf("") }
    var freq by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(title = { Text("Recordatorio de Medicamentos") })
        },
        content = { padding ->
            Column(
                modifier = Modifier
                    .padding(padding)
                    .padding(16.dp),
                horizontalAlignment = Alignment.CenterHorizontally
            ) {
                // Barra de ajuste de tamaño
                Text(
                    "Tamaño de fuente: ${fontSize.toInt()}",
                    fontSize = fontSize.sp,
                    fontWeight = FontWeight.Bold
                )
                Slider(
                    value = fontSize,
                    onValueChange = {
                        fontSize = it
                        saveFontSize(context, it)
                    },
                    valueRange = 12f..40f,
                    modifier = Modifier.padding(vertical = 8.dp)
                )

                OutlinedTextField(value = name, onValueChange = { name = it }, label = { Text("Nombre") })
                OutlinedTextField(value = dose, onValueChange = { dose = it }, label = { Text("Dosis") })
                OutlinedTextField(value = day, onValueChange = { day = it }, label = { Text("Día") })
                OutlinedTextField(value = time, onValueChange = { time = it }, label = { Text("Hora") })
                OutlinedTextField(value = freq, onValueChange = { freq = it }, label = { Text("Frecuencia") })

                Spacer(modifier = Modifier.height(10.dp))

                Button(onClick = {
                    if (name.isNotEmpty()) {
                        viewModel.addMedication(Medication(name = name, dose = dose, day = day, time = time, frequency = freq))
                        name = ""
                        dose = ""
                        day = ""
                        time = ""
                        freq = ""
                    }
                }) {
                    Text("Registrar medicamento", fontSize = fontSize.sp)
                }

                Spacer(modifier = Modifier.height(16.dp))
                Text("Medicamentos registrados:", fontSize = (fontSize + 2).sp, fontWeight = FontWeight.Bold)

                val meds = viewModel.medications.collectAsState().value
                meds.forEach {
                    Text("- ${it.name}: ${it.dose} (${it.day} ${it.time}) cada ${it.frequency}", fontSize = fontSize.sp)
                }
            }
        }
    )
}

fun saveFontSize(context: Context, size: Float) {
    context.getSharedPreferences("settings", Context.MODE_PRIVATE)
        .edit()
        .putFloat("font_size", size)
        .apply()
}

fun getSavedFontSize(context: Context): Float {
    return context.getSharedPreferences("settings", Context.MODE_PRIVATE)
        .getFloat("font_size", 18f)
}

