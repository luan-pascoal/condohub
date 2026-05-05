package com.luanpascoal.condohub.finance.application;

import com.luanpascoal.condohub.core.domain.Unidade;
import com.luanpascoal.condohub.core.infrastructure.UnidadeRepository;
import com.luanpascoal.condohub.finance.domain.Boleto;
import com.luanpascoal.condohub.finance.infrastructure.BoletoRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Service
public class GerarBoletoUseCase {

    private final BoletoRepository boletoRepository;
    private final UnidadeRepository unidadeRepository; // Buscando a gaveta do outro módulo de novo!

    public GerarBoletoUseCase(BoletoRepository boletoRepository, UnidadeRepository unidadeRepository) {
        this.boletoRepository = boletoRepository;
        this.unidadeRepository = unidadeRepository;
    }

    public Boleto executar(UUID unidadeId, BigDecimal valor, LocalDate vencimento) {
        Unidade unidade = unidadeRepository.findById(unidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Unidade não encontrada!"));

        Boleto novoBoleto = new Boleto(valor, vencimento, unidade);

        return boletoRepository.save(novoBoleto);
    }
}