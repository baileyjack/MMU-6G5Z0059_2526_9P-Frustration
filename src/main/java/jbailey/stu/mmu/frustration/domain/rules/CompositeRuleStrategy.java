package jbailey.stu.mmu.frustration.domain.rules;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

// Java Imports
import java.util.ArrayList;
import java.util.List;

@RequiredArgsConstructor
public class CompositeRuleStrategy implements RuleStrategy {
    private final List<RuleStrategy> rules = new ArrayList<>();

    private final LoggingPort loggingPort;
    public CompositeRuleStrategy addRule(RuleStrategy rule) {
        rules.add(rule);
        return this;
    }

    @Override
    public boolean isMoveAllowed(Player player, int roll, List<Player> allPlayers) {
        for (RuleStrategy rule : rules) {
            if (!rule.isMoveAllowed(player, roll, allPlayers)) {
                loggingPort.warn("Rule Violation: {} prevents this illegal turn. The player can not move", rule.getClass().getSimpleName());
                return false;
            }
        }
        return true;
    }
}
