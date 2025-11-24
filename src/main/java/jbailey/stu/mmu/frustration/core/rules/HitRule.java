package jbailey.stu.mmu.frustration.core.rules;

// Package Imports
import jbailey.stu.mmu.frustration.core.player.Player;

// External Imports
import java.util.List;

/**
 * Rule: Player cannot land on another player's position.
 */
public class HitRule implements RuleStrategy {
    @Override
    public boolean isMoveAllowed(Player player, int roll, List<Player> allPlayers) {
        int targetIndex = player.getPositionIndex() + roll;
        int cappedIndex = Math.min(targetIndex, player.getPathSize() - 1);
        String targetPosition = player.getPositionAt(cappedIndex);

        for (Player other : allPlayers) {
            if (!other.equals(player) && other.getCurrentPosition().equals(targetPosition)) {
                return false;
            }
        }
        return true;
    }
}
