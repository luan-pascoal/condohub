package com.luanpascoal.condohub.core.infrastructure;

import com.luanpascoal.condohub.core.domain.Unidade;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface UnidadeRepository extends JpaRepository<Unidade, UUID> {
    // Agora temos acesso direto à tabela de Unidades no banco de dados!
}