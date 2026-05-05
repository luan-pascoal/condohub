package com.luanpascoal.condohub.recreation.presentation;

import com.luanpascoal.condohub.recreation.application.CriarAreaComumUseCase;
import com.luanpascoal.condohub.recreation.domain.AreaComum;
import jakarta.validation.Valid;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/areas-comuns")
public class AreaComumController {

    private final CriarAreaComumUseCase useCase;

    public AreaComumController(CriarAreaComumUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    @PreAuthorize("hasAnyRole('SINDICO', 'ADMIN', 'SUPER_ADMIN')")
    public AreaComum criar(@Valid @RequestBody AreaComumRequest request) {
        return useCase.executar(request.nome(), request.capacidadeMaxima());
    }
}