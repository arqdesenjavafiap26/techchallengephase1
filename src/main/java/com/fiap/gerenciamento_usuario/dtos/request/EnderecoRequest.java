package com.fiap.gerenciamento_usuario.dtos.request;

import jakarta.validation.constraints.NotBlank;

public record EnderecoRequest(

        @NotBlank(message = "Rua é obrigatória")
        String rua,

        @NotBlank(message = "Nº da casa é obrigatório")
        String numero,

        @NotBlank(message = "Cidade é obrigatória")
        String cidade,

        @NotBlank(message = "CEP é obrigatório")
        String cep

) {
}
