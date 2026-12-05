package com.amipatel.expenses.expense;

import com.amipatel.expenses.error.ExpenseNotFoundException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
public class ExpenseService {

    private static final Logger log = LoggerFactory.getLogger(ExpenseService.class);

    private final ExpenseRepository repo;
    private final ApplicationEventPublisher events;

    public ExpenseService(ExpenseRepository repo, ApplicationEventPublisher events) {
        this.repo = repo;
        this.events = events;
    }

    @Transactional
    @CacheEvict(value = "totals", key = "#username")       // totals changed: forget the old ones
    public ExpenseResponse add(ExpenseRequest req, String username) {
        Expense saved = repo.save(new Expense(req.title(), req.amount(), req.category(),
                req.spentOn(), username));
        events.publishEvent(new ExpenseCreatedEvent(saved.getId(), username, saved.getAmount()));
        log.info("Expense added id={} user={}", saved.getId(), username);
        return ExpenseResponse.from(saved);
    }

    public List<ExpenseResponse> mine(String username) {
        return repo.findByUsernameOrderBySpentOnDesc(username).stream()
                .map(ExpenseResponse::from)
                .toList();
    }

    @Cacheable(value = "totals", key = "#username")         // 2nd call: no database query
    public List<CategoryTotal> totals(String username) {
        return repo.totalsByCategory(username);
    }

    @Transactional
    @CacheEvict(value = "totals", key = "#username")
    public void delete(Long id, String username) {
        Expense e = repo.findByIdAndUsername(id, username)  // only your own expenses
                .orElseThrow(() -> new ExpenseNotFoundException(id));
        repo.delete(e);
        log.info("Expense deleted id={} user={}", id, username);
    }

    public List<ExpenseResponse> all() {                   // for ADMIN only (Hour 4)
        return repo.findAll().stream().map(ExpenseResponse::from).toList();
    }
}
