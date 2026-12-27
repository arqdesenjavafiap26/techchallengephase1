package com.fiap.gerenciamento_usuario.dtos;


import com.fiap.gerenciamento_usuario.dtos.request.EnderecoRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioAtualizacaoRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.entities.EnderecoEntity;
import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;
import org.mapstruct.MappingTarget;
import org.mapstruct.NullValuePropertyMappingStrategy;

import java.util.List;


// adicionando o nullValuePropertyMappingStrategy porque quando atualiza os dados do usurio, caso não passe algum dado ele não salva o dado como nulo e mantêm o antigo
@Mapper(componentModel = "spring", nullValuePropertyMappingStrategy = NullValuePropertyMappingStrategy.IGNORE)

public interface UsuarioMapper {


    UsuarioResponse paraUsuarioResponse(UsuarioEntity usuario);

    List<UsuarioResponse> paraListaUsuarioResponse(List<UsuarioEntity> usuarios);

    @Mapping(target = "id", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "endereco", source = "endereco")
    UsuarioEntity paraUsuarioEntity(UsuarioRequest request);

    // metodo para converter o endereco entity de um endereco request
    @Mapping(target = "id", ignore = true)
    EnderecoEntity paraEnderecoEntity(EnderecoRequest enderecoRequest);


    // metodo para atualizar os dados ignoradno o id a senha e a data
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "senha", ignore = true)
    @Mapping(target = "dataAtualizacao", ignore = true)
    @Mapping(target = "endereco", ignore = true)
    void atualizaUsuarioEntity(UsuarioAtualizacaoRequest request, @MappingTarget UsuarioEntity usuario);

    @Mapping(target = "id", ignore = true)
    void  atualizaEndereco(EnderecoRequest request, @MappingTarget EnderecoEntity endereco);


}
