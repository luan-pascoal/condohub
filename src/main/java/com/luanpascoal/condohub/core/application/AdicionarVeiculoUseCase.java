package com.luanpascoal.condohub.core.application;

import com.luanpascoal.condohub.core.domain.Unidade;
import com.luanpascoal.condohub.core.infrastructure.UnidadeRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AdicionarVeiculoUseCase {

    private final UnidadeRepository repository;

    public AdicionarVeiculoUseCase(UnidadeRepository repository) {
        this.repository = repository;
    }

    public Unidade executar(UUID unidadeId, String placa, String modelo, String cor) {
        // 1. Acha o apartamento
        Unidade unidadeEncontrada = repository.findById(unidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Unidade não encontrada!"));

        // 2. Chama aquele método inteligente que criamos
        unidadeEncontrada.registrarVeiculo(placa, modelo, cor);

        // 3. Salva a unidade (o Cascade do JPA vai salvar o carro automaticamente!)
        return repository.save(unidadeEncontrada);
    }
}