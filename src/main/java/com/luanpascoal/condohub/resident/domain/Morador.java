package com.luanpascoal.condohub.resident.domain;

import com.luanpascoal.condohub.core.domain.Unidade; // Importando o apartamento do outro módulo!
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import java.util.UUID;

@Entity
@Table(name = "moradores")
public class Morador {

    @Id
    private UUID id;
    private String nome;
    private String cpf;
    private String email;

    // A MÁGICA DA CONEXÃO: "Muitos" moradores vivem em "Uma" unidade
    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Morador() {
    }

    public Morador(String nome, String cpf, String email, Unidade unidade) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
        this.unidade = unidade;
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public String getCpf() { return cpf; }
    public String getEmail() { return email; }
    public Unidade getUnidade() { return unidade; }
}