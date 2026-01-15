package jbailey.stu.mmu.frustration.domain.rules;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;

// Java Imports
import java.util.List;

public interface RuleStrategy {
    boolean isMoveAllowed(Player player, int roll, List<Player> allPlayers);
}