package jbailey.stu.mmu.frustration.utilities.dice;

import jbailey.stu.mmu.frustration.core.dice.Dice;

/**
 * This helper class is purely for testing, where it provides access to the Dice interface while providing a fixed return value for deterministic dice rolls
 */
public class FixedDiceTestHelper implements Dice {
    private final int fixedValue;

    public FixedDiceTestHelper(int fixedValue) {
        this.fixedValue = fixedValue;
    }

    @Override
    public int roll() {
        return fixedValue;
    }
}
