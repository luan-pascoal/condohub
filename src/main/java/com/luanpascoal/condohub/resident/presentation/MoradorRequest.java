package com.luanpascoal.condohub.resident.presentation;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.util.UUID;

public record MoradorRequest(
        @NotBlank(message = "O nome é obrigatório") String nome,
        @NotBlank(message = "O CPF é obrigatório") String cpf,
        @NotBlank(message = "O email é obrigatório") @Email(message = "Email inválido") String email,
        @NotNull(message = "O ID da unidade (apartamento) é obrigatório") UUID unidadeId
) {}