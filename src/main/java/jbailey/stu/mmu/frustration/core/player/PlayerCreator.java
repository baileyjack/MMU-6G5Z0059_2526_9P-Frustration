package jbailey.stu.mmu.frustration.core.player;

// Package Imports
import jbailey.stu.mmu.frustration.core.board.Board;
import jbailey.stu.mmu.frustration.core.board.path.PlayerPath;
import jbailey.stu.mmu.frustration.core.board.path.PlayerPathBuilder;

// External Imports
import java.util.ArrayList;
import java.util.List;

/**
 * SOLID:
 * S: Only builds players
 * O: New path rules can be added via builder without modifying PlayerCreator
 */
public class PlayerCreator {

    public static List<Player> createPlayers(List<String> playerNames, Board board) {
        List<Player> players = new ArrayList<>();

        for (int i = 0; i < playerNames.size(); i++) {
            String id = playerNames.get(i);

            PlayerPath path = new PlayerPathBuilder()
                    .withBoardSize(board.getBoardSize())
                    .withTailLength(board.getTailLength())
                    .startingAt(i * (board.getBoardSize() / playerNames.size()))
                    .forPlayer(id)
                    .build();

            players.add(new Player(id, path, board));
        }

        return players;
    }
}
