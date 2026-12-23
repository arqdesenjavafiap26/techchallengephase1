package com.fiap.gerenciamento_usuario.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;


// classe de configuração para criptografar a senha
@Configuration
public class PasswordConfig {

    // usado para disponibilzar o password encode pelo byCript
    @Bean
    public PasswordEncoder passwordEncoder(){

        return new BCryptPasswordEncoder();
    }
}
