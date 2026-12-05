package com.amipatel.expenses;

import com.amipatel.expenses.error.ExpenseNotFoundException;
import com.amipatel.expenses.expense.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.context.ApplicationEventPublisher;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class ExpenseServiceTest {

    @Mock ExpenseRepository repo;               // fake database
    @Mock ApplicationEventPublisher events;     // fake event sender
    ExpenseService service;                     // the REAL class we test

    @BeforeEach
    void setUp() {                              // runs before every test
        service = new ExpenseService(repo, events);
    }

    @Test
    void add_savesForUser_andPublishesEvent() {
        // Arrange: when save() is called, give back the same expense
        when(repo.save(any(Expense.class))).thenAnswer(inv -> inv.getArgument(0));
        ExpenseRequest req = new ExpenseRequest("Lunch", new BigDecimal("15"),
                Category.FOOD, LocalDate.now());
        // Act
        ExpenseResponse r = service.add(req, "asha");
        // Assert: saved for asha, and an event was sent
        assertEquals("asha", r.username());
        verify(events).publishEvent(any(ExpenseCreatedEvent.class));
    }

    @Test
    void delete_someoneElsesExpense_throws() {
        // Arrange: ravi has no expense with id 1
        when(repo.findByIdAndUsername(1L, "ravi")).thenReturn(Optional.empty());
        // Act + Assert: deleting must fail, and nothing is deleted
        assertThrows(ExpenseNotFoundException.class, () -> service.delete(1L, "ravi"));
        verify(repo, never()).delete(any());
    }

    @Test
    void totals_comeFromRepository() {
        List<CategoryTotal> data = List.of(new CategoryTotal(Category.RENT, new BigDecimal("1200")));
        when(repo.totalsByCategory("asha")).thenReturn(data);

        assertEquals(data, service.totals("asha"));
    }
}