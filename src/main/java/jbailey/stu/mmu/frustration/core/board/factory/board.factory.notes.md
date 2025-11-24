Board factories are used to demonstrate the factory pattern and in real world systems this could be collapsed into a parameterised factoryu
SmallBoardFacotry and LargeBoardFactory and concrete factories which create boards of different sizes and tails and ensure that the scenariorunner and game engine don't need to know the exact details of a small or a large board.
Client code is decoiupled from constructors, and it is easy to add new board types this way. a custom board factory could even be created which would enable any sixe board to be created
While these factories are simple, they are used to explicitly seperate the creation of a board from the running of a specific scenario, given there are only 2 boards required in the assignment brief

SOLID:
S: Board Factory is only usded to define the contract for creating a board, and small/large factories are predefined. They have each got a single responsibility. They only need to be changes in the board creation logic changes
O: They are open for extension, you can create new and different types of board wityh the factories, without modifying existing ones. You also dont need to edit boardfacotry itself when adding a new board type
L: Concrete factories can be substituted for any other implementation wherever a boardfactory is used. There is no break in client code because all factories return a board regardless of their implementation
I: BoardFactory is minimal and interfaced, implemented by BoardFactory Implementations
D: High level modiles depend on the boardfactory abstraction auyer as opposed to the concrete implementations which means any facor cn be swapped without modifying the runner entirely. 