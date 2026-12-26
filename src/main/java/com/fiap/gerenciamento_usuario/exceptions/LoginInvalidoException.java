package com.fiap.gerenciamento_usuario.exceptions;

public class LoginInvalidoException extends RuntimeException{
    
    public LoginInvalidoException() {
        super("Login ou senha inválidos"); 
    }
}
