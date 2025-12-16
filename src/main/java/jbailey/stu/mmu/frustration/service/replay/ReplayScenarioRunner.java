package jbailey.stu.mmu.frustration.service.replay;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.board.factory.BoardFactory;
import jbailey.stu.mmu.frustration.domain.board.resolve.ResolveBoardFactory;
import jbailey.stu.mmu.frustration.domain.board.observer.LoggingBoardObserver;
import jbailey.stu.mmu.frustration.domain.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.domain.dice.shaker.ResolveDiceShaker;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.domain.player.PlayerCreator;
import jbailey.stu.mmu.frustration.domain.rules.RuleRegistry;
import jbailey.stu.mmu.frustration.domain.rules.RuleStrategy;
import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import jbailey.stu.mmu.frustration.infrastructure.port.PersistencePort;
import jbailey.stu.mmu.frustration.service.GameEngine;

// External Imports
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

// Java Imports
import java.util.List;

/**
 * Loads a saved game and reconstructs (reruns) the game through the engine to simulate the output
 *
 */
@Component
@RequiredArgsConstructor
public class ReplayScenarioRunner implements ReplayRunner{

    private final PersistencePort persistencePort;
    private final LoggerPort loggerPort;
    private final ResolveBoardFactory resolveBoardFactory;
    private final ResolveDiceShaker resolveDiceShaker;   // inject it here
    private final PlayerCreator playerCreator;

    public void runScenario(String gameIdentifier) {
        GameSaveDAO save = persistencePort.loadGame(gameIdentifier);

        BoardFactory boardFactory = resolveBoardFactory.resolve(save.getBoardSize());
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver(loggerPort));

        // Use the injected bean
        DiceShaker shaker = resolveDiceShaker.resolve(save.getDiceShakerStrategy());

        List<Player> players = playerCreator.createPlayers(save.getPlayers(), board);

        GameEngine engine = new GameEngine(board, players, shaker, loggerPort);

        applyRules(engine, save.getRules());
        engine.playGame(save.getRolls());
    }

    private void applyRules(GameEngine engine, List<String> rules) {
        for (String ruleName : rules) {
            RuleStrategy rule = RuleRegistry.createRule(ruleName);
            engine.addRule(rule);
            loggerPort.debug("{} Enabled", rule.getClass().getSimpleName());
        }
    }
}
