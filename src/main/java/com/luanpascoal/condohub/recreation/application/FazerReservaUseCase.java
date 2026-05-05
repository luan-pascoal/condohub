package com.luanpascoal.condohub.recreation.application;

import com.luanpascoal.condohub.core.domain.Unidade;
import com.luanpascoal.condohub.core.infrastructure.UnidadeRepository;
import com.luanpascoal.condohub.recreation.domain.AreaComum;
import com.luanpascoal.condohub.recreation.domain.Reserva;
import com.luanpascoal.condohub.recreation.infrastructure.AreaComumRepository;
import com.luanpascoal.condohub.recreation.infrastructure.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.UUID;

@Service
public class FazerReservaUseCase {

    private final ReservaRepository reservaRepository;
    private final AreaComumRepository areaComumRepository;
    private final UnidadeRepository unidadeRepository;

    public FazerReservaUseCase(
            ReservaRepository reservaRepository,
            AreaComumRepository areaComumRepository,
            UnidadeRepository unidadeRepository) {
        this.reservaRepository = reservaRepository;
        this.areaComumRepository = areaComumRepository;
        this.unidadeRepository = unidadeRepository;
    }

    public Reserva executar(UUID unidadeId, UUID areaComumId, LocalDate data) {

        // 1. A TRAVA DE SEGURANÇA: Se já existe reserva, explode um erro e para tudo!
        if (reservaRepository.existsByAreaComumIdAndDataReserva(areaComumId, data)) {
            throw new IllegalArgumentException("Erro: Esta área já está reservada para este dia!");
        }

        // 2. Busca o apartamento
        Unidade unidade = unidadeRepository.findById(unidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Unidade não encontrada!"));

        // 3. Busca a área comum (Churrasqueira, Salão, etc)
        AreaComum area = areaComumRepository.findById(areaComumId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Área comum não encontrada!"));

        // 4. Cria o bilhete e salva
        Reserva novaReserva = new Reserva(data, area, unidade);
        return reservaRepository.save(novaReserva);
    }
}