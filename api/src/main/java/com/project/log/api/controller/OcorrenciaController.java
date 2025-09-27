package com.project.log.api.controller;

import com.project.log.api.mapper.OcorrenciaMapper;
import com.project.log.api.model.OcorrenciaModel;
import com.project.log.domain.model.Ocorrencia;
import com.project.log.domain.model.input.OcorrenciaInput;
import com.project.log.domain.service.RegistroOcorrenciaService;

import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/ocorrencia")
public class OcorrenciaController {

    @Autowired
    private RegistroOcorrenciaService ocorrenciaService;

    @Autowired
    private OcorrenciaMapper ocorrenciaMapper;

    @GetMapping("/entrega/{entregaId}")
    @Operation(summary = "Listar ocorrências de uma entrega")
    public List<OcorrenciaModel> listarPorEntrega(@PathVariable Long entregaId) {
        List<Ocorrencia> ocorrencias = ocorrenciaService.listarPorEntrega(entregaId);
        return ocorrenciaMapper.toModelList(ocorrencias);
    }

    @GetMapping("/{ocorrenciaId}")
    @Operation(summary = "Buscar ocorrência por ID")
    public OcorrenciaModel buscar(@PathVariable Long ocorrenciaId) {
        Ocorrencia ocorrencia = ocorrenciaService.buscarOcorrencia(ocorrenciaId);
        return ocorrenciaMapper.toModel(ocorrencia);
    }

    @PostMapping("/entrega/{entregaId}")
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar nova ocorrência")
    public OcorrenciaModel registrar(@PathVariable Long entregaId,
                                     @Valid @RequestBody OcorrenciaInput ocorrenciaInput) {
        Ocorrencia ocorrencia = ocorrenciaService.registrar(entregaId, ocorrenciaInput);
        return ocorrenciaMapper.toModel(ocorrencia);
    }

    @PutMapping("/{ocorrenciaId}")
    @Operation(summary = "Atualizar ocorrência")
    public OcorrenciaModel atualizar(@PathVariable Long ocorrenciaId,
                                     @Valid @RequestBody OcorrenciaInput ocorrenciaInput) {
        Ocorrencia ocorrencia = ocorrenciaService.atualizar(ocorrenciaId, ocorrenciaInput);
        return ocorrenciaMapper.toModel(ocorrencia);
    }

    @DeleteMapping("/{ocorrenciaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir ocorrência")
    public void excluir(@PathVariable Long ocorrenciaId) {
        ocorrenciaService.excluir(ocorrenciaId);
    }
}
