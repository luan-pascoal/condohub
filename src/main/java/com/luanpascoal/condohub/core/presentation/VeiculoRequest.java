package com.luanpascoal.condohub.core.presentation;

import jakarta.validation.constraints.NotBlank;

public record VeiculoRequest(
        @NotBlank(message = "A placa é obrigatória") String placa,
        @NotBlank(message = "O modelo é obrigatório") String modelo,
        @NotBlank(message = "A cor é obrigatória") String cor
) {}