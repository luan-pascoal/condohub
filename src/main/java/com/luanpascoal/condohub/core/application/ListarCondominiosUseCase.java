package com.luanpascoal.condohub.core.application;

import com.luanpascoal.condohub.core.domain.Condominio;
import com.luanpascoal.condohub.core.infrastructure.CondominioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ListarCondominiosUseCase {

    private final CondominioRepository repository;

    public ListarCondominiosUseCase(CondominioRepository repository) {
        this.repository = repository;
    }

    public List<Condominio> executar() {
        // O método findAll() é mágico: ele faz um "SELECT * FROM condominios" no banco sozinho!
        return repository.findAll();
    }
}