package indigodev.com.co.muevetectg.backend.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

@ResponseStatus(value = HttpStatus.BAD_REQUEST) // 400 Bad Request
public class InvalidRedemptionException extends RuntimeException {
    public InvalidRedemptionException(String message) {
        super(message);
    }
}