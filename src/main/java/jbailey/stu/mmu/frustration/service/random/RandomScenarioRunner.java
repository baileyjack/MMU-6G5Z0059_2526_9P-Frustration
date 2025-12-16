package jbailey.stu.mmu.frustration.service.random;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.board.factory.BoardFactory;
import jbailey.stu.mmu.frustration.domain.board.factory.SmallBoardFactory;
import jbailey.stu.mmu.frustration.domain.board.observer.LoggingBoardObserver;
import jbailey.stu.mmu.frustration.domain.board.observer.PersistenceBoardObserver;
import jbailey.stu.mmu.frustration.domain.dice.SixSidedDice;
import jbailey.stu.mmu.frustration.domain.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ShakerType;
import jbailey.stu.mmu.frustration.domain.dice.shaker.decorator.LoggingDiceShakerDecorator;
import jbailey.stu.mmu.frustration.domain.dice.shaker.factory.DiceShakerFactory;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.PlayerCreator;
import jbailey.stu.mmu.frustration.domain.rules.OvershootRule;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import jbailey.stu.mmu.frustration.infrastructure.port.PersistencePort;
import jbailey.stu.mmu.frustration.service.GameEngine;

// External Imports
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

// Java Imports
import java.util.List;


@Service
@RequiredArgsConstructor
public class RandomScenarioRunner implements RandomRunner {
    private final LoggerPort loggerPort;
    private final PersistencePort persistencePort;
    private final PlayerCreator playerCreator;

    @Override
    public void runScenario() {
        loggerPort.info("Setting up a Double Dice game with Hits Disables and Overshoot Enabled");

        List<String> rules = List.of("OvershootRule");
        List<String> playerNames = List.of("Red", "Blue");

        PersistenceBoardObserver persistenceObserver = new PersistenceBoardObserver(
                "SmallBoard",
                "DoubleDiceShaker",
                rules,
                playerNames,
                persistencePort
        );

        BoardFactory boardFactory = new SmallBoardFactory(loggerPort);
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver(loggerPort));
        board.addObserver(persistenceObserver);

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
        shaker = new LoggingDiceShakerDecorator(shaker, loggerPort);

        List<Player> players = playerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, players, shaker, loggerPort);

        OvershootRule overshootRule = new OvershootRule();
        engine.addRule(overshootRule);

        engine.playGame();
    }
}