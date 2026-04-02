package pe.resteban.core.web;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import pe.resteban.core.exception.BusinessException;
import pe.resteban.core.exception.NotFoundException;
import pe.resteban.core.exception.ValidationException;
import pe.resteban.core.response.ApiResponse;

@RestControllerAdvice
public class GlobalExceptionHandler {

    @ExceptionHandler(ValidationException.class)
    public ResponseEntity<ApiResponse<?>> handleValidationException(ValidationException ex) {
        ApiResponse<?> body = ApiResponse.error(ex.getMessage(), ex.getErrors());
        return ResponseEntity.status(422).body(body);
    }

    @ExceptionHandler(NotFoundException.class)
    public ResponseEntity<ApiResponse<?>> handleNotFoundException(NotFoundException ex) {
        ApiResponse<?> body = ApiResponse.error(ex.getMessage());
        return ResponseEntity.status(404).body(body);
    }

    @ExceptionHandler(BusinessException.class)
    public ResponseEntity<ApiResponse<?>> handleBusinessException(BusinessException ex) {
        ApiResponse<?> body = ApiResponse.error(ex.getMessage());
        return ResponseEntity.status(ex.getHttpStatus()).body(body);
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ApiResponse<?>> handleGenericException(Exception ex) {
        ApiResponse<?> body = ApiResponse.error("Internal server error");
        return ResponseEntity.status(500).body(body);
    }
}
