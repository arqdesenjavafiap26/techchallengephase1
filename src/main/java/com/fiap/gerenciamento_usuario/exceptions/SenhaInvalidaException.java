package com.fiap.gerenciamento_usuario.exceptions;

public class SenhaInvalidaException extends RuntimeException {

    public SenhaInvalidaException( String mensagem){
        super(mensagem);
    }
    
}
