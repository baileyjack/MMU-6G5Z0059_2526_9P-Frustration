package jbailey.stu.mmu.frustration.core.dice;

import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.assertTrue;

class DoubleDiceTest {

    @RepeatedTest(20)
    void testRollDoubleDiceBetweenTwoAndTwelve() {
        DoubleDice dice = new DoubleDice();
        int result = dice.roll();
        assertTrue(result >= 2 && result <= 12);
    }
}
