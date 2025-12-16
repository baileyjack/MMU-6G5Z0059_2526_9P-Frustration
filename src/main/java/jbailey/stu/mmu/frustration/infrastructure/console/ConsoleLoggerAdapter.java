package jbailey.stu.mmu.frustration.infrastructure.console;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

public class ConsoleLoggerAdapter implements LoggerPort {

    private final FrustrationLogger logger;

    public ConsoleLoggerAdapter(Class<?> cl) {
        this.logger = new FrustrationLogger(cl);
    }

    @Override
    public void debug(String message, Object... params) {
        logger.debug(message, params);
    }

    @Override
    public void info(String message, Object... params) {
        logger.info(message, params);
    }

    @Override
    public void warn(String message, Object... params) {
        logger.warn(message, params);
    }

    @Override
    public void error(String message, Object... params) {
        logger.error(message, params);
    }

    @Override
    public void state(String message, Object... params) {
        logger.state(message, params);
    }

    @Override
    public void notify(String message, Object... params) {
        logger.notify(message, params);
    }
}
