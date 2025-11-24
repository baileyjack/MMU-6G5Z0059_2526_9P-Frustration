package jbailey.stu.mmu.frustration.core.rules;

// Package Imports
import jbailey.stu.mmu.frustration.core.player.Player;

// External Imports
import java.util.List;

public interface RuleStrategy {
    boolean isMoveAllowed(Player player, int roll, List<Player> allPlayers);
}