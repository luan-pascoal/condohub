package com.luanpascoal.condohub.security.presentation;

import jakarta.validation.constraints.NotBlank;

public record AuthRequest(
        @NotBlank(message = "O login é obrigatório") String login,
        @NotBlank(message = "A senha é obrigatória") String senha
) {}