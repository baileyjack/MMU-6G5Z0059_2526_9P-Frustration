package jbailey.stu.mmu.frustration.application.engine;

import jbailey.stu.mmu.frustration.core.dice.Dice;
import jbailey.stu.mmu.frustration.core.dice.DiceShaker;
import jbailey.stu.mmu.frustration.core.model.Board;
import jbailey.stu.mmu.frustration.core.model.Player;
import jbailey.stu.mmu.frustration.core.model.Turn;
import lombok.Getter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

/**
 * Main controller for the flow of the game from start to game over
 */
@Slf4j
public class GameEngine {
    private final List<Player> players;
    private final DiceShaker diceShaker;
    @Getter
    private final List<Turn> turns = new ArrayList<>();

    public GameEngine(Board board, DiceShaker diceShaker, List<String> playerNames) {
        log.debug("Creating GameEngine with {} players", playerNames.size());
        this.diceShaker = diceShaker;
        this.players = new ArrayList<>();

        int startingPlayerLocationSpacing = board.getBoardSize() / playerNames.size();
        log.debug("Player spacing: {}", startingPlayerLocationSpacing);
        for (int i = 0; i < playerNames.size(); i++) {
            String name = playerNames.get(i);
            int startIndex = i * startingPlayerLocationSpacing;
            List<String> path = board.generatePath(startIndex, name.substring(0, 1));
            players.add(new Player(name, path));
            log.debug("Added player: {}", name);
        }
    }

    public void playGame() {
        log.debug("Starting gameplay");
        boolean gameWon = false;

        while (!gameWon) {
            for (Player player : players) {
                log.debug("Current player: {}", player.getName());
                int roll = diceShaker.rollAll();
                String beforePosition = player.getCurrentPosition();
                log.debug("Roll: {}, Before Position: {}", roll, beforePosition);
                player.move(roll);
                String afterPosition = player.getCurrentPosition();
                log.debug("Player Moved to: {}", afterPosition);

                Turn turn = new Turn(player, roll, beforePosition, afterPosition);
                turns.add(turn);

                log.info("Before turn: " + beforePosition);
                log.info("Turn {}: {} rolls {}", player.getTurnsTaken(), player.getName(), roll);

                if (player.hasWon()) {
                    log.info("{} reached the end and has won the game!", player.getName());
                    gameWon = true;
                    break;
                }

                log.info("After turn: " + afterPosition);
                log.info("Total turns taken by {}: {}", player.getName(), player.getTurnsTaken());
            }
        }
    }

    public int getTotalTurns() {
        int total = 0;
        for (Player p : players) {
            total += p.getTurnsTaken();
        }
        return total;
    }

}
