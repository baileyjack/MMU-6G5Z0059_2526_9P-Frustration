package jbailey.stu.mmu.frustration.core.dice;

import java.util.Random;

public class RollableDice implements Dice {
    private final int sides;
    private final Random random = new Random();

    public RollableDice(int sides) {
        this.sides = sides;
    }

    public int roll() {
        return random.nextInt(sides) + 1;
    }
}
