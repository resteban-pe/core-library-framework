package pe.resteban.core.response;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ApiResponseTest {

    @Test
    void ok_withData_returnsSuccessTrueAndDataPresent() {
        ApiResponse<String> response = ApiResponse.ok("hello");

        assertTrue(response.isSuccess());
        assertEquals("hello", response.getData());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void ok_withMessageAndData_returnsCustomMessage() {
        ApiResponse<Integer> response = ApiResponse.ok("Created", 42);

        assertTrue(response.isSuccess());
        assertEquals("Created", response.getMessage());
        assertEquals(42, response.getData());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void error_withMessage_returnsSuccessFalseAndNullData() {
        ApiResponse<String> response = ApiResponse.error("Something went wrong");

        assertFalse(response.isSuccess());
        assertEquals("Something went wrong", response.getMessage());
        assertNull(response.getData());
        assertNotNull(response.getTimestamp());
    }

    @Test
    void error_withMessageAndData_returnsSuccessFalseAndData() {
        ApiResponse<String> response = ApiResponse.error("Bad input", "details");

        assertFalse(response.isSuccess());
        assertEquals("details", response.getData());
    }
}
