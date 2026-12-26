package com.fiap.gerenciamento_usuario.dtos.request;

import com.fiap.gerenciamento_usuario.TipoUsuario;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record UsuarioRequest(

        @NotBlank(message = "Nome é obrigatório")
        String nome,

        @NotBlank(message = "Email é obrigatório")
        @Email(message = "Email invalido")
        String email,

        @NotBlank(message = "Login é obrigatório")
        String login,

        @NotBlank(message = "Senha é obrigatória")
        String senha,

        @NotNull(message = "Endereço é obrigatório")
        @Valid
        EnderecoRequest endereco,

        @NotNull(message = "Tipo usuário é obrigatório")
        TipoUsuario tipoUsuarioEnum
) {
}
