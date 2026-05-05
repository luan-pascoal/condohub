package com.luanpascoal.condohub.concierge.presentation;

import com.luanpascoal.condohub.concierge.application.RegistrarVisitanteUseCase;
import com.luanpascoal.condohub.concierge.domain.Visitante;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/visitantes")
public class VisitanteController {

    private final RegistrarVisitanteUseCase useCase;

    public VisitanteController(RegistrarVisitanteUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public Visitante registrar(@Valid @RequestBody VisitanteRequest request) {
        return useCase.executar(request.nome(), request.cpf());
    }
}