package com.turmab.helpdesk.resources.exceptions;

import javax.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;

// A LINHA DE IMPORT CORRETA É ESTA:
import com.turmab.helpdesk.resources.exceptions.DataIntegrityViolationException;

/**
 * Essa classe é o "bombeiro" da nossa API.
 * <p>
 * A anotação @ControllerAdvice faz com que ela fique "escutando" todos os
 * controllers. Se algum deles lançar uma das exceções que a gente mapeou aqui,
 * essa classe entra em ação para criar uma resposta de erro bonita e padronizada
 * para o front-end, em vez de deixar a aplicação quebrar.
 */
@ControllerAdvice
public class ResourceExceptionHandler {

	/**
     * Esse método é acionado toda vez que a nossa exceção ObjectNotFoundException
     * é lançada em algum lugar do código (geralmente no Service).
     * <p>
     * Ele monta aquela nossa resposta de erro 'StandardError' e devolve para
     * o front-end um status 404 - Not Found, que é o jeito certo de dizer
     * "não encontrei o que você pediu".
     */
    @ExceptionHandler(ObjectNotFoundException.class)
    public ResponseEntity<StandardError> objectNotFoundException(ObjectNotFoundException ex,
            HttpServletRequest request) {
        
        StandardError error = new StandardError(System.currentTimeMillis(), HttpStatus.NOT_FOUND.value(),
                "Object Not Found", ex.getMessage(), request.getRequestURI());
        
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(error);
    }
    
    /**
     * Manipula a exceção {@link DataIntegrityViolationException}.
     * Retorna uma resposta HTTP com status 400 (Bad Request) e um corpo
     * padronizado com os detalhes do erro.
     *
     * @param ex A exceção lançada.
     * @param request A requisição HTTP que causou o erro.
     * @return Um ResponseEntity com o status e o corpo do erro.
     */
    @ExceptionHandler(DataIntegrityViolationException.class)
    public ResponseEntity<StandardError> dataIntegrityViolationException(DataIntegrityViolationException ex,
            HttpServletRequest request) {

        StandardError error = new StandardError(System.currentTimeMillis(), HttpStatus.BAD_REQUEST.value(),
                "Violação de Dados", ex.getMessage(), request.getRequestURI());

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }
}