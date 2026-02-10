package com.example.smartexpensetracker.database;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ExpenseDao {
    @Insert
    void insert(Expense expense);

    @Query("SELECT * FROM expenses ORDER BY date DESC")
    List<Expense> getAllExpenses();

    @Query("SELECT SUM(amount) FROM expenses")
    double getTotalExpense();
    
    @Query("SELECT * FROM expenses WHERE category = :category ORDER BY date DESC")
    List<Expense> getExpensesByCategory(String category);
}
