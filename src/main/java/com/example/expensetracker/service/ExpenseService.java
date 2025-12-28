package com.example.expensetracker.service;

import com.example.expensetracker.entity.Expense;
import com.example.expensetracker.repository.ExpenseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service // Tells Spring to manage this class
public class ExpenseService {

    @Autowired // Inject the Repository here
    private ExpenseRepository repository;

    // 1. Get all expenses
    public List<Expense> getAllExpenses() {
        return repository.findAll();
    }

    // 2. Save an expense
    public Expense saveExpense(Expense expense) {
        return repository.save(expense);
    }

    // 3. Delete an expense
    public void deleteExpense(Long id) {
        repository.deleteById(id);
    }
}