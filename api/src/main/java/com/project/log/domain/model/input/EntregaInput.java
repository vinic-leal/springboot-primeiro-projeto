package com.project.log.domain.model.input;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;

@Getter @Setter
public class EntregaInput {

    @NotNull
    private Long clienteId;

    @Valid
    @NotNull
    private DestinatarioInput destinatario;

    @NotNull
    @Positive
    private double taxa;
}
