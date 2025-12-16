package jbailey.stu.mmu.frustration.infrastructure.port;

// External Imports
import lombok.Setter;

public class GlobalPersistencePort {
    @Setter
    private static PersistencePort persistence;

    private GlobalPersistencePort() {}

    public static PersistencePort getPersistence() {
        if (persistence == null) {
            throw new IllegalStateException("PersistencePort not initialized");
        }
        return persistence;
    }
}
