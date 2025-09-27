package com.project.log.domain.service;

import com.project.log.domain.exception.NotFoundException;
import com.project.log.domain.model.Entrega;
import com.project.log.domain.model.Ocorrencia;

import com.project.log.domain.model.input.OcorrenciaInput;
import com.project.log.domain.repository.OcorrenciaRepository;
import lombok.AllArgsConstructor;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
@AllArgsConstructor
public class RegistroOcorrenciaService {

    private final CadastroEntregaService cadastroEntregaService;

    private final OcorrenciaRepository ocorrenciaRepository;

    @Transactional
    public Ocorrencia registrar(Long entregaId, OcorrenciaInput ocorrenciaInput) {
        Entrega entrega = cadastroEntregaService.buscarEntrega(entregaId);
        Ocorrencia ocorrencia = new Ocorrencia();
        ocorrencia.setDescricao(ocorrenciaInput.getDescricao());
        ocorrencia.setDataRegistro(OffsetDateTime.now());
        ocorrencia.setEntrega(entrega);

        return ocorrenciaRepository.save(ocorrencia);
    }

    public Ocorrencia buscarOcorrencia(Long ocorrenciaId) {
        return ocorrenciaRepository.findById(ocorrenciaId)
                .orElseThrow(() -> new NotFoundException("Ocorrência não encontrada"));
    }

    @Transactional
    public Ocorrencia atualizar(Long ocorrenciaId, OcorrenciaInput ocorrenciaInput) {
        Ocorrencia ocorrencia = buscarOcorrencia(ocorrenciaId);
        ocorrencia.setDescricao(ocorrenciaInput.getDescricao());
        ocorrencia.setDataRegistro(OffsetDateTime.now());

        return ocorrenciaRepository.save(ocorrencia);
    }

    @Transactional
    public void excluir(Long ocorrenciaId) {
        Ocorrencia ocorrencia = buscarOcorrencia(ocorrenciaId);
        ocorrenciaRepository.delete(ocorrencia);
    }

    public List<Ocorrencia> listarPorEntrega(Long entregaId) {
        return ocorrenciaRepository.findByEntregaId(entregaId);
    }
}
