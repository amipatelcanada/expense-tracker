package com.amipatel.expenses.expense;

import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseResponse(Long id, String title, BigDecimal amount, Category category,
                              LocalDate spentOn, String username) {

    public static ExpenseResponse from(Expense e) {
        return new ExpenseResponse(e.getId(), e.getTitle(), e.getAmount(), e.getCategory(),
                e.getSpentOn(), e.getUsername());
    }
}