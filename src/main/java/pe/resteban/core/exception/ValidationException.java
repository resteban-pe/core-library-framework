package pe.resteban.core.exception;

import java.util.Map;

public class ValidationException extends BusinessException {

    private final Map<String, String> errors;

    public ValidationException(String message, Map<String, String> errors) {
        super("VALIDATION_ERROR", message, 422);
        this.errors = errors;
    }

    public Map<String, String> getErrors() { return errors; }
}
