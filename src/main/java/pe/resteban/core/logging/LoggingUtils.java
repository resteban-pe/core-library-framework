package pe.resteban.core.logging;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.slf4j.MDC;

import java.util.Optional;

public final class LoggingUtils {

    private static final Logger log = LoggerFactory.getLogger(LoggingUtils.class);
    private static final String TRACE_ID_KEY = "traceId";

    private LoggingUtils() {}

    public static void addTraceId(String traceId) {
        MDC.put(TRACE_ID_KEY, traceId);
    }

    public static void clearTraceId() {
        MDC.remove(TRACE_ID_KEY);
    }

    public static Optional<String> getTraceId() {
        return Optional.ofNullable(MDC.get(TRACE_ID_KEY));
    }
}
