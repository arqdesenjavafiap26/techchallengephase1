package com.fiap.gerenciamento_usuario.exceptions;
import java.util.LinkedHashMap;
import java.util.Map;

import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.context.request.WebRequest;
import org.springframework.web.servlet.mvc.method.annotation.ResponseEntityExceptionHandler;



@RestControllerAdvice
public class GlobalExceptionHandler extends ResponseEntityExceptionHandler{
    
    @ExceptionHandler(UsuarioNaoEncontradoException.class)
    public ProblemDetail naoEncontrado(UsuarioNaoEncontradoException ex) {
        return problema(HttpStatus.NOT_FOUND, "Usuário não encontrado:", ex.getMessage());

    }

    @ExceptionHandler(DadoDuplicadoException.class)
    public ProblemDetail duplicado(DadoDuplicadoException ex) {
        return problema(HttpStatus.CONFLICT,"Dado já cadastrado:", ex.getMessage());
    }

    @ExceptionHandler(SenhaInvalidaException.class)
    public ProblemDetail senhaInvalida(SenhaInvalidaException ex){
        return problema(HttpStatus.BAD_REQUEST, "Senha inválida:",ex.getMessage());
    }

    @ExceptionHandler(LoginInvalidoException.class)
    public ProblemDetail loginInvalido(LoginInvalidoException ex){
        return problema(HttpStatus.UNAUTHORIZED, "Login inválido:", ex.getMessage());
    }

    @ExceptionHandler(Exception.class)
    public ProblemDetail erroInesperado( Exception ex){
        logger.error("Erro inesperado", ex);
        return problema(HttpStatus.INTERNAL_SERVER_ERROR,"Erro interno","Ocorreu um erro inesperado");
    }

    @Override
    protected ResponseEntity<Object> handleMethodArgumentNotValid(MethodArgumentNotValidException ex, HttpHeaders headers, HttpStatusCode status, WebRequest re){
            ProblemDetail pd = problema(HttpStatus.BAD_REQUEST, "Dados inválidos", "Um ou mais campos são inválidos"); 
            Map<String, String> erros = new LinkedHashMap<>();
            
            for( FieldError erro: ex.getBindingResult().getFieldErrors()) {
                String campo = erro.getField();
                String mensagem = erro.getDefaultMessage();
                erros.put(campo, mensagem);
            }

            pd.setProperty("erros", erros);
            return ResponseEntity.badRequest().body(pd);
    }

    @Override
    protected ResponseEntity<Object> handleHttpMessageNotReadable( HttpMessageNotReadableException ex, HttpHeaders headers, HttpStatusCode status, WebRequest request){
        ProblemDetail pd = problema(HttpStatus.BAD_REQUEST,"Requisição Inválida", "JSON não configurado ou valor inválido. Tipos aceitos: CLIENTE, DONO_RESTAURANTE");
        return ResponseEntity.badRequest().body(pd);
    }


    private ProblemDetail problema(HttpStatus status, String titulo, String detalhe) {
        ProblemDetail pd = ProblemDetail.forStatusAndDetail(status, detalhe);
        pd.setTitle(titulo);
        return pd;
    }

}
