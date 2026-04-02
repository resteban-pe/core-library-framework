package pe.resteban.core.exception;

import org.junit.jupiter.api.Test;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class ValidationExceptionTest {

    @Test
    void errors_mapIsAccessible() {
        Map<String, String> errors = Map.of("email", "must not be blank", "name", "too short");
        ValidationException ex = new ValidationException("Validation failed", errors);

        assertEquals(errors, ex.getErrors());
        assertEquals("must not be blank", ex.getErrors().get("email"));
    }

    @Test
    void httpStatus_is422() {
        ValidationException ex = new ValidationException("Invalid", Map.of());

        assertEquals(422, ex.getHttpStatus());
    }
}
