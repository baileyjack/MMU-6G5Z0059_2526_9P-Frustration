package jbailey.stu.mmu.frustration.domain.player;

// Package Imports
import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.board.path.PlayerPath;
import jbailey.stu.mmu.frustration.domain.board.path.PlayerPathBuilder;
import jbailey.stu.mmu.frustration.infrastructure.port.logging.LoggingPort;

// External Imports
import lombok.RequiredArgsConstructor;

// Java Imports
import java.util.ArrayList;
import java.util.List;

/**
 * SOLID:
 * S: Only builds players
 * O: New path rules can be added via builder without modifying PlayerCreator
 */
@RequiredArgsConstructor
public class PlayerCreator {

    private final LoggingPort loggingPort;
    public List<Player> createPlayers(List<String> playerNames, Board board) {
        List<Player> players = new ArrayList<>();

        for (int i = 0; i < playerNames.size(); i++) {
            String id = playerNames.get(i);

            PlayerPath path = new PlayerPathBuilder(loggingPort)
                    .withBoardSize(board.getBoardSize())
                    .withTailLength(board.getTailLength())
                    .startingAt(i * (board.getBoardSize() / playerNames.size()))
                    .forPlayer(id)
                    .build();

            players.add(new Player(id, path, board, loggingPort));
        }

        return players;
    }
}
