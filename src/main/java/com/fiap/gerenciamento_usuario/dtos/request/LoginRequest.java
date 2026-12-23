package com.fiap.gerenciamento_usuario.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record LoginRequest (

        // anotação que login não pode ser em branco ou nulo
        @NotBlank(message = "Login é obrigatório")
        String login,


        // anotação que a senha não pode ser em branco ou nulo
        @NotBlank(message = "Senha é obrigatória")
        String senha
){
}
