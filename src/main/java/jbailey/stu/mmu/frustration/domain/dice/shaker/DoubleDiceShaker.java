package jbailey.stu.mmu.frustration.domain.dice.shaker;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.Dice;

/**
 * Concrete strategy design implementation for a DOUBLE dice shaker.
 * The purpose of this class is to implement a double dice roll for any given dice provided
 * It does this without defining exactly the number of sides, or the size of the dice. (i.e. it can adapt to any dice / with a changed implementation of dice)
 */

public class DoubleDiceShaker implements DiceShaker {
    private final Dice dice;

    public DoubleDiceShaker(Dice dice) {
        this.dice = dice;
    }

    @Override
    public int shake() {
        return (dice.roll() + dice.roll());
    }
}
