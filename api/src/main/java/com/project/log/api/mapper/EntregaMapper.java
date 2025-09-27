package com.project.log.api.mapper;

import com.project.log.api.model.EntregaModel;
import com.project.log.domain.model.Destinatario;
import com.project.log.domain.model.Entrega;

import com.project.log.domain.model.input.DestinatarioInput;
import com.project.log.domain.model.input.EntregaInput;
import com.project.log.domain.service.CadastroClienteService;
import org.modelmapper.ModelMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.stream.Collectors;

@Component
public class EntregaMapper {

    @Autowired
    private ModelMapper modelMapper;

    @Autowired
    private CadastroClienteService clienteService;

    public EntregaModel toModel(Entrega entrega) {
        return modelMapper.map(entrega, EntregaModel.class);
    }

    public List<EntregaModel> toModelList(List<Entrega> entregas) {
        return entregas.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    public Entrega toEntity(EntregaInput entregaInput) {
        Entrega entrega = new Entrega();
        entrega.setCliente(clienteService.buscar(entregaInput.getClienteId()));
        entrega.setDestinatario(toDestinatarioEntity(entregaInput.getDestinatario()));
        entrega.setTaxa(entregaInput.getTaxa());
        return entrega;
    }

    private Destinatario toDestinatarioEntity(DestinatarioInput destinatarioInput) {
        return modelMapper.map(destinatarioInput, Destinatario.class);
    }
}
