package com.example.expense_tracker;

import com.example.expense_tracker.dto.CreateExpenseRequest;
import com.example.expense_tracker.dto.UpdateExpenseRequest;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.List;

@Service
public class ExpenseService {
    private final ExpenseRepository repository;

    public ExpenseService(ExpenseRepository repo){
        this.repository = repo;
    }

    public Long add(CreateExpenseRequest request) {
        LocalDate date = (request.date() != null) ? request.date() : LocalDate.now();
        String category = (request.category() != null && !request.category().isBlank()) ? request.category() : "General";
        var e = new Expense();
        e.setDescription(request.description().trim());
        e.setDate(date);
        e.setAmount(request.amount());
        e.setCategory(category.trim());
        return repository.save(e).getId();
    }

    public List<Expense> listAll() {
        return repository.findAllByOrderByDateDescIdDesc();
    }

    public boolean update(Long id, UpdateExpenseRequest request) {
        var e = repository.findById(id).orElse(null);
        if (e == null) return false;
        if (request.category() != null && !request.category().isBlank()) e.setCategory(request.category().trim());
        if (request.description() != null && !request.description().isBlank()) e.setDescription(request.description().trim());
        if (request.amount() != null) e.setAmount(request.amount());
        if (request.date() != null) e.setDate(request.date());
        repository.save(e);
        return true;
    }

    public boolean delete(Long id) {
        if (!repository.existsById(id)) return false;
        repository.deleteById(id);
        return true;
    }

    public BigDecimal total() {
        return repository.sumAll();
    }

    public BigDecimal totalMonth(int month, Integer year) {
        int y = (year != null) ? year : LocalDate.now().getYear();
        var ym = YearMonth.of(y, month);
        return (BigDecimal) repository.findByDateBetweenOrderByDateDescIdDesc(ym.atDay(1), ym.atEndOfMonth());
    }
}
