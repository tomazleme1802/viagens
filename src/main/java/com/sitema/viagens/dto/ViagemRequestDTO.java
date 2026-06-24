package com.sistema.viagens.dto;

import com.sistema.viagens.model.StatusViagem;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class ViagemRequestDTO {

    @NotBlank(message = "O nome do passageiro é obrigatório.")
    private String nomePassageiro;

    @NotBlank(message = "O destino é obrigatório.")
    private String destino;

    @NotNull(message = "A data de ida é obrigatória.")
    private LocalDate dataIda;

    private LocalDate dataVolta;

    private String motivo;

    @NotNull(message = "O status é obrigatório.")
    private StatusViagem status;


    public ViagemRequestDTO() {
    }

    public ViagemRequestDTO(String nomePassageiro, String destino, LocalDate dataIda, LocalDate dataVolta, String motivo, StatusViagem status) {
        this.nomePassageiro = nomePassageiro;
        this.destino = destino;
        this.dataIda = dataIda;
        this.dataVolta = dataVolta;
        this.motivo = motivo;
        this.status = status;
    }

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
