The path subsystem of the board system demonstrates the builder patterns
The playerpathbuilder constricts complex player paths ased on board side, tail length and name of the player
The plauer path stores positions and provides traversal support
SOLID:
S: Path manages positions only, not the state of the plyer in the path
O: Player path logic can be changesd if required as part of the builder without changing the path implementation or usage
L:  Not Relevant
I: Not Relevant
D: Path is completely abstract, used by but not reliant on either board or player (usage or user)