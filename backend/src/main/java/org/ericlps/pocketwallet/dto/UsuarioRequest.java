package org.ericlps.pocketwallet.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import org.hibernate.validator.constraints.br.CPF;

public record UsuarioRequest(@NotBlank @Size(min = 8, max = 100, message = "O nome deve ter entre 8 e 100 caracteres") String nome,
                             @NotBlank @CPF(message = "CPF inválido") String cpf,
                             @NotBlank @Email(message = "Email inválido") @Size(min = 5, max = 100, message = "O email deve ter entre 3 e 100 caracteres") String email,
                             @NotBlank @Size(min = 15, max = 60, message = "A senha deve ter entre 15 e 60 caracteres") String senha) {

    @Override
    public String toString(){

        return "UsuarioRequest[nome=%s, cpf=%s, email=%s, senha=***]".formatted(nome, cpf, email);

    }

}
