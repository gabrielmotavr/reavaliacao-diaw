package com.example.back.exception;

/**
 * Lançada quando o id informado não pertence a nenhum participante.
 * O GlobalExceptionHandler transforma em HTTP 404 (Not Found).
 */
public class ParticipanteNaoEncontradoException extends RuntimeException {

    public ParticipanteNaoEncontradoException(Long id) {
        super("Participante com id " + id + " não encontrado.");
    }
}
