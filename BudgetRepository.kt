package com.example.budgetapp.data

import androidx.lifecycle.LiveData
import com.example.budgetapp.model.CategoryEntity
import com.example.budgetapp.model.ExpenseEntity
import com.example.budgetapp.model.MonthlyGoalEntity
import com.example.budgetapp.model.UserEntity

class BudgetRepository(private val budgetDao: BudgetDao) {

    suspend fun registerUser(user: UserEntity): Long = budgetDao.insertUser(user)

    suspend fun getUserByUsername(username: String): UserEntity? = budgetDao.getUserByUsername(username)

    suspend fun authenticateUser(username: String, password: String): UserEntity? =
        budgetDao.authenticateUser(username, password)

    suspend fun getUserById(userId: Long): UserEntity? = budgetDao.getUserById(userId)

    suspend fun addCategory(category: CategoryEntity): Long = budgetDao.insertCategory(category)

    suspend fun addDefaultCategories(userId: Long) {
        val defaults = listOf("Food", "Transport", "Utilities", "Entertainment", "Health")
            .map { CategoryEntity(userId = userId, name = it) }
        budgetDao.insertCategories(defaults)
    }

    fun observeCategories(userId: Long): LiveData<List<CategoryEntity>> = budgetDao.getCategories(userId)

    suspend fun getCategoriesNow(userId: Long): List<CategoryEntity> = budgetDao.getCategoriesNow(userId)

    suspend fun getCategoryCount(userId: Long): Int = budgetDao.getCategoryCount(userId)

    suspend fun addExpense(expense: ExpenseEntity) = budgetDao.insertExpense(expense)

    fun observeRecentExpenses(userId: Long, limit: Int): LiveData<List<ExpenseEntity>> =
        budgetDao.getRecentExpenses(userId, limit)

    fun observeExpensesByPeriod(userId: Long, start: Long, end: Long): LiveData<List<ExpenseEntity>> =
        budgetDao.getExpensesByPeriod(userId, start, end)

    fun observeCategoryTotals(userId: Long, start: Long, end: Long): LiveData<List<CategorySpending>> =
        budgetDao.getCategoryTotals(userId, start, end)

    fun observeTotalSpent(userId: Long, start: Long, end: Long): LiveData<Double> =
        budgetDao.getTotalSpent(userId, start, end)

    suspend fun saveMonthlyGoal(goal: MonthlyGoalEntity) = budgetDao.saveMonthlyGoal(goal)

    fun observeMonthlyGoal(userId: Long, monthKey: String): LiveData<MonthlyGoalEntity?> =
        budgetDao.getMonthlyGoal(userId, monthKey)

    suspend fun getMonthlyGoalNow(userId: Long, monthKey: String): MonthlyGoalEntity? =
        budgetDao.getMonthlyGoalNow(userId, monthKey)
}
