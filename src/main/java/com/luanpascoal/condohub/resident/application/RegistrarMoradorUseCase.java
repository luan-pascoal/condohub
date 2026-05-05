package com.luanpascoal.condohub.resident.application;

import com.luanpascoal.condohub.core.domain.Unidade;
import com.luanpascoal.condohub.core.infrastructure.UnidadeRepository;
import com.luanpascoal.condohub.resident.domain.Morador;
import com.luanpascoal.condohub.resident.infrastructure.MoradorRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class RegistrarMoradorUseCase {

    // Precisamos da gaveta de moradores para salvar, e da de unidades para buscar!
    private final MoradorRepository moradorRepository;
    private final UnidadeRepository unidadeRepository;

    public RegistrarMoradorUseCase(MoradorRepository moradorRepository, UnidadeRepository unidadeRepository) {
        this.moradorRepository = moradorRepository;
        this.unidadeRepository = unidadeRepository;
    }

    public Morador executar(String nome, String cpf, String email, UUID unidadeId) {

        // 1. O Maestro vai na gaveta de Unidades e tenta achar o apartamento pelo ID
        // Se não achar (orElseThrow), ele explode um erro avisando que o apartamento é fantasma!
        Unidade unidadeEncontrada = unidadeRepository.findById(unidadeId)
                .orElseThrow(() -> new IllegalArgumentException("Erro: Esta unidade não existe no sistema!"));

        // 2. Se achou, cria o Morador entregando a chave da unidade verdadeira para ele
        Morador novoMorador = new Morador(nome, cpf, email, unidadeEncontrada);

        // 3. Salva o morador no banco
        return moradorRepository.save(novoMorador);
    }
}