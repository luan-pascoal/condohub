package com.luanpascoal.condohub.recreation.presentation;

import com.luanpascoal.condohub.recreation.application.FazerReservaUseCase;
import com.luanpascoal.condohub.recreation.domain.Reserva;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    private final FazerReservaUseCase useCase;

    public ReservaController(FazerReservaUseCase useCase) {
        this.useCase = useCase;
    }

    @PostMapping
    public ReservaResponse reservar(@Valid @RequestBody ReservaRequest request) {
        Reserva salva = useCase.executar(request.unidadeId(), request.areaComumId(), request.dataReserva());
        return ReservaResponse.de(salva);
    }
}