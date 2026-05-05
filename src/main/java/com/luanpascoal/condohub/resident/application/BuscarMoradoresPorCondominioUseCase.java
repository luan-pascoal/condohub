package com.luanpascoal.condohub.resident.application;

import com.luanpascoal.condohub.resident.domain.Morador;
import com.luanpascoal.condohub.resident.infrastructure.MoradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class BuscarMoradoresPorCondominioUseCase {

    private final MoradorRepository repository;

    public BuscarMoradoresPorCondominioUseCase(MoradorRepository repository) {
        this.repository = repository;
    }

    public List<Morador> executar(UUID condominioId) {
        return repository.buscarPorCondominioId(condominioId);
    }
}