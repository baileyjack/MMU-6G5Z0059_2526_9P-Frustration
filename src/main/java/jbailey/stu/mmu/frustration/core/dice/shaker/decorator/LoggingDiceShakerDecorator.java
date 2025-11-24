package jbailey.stu.mmu.frustration.core.dice.shaker.decorator;

// Package Imports
import jbailey.stu.mmu.frustration.core.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.io.GlobalLogger;

/**
 * Wraps a DiceShaker of any kind and enables logging of that DiceShaker
 */
public class LoggingDiceShakerDecorator implements DiceShaker {
    private final DiceShaker wrapped;

    public LoggingDiceShakerDecorator(DiceShaker wrapped) {
        this.wrapped = wrapped;
    }

    /**
     * Shakes the DiceShaker which is already set up (externally) and logs the result
     * @return the result of the DiceShaker
     */
    @Override
    public int shake() {
        int result = wrapped.shake();
        GlobalLogger.getLogger().debug("Dice Roll: A " + result + " was rolled using the strategy " + wrapped.getClass().getSimpleName());
        return result;
    }
}
