package com.fiap.gerenciamento_usuario.dtos.request;
import com.fiap.gerenciamento_usuario.TipoUsuario;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Pattern;

public record UsuarioAtualizacaoRequest(

   @Pattern(regexp = ".*\\S.*", message = "Nome não pode ser vazio")
    String nome,
    
    @Pattern(regexp = ".*\\S.*", message = "Email não pode ser vazio")
    @Email(message = "Email inválido")
    String email,

    @Pattern(regexp = ".*\\S.*", message = "Login não pode ser vazio")
    String login,
  
    @Valid
    EnderecoRequest endereco,
    
    TipoUsuario tipoUsuarioEnum
)
{}
