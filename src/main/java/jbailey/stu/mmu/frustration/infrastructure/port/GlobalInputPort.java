package jbailey.stu.mmu.frustration.infrastructure.port;

// External Imports
import lombok.Setter;

public class GlobalInputPort {
    @Setter
    private static UserInputPort input;

    private GlobalInputPort() {}

    public static UserInputPort getInput() {
        if (input == null) {
            throw new IllegalStateException("UserInputPort not initialized");
        }
        return input;
    }
}
