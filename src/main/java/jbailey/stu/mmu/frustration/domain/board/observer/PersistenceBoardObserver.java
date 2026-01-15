package jbailey.stu.mmu.frustration.domain.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.infrastructure.port.persistence.PersistencePort;
import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;

// Java Imports
import java.util.ArrayList;
import java.util.List;

public class PersistenceBoardObserver implements BoardObserver {
    private final GameSaveDAO save;

    private final PersistencePort persistencePort;

    /**
     * Implements the BoardObserver methods to persist board events given the AppConfig for game storage
     * @param boardSize LargeBoard / SmallBoard - But can be extended without modifying this class
     * @param diceShakerStrategy SingleDiceShaker / DoubleDiceShaker - But can be extended without modifying this class
     * @param rules a list of rules, such as HitRule, OvershootRule
     * @param players a list of player names
     * @param persistencePort the PersistencePort to use for output
     */
    public PersistenceBoardObserver(String boardSize, String diceShakerStrategy, List<String> rules, List<String> players, PersistencePort persistencePort) {
        this.persistencePort = persistencePort;
        save = new GameSaveDAO();
        save.setBoardSize(boardSize);
        save.setDiceShakerStrategy(diceShakerStrategy);
        save.setRules(rules);
        save.setPlayers(players);
        save.setRolls(new ArrayList<>());
    }

    /**
     * Called when a turn is completed by a player
     * @param player the player who the turn relates to
     * @param turn the Turn object for the given player
     */
    @Override
    public void onTurnCompleted(Player player, Turn turn) {
        save.getRolls().add(turn.getRoll());
    }

    /**
     * Called when the board is completed by any player
     * @param player the player who completed the board
     */
    @Override
    public void onBoardCompleted(Player player) {
        persistencePort.saveGame(save);
    }
}