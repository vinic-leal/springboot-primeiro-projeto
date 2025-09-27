package com.project.log.api.mapper;

import com.project.log.api.model.OcorrenciaModel;
import com.project.log.domain.model.Ocorrencia;

import com.project.log.domain.model.input.OcorrenciaInput;
import org.modelmapper.ModelMapper;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.time.OffsetDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Component
public class OcorrenciaMapper {

    @Autowired
    private ModelMapper modelMapper;

    public OcorrenciaModel toModel(Ocorrencia ocorrencia) {
        return modelMapper.map(ocorrencia, OcorrenciaModel.class);
    }

    public List<OcorrenciaModel> toModelList(List<Ocorrencia> ocorrencias) {
        return ocorrencias.stream()
                .map(this::toModel)
                .collect(Collectors.toList());
    }

    public Ocorrencia toEntity(OcorrenciaInput ocorrenciaInput) {
        Ocorrencia ocorrencia = new Ocorrencia();
        ocorrencia.setDescricao(ocorrenciaInput.getDescricao());
        ocorrencia.setDataRegistro(OffsetDateTime.now());
        return ocorrencia;
    }
}
