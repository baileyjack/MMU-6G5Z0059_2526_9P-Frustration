package jbailey.stu.mmu.frustration.domain.dice.shaker;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.SixSidedDice;
import jbailey.stu.mmu.frustration.domain.dice.shaker.decorator.LoggingDiceShakerDecorator;
import jbailey.stu.mmu.frustration.domain.dice.shaker.factory.DiceShakerFactory;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

/**
 * Resolves the DiceShakers for use in a defined scenario game. Required to resolve the String value given in a JSON scenario, and convert to a BoardFactory implementation
 */
@RequiredArgsConstructor
public class ResolveDiceShaker {

    private final LoggingPort loggingPort;

    public DiceShaker resolve(String shakerStrategy) {
        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = "doublediceshaker".equalsIgnoreCase(shakerStrategy)
                ? new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE)
                : new DiceShakerFactory(dice).createShaker(ShakerType.SINGLE);
        return new LoggingDiceShakerDecorator(shaker, loggingPort);
    }
}