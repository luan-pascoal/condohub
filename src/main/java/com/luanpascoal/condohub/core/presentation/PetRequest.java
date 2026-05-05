package com.luanpascoal.condohub.core.presentation;

import jakarta.validation.constraints.NotBlank;

public record PetRequest(
        @NotBlank(message = "O nome do pet é obrigatório") String nome,
        @NotBlank(message = "A espécie é obrigatória (ex: Cachorro, Gato)") String especie,
        @NotBlank(message = "A raça é obrigatória") String raca
) {}