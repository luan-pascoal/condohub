package com.luanpascoal.condohub.concierge.domain;

import com.luanpascoal.condohub.core.domain.Unidade;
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

    // O tempo exato em que a visita aconteceu
    private LocalDateTime dataHoraEntrada;

    @ManyToOne
    @JoinColumn(name = "visitante_id")
    private Visitante visitante;

    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Acesso() {
    }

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