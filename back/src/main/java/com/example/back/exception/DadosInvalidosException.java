package com.example.back.exception;

/**
 * Lançada quando o front-end envia dados inválidos (ex.: nome vazio).
 * O GlobalExceptionHandler transforma em HTTP 400 (Bad Request).
 */
public class DadosInvalidosException extends RuntimeException {

    public DadosInvalidosException(String mensagem) {
        super(mensagem);
    }
}
