package jbailey.stu.mmu.frustration.infrastructure.port.input;

public interface UserInputPort {
    String input(String message, Object... params);
    void info(String message, Object... params);
}
