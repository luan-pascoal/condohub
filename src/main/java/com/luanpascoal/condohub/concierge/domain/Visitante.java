package com.luanpascoal.condohub.concierge.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "visitantes")
public class Visitante {

    @Id
    private UUID id;
    private String nome;
    private String cpf; // Fundamental para controle de segurança na portaria!

    // Construtor vazio obrigatório do JPA
    public Visitante() {
    }

    // Construtor para usarmos no código
    public Visitante(String nome, String cpf) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.cpf = cpf;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
}