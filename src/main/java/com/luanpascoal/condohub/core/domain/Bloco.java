package com.luanpascoal.condohub.core.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "blocos")
public class Bloco {

    @Id
    private UUID id;
    private String nome;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "condominio_id")
    private Condominio condominio;

    // 1. A MÁGICA AQUI: "Um" Bloco tem "Muitas" Unidades (com efeito cascata ativado)
    @OneToMany(mappedBy = "bloco", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Unidade> unidades = new ArrayList<>();

    public Bloco() {
    }

    public Bloco(String nome, Condominio condominio) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.condominio = condominio;
    }

    // 2. Método inteligente para colocar um apartamento dentro deste bloco
    public void adicionarUnidade(String numeroApto) {
        Unidade novaUnidade = new Unidade(numeroApto, this);
        this.unidades.add(novaUnidade);
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public Condominio getCondominio() { return condominio; }
    public List<Unidade> getUnidades() { return unidades; }
}