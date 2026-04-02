package pe.resteban.core.web;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import pe.resteban.core.exception.NotFoundException;
import pe.resteban.core.exception.ValidationException;
import pe.resteban.core.response.ApiResponse;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class GlobalExceptionHandlerTest {

    @InjectMocks
    private GlobalExceptionHandler handler;

    @Test
    void handleNotFoundException_returns404() {
        NotFoundException ex = new NotFoundException("Product", "10");

        ResponseEntity<ApiResponse<?>> response = handler.handleNotFoundException(ex);

        assertEquals(404, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());
        assertTrue(response.getBody().getMessage().contains("Product"));
    }

    @Test
    void handleValidationException_returns422WithErrorsInData() {
        Map<String, String> errors = Map.of("email", "invalid format");
        ValidationException ex = new ValidationException("Validation failed", errors);

        ResponseEntity<ApiResponse<?>> response = handler.handleValidationException(ex);

        assertEquals(422, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());

        @SuppressWarnings("unchecked")
        Map<String, String> data = (Map<String, String>) response.getBody().getData();
        assertEquals("invalid format", data.get("email"));
    }

    @Test
    void handleGenericException_returns500() {
        Exception ex = new RuntimeException("Unexpected failure");

        ResponseEntity<ApiResponse<?>> response = handler.handleGenericException(ex);

        assertEquals(500, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertFalse(response.getBody().isSuccess());
        assertEquals("Internal server error", response.getBody().getMessage());
    }
}
