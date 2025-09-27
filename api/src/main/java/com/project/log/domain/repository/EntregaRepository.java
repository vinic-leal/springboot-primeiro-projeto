package com.project.log.domain.repository;

import com.project.log.domain.model.Entrega;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EntregaRepository extends JpaRepository<Entrega, Long> {

    Optional<List<Entrega>> findByClienteId(Long id);

    boolean existsByClienteId(Long clienteId);

    default List<Entrega> listarTodas() {
        return findAll();
    }

}
