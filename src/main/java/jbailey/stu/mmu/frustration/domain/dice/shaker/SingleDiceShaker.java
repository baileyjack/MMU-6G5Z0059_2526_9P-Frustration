package jbailey.stu.mmu.frustration.domain.dice.shaker;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.Dice;

/**
 * Concrete strategy design implementation for a SINGLE dice shaker.
 * The purpose of this class is to implement a single dice roll for any given dice provided
 * It does this without defining exactly the number of sides, or the size of the dice. (i.e. it can adapt to any dice / with a changed implementation of dice)
 */
public class SingleDiceShaker implements DiceShaker {
    private final Dice dice;

    public SingleDiceShaker(Dice dice) {
        this.dice = dice;
    }

    @Override
    public int shake() {
        return dice.roll();
    }
}
