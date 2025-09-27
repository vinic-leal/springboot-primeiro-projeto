package com.project.log.domain.service;

import com.project.log.domain.model.Entrega;
import com.project.log.domain.repository.EntregaRepository;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class FinalizacaoEntregaService {

    private CadastroEntregaService cadastroEntregaService;

    private EntregaRepository entregaRepository;

    @Transactional
    public void finalizar(Long entregaId) {

        Entrega entrega = cadastroEntregaService.buscarEntrega(entregaId);
        entrega.finalizar();
        entregaRepository.save(entrega);

    }
}
