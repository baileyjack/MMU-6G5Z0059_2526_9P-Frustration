package jbailey.stu.mmu.frustration.utilities;

import jbailey.stu.mmu.frustration.core.dice.Dice;

/**
 * Creates a fixed dice which ensures we can determine outcomes from the test classes where a die roll is used
 */
public class FixedDice implements Dice {
    private final int value;
    public FixedDice(int value) { this.value = value; }
    @Override public int roll() { return value; }
}