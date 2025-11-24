* The observer  pattern is used to manage traversal events and notifications when players move, enter the tail on the board or complete the board. The game logic is decouples from side effects like logging or saving games, enabling these to be implemented seperately. The design also means that no array memegement, of complex, hard-wired game management principles must be implemented either
* SOLID:
* S: Observer handles any side effects and is notified when movement or changes occur
* O: New observes can be added without modifing the board
* L: Observers are substitutable as they are implemented using an interface, BoardObserver
* I: Observers use an interface which is clear, and minimal with only the single responsibility of managing observable events
* D: Board depends on BoardObserver abstraction. Ther eis no concrete implementation and interfaces are used to work with these classes. 