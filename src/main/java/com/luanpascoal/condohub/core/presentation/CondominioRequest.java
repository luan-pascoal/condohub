package com.luanpascoal.condohub.core.presentation;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CondominioRequest(

        // @NotBlank: Não deixa ser nulo e nem ser só espaços em branco ("   ")
        @NotBlank(message = "O nome do condomínio é obrigatório e não pode estar em branco.")
        String nome,

        @NotBlank(message = "O CNPJ é obrigatório.")
        @Size(min = 14, max = 18, message = "O CNPJ deve ter entre 14 e 18 caracteres.")
        String cnpj
) {
}