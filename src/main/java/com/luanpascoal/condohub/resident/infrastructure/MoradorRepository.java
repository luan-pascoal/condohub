package com.luanpascoal.condohub.resident.infrastructure;

import com.luanpascoal.condohub.resident.domain.Morador;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface MoradorRepository extends JpaRepository<Morador, UUID> {

    // JPQL Mágica: "Selecione o morador, onde o ID do condomínio do bloco da unidade dele seja igual ao que eu passar!"
    @Query("SELECT m FROM Morador m WHERE m.unidade.bloco.condominio.id = :condominioId")
    List<Morador> buscarPorCondominioId(@Param("condominioId") UUID condominioId);
}