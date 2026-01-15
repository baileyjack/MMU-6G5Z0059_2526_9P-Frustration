package jbailey.stu.mmu.frustration.infrastructure.console;

// Package Imports
import jbailey.stu.mmu.frustration.infrastructure.port.input.UserInputPort;

public class ConsoleInputAdapter implements UserInputPort {
    private final FrustrationLogger logger = new FrustrationLogger(ConsoleInputAdapter.class);

    @Override
    public String input(String message, Object... params) {
        return logger.input(message, params);
    }
    @Override
    public void info(String message, Object... params) {
        logger.info(message, params);
    }
}
