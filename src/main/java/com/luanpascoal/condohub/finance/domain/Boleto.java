package com.luanpascoal.condohub.finance.domain;

import com.luanpascoal.condohub.core.domain.Unidade;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "boletos")
public class Boleto {

    @Id
    private UUID id;

    private BigDecimal valor;
    private LocalDate dataVencimento;

    // Salva a palavra (PENDENTE, PAGO) no banco em vez de números 0, 1
    @Enumerated(EnumType.STRING)
    private StatusBoleto status;

    @ManyToOne
    @JoinColumn(name = "unidade_id")
    private Unidade unidade;

    public Boleto() {
    }

    public Boleto(BigDecimal valor, LocalDate dataVencimento, Unidade unidade) {
        this.id = UUID.randomUUID();
        this.valor = valor;
        this.dataVencimento = dataVencimento;
        this.status = StatusBoleto.PENDENTE; // Todo boleto nasce devendo!
        this.unidade = unidade;
    }

    // Método inteligente para dar baixa no sistema
    public void registrarPagamento() {
        if (this.status == StatusBoleto.PAGO) {
            throw new IllegalStateException("Este boleto já consta como PAGO!");
        }
        this.status = StatusBoleto.PAGO;
    }

    public UUID getId() { return id; }
    public BigDecimal getValor() { return valor; }
    public LocalDate getDataVencimento() { return dataVencimento; }
    public StatusBoleto getStatus() { return status; }
    public Unidade getUnidade() { return unidade; }
}