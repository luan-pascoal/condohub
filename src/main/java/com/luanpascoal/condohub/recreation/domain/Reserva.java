package com.luanpascoal.condohub.recreation.domain;

import com.luanpascoal.condohub.core.domain.Unidade;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "reservas")
public class Reserva {

    @Id
    private UUID id;

    private LocalDate dataReserva;

    // A ligação com o local
    @ManyToOne
    @JoinColumn(name = "area_comum_id")
    private AreaComum areaComum;

    // A ligação com o morador do apartamento
    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Reserva() {
    }

    public Reserva(LocalDate dataReserva, AreaComum areaComum, Unidade unidade) {
        this.id = UUID.randomUUID();
        this.dataReserva = dataReserva;
        this.areaComum = areaComum;
        this.unidade = unidade;
    }

    public UUID getId() { return id; }
    public LocalDate getDataReserva() { return dataReserva; }
    public AreaComum getAreaComum() { return areaComum; }
    public Unidade getUnidade() { return unidade; }
}