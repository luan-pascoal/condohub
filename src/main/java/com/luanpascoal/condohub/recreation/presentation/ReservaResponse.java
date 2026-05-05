package com.luanpascoal.condohub.recreation.presentation;

import com.luanpascoal.condohub.recreation.domain.Reserva;
import java.util.UUID;

public record ReservaResponse(
        UUID id,
        String dataReserva,
        String espaco,
        String apartamento
) {
    public static ReservaResponse de(Reserva reserva) {
        return new ReservaResponse(
                reserva.getId(),
                reserva.getDataReserva().toString(),
                reserva.getAreaComum().getNome(),
                reserva.getUnidade().getNumero()
        );
    }
}