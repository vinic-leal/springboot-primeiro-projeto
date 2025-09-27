package com.project.log.api.controller;

import java.util.List;

import com.project.log.api.mapper.ClienteMapper;
import com.project.log.api.model.ClienteModel;
import com.project.log.domain.model.Cliente;
import com.project.log.domain.model.input.ClienteInput;
import com.project.log.domain.service.CadastroClienteService;

import io.swagger.v3.oas.annotations.Operation;

import jakarta.validation.Valid;

import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cliente")
@AllArgsConstructor
public class ClienteController {

    private final CadastroClienteService clienteService;
    private final ClienteMapper clienteMapper;

    @GetMapping
    @Operation(summary = "Listar todos os clientes")
    public ResponseEntity<List<ClienteModel>> listar() {
        List<Cliente> clientes = clienteService.listarTodos();

        if (clientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clienteMapper.toModelList(clientes));
    }

    @GetMapping("/{clienteId}")
    @Operation(summary = "Buscar cliente por ID")
    public ClienteModel buscar(@PathVariable Long clienteId) {
        Cliente cliente = clienteService.buscar(clienteId);
        return clienteMapper.toModel(cliente);
    }

    @GetMapping("/pesquisar/{nome}")
    @Operation(summary = "Pesquisar clientes por nome")
    public ResponseEntity<List<ClienteModel>> pesquisarPorNome(@PathVariable String nome) {
        List<Cliente> clientes = clienteService.buscarPorNome(nome);

        if (clientes.isEmpty()) {
            return ResponseEntity.noContent().build();
        }

        return ResponseEntity.ok(clienteMapper.toModelList(clientes));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Criar novo cliente")
    public ClienteModel criar(@Valid @RequestBody ClienteInput clienteInput) {
        Cliente cliente = clienteMapper.toEntity(clienteInput);
        Cliente clienteSalvo = clienteService.salvar(cliente);
        return clienteMapper.toModel(clienteSalvo);
    }

    @PutMapping("/{clienteId}")
    @Operation(summary = "Atualizar cliente")
    public ClienteModel atualizar(@PathVariable Long clienteId,
                                  @Valid @RequestBody ClienteInput clienteInput) {
        Cliente clienteAtualizado = clienteService.atualizar(clienteId, clienteInput);
        return clienteMapper.toModel(clienteAtualizado);
    }

    @DeleteMapping("/{clienteId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    @Operation(summary = "Excluir cliente")
    public void excluir(@PathVariable Long clienteId) {
        clienteService.excluir(clienteId);
    }
}

