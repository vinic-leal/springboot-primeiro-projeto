package com.project.log.domain.service;

import com.project.log.api.mapper.ClienteMapper;
import com.project.log.domain.exception.NegocioException;
import com.project.log.domain.exception.NotFoundException;
import com.project.log.domain.model.Cliente;
import com.project.log.domain.model.input.ClienteInput;
import com.project.log.domain.repository.ClienteRepository;

import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@AllArgsConstructor
public class CadastroClienteService {

    private final ClienteRepository clienteRepository;

    private final ClienteEntregaVerificacaoService verificacaoService;

    private final ClienteMapper clienteMapper;

    public Cliente buscar(Long clienteId) {
        return clienteRepository.findById(clienteId)
                .orElseThrow(() -> new NotFoundException("Cliente não encontrado"));
    }

    public List<Cliente> listarTodos() {
        return clienteRepository.findAll();
    }

    public List<Cliente> buscarPorNome(String nome) {
        return clienteRepository.findByNomeContaining(nome);
    }

    @Transactional
    public Cliente salvar(Cliente cliente) {
        validarEmailUnico(cliente, null);
        validarTelefoneUnico(cliente, null);

        return clienteRepository.save(cliente);
    }

    @Transactional
    public Cliente atualizar(Long clienteId, ClienteInput clienteInput) {
        Cliente clienteExistente = buscar(clienteId);

        validarEmailUnico(clienteExistente, clienteInput.getEmail());
        validarTelefoneUnico(clienteExistente, clienteInput.getTelefone());

        clienteMapper.copyToEntity(clienteInput, clienteExistente);

        return clienteRepository.save(clienteExistente);
    }

    @Transactional
    public void excluir(Long clienteId) {
        Cliente cliente = buscar(clienteId);

        if (verificacaoService.clientePossuiEntregas(clienteId)) {
            throw new NegocioException("Cliente não pode ser excluído pois possui entregas associadas");
        }

        clienteRepository.delete(cliente);
    }

    private void validarEmailUnico(Cliente cliente, String novoEmail) {
        String email = novoEmail != null ? novoEmail : cliente.getEmail();

        clienteRepository.findByEmail(email)
                .ifPresent(clienteExistente -> {
                    if (!clienteExistente.getId().equals(cliente.getId())) {
                        throw new NegocioException("Já existe um cliente cadastrado com este e-mail");
                    }
                });
    }

    private void validarTelefoneUnico(Cliente cliente, String novoTelefone) {
        String telefone = novoTelefone != null ? novoTelefone : cliente.getTelefone();

        clienteRepository.findByTelefone(telefone)
                .ifPresent(clienteExistente -> {
                    if (!clienteExistente.getId().equals(cliente.getId())) {
                        throw new NegocioException("Já existe um cliente cadastrado com este telefone");
                    }
                });
    }

}
