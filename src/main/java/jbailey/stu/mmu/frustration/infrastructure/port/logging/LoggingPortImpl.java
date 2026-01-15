package jbailey.stu.mmu.frustration.infrastructure.port.logging;

// External Imports
import lombok.Setter;

public class LoggingPortImpl {
    @Setter
    private static LoggingPort logger;

    private LoggingPortImpl() {}

    public static LoggingPort getLogger() {
        if (logger == null) {
            throw new IllegalStateException("LoggingPort not initialized");
        }
        return logger;
    }
}
