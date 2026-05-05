package com.luanpascoal.condohub.security.presentation;

import com.luanpascoal.condohub.security.domain.PerfilAcesso;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record RegistroRequest(
        @NotBlank(message = "O login é obrigatório") String login,
        @NotBlank(message = "A senha é obrigatória") String senha,
        @NotNull(message = "O perfil de acesso é obrigatório") PerfilAcesso perfil
) {}