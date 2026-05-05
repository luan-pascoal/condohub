package com.luanpascoal.condohub.resident.presentation;

import com.luanpascoal.condohub.resident.application.BuscarMoradoresPorCondominioUseCase;
import com.luanpascoal.condohub.resident.application.ListarMoradoresUseCase;
import com.luanpascoal.condohub.resident.application.RegistrarMoradorUseCase;
import com.luanpascoal.condohub.resident.domain.Morador;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/moradores")
public class MoradorController {

    private final RegistrarMoradorUseCase registrarMoradorUseCase;
    private final ListarMoradoresUseCase listarMoradoresUseCase;
    private final BuscarMoradoresPorCondominioUseCase buscarPorCondominioUseCase;

    public MoradorController(
            RegistrarMoradorUseCase registrarMoradorUseCase,
            ListarMoradoresUseCase listarMoradoresUseCase,
            BuscarMoradoresPorCondominioUseCase buscarPorCondominioUseCase) {
        this.registrarMoradorUseCase = registrarMoradorUseCase;
        this.listarMoradoresUseCase = listarMoradoresUseCase;
        this.buscarPorCondominioUseCase = buscarPorCondominioUseCase;
    }

    @PostMapping
    public MoradorResponse registrarMorador(@Valid @RequestBody MoradorRequest request) {
        Morador salvo = registrarMoradorUseCase.executar(request.nome(), request.cpf(), request.email(), request.unidadeId());
        return MoradorResponse.de(salvo);
    }

    @GetMapping
    public List<MoradorResponse> listarTodos() {
        return listarMoradoresUseCase.executar().stream()
                .map(MoradorResponse::de)
                .toList();
    }

    // A MÁGICA ACONTECE AQUI: Pegamos o ID direto da URL!
    @GetMapping("/condominio/{condominioId}")
    public List<MoradorResponse> listarPorCondominio(@PathVariable UUID condominioId) {
        return buscarPorCondominioUseCase.executar(condominioId).stream()
                .map(MoradorResponse::de)
                .toList();
    }
}