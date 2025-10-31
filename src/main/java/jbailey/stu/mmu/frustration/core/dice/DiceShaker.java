package jbailey.stu.mmu.frustration.core.dice;

import java.util.ArrayList;
import java.util.List;

public class DiceShaker {
    private final List<Dice> diceList;

    /**
     * Creates a new list of dice to be used in the game
     * @param numberOfDice as a whole number specifying the count of dice in the list
     * @param sidesPerDie as a whole number defining the number of sides per die
     */
    public DiceShaker(int numberOfDice, int sidesPerDie) {
        this.diceList = new ArrayList<>();
        for (int i = 0; i < numberOfDice; i++) {
            diceList.add(new RollableDice(sidesPerDie));
        }
    }

    /**
     * Enables the DiceShaker to be used with a pre-defined list of Dice
     * @param diceList
     */
    public DiceShaker(List<Dice> diceList) {
        this.diceList = new ArrayList<>(diceList);
    }


    public int rollAll() {
        return diceList.stream()
                .mapToInt(Dice::roll)
                .sum();
    }

    public List<Integer> rollEach() {
        return diceList.stream()
                .map(Dice::roll)
                .toList();
    }

    public int getTotalDice() {
        return diceList.size();
    }
}
