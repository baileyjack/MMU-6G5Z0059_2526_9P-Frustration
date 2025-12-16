package jbailey.stu.mmu.frustration.domain.rules;

// Java Imports
import java.util.HashMap;
import java.util.Map;

public class RuleRegistry {
    private static final Map<String, RuleStrategy> registry = new HashMap<>();

    static {
        // Register built-in rules
        registry.put("OvershootRule".toLowerCase(), new OvershootRule());
        registry.put("HitRule".toLowerCase(), new HitRule());
    }

    /**
     * Retrieve a rule by name.
     * @param ruleName the name from the save file (case-insensitive)
     * @return the RuleStrategy instance
     * @throws IllegalArgumentException if no rule is found
     */

     public static RuleStrategy createRule(String ruleName) {
         RuleStrategy rule = registry.get(ruleName.toLowerCase());
         if (rule == null) {
             throw new IllegalArgumentException("Unknown rule: " + ruleName);
         } return rule;
     }
}