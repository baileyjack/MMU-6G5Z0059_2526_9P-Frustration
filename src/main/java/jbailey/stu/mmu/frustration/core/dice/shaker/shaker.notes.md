/**
* The DiceShakerFactory demonstrates the Factory method pattern as it centralises the creation of DiceShaker objects.
* It also uses an Enum, ShakerType to select the type of shaker to use.
* The use of an enum here avoids the use of 'magic numbers', which are numbers that could cause issues if used incorrectly in the code.
* It also keeps client code decoupled from the constructs and makes the design very extensible from a shaker in the future
* 
* The single and double dice shaker implementations are concrete strategy design  implementations.
* The purpose of these classes are to implement a given number of dice rolls for any given dice provided
* Without defining exactly the number of sides, or the size of the dice.
* 
* SOLID:
* S: Factory only creates a shaker, enum only defines the types
* O: Open for extensibility by adding new shaker and extending the enum and factory only.
* L: All shakers can be replaced by all other shakers as they implement dice shaker
* I: Interface remains minimal for thte shaker with only the shake method
* D: Engine depends on DiceSaker only, as opposed to the concrete implementations of the dice shaker
*/