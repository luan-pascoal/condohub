package com.luanpascoal.condohub.concierge.presentation;

import com.luanpascoal.condohub.concierge.domain.Acesso;
import java.util.UUID;

public record AcessoResponse(
        UUID id,
        String dataHoraEntrada,
        String nomeVisitante,
        String apartamentoDestino
) {
    public static AcessoResponse de(Acesso acesso) {
        return new AcessoResponse(
                acesso.getId(),
                acesso.getDataHoraEntrada().toString(),
                acesso.getVisitante().getNome(), // Pegando só o nome!
                acesso.getUnidade().getNumero()  // Pegando só o número do Ap!
        );
    }
}