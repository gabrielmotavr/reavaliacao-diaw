package com.example.back.exception;

/**
 * Lançada quando o pedido é válido, mas a situação atual não permite
 * atendê-lo (ex.: nome repetido, sorteio com menos de 3 participantes,
 * revelar o amigo antes de sortear).
 * O GlobalExceptionHandler transforma em HTTP 409 (Conflict).
 */
public class RegraNegocioException extends RuntimeException {

    public RegraNegocioException(String mensagem) {
        super(mensagem);
    }
}
