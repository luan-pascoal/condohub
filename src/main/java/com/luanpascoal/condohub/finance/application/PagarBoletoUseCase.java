package com.luanpascoal.condohub.finance.application;

import com.luanpascoal.condohub.finance.domain.Boleto;
import com.luanpascoal.condohub.finance.infrastructure.BoletoRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PagarBoletoUseCase {

    private final BoletoRepository repository;

    public PagarBoletoUseCase(BoletoRepository repository) {
        this.repository = repository;
    }

    public Boleto executar(UUID boletoId) {
        // 1. Acha a dívida
        Boleto boleto = repository.findById(boletoId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Boleto não encontrado!"));

        // 2. Chama a regra de negócio que nós mesmos criamos (que proíbe pagar duas vezes!)
        boleto.registrarPagamento();

        // 3. Salva a atualização
        return repository.save(boleto);
    }
}