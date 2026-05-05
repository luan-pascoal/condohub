package com.luanpascoal.condohub.resident.application;

import com.luanpascoal.condohub.resident.domain.Morador;
import com.luanpascoal.condohub.resident.infrastructure.MoradorRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarMoradoresUseCase {

    private final MoradorRepository repository;

    public ListarMoradoresUseCase(MoradorRepository repository) {
        this.repository = repository;
    }

    public List<Morador> executar() {
        return repository.findAll(); // O bom e velho "SELECT * FROM moradores" automático
    }
}