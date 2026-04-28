package com.example.budgetapp.data

import androidx.lifecycle.LiveData
import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.budgetapp.model.CategoryEntity
import com.example.budgetapp.model.ExpenseEntity
import com.example.budgetapp.model.MonthlyGoalEntity
import com.example.budgetapp.model.UserEntity

@Dao
interface BudgetDao {
    // User records support the required local login instead of a cloud auth provider.
    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertUser(user: UserEntity): Long

    @Query("SELECT * FROM users WHERE username = :username LIMIT 1")
    suspend fun getUserByUsername(username: String): UserEntity?

    @Query("SELECT * FROM users WHERE username = :username AND password = :password LIMIT 1")
    suspend fun authenticateUser(username: String, password: String): UserEntity?

    @Query("SELECT * FROM users WHERE id = :userId LIMIT 1")
    suspend fun getUserById(userId: Long): UserEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCategory(category: CategoryEntity): Long

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertCategories(categories: List<CategoryEntity>)

    @Query("SELECT * FROM categories WHERE userId = :userId ORDER BY name ASC")
    fun getCategories(userId: Long): LiveData<List<CategoryEntity>>

    @Query("SELECT COUNT(*) FROM categories WHERE userId = :userId")
    suspend fun getCategoryCount(userId: Long): Int

    @Query("SELECT * FROM categories WHERE userId = :userId ORDER BY name ASC")
    suspend fun getCategoriesNow(userId: Long): List<CategoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertExpense(expense: ExpenseEntity)

    // Range queries drive both the history screen and category-total reporting requirement.
    @Query(
        "SELECT * FROM expenses WHERE userId = :userId AND expenseDate BETWEEN :start AND :end " +
            "ORDER BY expenseDate DESC, startTime ASC"
    )
    fun getExpensesByPeriod(userId: Long, start: Long, end: Long): LiveData<List<ExpenseEntity>>

    @Query("SELECT * FROM expenses WHERE userId = :userId ORDER BY expenseDate DESC, id DESC LIMIT :limit")
    fun getRecentExpenses(userId: Long, limit: Int): LiveData<List<ExpenseEntity>>

    @Query(
        "SELECT categoryName, COALESCE(SUM(amount), 0) AS total " +
            "FROM expenses WHERE userId = :userId AND expenseDate BETWEEN :start AND :end " +
            "GROUP BY categoryName ORDER BY total DESC"
    )
    fun getCategoryTotals(userId: Long, start: Long, end: Long): LiveData<List<CategorySpending>>

    @Query("SELECT COALESCE(SUM(amount), 0) FROM expenses WHERE userId = :userId AND expenseDate BETWEEN :start AND :end")
    fun getTotalSpent(userId: Long, start: Long, end: Long): LiveData<Double>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveMonthlyGoal(goal: MonthlyGoalEntity)

    @Query("SELECT * FROM monthly_goals WHERE userId = :userId AND monthKey = :monthKey LIMIT 1")
    fun getMonthlyGoal(userId: Long, monthKey: String): LiveData<MonthlyGoalEntity?>

    @Query("SELECT * FROM monthly_goals WHERE userId = :userId AND monthKey = :monthKey LIMIT 1")
    suspend fun getMonthlyGoalNow(userId: Long, monthKey: String): MonthlyGoalEntity?
}
