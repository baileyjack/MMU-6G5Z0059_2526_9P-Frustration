package jbailey.stu.mmu.frustration.core.dice;

import jbailey.stu.mmu.frustration.utilities.dice.DiceShakerTestHelper;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.List;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class DiceShakerTest {

    private static Stream<DiceShakerTestHelper.TestScenario> scenarioProvider() {
        return DiceShakerTestHelper.generateScenarios().stream();
    }

    @ParameterizedTest
    @MethodSource("scenarioProvider")
    void testDiceShakerRepeated(DiceShakerTestHelper.TestScenario scenario) {
        for (int i = 1; i <= 20; i++) {
            DiceShaker shaker = new DiceShaker(scenario.getDiceCount(), scenario.getSides());
            List<Integer> rolls = shaker.rollEach();
            int total = rolls.stream().mapToInt(Integer::intValue).sum();

            System.out.printf("Run %02d: %s → Rolls: %s → Total: %d%n",
                    i, scenario.toString(), rolls, total);

            for (int roll : rolls) {
                assertTrue(roll >= 1 && roll <= scenario.getSides(),
                        "Invalid roll, out of acceptable values for the dice scenario given: " + roll);
            }
        }
    }
}
