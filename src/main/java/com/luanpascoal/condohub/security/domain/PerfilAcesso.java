package com.luanpascoal.condohub.security.domain;

public enum PerfilAcesso {
    SUPER_ADMIN,    // Dono do Software
    ADMIN,          // Empresa de Gestão
    SINDICO,        // Representante Legal do Prédio
    ZELADOR,        // Gestão Operacional e Manutenções
    PORTARIA,       // Controle de Acesso de Visitantes
    MORADOR         // Residente Comum
}