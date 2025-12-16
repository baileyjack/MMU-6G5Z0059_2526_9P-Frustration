package jbailey.stu.mmu.frustration.unit.infrastructure.persistence;

import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameSaveDAOTest {

    @Test
    void testGettersSetters() {
        GameSaveDAO testGameSaveDAO = new GameSaveDAO();

        testGameSaveDAO.setBoardSize("SmallBoard");
        testGameSaveDAO.setDiceShakerStrategy("DoubleDiceShaker");
        testGameSaveDAO.setRules(List.of("HitRule", "OvershootRule"));
        testGameSaveDAO.setPlayers(List.of("Red", "Blue"));
        testGameSaveDAO.setRolls(List.of(6, 6, 3, 4));

        assertEquals("SmallBoard", testGameSaveDAO.getBoardSize());
        assertEquals("DoubleDiceShaker", testGameSaveDAO.getDiceShakerStrategy());
        assertEquals(List.of("HitRule", "OvershootRule"), testGameSaveDAO.getRules());
        assertEquals(List.of("Red", "Blue"), testGameSaveDAO.getPlayers());
        assertEquals(List.of(6, 6, 3, 4), testGameSaveDAO.getRolls());
    }

    @Test
    void testEmptyDAOHasNullFields() {
        GameSaveDAO testGameSaveDAO = new GameSaveDAO();

        assertNull(testGameSaveDAO.getBoardSize());
        assertNull(testGameSaveDAO.getDiceShakerStrategy());
        assertNull(testGameSaveDAO.getRules());
        assertNull(testGameSaveDAO.getPlayers());
        assertNull(testGameSaveDAO.getRolls());
    }

    @Test
    void testDAOStoresMutableListsSafely() {
        GameSaveDAO testGameSaveDAO = new GameSaveDAO();
        List<Integer> diceRolls = List.of(1, 2, 3);

        testGameSaveDAO.setRolls(diceRolls);

        assertEquals(diceRolls, testGameSaveDAO.getRolls());
        assertEquals(3, testGameSaveDAO.getRolls().size());
        assertTrue(testGameSaveDAO.getRolls().contains(2));
    }
}
