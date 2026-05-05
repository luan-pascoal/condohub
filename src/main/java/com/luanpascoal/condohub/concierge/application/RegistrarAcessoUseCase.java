package com.luanpascoal.condohub.concierge.application;

import com.luanpascoal.condohub.concierge.domain.Acesso;
import com.luanpascoal.condohub.concierge.domain.Visitante;
import com.luanpascoal.condohub.concierge.infrastructure.AcessoRepository;
import com.luanpascoal.condohub.concierge.infrastructure.VisitanteRepository;
import com.luanpascoal.condohub.core.domain.Unidade;
import com.luanpascoal.condohub.core.infrastructure.UnidadeRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RegistrarAcessoUseCase {

    private final AcessoRepository acessoRepository;
    private final VisitanteRepository visitanteRepository;
    private final UnidadeRepository unidadeRepository; // A gaveta do outro módulo!

    public RegistrarAcessoUseCase(
            AcessoRepository acessoRepository,
            VisitanteRepository visitanteRepository,
            UnidadeRepository unidadeRepository) {
        this.acessoRepository = acessoRepository;
        this.visitanteRepository = visitanteRepository;
        this.unidadeRepository = unidadeRepository;
    }

    public Acesso executar(UUID visitanteId, UUID unidadeId) {
        // 1. Confere se o visitante existe
        Visitante visitante = visitanteRepository.findById(visitanteId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Visitante não encontrado!"));

        // 2. Confere se o apartamento existe
        Unidade unidade = unidadeRepository.findById(unidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Unidade não encontrada!"));

        // 3. Cria o evento com a data/hora atual (o construtor faz isso sozinho!)
        Acesso novoAcesso = new Acesso(visitante, unidade);

        // 4. Salva e libera a catraca
        return acessoRepository.save(novoAcesso);
    }
}