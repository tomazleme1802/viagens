package com.sistema.viagens.dto;

import com.sistema.viagens.model.Viagem;
import com.sistema.viagens.model.StatusViagem;
import java.time.LocalDate;

public class ViagemResponseDTO {

    private Long id;
    private String nomePassageiro;
    private String destino;
    private LocalDate dataIda;
    private LocalDate dataVolta;
    private String motivo;
    private StatusViagem status;


    public ViagemResponseDTO(Viagem viagem) {
        this.id = viagem.getId();
        this.nomePassageiro = viagem.getNomePassageiro();
        this.destino = viagem.getDestino();
        this.dataIda = viagem.getDataIda();
        this.dataVolta = viagem.getDataVolta();
        this.motivo = viagem.getMotivo();
        this.status = viagem.getStatus();
    }


    public Long getId() { return id; }
    public String getNomePassageiro() { return nomePassageiro; }
    public String getDestino() { return destino; }
    public LocalDate getDataIda() { return dataIda; }
    public LocalDate getDataVolta() { return dataVolta; }
    public String getMotivo() { return motivo; }
    public StatusViagem getStatus() { return status; }
}
