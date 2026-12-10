package com.example.back.exception;

import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.converter.HttpMessageNotReadableException;
import org.springframework.web.HttpRequestMethodNotSupportedException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.method.annotation.MethodArgumentTypeMismatchException;
import org.springframework.web.servlet.resource.NoResourceFoundException;

/**
 * Captura as exceções lançadas em qualquer controller e devolve um JSON
 * padronizado (ErroResposta) com o código HTTP correto.
 *
 * Assim o front-end sempre recebe uma "mensagem" amigável para mostrar,
 * em vez de uma página de erro HTML ou um stack trace.
 *
 * Por isso o controller NÃO precisa de try/catch: basta chamar o service.
 */
@RestControllerAdvice
public class GlobalExceptionHandler {

    // 404 - id de participante que não existe
    @ExceptionHandler(ParticipanteNaoEncontradoException.class)
    public ResponseEntity<ErroResposta> handleNaoEncontrado(ParticipanteNaoEncontradoException ex, HttpServletRequest request) {
        return montar(HttpStatus.NOT_FOUND, ex.getMessage(), request);
    }

    // 400 - nome vazio, nome ou sugestão grandes demais
    @ExceptionHandler(DadosInvalidosException.class)
    public ResponseEntity<ErroResposta> handleDadosInvalidos(DadosInvalidosException ex, HttpServletRequest request) {
        return montar(HttpStatus.BAD_REQUEST, ex.getMessage(), request);
    }

    // 409 - nome repetido, poucos participantes, sorteio ainda não realizado
    @ExceptionHandler(RegraNegocioException.class)
    public ResponseEntity<ErroResposta> handleRegraNegocio(RegraNegocioException ex, HttpServletRequest request) {
        return montar(HttpStatus.CONFLICT, ex.getMessage(), request);
    }

    // 400 - o corpo da requisição não é um JSON válido
    @ExceptionHandler(HttpMessageNotReadableException.class)
    public ResponseEntity<ErroResposta> handleJsonInvalido(HttpMessageNotReadableException ex, HttpServletRequest request) {
        return montar(HttpStatus.BAD_REQUEST, "O corpo da requisição não é um JSON válido.", request);
    }

    // 400 - texto no lugar de número no caminho (ex.: /api/sorteio/abc)
    @ExceptionHandler(MethodArgumentTypeMismatchException.class)
    public ResponseEntity<ErroResposta> handleTipoInvalido(MethodArgumentTypeMismatchException ex, HttpServletRequest request) {
        return montar(HttpStatus.BAD_REQUEST, "O valor '" + ex.getValue() + "' não é um id válido.", request);
    }

    // 404 - endereço que não existe na API (ex.: /api/participante)
    @ExceptionHandler(NoResourceFoundException.class)
    public ResponseEntity<ErroResposta> handleRotaInexistente(NoResourceFoundException ex, HttpServletRequest request) {
        return montar(HttpStatus.NOT_FOUND, "Endpoint não encontrado.", request);
    }

    // 405 - método HTTP errado (ex.: PUT em /api/participantes)
    @ExceptionHandler(HttpRequestMethodNotSupportedException.class)
    public ResponseEntity<ErroResposta> handleMetodo(HttpRequestMethodNotSupportedException ex, HttpServletRequest request) {
        return montar(HttpStatus.METHOD_NOT_ALLOWED, "Método " + ex.getMethod() + " não é permitido neste endpoint.", request);
    }

    // 500 - qualquer outro erro inesperado
    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErroResposta> handleGenerico(Exception ex, HttpServletRequest request) {
        return montar(HttpStatus.INTERNAL_SERVER_ERROR, "Erro interno no servidor.", request);
    }

    private ResponseEntity<ErroResposta> montar(HttpStatus status, String mensagem, HttpServletRequest request) {
        ErroResposta corpo = new ErroResposta(status.value(), status.getReasonPhrase(), mensagem, request.getRequestURI());
        return ResponseEntity.status(status).body(corpo);
    }
}
