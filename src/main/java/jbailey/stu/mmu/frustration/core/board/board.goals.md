The purpose of the board is to demonstrate the observer pattern while meeting the requirements of a basic game board. The goals are:
Traversible: A board must be traversible for players, so players can move along positions in a consistant and clear way
Extensible: We must be able to add new board types, for example a small and a large board
Oserver pattern: The board should use notifications to inform observers of when events such as movement, tail entry or completion have occured
SOLID: Each class must have a clear responsibolity, be open for extensionand closed for modification, as well as uyse abstratction layers (interfaces)