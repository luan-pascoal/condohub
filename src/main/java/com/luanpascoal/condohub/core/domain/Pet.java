package com.luanpascoal.condohub.core.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "pets")
public class Pet {

    @Id
    private UUID id;
    private String nome;
    private String especie; // Ex: Cachorro, Gato, Pássaro
    private String raca;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Pet() {
    }

    public Pet(String nome, String especie, String raca, Unidade unidade) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.especie = especie;
        this.raca = raca;
        this.unidade = unidade;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public String getEspecie() { return especie; }
    public String getRaca() { return raca; }
    public Unidade getUnidade() { return unidade; }
}