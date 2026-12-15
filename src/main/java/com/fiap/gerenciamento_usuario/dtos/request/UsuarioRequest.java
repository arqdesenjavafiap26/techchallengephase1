package com.fiap.gerenciamento_usuario.dtos.request;

import com.fiap.gerenciamento_usuario.TipoUsuario;

public record UsuarioRequest(

        String nome,
        String email,
        String login,
        String senha,
        Enum<TipoUsuario> tipoUsuarioEnum
) {
}
