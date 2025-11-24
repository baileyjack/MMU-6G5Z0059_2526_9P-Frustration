package jbailey.stu.mmu.frustration.core.board.path;

// External Imports
import java.util.List;

/**
 * PlayerPath represents the sequence of positions a player must traverse.
 * Stores positions (board + tail)
 * Provides access to positions by index
 *
 * Design patterns:
 * Builder design pattern with external implementation: PlayerPathBuilder constructs paths
 *
 * SOLID:
 * S: Only manages positions for players
 * O: New path construction rules via builder, leaving this class open for extension but closed for modification
 * i.e. A path is a path is a path
 */
public class PlayerPath {
    private final List<String> positions;

    public PlayerPath(List<String> positions) {
        this.positions = positions;
    }

    public int size() {
        return positions.size();
    }

    public String getPosition(int index) {
        return positions.get(Math.min(index, positions.size() - 1));
    }

    @Override
    public String toString() {
        return positions.toString();
    }
}
