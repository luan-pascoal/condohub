package com.luanpascoal.condohub.core.application;

import com.luanpascoal.condohub.core.domain.Unidade;
import com.luanpascoal.condohub.core.infrastructure.UnidadeRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AdicionarPetUseCase {

    private final UnidadeRepository repository;

    public AdicionarPetUseCase(UnidadeRepository repository) {
        this.repository = repository;
    }

    public Unidade executar(UUID unidadeId, String nome, String especie, String raca) {
        Unidade unidadeEncontrada = repository.findById(unidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Unidade não encontrada!"));

        unidadeEncontrada.registrarPet(nome, especie, raca);

        return repository.save(unidadeEncontrada);
    }
}