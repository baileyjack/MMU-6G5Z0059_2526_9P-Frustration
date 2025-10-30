package jbailey.stu.mmu.frustration.application.engine;

import jbailey.stu.mmu.frustration.core.dice.Dice;
import jbailey.stu.mmu.frustration.core.model.Board;
import jbailey.stu.mmu.frustration.core.model.Player;

import java.util.List;

/**
 * Main controller for the flow of the game from start to game over
 */
public class GameEngine {
    private final List<Player> players;
    private final Dice dice;

    public GameEngine(Board board, Dice dice, List<String> playerNames) { // TODO: players should be initialized with paths from the board
        this.dice = dice;
        this.players = null;
    }

    public void playGame() { // TODO: Loop the game until a player wins and the game is over
    }

    public int getTotalTurns() {
        // TODO: return sum of all players’ turns
        return 0;
    }

}
