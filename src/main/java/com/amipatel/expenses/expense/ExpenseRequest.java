package com.amipatel.expenses.expense;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;
import java.time.LocalDate;

public record ExpenseRequest(
        @NotBlank @Size(max = 100) String title,
        @NotNull @Positive BigDecimal amount,
        @NotNull Category category,
        @NotNull @PastOrPresent LocalDate spentOn) { }