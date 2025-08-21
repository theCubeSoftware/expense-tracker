package com.example.expense_tracker.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;
import java.time.LocalDate;

public record CreateExpenseRequest(
        @NotBlank String description,
        @NotNull @DecimalMin("0.00") BigDecimal amount,
        LocalDate date,          // optional; default = today
        String category
) { }
