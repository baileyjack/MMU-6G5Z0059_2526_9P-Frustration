package jbailey.stu.mmu.frustration.domain.player;

// Eternal Imports
import lombok.Getter;

/**
 * A single turn for a player
 * Stores dice roll values, start and finishing turn positions
 * Provides the detail for a move for replay and logging purposes
 * Design patterns:
 * Command: Represents an action taken by a player
 *
 * SOLID:
 * S: Stores move details for one turn only
 * O: Can be extended with anything required such as metadata without modifying Player
 */
@Getter
public class Turn {
    private final Player player;
    private final int roll;
    private final String beforePosition;
    private final String afterPosition;

    public Turn(Player player, int roll, String beforePosition, String afterPosition) {
        this.player = player;
        this.roll = roll;
        this.beforePosition = beforePosition;
        this.afterPosition = afterPosition;
    }
}
