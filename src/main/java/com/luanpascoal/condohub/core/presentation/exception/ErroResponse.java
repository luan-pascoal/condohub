package com.luanpascoal.condohub.core.presentation.exception;

import java.time.LocalDateTime;

public record ErroResponse(
        String timestamp,
        int status,
        String erro,
        String mensagem
) {
    // Construtor inteligente para já pegar a hora exata do erro
    public ErroResponse(int status, String erro, String mensagem) {
        this(LocalDateTime.now().toString(), status, erro, mensagem);
    }
}