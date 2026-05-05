package com.luanpascoal.condohub.recreation.presentation;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public record AreaComumRequest(
        @NotBlank(message = "O nome do espaço é obrigatório") String nome,
        @Min(value = 1, message = "A capacidade deve ser de pelo menos 1 pessoa") int capacidadeMaxima
) {}