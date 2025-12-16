package jbailey.stu.mmu.frustration.infrastructure.port;

// External Imports
import lombok.Setter;

public class GlobalLoggerPort {
    @Setter
    private static LoggerPort logger;

    private GlobalLoggerPort() {}

    public static LoggerPort getLogger() {
        if (logger == null) {
            throw new IllegalStateException("LoggerPort not initialized");
        }
        return logger;
    }
}
