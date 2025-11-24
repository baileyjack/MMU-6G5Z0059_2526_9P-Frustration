/**
* Dice is a simple interface with the roll() method attached. It is implemented only by SixSidedDice,
* The design is alreday SOLID and while could be made more extensible, given the requirements of the game, I have decided against parameterising the number of sides
* 
* SOLID:
* S: A Dice (or it's implementations) only generates random numbers / performs a roll
* O: New dice can be added, for example, for different sides of dice, or weighted properties if required
* L: All dice are generated via the Dice interface
* I: The interface is used to define a simple, single roll()) method
* D: The dice SHAKERS depend on the abstraction of the Dice, but not a concrete type of dice, which means a shaker can take any type of dice and perform the same task
*/