package com.luanpascoal.condohub.core.domain;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Entity
@Table(name = "condominios")
public class Condominio {

    @Id
    private UUID id;
    private String nome;
    private String cnpj;

    // "Um" Condomínio tem "Muitos" Blocos
    // mappedBy: Avisa que quem manda é a variável 'condominio' lá na classe Bloco
    // cascade: Avisa que se eu salvar o Condomínio, ele deve salvar os Blocos automaticamente
    @OneToMany(mappedBy = "condominio", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Bloco> blocos = new ArrayList<>();

    public Condominio() {
    }

    public Condominio(String nome, String cnpj) {
        this.id = UUID.randomUUID();
        this.nome = nome;
        this.cnpj = cnpj;
    }

    // Adicionar um bloco e já conectar o pai ao filho
    public void adicionarBloco(String nomeDoBloco) {
        Bloco novoBloco = new Bloco(nomeDoBloco, this); // 'this' significa "Eu mesmo, este condomínio"
        this.blocos.add(novoBloco);
    }

    public UUID getId() { return id; }
    public String getNome() { return nome; }
    public String getCnpj() { return cnpj; }
    public List<Bloco> getBlocos() { return blocos; }
}