package jbailey.stu.mmu.frustration.unit.core.board.factory;

import jbailey.stu.mmu.frustration.domain.board.Board;
import jbailey.stu.mmu.frustration.domain.board.factory.LargeBoardFactory;
import jbailey.stu.mmu.frustration.infrastructure.port.LoggerPort;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.assertEquals;

class LargeBoardFactoryTest {

    @Test
    void testCreateBoard() {
        LoggerPort loggerPort = Mockito.mock(LoggerPort.class);
        LargeBoardFactory factory = new LargeBoardFactory(loggerPort);

        Board board = factory.createBoard();

        assertEquals(36, board.getBoardSize(), "Board should have 36 spaces");
        assertEquals(6, board.getTailLength(), "Board should have tail length of 6");
    }
}
