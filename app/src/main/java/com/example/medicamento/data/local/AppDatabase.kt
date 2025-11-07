package com.example.medicamento.data.local

import androidx.room.Database
import androidx.room.RoomDatabase

@Database(entities = [Medication::class], version = 1)
abstract class AppDatabase : RoomDatabase() {
    abstract fun medicationDao(): MedicationDao
}
