package com.luanpascoal.condohub.resident.presentation;

import com.luanpascoal.condohub.resident.domain.Morador;
import java.util.UUID;

public record MoradorResponse(UUID id, String nome, String email, UUID unidadeId) {

    // Tradutor de Entidade para DTO (escondemos o CPF por segurança!)
    public static MoradorResponse de(Morador morador) {
        return new MoradorResponse(
                morador.getId(),
                morador.getNome(),
                morador.getEmail(),
                morador.getUnidade().getId()
        );
    }
}