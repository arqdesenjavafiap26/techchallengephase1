package com.fiap.gerenciamento_usuario.services;

import com.fiap.gerenciamento_usuario.dtos.UsuarioMapper;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.repositories.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;

    public UsuarioResponse salvaUsuario(UsuarioRequest request) {
        return mapper.paraUsuarioResponse(repository
                .save(mapper.paraUsuarioEntity(request)));
    }

    public List<UsuarioResponse> buscaTodosUsuarios() {

        return mapper.paraListaUsuarioResponse(repository.findAll());
    }

    public UsuarioResponse buscaUsuarioPorEmail(String email) {
        return mapper.paraUsuarioResponse(repository.findByEmail(email));
    }

    public void deleteByEmail(String email) {
        repository.deleteByEmail(email);
    }
}
