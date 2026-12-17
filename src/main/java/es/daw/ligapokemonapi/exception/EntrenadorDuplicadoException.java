package es.daw.ligapokemonapi.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(HttpStatus.CONFLICT)
public class EntrenadorDuplicadoException extends RuntimeException {
    public EntrenadorDuplicadoException(String message) {
        super(message);
    }
}
