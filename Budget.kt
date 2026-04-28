package com.example.budgetapp.model

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "monthly_goals", indices = [Index(value = ["userId", "monthKey"], unique = true)])
data class MonthlyGoalEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val userId: Long,
    val monthKey: String,
    val minGoal: Double,
    val maxGoal: Double,
    val warningPercent: Int
)
