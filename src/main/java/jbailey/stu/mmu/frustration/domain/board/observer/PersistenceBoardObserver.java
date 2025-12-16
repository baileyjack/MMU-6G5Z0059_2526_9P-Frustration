package jbailey.stu.mmu.frustration.domain.board.observer;

// Package Imports
import jbailey.stu.mmu.frustration.domain.player.Turn;
import jbailey.stu.mmu.frustration.domain.player.Player;
import jbailey.stu.mmu.frustration.infrastructure.port.PersistencePort;
import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;

// Java Imports
import java.util.ArrayList;
import java.util.List;

public class PersistenceBoardObserver implements BoardObserver {
    private final GameSaveDAO save;

    private final PersistencePort persistencePort;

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
     * Captures only the roll for a player as we need to persist this in our saving logic
     * @param player
     * @param turn
     */
    @Override
    public void onTurnCompleted(Player player, Turn turn) {
        save.getRolls().add(turn.getRoll());
    }

    @Override
    public void onBoardCompleted(Player player) {
        persistencePort.saveGame(save);
    }
}