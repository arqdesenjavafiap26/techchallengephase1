package com.fiap.gerenciamento_usuario.dtos.request;

import com.fiap.gerenciamento_usuario.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record UsuarioRequest(

        @NotBlank(message = "nome deve ser obrigatorio")
        String nome,

        @NotBlank(message = "Email deve ser obrigatorio")
        @Email(message = "Email invalido")
        String email,

        @NotBlank(message = "Login deve ser obrigatorio")
        String login,

        @NotBlank(message = "Senha deve ser obrigatorio")
        String senha,

        EnderecoRequest endereco,

        TipoUsuario tipoUsuarioEnum
) {
}
