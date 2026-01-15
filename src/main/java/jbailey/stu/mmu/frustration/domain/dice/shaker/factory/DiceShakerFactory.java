package jbailey.stu.mmu.frustration.domain.dice.shaker.factory;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.Dice;
import jbailey.stu.mmu.frustration.domain.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.domain.dice.shaker.DoubleDiceShaker;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ShakerType;
import jbailey.stu.mmu.frustration.domain.dice.shaker.SingleDiceShaker;

public class DiceShakerFactory {
    private final Dice dice;

    public DiceShakerFactory(Dice dice) {
        this.dice = dice;
    }

    /**
     * Creates a dice shaker based on the given parameter and the defined enum of valid Dice Shakers
     * @param type based on the ShakerType enum and is great for input validation
     * @return a DiceShaker of the requested size for the game being played
     * @throws IllegalArgumentException if the given DiceShaker type is not a valid value from the ShakerType enum
     */
    public DiceShaker createShaker(ShakerType type) throws IllegalArgumentException {
        switch (type) {
            case SINGLE:
                return new SingleDiceShaker(dice);
            case DOUBLE:
                return new DoubleDiceShaker(dice);
            default:
                throw new IllegalArgumentException("Unsupported shaker type: " + type);
        }
    }
}
