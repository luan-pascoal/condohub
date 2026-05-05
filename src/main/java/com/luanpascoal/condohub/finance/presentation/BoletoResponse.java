package com.luanpascoal.condohub.finance.presentation;

import com.luanpascoal.condohub.finance.domain.Boleto;

import java.math.BigDecimal;
import java.util.UUID;

public record BoletoResponse(
        UUID id,
        String apartamento,
        BigDecimal valor,
        String vencimento,
        String status
) {
    public static BoletoResponse de(Boleto boleto) {
        return new BoletoResponse(
                boleto.getId(),
                boleto.getUnidade().getNumero(),
                boleto.getValor(),
                boleto.getDataVencimento().toString(),
                boleto.getStatus().name()
        );
    }
}