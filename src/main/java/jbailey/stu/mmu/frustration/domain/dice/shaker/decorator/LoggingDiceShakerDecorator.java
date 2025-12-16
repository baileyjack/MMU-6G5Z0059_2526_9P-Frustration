package jbailey.stu.mmu.frustration.domain.dice.shaker.decorator;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Wraps a DiceShaker of any kind and enables logging of that DiceShaker
 */
@RequiredArgsConstructor
public class LoggingDiceShakerDecorator implements DiceShaker {
    private final DiceShaker wrapped;

    private final LoggerPort loggerPort;

    /**
     * Shakes the DiceShaker which is already set up (externally) and logs the result
     * @return the result of the DiceShaker
     */
    @Override
    public int shake() {
        int result = wrapped.shake();
        loggerPort.debug("Dice Roll: A " + result + " was rolled using the strategy " + wrapped.getClass().getSimpleName());
        return result;
    }
}
