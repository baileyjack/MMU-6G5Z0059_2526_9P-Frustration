The factory method is used here to seperate constructor-based logic from the implementation class.

Factory methods have been used in this code as it demonstrates seperating complex processes for constructing an object. It enables the use of dependencies which we want to separate from the implementation.

An example where this is useful is in PlayerPathBuilder as it is a complex implementation which we want to avoid using in a constructor directly.
To construct player movement paths in a flexible and readable way, this project uses the Builder Pattern via the PlayerPathBuilder class. This allows paths to be generated based on board size, tail length, starting index, and player ID, without embedding logic directly in the Board class. It improves modularity, testability, and clarity of game setup.