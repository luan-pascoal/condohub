package com.luanpascoal.condohub.recreation.domain;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "areas_comuns")
public class AreaComum {

    @Id
    private UUID id;
    private String nome; // Ex: "Churrasqueira A", "Salão de Festas"
    private int capacidadeMaxima; // Regra de ouro para evitar superlotação!

    public AreaComum() {
    }

    public AreaComum(String nome, int capacidadeMaxima) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.capacidadeMaxima = capacidadeMaxima;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public int getCapacidadeMaxima() { return capacidadeMaxima; }
}