package com.turmab.helpdesk.resources.exceptions;

/**
 * Essa é a nossa exceção personalizada pra quando alguém tenta quebrar
 * uma regra de negócio importante no banco de dados.
 * <p>
 * O principal uso dela no projeto é pra avisar que não pode cadastrar
 * um CPF ou e-mail que já existe, por exemplo.
 */
public class DataIntegrityViolationException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public DataIntegrityViolationException(String message, Throwable cause) {
        super(message, cause);
    }

    public DataIntegrityViolationException(String message) {
        super(message);
    }
}