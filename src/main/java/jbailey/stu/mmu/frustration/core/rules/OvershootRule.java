package jbailey.stu.mmu.frustration.core.rules;

import jbailey.stu.mmu.frustration.core.player.Player;

import java.util.List;

/**
 * Rule: Player must land exactly on END to win.
 */
public class OvershootRule implements RuleStrategy {
    @Override
    public boolean isMoveAllowed(Player player, int roll, List<Player> allPlayers) {
        int targetIndex = player.getPositionIndex() + roll;
        return targetIndex <= player.getPathSize() - 1;
    }
}

