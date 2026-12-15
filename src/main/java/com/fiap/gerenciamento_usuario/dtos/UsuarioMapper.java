package com.fiap.gerenciamento_usuario.dtos;


import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioResponse paraUsuarioResponse(UsuarioEntity usuario);

    UsuarioEntity paraUsuarioEntity (UsuarioRequest request);
}
