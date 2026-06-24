package com.sistema.viagens.controller;

import com.sistema.viagens.dto.ViagemRequestDTO;
import com.sistema.viagens.dto.ViagemResponseDTO;
import com.sistema.viagens.model.StatusViagem;
import com.sistema.viagens.service.ViagemService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/viagens")
public class ViagemController {

    @Autowired
    private ViagemService service;


    @GetMapping
    public ResponseEntity<List<ViagemResponseDTO>> listarTodas() {
        List<ViagemResponseDTO> lista = service.listarTodas();
        return ResponseEntity.ok(lista); // Retorna Status 200 OK
    }


    @GetMapping("/{id}")
    public ResponseEntity<ViagemResponseDTO> buscarPorId(@PathVariable Long id) {
        ViagemResponseDTO dto = service.buscarPorId(id);
        return ResponseEntity.ok(dto); // Retorna Status 200 OK
    }


    @PostMapping
    public ResponseEntity<ViagemResponseDTO> criar(@Valid @RequestBody ViagemRequestDTO dto) {
        // @Valid: Ativa as validações (@NotBlank, etc) do RequestDTO
        // @RequestBody: Diz ao Spring para pegar o JSON que veio no corpo da requisição
        ViagemResponseDTO novaViagem = service.criar(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaViagem); // Retorna Status 201 Created
    }


    @PutMapping("/{id}")
    public ResponseEntity<ViagemResponseDTO> atualizar(@PathVariable Long id, @Valid @RequestBody ViagemRequestDTO dto) {
        ViagemResponseDTO viagemAtualizada = service.atualizar(id, dto);
        return ResponseEntity.ok(viagemAtualizada); // Retorna Status 200 OK
    }


    @PatchMapping("/{id}/status")
    public ResponseEntity<ViagemResponseDTO> atualizarStatus(@PathVariable Long id, @RequestParam StatusViagem status) {
        // @RequestParam: Pega o valor enviado na URL (ex: ?status=CONCLUIDA)
        ViagemResponseDTO viagemAtualizada = service.atualizarStatus(id, status);
        return ResponseEntity.ok(viagemAtualizada); // Retorna Status 200 OK
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> remover(@PathVariable Long id) {
        service.remover(id);
        return ResponseEntity.noContent().build(); // Retorna Status 204 No Content (Sem corpo de resposta)
    }
}
