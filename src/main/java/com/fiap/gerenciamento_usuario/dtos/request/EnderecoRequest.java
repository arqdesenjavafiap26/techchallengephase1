package com.fiap.gerenciamento_usuario.dtos.request;

public record EnderecoRequest(

        String rua,
        String numero,
        String cidade,
        String cep

) {
}
