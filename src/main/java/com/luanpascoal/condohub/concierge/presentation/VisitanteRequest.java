package com.luanpascoal.condohub.concierge.presentation;

import jakarta.validation.constraints.NotBlank;

public record VisitanteRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotBlank(message = "O CPF é obrigatório") String cpf
) {}