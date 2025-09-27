package com.project.log.domain.repository;

import java.util.List;
import java.util.Optional;

import com.project.log.domain.model.Cliente;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    List<Cliente> findByNomeContaining(String nome);

    Optional<Cliente> findByEmail(String email);

    Optional<Cliente> findByTelefone(String telefone);

}
