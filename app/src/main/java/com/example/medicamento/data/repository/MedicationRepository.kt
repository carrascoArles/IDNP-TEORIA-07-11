package com.example.medicamento.data.repository

import com.example.medicamento.data.local.Medication
import com.example.medicamento.data.local.MedicationDao
import kotlinx.coroutines.flow.Flow

class MedicationRepository(private val dao: MedicationDao) {
    suspend fun insert(medication: Medication) = dao.insertMedication(medication)
    fun getAll(): Flow<List<Medication>> = dao.getAllMedications()
}
