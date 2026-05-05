package com.luanpascoal.condohub.core.infrastructure;

import com.luanpascoal.condohub.core.domain.Condominio;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.UUID;

// 1. @Repository avisa ao Spring: "Esta é a nossa gaveta de banco de dados"
@Repository
// 2. JpaRepository<O que vamos salvar, Qual o tipo do ID dele>
public interface CondominioRepository extends JpaRepository<Condominio, UUID> {
    // Não precisamos escrever NADA aqui dentro. O Spring já sabe fazer Insert, Update, Delete e Select sozinho!
}