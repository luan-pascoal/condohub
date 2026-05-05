package com.luanpascoal.condohub.recreation.presentation;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.util.UUID;

public record ReservaRequest(
        @NotNull(message = "A unidade é obrigatória") UUID unidadeId,
        @NotNull(message = "A área comum é obrigatória") UUID areaComumId,
        @NotNull(message = "A data da reserva é obrigatória") LocalDate dataReserva
) {}