package com.project.log.domain.model.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ClienteInput {

    @NotBlank(message = "O nome do cliente é obrigatório")
    @Size(max = 60, message = "O nome não pode ultrapassar {max} caracteres")
    private String nome;

    @NotBlank(message = "O e-mail é obrigatório")
    @Email(message = "E-mail inválido")
    private String email;

    @NotBlank(message = "O telefone é obrigatório")
    @Size(max = 20, message = "O telefone não pode ultrapassar {max} caracteres")
    private String telefone;
}
