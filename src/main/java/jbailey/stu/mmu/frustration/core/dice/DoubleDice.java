package jbailey.stu.mmu.frustration.core.dice;

import java.util.Random;

public class    DoubleDice implements Dice {
    private final Random random = new Random();

    @Override
    public int roll() {
        int die1 = random.nextInt(6) + 1;
        int die2 = random.nextInt(6) + 1;
        return die1 + die2;
    }
}
