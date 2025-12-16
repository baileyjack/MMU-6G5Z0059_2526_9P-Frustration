package jbailey.stu.mmu.frustration.unit.core.board.factory;

import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.board.factory.SmallBoardFactory;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

class SmallBoardFactoryTest {

    @Test
    void testCreateBoard() {
        LoggerPort loggerPort = Mockito.mock(LoggerPort.class);
        SmallBoardFactory factory = new SmallBoardFactory(loggerPort);

        Board board = factory.createBoard();

        assertEquals(18, board.getBoardSize(), "Board should have 18 spaces");
        assertEquals(3, board.getTailLength(), "Board should have tail length of 3");
    }
}
