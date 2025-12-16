package jbailey.stu.mmu.frustration.domain.dice.shaker;

// Package Imports
import jbailey.stu.mmu.frustration.domain.dice.SixSidedDice;
import jbailey.stu.mmu.frustration.domain.dice.shaker.decorator.LoggingDiceShakerDecorator;
import jbailey.stu.mmu.frustration.domain.dice.shaker.factory.DiceShakerFactory;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;

// External Imports
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class ResolveDiceShaker {

    private final LoggerPort loggerPort;

    public DiceShaker resolve(String shakerStrategy) {
        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = "doublediceshaker".equalsIgnoreCase(shakerStrategy)
                ? new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE)
                : new DiceShakerFactory(dice).createShaker(ShakerType.SINGLE);
        return new LoggingDiceShakerDecorator(shaker, loggerPort);
    }
}