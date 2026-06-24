package com.sistema.viagens.service;

import com.sistema.viagens.dto.ViagemRequestDTO;
import com.sistema.viagens.dto.ViagemResponseDTO;
import com.sistema.viagens.exception.RecursoNaoEncontradoException;
import com.sistema.viagens.model.StatusViagem;
import com.sistema.viagens.model.Viagem;
import com.sistema.viagens.repository.ViagemRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service // Diz ao Spring que esta é a camada de serviço/regras de negócio
@Transactional // Garante transações automáticas no banco (se der erro, faz rollback)
public class ViagemService {

    @Autowired
    private ViagemRepository repository;


    @Transactional(readOnly = true) // Otimiza a consulta (apenas leitura)
    public List<ViagemResponseDTO> listarTodas() {
        return repository.findAll().stream()
                .map(ViagemResponseDTO::new)
                .collect(Collectors.toList());
    }


    @Transactional(readOnly = true)
    public ViagemResponseDTO buscarPorId(Long id) {
        Viagem viagem = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Viagem com o ID " + id + " não foi encontrada."));
        return new ViagemResponseDTO(viagem);
    }


    public ViagemResponseDTO criar(ViagemRequestDTO dto) {
        Viagem viagem = new Viagem();


        viagem.setNomePassageiro(dto.getNomePassageiro());
        viagem.setDestino(dto.getDestino());
        viagem.setDataIda(dto.getDataIda());
        viagem.setDataVolta(dto.getDataVolta());
        viagem.setMotivo(dto.getMotivo());
        viagem.setStatus(dto.getStatus());

        viagem = repository.save(viagem);
        return new ViagemResponseDTO(viagem);
    }


    public ViagemResponseDTO atualizar(Long id, ViagemRequestDTO dto) {
        Viagem viagem = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Viagem com o ID " + id + " não encontrada para atualizar."));


        viagem.setNomePassageiro(dto.getNomePassageiro());
        viagem.setDestino(dto.getDestino());
        viagem.setDataIda(dto.getDataIda());
        viagem.setDataVolta(dto.getDataVolta());
        viagem.setMotivo(dto.getMotivo());
        viagem.setStatus(dto.getStatus());

        viagem = repository.save(viagem);
        return new ViagemResponseDTO(viagem);
    }


    public ViagemResponseDTO atualizarStatus(Long id, StatusViagem novoStatus) {
        Viagem viagem = repository.findById(id)
                .orElseThrow(() -> new RecursoNaoEncontradoException("Viagem com o ID " + id + " não encontrada."));

        viagem.setStatus(novoStatus);
        return new ViagemResponseDTO(repository.save(viagem));
    }


    public void remover(Long id) {
        if (!repository.existsById(id)) {
            throw new RecursoNaoEncontradoException("Não é possível remover. Viagem com o ID " + id + " não existe.");
        }
        repository.deleteById(id);
    }
}
