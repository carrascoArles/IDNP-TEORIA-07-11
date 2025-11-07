package com.example.medicamento.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import androidx.room.Room
import com.example.medicamento.data.local.AppDatabase
import com.example.medicamento.data.local.Medication
import com.example.medicamento.data.repository.MedicationRepository
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

class MedicationViewModel(application: Application) : AndroidViewModel(application) {
    private val db = Room.databaseBuilder(
        application,
        AppDatabase::class.java,
        "medication_db"
    ).build()

    private val repository = MedicationRepository(db.medicationDao())

    val medications = repository.getAll()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    fun addMedication(medication: Medication) {
        viewModelScope.launch {
            repository.insert(medication)
        }
    }
}
