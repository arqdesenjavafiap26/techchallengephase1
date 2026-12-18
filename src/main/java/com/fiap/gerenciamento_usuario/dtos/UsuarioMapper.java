package com.fiap.gerenciamento_usuario.dtos;


import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

import java.util.List;

@Mapper(componentModel = "spring")
public interface UsuarioMapper {

    UsuarioResponse paraUsuarioResponse(UsuarioEntity usuario);

    @Mapping(target = "id", ignore = true)
    UsuarioEntity paraUsuarioEntity (UsuarioRequest request);

    UsuarioResponse paraResponseUsuario(UsuarioEntity usuario);

    List<UsuarioResponse> paraResponseUsuario(List<UsuarioEntity> usuarios);
}
