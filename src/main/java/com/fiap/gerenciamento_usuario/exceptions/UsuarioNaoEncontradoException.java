package com.fiap.gerenciamento_usuario.exceptions;

public class UsuarioNaoEncontradoException extends RuntimeException {

    public UsuarioNaoEncontradoException( String email) {
        super("Usuário não encontrado: " + email);
    }
    
}
