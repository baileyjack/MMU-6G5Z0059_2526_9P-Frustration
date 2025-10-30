package jbailey.stu.mmu.frustration.core.model;

/**
 * A single turn for a player
 * Stores dice roll values, start and finishing turn positions
 * Provides the detail for a move for replay and logging purposes
 */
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

    public Player getPlayer() { // TODO: return the player object who took the turn
        return null;
    }

    public int getRoll() { // TODO: return the dice roll for the turn
        return 0;
    }

    public String getBeforePosition() { // TODO: return the pre-move position
        return null;
    }

    public String getAfterPosition() { // TODO: return the post-move position
        return null;
    }
}
