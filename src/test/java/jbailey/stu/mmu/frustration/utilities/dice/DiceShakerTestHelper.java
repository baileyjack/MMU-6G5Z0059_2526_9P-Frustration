package jbailey.stu.mmu.frustration.utilities.dice;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;

/**
 * Helper clas which is for generating DiceShaker scenarios. Can be modified to change or add dice sides and number of die individually.
 */
public class DiceShakerTestHelper {

    @Getter
    public static class TestScenario {
        private final int diceCount;
        private final int sides;

        public TestScenario(int diceCount, int sides) {
            this.diceCount = diceCount;
            this.sides = sides;
        }

        @Override
        public String toString() {
            return diceCount + " dice with " + sides + " sides";
        }
    }

    public static List<TestScenario> generateScenarios() {
        int[] diceCounts = {1, 2, 3, 5, 10};
        int[] sideCounts = {4, 6, 10, 12, 20};

        List<TestScenario> scenarios = new ArrayList<>();
        for (int dice : diceCounts) {
            for (int sides : sideCounts) {
                scenarios.add(new TestScenario(dice, sides));
            }
        }
        return scenarios;
    }
}
