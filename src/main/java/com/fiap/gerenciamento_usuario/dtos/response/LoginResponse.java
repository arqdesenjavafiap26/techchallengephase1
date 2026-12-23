package com.fiap.gerenciamento_usuario.dtos.response;

public record LoginResponse(


        boolean valido,
        String mensagem

) {
}
