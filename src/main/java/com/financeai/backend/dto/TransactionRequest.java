package com.financeai.backend.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

// Record — Java 21. Cria automaticamente construtor, getters, equals, toString
public record TransactionRequest(
        @NotBlank(message = "Descrição é obrigatória")
        String description,

        @NotNull(message = "Valor é obrigatório")
        @Positive(message = "Valor deve ser positivo")
        Double amount,

        @NotBlank(message = "Categoria é obrigatória")
        String category,

        @NotBlank(message = "Tipo é obrigatório")
        String type
) {}