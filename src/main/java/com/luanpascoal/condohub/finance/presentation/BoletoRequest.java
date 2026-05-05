package com.luanpascoal.condohub.finance.presentation;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

public record BoletoRequest(
        @NotNull(message = "A unidade é obrigatória") UUID unidadeId,
        @NotNull(message = "O valor é obrigatório") @Positive(message = "O valor deve ser maior que zero") BigDecimal valor,
        @NotNull(message = "A data de vencimento é obrigatória") LocalDate dataVencimento
) {}