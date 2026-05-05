package com.luanpascoal.condohub.core.presentation;

import com.luanpascoal.condohub.core.domain.Condominio;

import java.util.UUID;

// Este é o envelope de SAÍDA. Aqui nós escolhemos a dedo o que a internet pode ver.
public record CondominioResponse(UUID id, String nome, String cnpj) {

    // Método de "tradução": Ele pega uma Entidade do banco e transforma na Vitrine
    public static CondominioResponse de(Condominio condominio) {
        return new CondominioResponse(
                condominio.getId(),
                condominio.getNome(),
                condominio.getCnpj()
        );
    }
}