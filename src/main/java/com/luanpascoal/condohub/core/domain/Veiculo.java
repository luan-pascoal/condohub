package com.luanpascoal.condohub.core.domain;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "veiculos")
public class Veiculo {

    @Id
    private UUID id;
    private String placa;
    private String modelo;
    private String cor;

    // A SUA IDEIA AQUI: O veículo pertence ao Apartamento!
    @JsonIgnore
    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Veiculo() {
    }

    public Veiculo(String placa, String modelo, String cor, Unidade unidade) {
        this.id = UUID.randomUUID();
        this.placa = placa;
        this.modelo = modelo;
        this.cor = cor;
        this.unidade = unidade;
    }

    public UUID getId() { return id; }
    public String getPlaca() { return placa; }
    public String getModelo() { return modelo; }
    public String getCor() { return cor; }
    public Unidade getUnidade() { return unidade; }
}