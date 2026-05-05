package com.luanpascoal.condohub.concierge.application;

import com.luanpascoal.condohub.concierge.domain.Visitante;
import com.luanpascoal.condohub.concierge.infrastructure.VisitanteRepository;
import org.springframework.stereotype.Service;

@Service
public class RegistrarVisitanteUseCase {

    private final VisitanteRepository repository;

    public RegistrarVisitanteUseCase(VisitanteRepository repository) {
        this.repository = repository;
    }

    public Visitante executar(String nome, String cpf) {
        Visitante novoVisitante = new Visitante(nome, cpf);

        Visitante salvo = repository.save(novoVisitante);

        System.out.println("\n=======================================================");
        System.out.println("🏢 ID DO VISITANTE GERADO: " + salvo.getId());
        System.out.println("=======================================================\n");

        return salvo;
    }
}