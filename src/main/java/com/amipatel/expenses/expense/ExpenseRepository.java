package com.amipatel.expenses.expense;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import java.util.List;
import java.util.Optional;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {

    List<Expense> findByUsernameOrderBySpentOnDesc(String username);

    Optional<Expense> findByIdAndUsername(Long id, String username);

    // SQL practice: total per category for one user
    @Query("""
           SELECT new com.amipatel.expenses.expense.CategoryTotal(e.category, SUM(e.amount))
           FROM Expense e
           WHERE e.username = :username
           GROUP BY e.category
           ORDER BY SUM(e.amount) DESC
           """)
    List<CategoryTotal> totalsByCategory(@Param("username") String username);
}