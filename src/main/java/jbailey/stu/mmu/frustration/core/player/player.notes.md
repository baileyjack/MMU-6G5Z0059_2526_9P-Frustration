The player and turn entities demonstrate encapsulation and the Command pattern
Command is behavioral design pattern that converts requests or simple operations into objects. The conversion allows deferred or remote execution of commands, storing command history, etc.

Player tracks the state and delegates traversal to PlayerPath
It notifies the board of events and produces a turn object when taking a turn 


Turn encapsulates a single move, including dice roill counts, before and after positions
It is a record of a game which can be used for replay and logging, and demonstrates the command pattern as it represents a single action

PlayerCreator is a helper for building players with their paths using PlasyerPathBuilder

SOLID:
S Player manages state, Turn stores move details, PlayerCreator builds players
O: New data can be added to turn through extension, new path rules can be added via the builder
L:
I:
D: Player depends on board abstraction, game engine depends on playerTurn abstractions. There are abstractions used 