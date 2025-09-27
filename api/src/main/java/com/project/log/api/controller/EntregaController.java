package com.project.log.api.controller;

import com.project.log.api.mapper.EntregaMapper;
import com.project.log.api.model.EntregaModel;
import com.project.log.domain.model.Entrega;
import com.project.log.domain.model.input.EntregaInput;
import com.project.log.domain.service.CadastroEntregaService;

import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.Valid;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/entrega")
public class EntregaController {

    @Autowired
    private CadastroEntregaService entregaService;

    @Autowired
    private EntregaMapper entregaMapper;

    @GetMapping("/{entregaId}")
    @Operation(summary = "Buscar uma entrega pelo ID")
    public ResponseEntity<EntregaModel> buscar(@PathVariable Long entregaId) {
        Entrega entrega = entregaService.buscarEntrega(entregaId);
        return ResponseEntity.ok(entregaMapper.toModel(entrega));
    }

    @GetMapping
    @Operation(summary = "Listar todas as entregas")
    public List<EntregaModel> listar() {
        return entregaMapper.toModelList(entregaService.listarTodas());
    }

    @GetMapping("/cliente/{clienteId}")
    @Operation(summary = "Buscar entregas por cliente")
    public List<EntregaModel> listarPorCliente(@PathVariable Long clienteId) {
        List<Entrega> entregas = entregaService.entregasPorCliente(clienteId);
        return entregaMapper.toModelList(entregas);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Solicitar uma nova entrega")
    public EntregaModel solicitar(@Valid @RequestBody EntregaInput entregaInput) {
        Entrega entrega = entregaService.solicitar(entregaInput);
        return entregaMapper.toModel(entrega);
    }

    @PutMapping("finalizar/{entregaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Finalizar uma entrega")
    public void finalizar(@PathVariable Long entregaId) {
        entregaService.finalizar(entregaId);
    }

    @PutMapping("cancelar/{entregaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Cancelar uma entrega")
    public void cancelar(@PathVariable Long entregaId) {
        entregaService.cancelar(entregaId);
    }

    @DeleteMapping("/{entregaId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir uma entrega")
    public void excluir(@PathVariable Long entregaId) {
        entregaService.excluirEntrega(entregaId);
    }
}
