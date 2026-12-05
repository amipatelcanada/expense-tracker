package com.amipatel.expenses.expense;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import java.math.BigDecimal;

@Component
public class BudgetAlertListener {

    private static final Logger log = LoggerFactory.getLogger(BudgetAlertListener.class);
    private static final BigDecimal LIMIT = new BigDecimal("500");

    @EventListener                                   // runs when an ExpenseCreatedEvent is published
    public void onExpenseCreated(ExpenseCreatedEvent e) {
        if (e.amount().compareTo(LIMIT) > 0) {
            log.warn("BUDGET ALERT: user={} spent {} (expense id={})",
                    e.username(), e.amount(), e.id());
        }
    }
}