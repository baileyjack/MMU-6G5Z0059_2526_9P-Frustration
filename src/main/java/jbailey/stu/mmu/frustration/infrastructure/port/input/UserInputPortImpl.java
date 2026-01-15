package jbailey.stu.mmu.frustration.infrastructure.port.input;

// External Imports
import lombok.Setter;

public class UserInputPortImpl {
    @Setter
    private static UserInputPort input;

    private UserInputPortImpl() {}

    public static UserInputPort getInput() {
        if (input == null) {
            throw new IllegalStateException("UserInputPort is not initialized");
        }
        return input;
    }
}
