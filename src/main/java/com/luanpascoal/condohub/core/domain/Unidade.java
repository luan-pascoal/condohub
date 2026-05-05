package com.luanpascoal.condohub.core.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "unidades")
public class Unidade {

    @Id
    private UUID id;
    private String numero;

    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "bloco_id")
    private Bloco bloco;

    @OneToMany(mappedBy = "unidade", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Veiculo> veiculos = new ArrayList<>();

    // A NOVA LISTA DE PETS
    @OneToMany(mappedBy = "unidade", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Pet> pets = new ArrayList<>();

    public Unidade() {
    }

    public Unidade(String numero, Bloco bloco) {
        this.id = UUID.randomUUID();
        this.numero = numero;
        this.bloco = bloco;
    }

    public void registrarVeiculo(String placa, String modelo, String cor) {
        Veiculo novoVeiculo = new Veiculo(placa, modelo, cor, this);
        this.veiculos.add(novoVeiculo);
    }

    // MÉTODO PARA REGISTRAR O PET
    public void registrarPet(String nome, String especie, String raca) {
        Pet novoPet = new Pet(nome, especie, raca, this);
        this.pets.add(novoPet);
    }

    public UUID getId() { return id; }
    public String getNumero() { return numero; }
    public Bloco getBloco() { return bloco; }
    public List<Veiculo> getVeiculos() { return veiculos; }
    public List<Pet> getPets() { return pets; }
}