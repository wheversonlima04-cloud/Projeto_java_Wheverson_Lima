package com.turmab.helpdesk.resources.exceptions;

/**
 * Essa é a nossa exceção para o caso clássico de "não achei o que você pediu".
 * <p>
 * A gente lança ela lá na camada de serviço (Service) sempre que uma busca
 * por ID no banco de dados não encontra nada. Isso ajuda o nosso
 * ResourceExceptionHandler a saber que precisa mandar uma resposta 404 (Not Found)
 * para o front-end.
 */
public class ObjectNotFoundException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public ObjectNotFoundException(String message, Throwable cause) {
        super(message, cause);
    }

    public ObjectNotFoundException(String message) {
        super(message);
    }
}