package com.luanpascoal.condohub.security.presentation;

import jakarta.validation.constraints.NotBlank;

public record RefreshRequest(
        @NotBlank(message = "O Refresh Token é obrigatório") String refreshToken
) {}