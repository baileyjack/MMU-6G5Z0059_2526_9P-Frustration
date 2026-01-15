package jbailey.stu.mmu.frustration.unit.save;

import jbailey.stu.mmu.frustration.persistence.GameSaveBuilder;
import jbailey.stu.mmu.frustration.persistence.GameSaveDAO;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class GameSaveBuilderTest {

    @Test
    void testConstructorSetsBoardSizeDiceShakerAndRules() {

        String boardSize = "SmallBoard";
        String diceShakerStrategy = "DoubleDiceShaker";
        List<String> rules = List.of("OvershootRule", "HitRule");

        GameSaveBuilder builder = new GameSaveBuilder(boardSize, diceShakerStrategy, rules);

        // Use reflection to access the private field here without making it publically accessible in the method
        try {
            var field = GameSaveBuilder.class.getDeclaredField("save");
            field.setAccessible(true);
            GameSaveDAO save = (GameSaveDAO) field.get(builder);

            assertEquals(boardSize, save.getBoardSize(), "Board size should match constructor input");
            assertEquals(diceShakerStrategy, save.getDiceShakerStrategy(), "Dice shaker strategy should match constructor input");
            assertEquals(rules, save.getRules(), "Rules list should match constructor input");

        } catch (NoSuchFieldException | IllegalAccessException e) {
            // Reflection fails fast if the private field cannot be interpreted
            fail("Reflection could not access the internal save field for the " + this.getClass().getSimpleName() + " test: " + e.getMessage());
        }
    }
}
