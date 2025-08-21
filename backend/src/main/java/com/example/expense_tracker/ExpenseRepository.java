package com.example.expense_tracker;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface ExpenseRepository extends JpaRepository<Expense, Long> {
    // This interface will automatically provide CRUD operations for Expense entities.
    // Additional custom query methods can be defined here if needed.

    List<Expense> findAllByOrderByDateDescIdDesc();
    List<Expense> findByDateBetweenOrderByDateDescIdDesc(LocalDate start, LocalDate end);

    @Query("select coalesce(sum(e.amount),0) from Expense e")
    BigDecimal sumAll();

    @Query("select coalesce(sum(e.amount),0) from Expense e where e.date between :start and :end")
    BigDecimal sumByDateBetween(LocalDate start, LocalDate end);
}
