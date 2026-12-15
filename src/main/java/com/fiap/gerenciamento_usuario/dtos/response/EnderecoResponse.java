package com.fiap.gerenciamento_usuario.dtos.response;

public record EnderecoResponse(

        Long id,
        String rua,
        String cidade,
        String cep
) {
}
