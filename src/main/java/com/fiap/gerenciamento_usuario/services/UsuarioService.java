package com.fiap.gerenciamento_usuario.services;
import com.fiap.gerenciamento_usuario.dtos.UsuarioMapper;
import com.fiap.gerenciamento_usuario.dtos.request.LoginRequest;
import com.fiap.gerenciamento_usuario.dtos.request.SenhaRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioAtualizacaoRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.entities.UsuarioEntity;
import com.fiap.gerenciamento_usuario.exceptions.DadoDuplicadoException;
import com.fiap.gerenciamento_usuario.exceptions.LoginInvalidoException;
import com.fiap.gerenciamento_usuario.exceptions.SenhaInvalidaException;
import com.fiap.gerenciamento_usuario.exceptions.UsuarioNaoEncontradoException;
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

        if (repository.existsByEmail(request.email())){
            throw new DadoDuplicadoException("E-mail já cadastrado");
        }

        if (repository.existsByLogin(request.login())){
            throw new DadoDuplicadoException("Login já cadastrado");
        }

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

    public List<UsuarioResponse> buscarTodosUsuarios() {

        return mapper.paraListaUsuarioResponse(repository.findAll());
    }

    public UsuarioResponse buscaUsuarioPorEmail(String email) {
        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(email));
        return mapper.paraUsuarioResponse(usuario);

    }

    @Transactional
    public void deleteByEmail(String email) {

        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email)
                .orElseThrow(() -> new UsuarioNaoEncontradoException(email));

        repository.delete(usuario);
    }

    // metodo de verificção de usuario
    public void validarLogin(LoginRequest request){

        // busco usuario pelo login
        UsuarioEntity usuario = repository.findByLogin(request.login()).orElseThrow(LoginInvalidoException::new);

        // faço a verificação se o login existe no banco de dados
        if (!encoder.matches(request.senha(),usuario.getSenha())){
            throw new LoginInvalidoException();
           
        }

    }

    @Transactional
    public void trocarSenha (String email, SenhaRequest senhaRequest){

        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email).orElseThrow(
                ()-> new UsuarioNaoEncontradoException(email)
        );
         // validação da senha atual
        if (!encoder.matches(senhaRequest.senhaAtual(), usuario.getSenha())) {
            throw new SenhaInvalidaException("Senha atual inválida");
        }

        // validando que as senhas não pode ser iguais
        if (encoder.matches(senhaRequest.senhaNova(), usuario.getSenha())) {
            throw new SenhaInvalidaException("Senha nova precisa ser diferente da atual");
        }

        // caso passe tudo faça a criptografia da nova senha
        usuario.setSenha(encoder.encode(senhaRequest.senhaNova()));

        // salve a data atual depois da atualiação da senha
        usuario.setDataAtualizacao(LocalDateTime.now());

        //  usuario com senha nova
        repository.save(usuario);

    }

    @Transactional
    public UsuarioResponse atualizarUsuario (UsuarioAtualizacaoRequest usuarioRequest, String email){

        // metodo para buscar usuario por email caso nao encontre estoure um erro que tem que ser tratado posteriormente com conrtollerAdvice
        UsuarioEntity usuario = repository.findByEmail(email).orElseThrow(
                ()-> new UsuarioNaoEncontradoException(email)
        );

        if(usuarioRequest.email() != null && repository.existsByEmailAndIdNot(usuarioRequest.email(), usuario.getId())){
            throw new DadoDuplicadoException("E-mail já existe");
        }

        if(usuarioRequest.login() != null && repository.existsByLoginAndIdNot(usuarioRequest.login(), usuario.getId())){
            throw new DadoDuplicadoException("Login já existe");
        }

        // atualizando usuario pelo mapper ignorando a senha e id e a data
        mapper.atualizaUsuarioEntity(usuarioRequest, usuario);

        if( usuarioRequest.endereco() != null) {
            if(usuario.getEndereco() == null) {
                usuario.setEndereco(mapper.paraEnderecoEntity(usuarioRequest.endereco()));
            } else {
                mapper.atualizaEndereco(usuarioRequest.endereco(), usuario.getEndereco());
            }  
        }

        // setando a data atual depois de uma atualização
        usuario.setDataAtualizacao(LocalDateTime.now());


        // salvando no banco de dados usuraio atualizado
        UsuarioEntity usuarioAtualizado = repository.save(usuario);

        // fazendo o retorno com usuario Response
        return mapper.paraUsuarioResponse(usuarioAtualizado);

    }

    public List<UsuarioResponse> buscarPorNome(String nome) {
        return mapper.paraListaUsuarioResponse(repository.findByNomeContainingIgnoreCase(nome.trim()));
    }
}
