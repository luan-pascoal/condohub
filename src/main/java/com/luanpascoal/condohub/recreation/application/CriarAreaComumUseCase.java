package com.luanpascoal.condohub.recreation.application;

import com.luanpascoal.condohub.recreation.domain.AreaComum;
import com.luanpascoal.condohub.recreation.infrastructure.AreaComumRepository;
import org.springframework.stereotype.Service;

@Service
public class CriarAreaComumUseCase {
    private final AreaComumRepository repository;

    public CriarAreaComumUseCase(AreaComumRepository repository) {
        this.repository = repository;
    }

    public AreaComum executar(String nome, int capacidade) {
        AreaComum novaArea = new AreaComum(nome, capacidade);
        return repository.save(novaArea);
    }
}