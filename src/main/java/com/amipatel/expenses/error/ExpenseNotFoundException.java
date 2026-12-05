package com.amipatel.expenses.error;

public class ExpenseNotFoundException extends RuntimeException {
    public ExpenseNotFoundException(Long id) { super("Expense " + id + " not found"); }
}