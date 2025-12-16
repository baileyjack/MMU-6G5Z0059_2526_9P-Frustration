package jbailey.stu.mmu.frustration.infrastructure.port;

public interface UserInputPort {
    String input(String message, Object... params);
    void info(String message, Object... params);
}
