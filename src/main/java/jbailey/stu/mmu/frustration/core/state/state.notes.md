The State pattern is a pattern which lets an object change its behavior. Instead of using if/else or switch statements, each possible state is implemented into its own class.
The object whose behavior changes is the context. In this case, the Game Engine would change it's behavior)
A state interface defines the common operations (e.g. playTurn()).
Concrete States implement behavior for each state (Ready, InPlay, GameOver).
The transition context delegates work to the current state, and the state decides when to transition to another.