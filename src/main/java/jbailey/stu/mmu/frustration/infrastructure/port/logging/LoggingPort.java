package jbailey.stu.mmu.frustration.infrastructure.port.logging;

public interface LoggingPort {
    void debug(String message, Object... params);
    void info(String message, Object... params);
    void warn(String message, Object... params);
    void error(String message, Object... params);
    void state(String message, Object... params);
    void notify(String message, Object... params);
}
