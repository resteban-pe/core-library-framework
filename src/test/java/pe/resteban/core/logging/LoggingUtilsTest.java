package pe.resteban.core.logging;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class LoggingUtilsTest {

    @AfterEach
    void cleanup() {
        LoggingUtils.clearTraceId();
    }

    @Test
    void addTraceId_thenGetTraceId_returnsSameValue() {
        LoggingUtils.addTraceId("abc-123");

        Optional<String> result = LoggingUtils.getTraceId();

        assertTrue(result.isPresent());
        assertEquals("abc-123", result.get());
    }

    @Test
    void clearTraceId_afterAdd_returnsEmptyOptional() {
        LoggingUtils.addTraceId("xyz-456");
        LoggingUtils.clearTraceId();

        Optional<String> result = LoggingUtils.getTraceId();

        assertTrue(result.isEmpty());
    }

    @Test
    void getTraceId_withoutAdd_returnsEmptyOptional() {
        Optional<String> result = LoggingUtils.getTraceId();

        assertTrue(result.isEmpty());
    }
}
