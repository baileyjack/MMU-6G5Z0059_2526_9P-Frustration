package jbailey.stu.mmu.frustration.infrastructure.port.persistence;

import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;

public interface PersistencePort {
    void saveGame(GameSaveDAO save);
    GameSaveDAO loadGame(String identifier);
}
