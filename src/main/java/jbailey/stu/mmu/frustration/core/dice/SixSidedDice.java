package jbailey.stu.mmu.frustration.core.dice;

import java.util.Random;

public class SixSidedDice implements Dice {
    public int roll() {
        return new Random().nextInt(6) + 1;
    }
}
