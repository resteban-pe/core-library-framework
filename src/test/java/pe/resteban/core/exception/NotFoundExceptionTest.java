package pe.resteban.core.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class NotFoundExceptionTest {

    @Test
    void message_containsResourceNameAndId() {
        NotFoundException ex = new NotFoundException("User", "42");

        assertTrue(ex.getMessage().contains("User"));
        assertTrue(ex.getMessage().contains("42"));
    }

    @Test
    void httpStatus_is404() {
        NotFoundException ex = new NotFoundException("Order", "99");

        assertEquals(404, ex.getHttpStatus());
    }
}
