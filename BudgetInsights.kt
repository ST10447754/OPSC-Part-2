package com.example.budgetapp.utils

import com.example.budgetapp.data.CategorySpending
import kotlin.math.max
import kotlin.math.min

object BudgetInsights {
    fun registrationError(username: String, password: String, confirmPassword: String): String? {
        return when {
            username.isBlank() -> "Username is required."
            username.length < 3 -> "Username must be at least 3 characters."
            password.length < 4 -> "Password must be at least 4 characters."
            password != confirmPassword -> "Passwords do not match."
            else -> null
        }
    }

    fun expenseError(
        title: String,
        amountText: String,
        dateText: String,
        startTime: String,
        endTime: String,
        description: String,
        hasCategory: Boolean
    ): String? {
        return when {
            title.isBlank() -> "Expense title is required."
            amountText.toDoubleOrNull() == null || amountText.toDoubleOrNull()!! <= 0.0 ->
                "Enter a valid amount greater than zero."
            dateText.isBlank() -> "Please choose an expense date."
            startTime.isBlank() || endTime.isBlank() -> "Please capture both start and end times."
            description.isBlank() -> "Description is required."
            !hasCategory -> "Create or select a category first."
            else -> null
        }
    }

    fun maxProgress(spent: Double, maxGoal: Double): Int {
        if (maxGoal <= 0) return 0
        return min(100, ((spent / maxGoal) * 100).toInt())
    }

    fun minProgress(spent: Double, minGoal: Double): Int {
        if (minGoal <= 0) return 0
        return min(100, ((spent / minGoal) * 100).toInt())
    }

    fun badgeMessage(spent: Double, minGoal: Double, maxGoal: Double): String {
        return when {
            maxGoal > 0 && spent > maxGoal -> "Alert: you moved beyond your monthly cap. Trim the next few expenses."
            minGoal > 0 && spent < minGoal -> "Saver Star: you are still below your minimum target."
            spent in minGoal..maxGoal -> "Budget Hero: you are spending inside your target zone."
            else -> "Planner Mode: set your monthly goals to unlock your badge."
        }
    }

    fun points(spent: Double, maxGoal: Double, categoryCount: Int): Int {
        val safetyScore = if (maxGoal <= 0) 40 else max(0, 100 - maxProgress(spent, maxGoal))
        return safetyScore + (categoryCount * 10)
    }

    fun categoryBreakdown(totals: List<CategorySpending>): String {
        if (totals.isEmpty()) return "No category totals available for this period yet."
        return totals.joinToString(separator = "\n") {
            "${it.categoryName}: R ${"%.2f".format(it.total)}"
        }
    }
}
