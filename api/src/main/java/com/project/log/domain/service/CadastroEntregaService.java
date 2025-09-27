package com.project.log.domain.service;

import com.project.log.api.mapper.EntregaMapper;
import com.project.log.domain.exception.NegocioException;
import com.project.log.domain.exception.NotFoundException;
import com.project.log.domain.model.Entrega;
import com.project.log.domain.model.StatusEntrega;
import com.project.log.domain.model.input.EntregaInput;
import com.project.log.domain.repository.EntregaRepository;

import lombok.AllArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class CadastroEntregaService {

    private CadastroClienteService cadastroClienteService;

    private EntregaRepository entregaRepository;

    private EntregaMapper entregaMapper;

    @Transactional
    public Entrega solicitar(EntregaInput entregaInput) {
        Entrega entrega = entregaMapper.toEntity(entregaInput);
        entrega.setStatus(StatusEntrega.PENDENTE);
        entrega.setDataPedido(OffsetDateTime.now());

        return entregaRepository.save(entrega);
    }

    public List<Entrega> listarTodas() {
        return entregaRepository.findAll();
    }

    public List<Entrega> entregasPorCliente(Long clienteId) {
        List<Entrega> entregas = entregaRepository.findByClienteId(clienteId)
                .orElseThrow(() -> {
                    String nomeCliente = cadastroClienteService.buscar(clienteId).getNome();
                    return new NotFoundException("Nenhuma entrega encontrada para o cliente: " + nomeCliente);
                });

        return entregas;
    }

    @Transactional
    public void excluirEntrega(Long entregaId) {
        Entrega entrega = buscarEntrega(entregaId);

        if (!entrega.getStatus().equals(StatusEntrega.PENDENTE)) {
            throw new NegocioException("Apenas entregas pendentes podem ser excluídas.");
        }

        entregaRepository.delete(entrega);
    }

    public Entrega buscarEntrega(Long entregaId) {
        return entregaRepository.findById(entregaId)
                .orElseThrow(() -> new NotFoundException("Entrega não encontrada!"));
    }

    @Transactional
    public void finalizar(Long entregaId) {
        Entrega entrega = buscarEntrega(entregaId);
        entrega.finalizar();
        entregaRepository.save(entrega);
    }

    @Transactional
    public void cancelar(Long entregaId) {
        Entrega entrega = buscarEntrega(entregaId);
        entrega.cancelar();
        entregaRepository.save(entrega);
    }
}
