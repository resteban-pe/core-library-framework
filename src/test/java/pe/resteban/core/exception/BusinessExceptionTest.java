package pe.resteban.core.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class BusinessExceptionTest {

    @Test
    void constructor_assignsAllFields() {
        BusinessException ex = new BusinessException("ERR_001", "Something failed", 400);

        assertEquals("ERR_001", ex.getErrorCode());
        assertEquals("Something failed", ex.getMessage());
        assertEquals(400, ex.getHttpStatus());
    }
}
