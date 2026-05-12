package com.example.financeiro.dto;

import java.math.BigDecimal;

public record MonthlyTotalResponse(
        String label,
        BigDecimal valor
) {
}