package jbailey.stu.mmu.frustration.persistence;

// External Imports
import lombok.Getter;
import lombok.Setter;

// Java Imports
import java.util.List;

/**
 * Saves game stats locally in a Data Access Object style method
 */
@Getter
@Setter
public class GameSaveDAO {
    private String boardSize;
    private String diceShakerStrategy;
    private List<String> rules;
    private List<String> players;
    private List<Integer> rolls;
}