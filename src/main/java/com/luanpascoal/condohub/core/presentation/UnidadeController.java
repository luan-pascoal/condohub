package com.luanpascoal.condohub.core.presentation;

import com.luanpascoal.condohub.core.application.AdicionarPetUseCase;
import com.luanpascoal.condohub.core.application.AdicionarVeiculoUseCase;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

import java.util.UUID;

@RestController
@RequestMapping("/api/unidades")
public class UnidadeController {

    private final AdicionarVeiculoUseCase adicionarVeiculoUseCase;
    private final AdicionarPetUseCase adicionarPetUseCase; // O novo maestro!

    public UnidadeController(AdicionarVeiculoUseCase adicionarVeiculoUseCase, AdicionarPetUseCase adicionarPetUseCase) {
        this.adicionarVeiculoUseCase = adicionarVeiculoUseCase;
        this.adicionarPetUseCase = adicionarPetUseCase;
    }

    @PostMapping("/{id}/veiculos")
    public String adicionarVeiculo(@PathVariable UUID id, @Valid @RequestBody VeiculoRequest request) {
        adicionarVeiculoUseCase.executar(id, request.placa(), request.modelo(), request.cor());
        return "Veículo " + request.modelo() + " cadastrado com sucesso!";
    }

    // A MÁGICA REPETIDA: Nova rota para o Pet!
    @PostMapping("/{id}/pets")
    public String adicionarPet(@PathVariable UUID id, @Valid @RequestBody PetRequest request) {
        adicionarPetUseCase.executar(id, request.nome(), request.especie(), request.raca());
        return "Pet " + request.nome() + " cadastrado com sucesso na unidade!";
    }
}