package com.amipatel.expenses.expense;

import java.math.BigDecimal;

public record ExpenseCreatedEvent(Long id, String username, BigDecimal amount) { }