package com.luanpascoal.condohub.concierge.domain;

import com.luanpascoal.condohub.core.domain.Unidade; // Cruzando a fronteira dos módulos!
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "acessos")
public class Acesso {

    @Id
    private UUID id;

    // O carimbo de tempo exato em que a visita aconteceu
    private LocalDateTime dataHoraEntrada;

    // A ligação com o visitante (A Sogra)
    @ManyToOne
    @JoinColumn(name = "visitante_id")
    private Visitante visitante;

    // A ligação com o apartamento destino (O Ap 101)
    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    // Construtor vazio (obrigatório do JPA)
    public Acesso() {
    }

    // Quando criamos um acesso, ele já nasce com a data/hora atual do servidor!
    public Acesso(Visitante visitante, Unidade unidade) {
        this.id = UUID.randomUUID();
        this.dataHoraEntrada = LocalDateTime.now();
        this.visitante = visitante;
        this.unidade = unidade;
    }

    public UUID getId() { return id; }
    public LocalDateTime getDataHoraEntrada() { return dataHoraEntrada; }
    public Visitante getVisitante() { return visitante; }
    public Unidade getUnidade() { return unidade; }
}