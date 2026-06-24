package com.sistema.viagens.repository;

import com.sistema.viagens.model.Viagem;
import com.sistema.viagens.model.StatusViagem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface ViagemRepository extends JpaRepository<Viagem, Long> {

    List<Viagem> findByStatus(StatusViagem status);

    List<Viagem> findByDestinoContainingIgnoreCase(String destino);
}