package com.amipatel.expenses.expense;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
public class ExpenseController {

    private final ExpenseService service;

    public ExpenseController(ExpenseService service) { this.service = service; }

    @PostMapping("/api/expenses")
    @ResponseStatus(HttpStatus.CREATED)
    public ExpenseResponse add(@Valid @RequestBody ExpenseRequest req, Authentication auth) {
        return service.add(req, auth.getName());
    }

    @GetMapping("/api/expenses")
    public List<ExpenseResponse> mine(Authentication auth) {
        return service.mine(auth.getName());
    }

    @GetMapping("/api/expenses/totals")
    public List<CategoryTotal> totals(Authentication auth) {
        return service.totals(auth.getName());
    }

    @DeleteMapping("/api/expenses/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id, Authentication auth) {
        service.delete(id, auth.getName());
    }

    @GetMapping("/api/admin/expenses")
    public List<ExpenseResponse> all() {
        return service.all();
    }
}