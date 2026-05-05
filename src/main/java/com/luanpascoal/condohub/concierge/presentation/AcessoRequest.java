package com.luanpascoal.condohub.concierge.presentation;

import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record AcessoRequest(
        @NotNull(message = "O ID do visitante é obrigatório") UUID visitanteId,
        @NotNull(message = "O ID da unidade de destino é obrigatório") UUID unidadeId
) {}