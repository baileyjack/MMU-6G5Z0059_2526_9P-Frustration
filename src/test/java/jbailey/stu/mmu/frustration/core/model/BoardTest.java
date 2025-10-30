package jbailey.stu.mmu.frustration.core.model;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class BoardTest {

    @Test
    void testRedPathEndsWithTail() {
        Board board = new Board(18, 3);
        List<String> path = board.generatePath(0, "R");
        assertEquals("R3", path.get(path.size() - 1));
    }

    @Test
    void testAssureBluePathStartsAtOppositeIndex() {
        Board board = new Board(18, 3);
        List<String> path = board.generatePath(9, "B");
        assertEquals("10", path.get(0));
        assertEquals("B3", path.get(path.size() - 1));
    }
}
