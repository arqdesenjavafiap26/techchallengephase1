package com.fiap.gerenciamento_usuario.controller;

import com.fiap.gerenciamento_usuario.dtos.request.LoginRequest;
import com.fiap.gerenciamento_usuario.dtos.request.SenhaRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioAtualizacaoRequest;
import com.fiap.gerenciamento_usuario.dtos.request.UsuarioRequest;
import com.fiap.gerenciamento_usuario.dtos.response.UsuarioResponse;
import com.fiap.gerenciamento_usuario.services.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/usuario")
@RequiredArgsConstructor
public class UsuarioController {


    private final UsuarioService service;


    // endppint para cadastrar usuario
    @PostMapping
    public ResponseEntity<UsuarioResponse> salvarusuario(@RequestBody @Valid UsuarioRequest request){


        return ResponseEntity.status(HttpStatus.CREATED).body(
                service.salvaUsuario(request));
    }


    // enpoin de validção de login pelo login e senha
    @PostMapping("/login")
    public ResponseEntity<Void> validarLogin(@RequestBody @Valid LoginRequest request){

        service.validarLogin(request);
        return  ResponseEntity.noContent().build();
    }


    // endpoint para autalizar a senha do usuario buscado usuario pelo email
    @PostMapping("/email/{email}/senha")
    public ResponseEntity<Void> atualzairSenha(@PathVariable("email") String email, @RequestBody @Valid SenhaRequest senhaRequest){

        service.trocarSenha(email, senhaRequest);

        return ResponseEntity.ok().build();
    }


    // endppint para visualizar todos usuarios
    @GetMapping
    public  ResponseEntity<List<UsuarioResponse>> mostrarTodosUsuario(){

        return ResponseEntity.ok(service.buscarTodosUsuarios());
    }

    
    // endppint para visualizar usuario pelo email
    @GetMapping("/email/{email}")
    public ResponseEntity<UsuarioResponse> buscarUsuariPorEmail(@PathVariable String email){

        return ResponseEntity.ok(service.buscaUsuarioPorEmail(email));
    }
    
    @GetMapping("/buscar")
    public ResponseEntity<List<UsuarioResponse>> buscarPorNome(@RequestParam String nome){
        return ResponseEntity.ok(service.buscarPorNome(nome));
    }

    // endpoint paraaeletar usuario pelo email
    @DeleteMapping
    public ResponseEntity<Void> apagarPorEmail(@RequestParam String email){

        service.deleteByEmail(email);

        return ResponseEntity.ok().build();
    }


    // endpoint para atualizar dados do usuario buscando por email
    @PatchMapping("/email/{email}")
    public ResponseEntity<UsuarioResponse> atualizarDadosUsuarios(@RequestBody @Valid UsuarioAtualizacaoRequest request, @PathVariable("email") String email){

        return ResponseEntity.ok(service.atualizarUsuario(request, email));
    }



}
