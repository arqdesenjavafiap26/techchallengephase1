package com.fiap.gerenciamento_usuario.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record SenhaRequest(

        // anotação que a senha não pode ser em branco ou nulo
        @NotBlank(message = "senha atual é obrigatório")
        String senhaAtual,

        // anotação que a senha não pode ser em branco ou nulo
        @NotBlank(message = "senha nova é obrigatório")
        String senhaNova
) {
}
