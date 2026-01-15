package jbailey.stu.mmu.frustration.infrastructure.port.persistence;

// External Imports
import lombok.Setter;

public class PersistencePortImpl {
    @Setter
    private static PersistencePort persistence;

    private PersistencePortImpl() {}

    public static PersistencePort getPersistence() {
        if (persistence == null) {
            throw new IllegalStateException("PersistencePort not initialized");
        }
        return persistence;
    }
}
