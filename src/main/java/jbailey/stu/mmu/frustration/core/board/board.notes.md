/**
* A game board
* Handles board size, tail length, NO LONGER the movement path along the board
* Provides notificatons to observers of player movement and completion of a game
* Creation is performed through a boardfactory supporting different board types
* 
* SOLID:
* S: The Board class only managed the structure of a board, and the notifications provided to the observer, no more arrays top managhe
* O: New board types can be created using factories, without the need to build another board class / definition
* D: Observers are based on the abstraction of a board as opposed to the actual implementation through the use of interfaces.
*/