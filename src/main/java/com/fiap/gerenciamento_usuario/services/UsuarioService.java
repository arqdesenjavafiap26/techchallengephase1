package com.fiap.gerenciamento_usuario.services;

import com.fiap.gerenciamento_usuario.dtos.UsuarioMapper;
import com.fiap.gerenciamento_usuario.dtos.request.LoginRequest;
import com.fiap.gerenciamento_usuario.dtos.request.SenhaRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.LoginResponse;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import com.fiap.gerenciamento_usuario.repositories.UsuarioRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository repository;
    private final UsuarioMapper mapper;
    private final PasswordEncoder encoder;

    @Transactional
    public UsuarioResponse salvaUsuario(UsuarioRequest request) {

        // Convertendo usuario request para uma entity
        UsuarioEntity usuario = mapper.paraUsuarioEntity(request);

        // Passando a data atual quando for cadastrar usuario
        usuario.setDataAtualizacao(LocalDateTime.now());

        // Criptografando a senha
        usuario.setSenha(encoder.encode(request.senha()));

        // salvando usuario no banco de dados
        UsuarioEntity usuarioSalvo = repository.save(usuario);

        // retornado usuario Response salvo no banco
        return mapper.paraUsuarioResponse(usuarioSalvo);



    }

    public List<UsuarioResponse> buscaTodosUsuarios() {

        return mapper.paraListaUsuarioResponse(repository.findAll());
    }

    public UsuarioResponse buscaUsuarioPorEmail(String email) {
        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));
        return mapper.paraUsuarioResponse(usuario);

    }

    @Transactional
    public void deleteByEmail(String email) {

        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email)
                .orElseThrow(() -> new RuntimeException("Email não encontrado"));

        repository.delete(usuario);
    }

    // metodo de verificção de usuario
    public LoginResponse validarLogin(LoginRequest request){

        // busco usuario pelo login
        UsuarioEntity usuario = repository.findByLogin(request.login()).orElse(null);

        // faço a verificação se o login existe no banco de dados
        if (usuario == null){

            // Caso não exista retono "false" e que o login ou senha inválida para não mostrar qual está inválido
            return new LoginResponse(false, "Login ou senha inválidos");

        }

        // Faço a verificação se a senha e igual ao banco de dados
        boolean senhaValida = encoder.matches(request.senha(), usuario.getSenha());

        if (!senhaValida){

            // Caso não for igual retono "false" e que o login ou senha inválida para não mostrar qual está inválido
            return new LoginResponse(false, "Login ou senha inválidos");

        }

        // Se tudo estiver valido retorno True e uma mensagem que login foi válido
        return new LoginResponse(true, "Login valido");

    }

    @Transactional
    public void trocarSenha (String email, SenhaRequest senhaRequest){

        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email).orElseThrow(
                ()-> new RuntimeException("Email não encontrado")
        );
         // validação da senha atual
        if (!encoder.matches(senhaRequest.senhaAtual(), usuario.getSenha())) {
            throw new IllegalArgumentException("Senha atual inválida");
        }

        // validando que as senhas não pode ser iguais
        if (encoder.matches(senhaRequest.senhaNova(), usuario.getSenha())) {
            throw new IllegalArgumentException("A nova senha deve ser diferente da senha atual");
        }

        // caso passe tudo faça a criptografia da nova senha
        usuario.setSenha(encoder.encode(senhaRequest.senhaNova()));

        // salve a data atual depois da atualiação da senha
        usuario.setDataAtualizacao(LocalDateTime.now());

        //  usuario com senha nova
        repository.save(usuario);

    }

    @Transactional
    public UsuarioResponse atualizarUsuario (UsuarioRequest usuarioRequest, String email){

        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email).orElseThrow(
                ()-> new RuntimeException("Email não encontrado")
        );

        // atualizando usuario pelo mapper ignorando a senha e id e a data
        mapper.atualizaUsuarioEntity(usuarioRequest, usuario);

        // setando a data atual depois de uma atualização
        usuario.setDataAtualizacao(LocalDateTime.now());


        // salvando no banco de dados usuraio atualizado
        UsuarioEntity usuarioAtualizado = repository.save(usuario);

        // fazendo o retorno com usuario Response
        return mapper.paraUsuarioResponse(usuarioAtualizado);

    }
}
