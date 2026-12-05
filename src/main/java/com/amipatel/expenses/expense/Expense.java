package com.amipatel.expenses.expense;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Table(name = "expenses")
public class Expense {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private BigDecimal amount;               // money = BigDecimal, never double

    @Enumerated(EnumType.STRING)
    private Category category;

    private LocalDate spentOn;
    private String username;                 // who owns this expense

    protected Expense() { }

    public Expense(String title, BigDecimal amount, Category category,
                   LocalDate spentOn, String username) {
        this.title = title;
        this.amount = amount;
        this.category = category;
        this.spentOn = spentOn;
        this.username = username;
    }

    public Long getId() { return id; }
    public String getTitle() { return title; }
    public BigDecimal getAmount() { return amount; }
    public Category getCategory() { return category; }
    public LocalDate getSpentOn() { return spentOn; }
    public String getUsername() { return username; }
}