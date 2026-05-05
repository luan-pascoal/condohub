package com.luanpascoal.condohub.recreation.presentation;

import com.luanpascoal.condohub.recreation.application.CriarAreaComumUseCase;
import com.luanpascoal.condohub.recreation.domain.AreaComum;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/areas-comuns")
public class AreaComumController {

    private final CriarAreaComumUseCase useCase;

    public AreaComumController(CriarAreaComumUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public AreaComum criar(@Valid @RequestBody AreaComumRequest request) {
        return useCase.executar(request.nome(), request.capacidadeMaxima());
    }
}