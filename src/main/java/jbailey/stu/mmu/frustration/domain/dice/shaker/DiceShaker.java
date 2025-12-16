package jbailey.stu.mmu.frustration.domain.dice.shaker;

/**
 * The interface defining the methods which DiceShaker implements.
 * The interface and it's implementations demonstrate polymorphism and the use of the Strategy pattern
 * Implementations are closed for modification but open for extension by adding additional DiceShakers to the game and building upon the factory
 */
public interface DiceShaker {
    int shake();
}
