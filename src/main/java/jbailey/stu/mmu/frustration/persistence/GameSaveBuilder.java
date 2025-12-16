package jbailey.stu.mmu.frustration.persistence;

// Java Imports
import java.util.List;

/**
 * Builder method used for saving games
 */
public class GameSaveBuilder {
    private final GameSaveDAO save;

    public GameSaveBuilder(String boardSize, String diceShakerStrategy, List<String> rules) {
        save = new GameSaveDAO();
        save.setBoardSize(boardSize);
        save.setDiceShakerStrategy(diceShakerStrategy);
        save.setRules(rules);
    }
}
