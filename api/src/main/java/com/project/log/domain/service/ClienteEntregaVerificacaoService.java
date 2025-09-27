package com.project.log.domain.service;

import com.project.log.domain.model.Entrega;
import com.project.log.domain.repository.EntregaRepository;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ClienteEntregaVerificacaoService {

    private EntregaRepository entregaRepository;

    public List<Entrega> listarTodas(){
        return entregaRepository.findAll();
    }

    public boolean podeExcluir(List<Entrega> entregas, Long clienteId){

            return !entregas.stream()
                    .anyMatch(entrega -> clienteId.equals(entrega.getCliente().getId()));
    }

    public boolean clientePossuiEntregas(Long clienteId) {
        return entregaRepository.existsByClienteId(clienteId);
    }

}
