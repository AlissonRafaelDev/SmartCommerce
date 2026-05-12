package com.example.financeiro.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record Transaction(
        Long id,
        Long userId,
        String descricao,
        String tipo,
        String categoria,
        BigDecimal valor,
        LocalDateTime data
) {}