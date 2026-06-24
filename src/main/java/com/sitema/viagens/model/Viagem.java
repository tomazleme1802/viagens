package com.sistema.viagens.model;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
@Table(name = "tb_viagens")
public class Viagem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nomePassageiro;

    @Column(nullable = false)
    private String destino;

    @Column(nullable = false)
    private LocalDate dataIda;

    private LocalDate dataVolta;

    private String motivo;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private StatusViagem status;


    public Viagem() {
    }

    public Viagem(Long id, String nomePassageiro, String destino, LocalDate dataIda, LocalDate dataVolta, String motivo, StatusViagem status) {
        this.id = id;
        this.nomePassageiro = nomePassageiro;
        this.destino = destino;
        this.dataIda = dataIda;
        this.dataVolta = dataVolta;
        this.motivo = motivo;
        this.status = status;
    }


    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNomePassageiro() { return nomePassageiro; }
    public void setNomePassageiro(String nomePassageiro) { this.nomePassageiro = nomePassageiro; }

    public String getDestino() { return destino; }
    public void setDestino(String destino) { this.destino = destino; }

    public LocalDate getDataIda() { return dataIda; }
    public void setDataIda(LocalDate dataIda) { this.dataIda = dataIda; }

    public LocalDate getDataVolta() { return dataVolta; }
    public void setDataVolta(LocalDate dataVolta) { this.dataVolta = dataVolta; }

    public String getMotivo() { return motivo; }
    public void setMotivo(String motivo) { this.motivo = motivo; }

    public StatusViagem getStatus() { return status; }
    public void setStatus(StatusViagem status) { this.status = status; }
}