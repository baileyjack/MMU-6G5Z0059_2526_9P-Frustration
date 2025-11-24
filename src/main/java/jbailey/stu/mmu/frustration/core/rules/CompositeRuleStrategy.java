package jbailey.stu.mmu.frustration.core.rules;

// Package Imports
import jbailey.stu.mmu.frustration.core.player.Player;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

// External Imports
import java.util.ArrayList;
import java.util.List;

public class CompositeRuleStrategy implements RuleStrategy {
    private final List<RuleStrategy> rules = new ArrayList<>();

    public CompositeRuleStrategy addRule(RuleStrategy rule) {
        rules.add(rule);
        return this;
    }

    @Override
    public boolean isMoveAllowed(Player player, int roll, List<Player> allPlayers) {
        for (RuleStrategy rule : rules) {
            if (!rule.isMoveAllowed(player, roll, allPlayers)) {
                GlobalLogger.getLogger().warn("Rule Violation: {} prevents this illegal turn. The player can not move", rule.getClass().getSimpleName());
                return false;
            }
        }
        return true;
    }
}
