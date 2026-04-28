package com.example.budgetapp.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "expenses")
data class ExpenseEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val title: String,
    val amount: Double,
    val expenseDate: Long,
    val startTime: String,
    val endTime: String,
    val description: String,
    val categoryId: Long,
    val categoryName: String,
    val photoUri: String? = null
)
