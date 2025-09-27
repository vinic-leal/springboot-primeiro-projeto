package com.project.log.domain.model.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class OcorrenciaInput {

    @NotBlank
    @Size(max = 300, message = "O limite máximo da descrição é de 300 caracteres.")
    private String descricao;
}
