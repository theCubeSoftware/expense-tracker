package com.example.expense_tracker;

import com.example.expense_tracker.dto.CreateExpenseRequest;
import com.example.expense_tracker.dto.UpdateExpenseRequest;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ExpenseController {
    private final ExpenseService service;

    public ExpenseController(ExpenseService service) {
        this.service = service;
    }

    @PostMapping("/expenses")
    public ResponseEntity<Long> create(@Valid @RequestBody CreateExpenseRequest request) {
        return ResponseEntity.ok(service.add(request));
    }

    @GetMapping("/expenses")
    public List<Expense> list() {return service.listAll();}

    @PutMapping("/expenses/{id}")
    public ResponseEntity<String> update(@PathVariable Long id, UpdateExpenseRequest request) {
        return service.update(id, request) ? ResponseEntity.ok(("Updated")) : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/expenses/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        return service.delete(id) ? ResponseEntity.ok("Deleted") : ResponseEntity.notFound().build();
    }

    @GetMapping("/summary")
    public ResponseEntity<BigDecimal> summary(@RequestParam(required = false) Integer month,
                                              @RequestParam(required = false) Integer year) {

        if (year == null) return ResponseEntity.ok(service.total());
        return ResponseEntity.ok(service.totalMonth(month, year));
    }
}
