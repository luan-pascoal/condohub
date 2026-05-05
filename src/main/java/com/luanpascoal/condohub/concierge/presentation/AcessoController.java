package com.luanpascoal.condohub.concierge.presentation;

import com.luanpascoal.condohub.concierge.application.RegistrarAcessoUseCase;
import com.luanpascoal.condohub.concierge.domain.Acesso;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/acessos")
public class AcessoController {

    private final RegistrarAcessoUseCase useCase;

    public AcessoController(RegistrarAcessoUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public AcessoResponse registrarEntrada(@Valid @RequestBody AcessoRequest request) {
        Acesso salvo = useCase.executar(request.visitanteId(), request.unidadeId());
        return AcessoResponse.de(salvo); // Passando na nossa vitrine!
    }
}