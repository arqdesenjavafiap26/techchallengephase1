package com.fiap.gerenciamento_usuario.dtos.response;

import com.fiap.gerenciamento_usuario.TipoUsuario;

public record UsuarioResponse(

        Long id,
        String nome,
        String email,
        String login,
        Enum<TipoUsuario> tipoUsuarioEnum
) {
}
