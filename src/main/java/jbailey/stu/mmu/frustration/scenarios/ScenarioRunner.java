package jbailey.stu.mmu.frustration.scenarios;

// Package Imports
import jbailey.stu.mmu.frustration.core.board.Board;
import jbailey.stu.mmu.frustration.core.board.factory.BoardFactory;
import jbailey.stu.mmu.frustration.core.board.factory.LargeBoardFactory;
import jbailey.stu.mmu.frustration.core.board.factory.SmallBoardFactory;
import jbailey.stu.mmu.frustration.core.board.observer.LoggingBoardObserver;
import jbailey.stu.mmu.frustration.core.dice.SixSidedDice;
import jbailey.stu.mmu.frustration.core.dice.shaker.DiceShaker;
import jbailey.stu.mmu.frustration.core.dice.shaker.ShakerType;
import jbailey.stu.mmu.frustration.core.dice.shaker.decorator.LoggingDiceShakerDecorator;
import jbailey.stu.mmu.frustration.core.dice.shaker.factory.DiceShakerFactory;
import jbailey.stu.mmu.frustration.core.player.Player;
import jbailey.stu.mmu.frustration.core.player.PlayerCreator;
import jbailey.stu.mmu.frustration.core.rules.OvershootRule;
import jbailey.stu.mmu.frustration.core.rules.HitRule;
import jbailey.stu.mmu.frustration.engine.GameEngine;
import jbailey.stu.mmu.frustration.io.GlobalLogger;
import jbailey.stu.mmu.frustration.io.LoggingLevel;
import jbailey.stu.mmu.frustration.util.ConsoleColor;

// External Imports
import java.util.List;

public class ScenarioRunner {

    static String gameStartedMessage = "Setting up a {} game with Hits {} and Overshoot Rule {}";
    static String gameFinishedMessage = ConsoleColor.MAGENTA + "Game finished\n\n" + ConsoleColor.RESET;
    static String doubleDiceMessage = "double dice";
    static String singleDiceMessage = "single dice";
    static String disabledMessage = "disabled";
    static String enabledMessage = "enabled";

    public static void main(String[] args) {
        GlobalLogger.setLevel(LoggingLevel.DEBUG);
        runRegularDoubleDiceGame();
        runDoubleDiceHitRuleGame();
        runDoubleDieOvershootGame();
        runDoubleDiceHitsAndOvershootRuleGame();

        runSingleDieGame();
        runSingleDieHitGame();
        runSingleDieOvershootGame();
        runSingleDieOvershootAndHitGame();

        runLargeBoardDoubleDiceGame();
        // TODO: CHANGE LOGGING / TURNS SO THAT ALL TURNS, EVEN WHEN RULE IS VIOLATED, ARE COUNTED
    }
    // Regular double-dice game, no rules
    public static void runRegularDoubleDiceGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, doubleDiceMessage, disabledMessage, disabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Double dice game with Hit rule
    public static void runDoubleDiceHitRuleGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, doubleDiceMessage, enabledMessage, disabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.addRule(new HitRule());
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Single die game with Overshoot rule
    public static void runDoubleDieOvershootGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, doubleDiceMessage, enabledMessage, disabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.addRule(new OvershootRule());
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Double dice game with Hit rule and Overshoot rule
    public static void runDoubleDiceHitsAndOvershootRuleGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, doubleDiceMessage, enabledMessage, enabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.addRule(new HitRule());
        engine.addRule(new OvershootRule());
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Single die game
    public static void runSingleDieGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, singleDiceMessage, disabledMessage, disabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.SINGLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Single die game with Overshoot rule
    public static void runSingleDieOvershootGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, singleDiceMessage, disabledMessage, enabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.SINGLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.addRule(new OvershootRule());
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Single die game
    public static void runSingleDieHitGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, singleDiceMessage, enabledMessage, disabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.SINGLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.addRule(new HitRule());
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Single die game
    public static void runSingleDieOvershootAndHitGame() {
        GlobalLogger.getLogger().info(gameStartedMessage, singleDiceMessage, enabledMessage, enabledMessage);
        BoardFactory boardFactory = new SmallBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.SINGLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.addRule(new OvershootRule());
        engine.addRule(new HitRule());
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }

    // Large board double-dice game, no rules
    public static void runLargeBoardDoubleDiceGame() {
        GlobalLogger.getLogger().info("Setting up a Double Dice game with a Large Board, Hits Disabled and Overshoot Rule Disabled");
        BoardFactory boardFactory = new LargeBoardFactory();
        Board board = boardFactory.createBoard();
        board.addObserver(new LoggingBoardObserver());

        SixSidedDice dice = new SixSidedDice();
        DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
        shaker = new LoggingDiceShakerDecorator(shaker);

        List<Player> players = PlayerCreator.createPlayers(List.of("Red", "Blue", "Green", "Yellow"), board);

        GameEngine engine = new GameEngine(board, shaker, players);
        engine.playGame();
        GlobalLogger.getLogger().info(gameFinishedMessage);
    }
}
