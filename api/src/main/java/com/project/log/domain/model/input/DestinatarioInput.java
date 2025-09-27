package com.project.log.domain.model.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class DestinatarioInput {

    @NotBlank(message = "O nome do destinatário é obrigatório")
    @Size(max = 60, message = "O nome não pode ultrapassar {max} caracteres")
    private String nome;

    @NotBlank(message = "O logradouro é obrigatório")
    @Size(max = 100, message = "O logradouro não pode ultrapassar {max} caracteres")
    private String logradouro;

    @NotBlank(message = "O número é obrigatório")
    @Size(max = 30, message = "O número não pode ultrapassar {max} caracteres")
    private String numero;

    @NotBlank(message = "O complemento é obrigatório")
    @Size(max = 60, message = "O complemento não pode ultrapassar {max} caracteres")
    private String complemento;

    @NotBlank(message = "O bairro é obrigatório")
    @Size(max = 30, message = "O bairro não pode ultrapassar {max} caracteres")
    private String bairro;
}
