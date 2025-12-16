package jbailey.stu.mmu.frustration.helper;

import jbailey.stu.mmu.frustration.domain.dice.Dice;

public class FixedSixSidedDice implements Dice {
    int givenRoll;

    @Override
    public int roll() {
        return givenRoll;
    }

    public void giveRoll(int roll){
        givenRoll = roll;
    }
}
