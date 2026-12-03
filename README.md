# Simple Frustration
This application, simulating a 'Simple Frustration' game is made as **my submission** to the Level 5 Software Design and Architecture module at Manchester Metropolitan University.
The module code is: **6G5Z0059_2526_9P**

---

## Startup and Running the Application
### Running the automated 'Defined Scenarios' suite as outlined in the Assignment Specification
The application's dependencies can be downloaded and managed using Maven. The package tests will also be run and a build compiled for the Simple Frustration game. From the root directory of the project, run 'mvn clean install'

1. The test scenarios can be found within **src/test/resources/saves**, and follows the below Sample Specification Data format. New scenarios can be added by creation JSON data for these games
2. The scenario runner for defined scenarios can be found within [RunDefinedScenarioTests.java](src/test/java/jbailey/stu/mmu/frustration/integration/RunDefinedScenarioTests.java)
3. Run the full test class. Outputs for each test mirror the output  of the full game application and confirm each scenario has run without error. A **Scenario Verification table** is included below to confirm my manual validation of the outputs for these scenarios

While the tests do not run in the same order as in the assessment specification, all scenarios defined in the assessment specification are included as defined scenarios and will run with the integration tests.
These scenarios can also be run manually using the **main application runner** outlined in 

#### Sample Scenario Data
```json
{
  "boardSize": "LargeBoard",
  "diceShakerStrategy": "DoubleDiceShaker",
  "rules": ["HitRule", "OvershootRule"],
  "players": ["Red", "Blue", "Green", "Yellow"],
  "rolls": [
    11, 11, 8, 10, 10, 7, 2, 4, 6, 8, 4, 9, 9, 10, 7, 11, 10, 8, 5, 7
  ]
}
```

### Scenario Verification Table
| Scenario                          | Expected Outcome (from spec)                                      | Observed Outcome (from tests)                                                                 | Match |
|-----------------------------------|------------------------------------------------------------------|------------------------------------------------------------------------------------------------|-------|
| Basic Scenario 1a                 | Blue wins in 2 turns (dice: 12,12,7,8)                           | Blue reached End (B3) in 2 turns, total 4 rolls                                                | ✔     |
| Basic Scenario 1b                 | Red wins in 3 turns (dice: 12,12,6,6,2)                          | Red reached End (R3) in 3 turns, total 5 rolls                                                 | ✔     |
| Basic Scenario 2                  | Red wins in 3 turns, HIT ignored (dice: 8,2,3,4,9)               | Red reached End (R3) in 3 turns, total 5 rolls                                                 | ✔     |
| Basic Scenario 3                  | Blue wins in 2 turns, overshoot allowed (dice: 12,12,7,11)       | Blue overshot to End (B3) in 2 turns, total 4 rolls                                            | ✔     |
| Single Die Variation              | Blue wins in 4 turns, total 8 rolls (dice: 6,6,6,6,3,4,3,4)      | Blue reached End (B3) in 4 turns, total 8 rolls                                                | ✔     |
| Overshoot Variation               | Red wins, must land exactly on End (dice: 12,12,12,9,8)          | Red reached End (R3) in 3 turns, overshoot rule enforced                                       | ✔     |
| Hit Variation                     | Blue wins, Red hit → stays in place (dice: 8,2,3,12,9,6)         | Blue reached End (B3) in 3 turns, hit rule enforced                                            | ✔     |
| Large Board Scenario              | Yellow wins in 6 turns, large board setup                        | Yellow reached End (Y6) in 6 turns, correct multi‑player progression                          | ✔     |
| Large Board + Hit + Overshoot Var | Yellow wins in 5 turns, variation rules enforced                 | Yellow reached End (Y6) in 5 turns, overshoot/hit rules applied                                | ✔     |
| State Machine Scenario            | Blue wins in 2 turns, extra rolls show “Game Over” messages      | Blue reached End (B3) in 2 turns, subsequent rolls produced “Game Over. No more moves allowed” | ✔     |

### Running the manual scenario runner
1. The Spring [FrustrationApplication.java](src/main/java/jbailey/stu/mmu/frustration/FrustrationApplication.java), will start the game runner to demonstrate
   1. Game loading
   2. Game Saving
   3. Random dice-rolls for a scenario (Manually written as an overshoot-enabled, 2 player game with a regular 18-position board)
2. Upon running, the console will appear enabling a choice between a random game (1) or a defined scenario (2)
   1. For a random game, the manually written scenario will run
   2. The game will be saved to **src/main/resources/saves**
3. For a defined scenario, the **main** and **test** scenarios (including previously saved games) will be listed, and can be selected.
4. The application exits after the scenario has completed

---

## Features Included
This application simulates the **Simple Frustration** board game with support for:
- **Basic gameplay**: Two-player game with a standard 18-position board and 3-position tail.
- **Variations**:
    -  **Single Die**: Uses one die instead of two.
    -  **Hit Rule**: A player hitting another makes their move illegal.
    -  **Overshoot Rule**: Players must land exactly on their end position to win.
- **Advanced features**:
    -  **Large Board**: Supports 4 players with a 36-position board and an extended 6-position tail.
    -  **State Machine**: Explicit transitions between `Ready`, `InPlay`, and `GameOver` states, with console output for the transitions and support for 'extra rolls' causing a repeated Game Over message.
- **Persistence**:
    - Supports saving of random game scenarios for analysis.
    - Supports replaying saved games (through the game logic).
    - Supports scenario definition in JSON for game replay and testing.

---

## Architectural Design
This project follows the Hexagonal Architecture design pattern, using ports and adapters for domain interaction with the infrastructure layer
The goal of using this architecture is to completely isolate **domain** logic from the infrastructure and any frameworks which manage it. Well-defined ports are implemented into domain logic using adapters. This ensures these ports can be switched and modified without the game logic seeing any adverse consequences.

### Domain Layer
The layer which contains the main Frustration game logic.
- It models the rules and behaviors of the Simple Frustration game, including a board, dice, players and game rules
- **This layer has no Spring Annotations, and no dependencies on the infrastructure code. This makes the domain logic framework-agnostic.**
  - It can be tested and implemented in isolation of all other code
  - Spring can be replaced with any framework with few changes required

### Ports and Adapters
**Ports** are interfaces which define the 'thing' that the domain code needs from the infrastructure. In my implementation, ports are used for:
- Logging
- Input
- Persistence

The domain layer is completely decoupled from the infrastructure in this way, as it only depends on interfaces, as opposed to concrete implementations.

**Adapters** implement the ports described above with concrete behaviour. Adapters implement interfaces for the different infrastructure requirements of the application. This means:
- One port, such as the `LoggerPort`, can have many implementations. It is extensible.
- Composite adapters can be created to enable multiple infrastructure implementations to be used simultaneously (however this was not an implementation that was in scope for the project)
- They depend on external APIs / libraries, hiding these hard, breakable dependencies from the game code.
- Infrastructure implementations can be changed without the domain layer code knowing.
  - Infrastructure itself can be modified, and the implementations may need to change, but game logic does not
  - Implementation of infrastructure code can be improved over time without modifying the game code
  - For example, my code demonstrates both File Logging and Console Logging, which can be used interchangeably by modifying [application.yaml](src/main/resources/application.yaml)
```java
    @Value("${frustration.logging.type:console}")
    private String loggingType;

    @Value("${frustration.logging.path:src/main/resources/logs}")
    private String loggingPath; // Only used where file logging is enabled

    @Bean
    public LoggerPort loggingPort() {
        if ("file".equalsIgnoreCase(loggingType)) {
            return new FileLoggerAdapter(loggingPath, LocalDateTime.now() + "-log");
        } else {
            return new ConsoleLoggerAdapter(FrustrationApplication.class);
        }
    }
```

### Application Layer
The layer which orchestrates the use cases of the application by coordinating domain logic and adapters.
- `ScenarioService` manages the running of either a random game or a defined scenario with conditional logic
- `ReplayScenarioRunner` reconstructs and replays saved games through the `GameEngine`
- `RandomScenarioRunner` sets up and runs random scenarios (manually defined).

### Configuration Layer
The configuration for Spring's 'wiring'. Spring annotations are used to connect objects without manual code (wiring).
- Coordinated runtime decisions on the adapters to use for the application on a given run (configurable).
- Ensures that services receive the correct dependencies at runtime.
- The reason Beans must be defined in the application config and can't be autowired is that this would cause tight-coupling between domain and infrastructure layers through Spring. It would also increase complexity when switching frameworks.
```java
    @Bean
    public PersistencePort persistencePort() {
       return new JsonFilePersistenceAdapter("src/main/resources/saves");
    }
```

### Spring’s Role
Given the above configuration information, Spring in this application is only used for **dependency injection and orchestration**
- Spring is acting as a 'composition tool' to enable infrastructure management, but not an embedded framework in the domain itself.
- This means that:
  - It manages beans and wiring which provides dependencies to the Application Layer
  - It manages beans and wiring which provides dependencies to the Application Layer
  - It provides a CommandLineRunner to enable to command-line-based application to run after Spring has started

#### Migration Possibilities
Because Spring is isolated to configuration:
- The domain and adapters are framework‑agnostic.
- Migrating to another architecture or dependency inversion framework (e.g., Micronaut) would only require changes in the configuration layer.
- The domain logic, ports, and adapters remain unmodified with the introduction of Spring.

This has been achieved by:
- Keeping ports/interfaces at the **boundary of the domain, not within it**.
- Avoiding `@Component` or `@Autowired` in domain and adapter classes.
  - While I initially implemented this due to my familiarity with production code in the workplace, I identified that this was not architecturally-clean and refactored my code to ensure I didn't introduce unnecessary dependencies on the Spring framework
- Using `AppConfig` as a single domain for Spring dependency wiring.
- Ensuring services orchestrate through the use of the aforementioned ports, and are not directly dependent on infrastructure.

#### Use of Lombok
**Throughout the project, I made the decision to use Lombok to ensure readability in my codebase**. While this doesn't change the logic of the application, it does:
- Remove the need for Getter and Setter code
- Enable the creation of Required Argument Constructors
- Enable the use of @NotNull to support the above

---

## Design Patterns
Beyond the implementation of hexagonal architecture, this project demonstrates several object‑oriented design patterns. Each pattern was chosen to solve a specific problem in the Frustration simulation, however some patterns have been used solely to demonstrate my ability to implement them, even where a different (or an already implemented) pattern could have also been used.

### Factory 
The Factory Pattern is used to prevent a system from depending on concrete classes. Object creation logic is encapsulated, allowing the application to create any type of object based on scenario configurations.
An example where this pattern is used is in the `Board` logic. Instead of creating a board directly in the Game Engine (Service Layer), a `BoardFactory` creates and returns a `Board` to be used in the game. This enables both a Small Board (18 positions and 3 tail positions) and a Large Board (46 positions and 6 tail positions), without the game logic needing to directly define which `Board` will be used

```mermaid

```
#### Multiple Factory Variations
During my project, I explored multiple different variations of implementation. Both variations for `DiceShaker` and `Board` are valid and achieve object encapsulation, but take different approaches to object creation.

##### Concrete Factory implementation
`Board` creation uses dedicated factory classes such as `SmallBoardFactory` and `LargeBoardFactory`. Each implements the shared `BoardFactory` interface. This approach separates construction logic for each required board type and makes the system open for extension but closed for modification. Introducing a new board simply requires a new factory class. This method integrates well with `ResolveBoardFactory`, where scenario configuration requests the correct factory.
##### Parameterised Single-Factory implementation
A single `DiceShakerFactory` is used which, based on an Enum, selects the correct DiceShaker implementation to use. The enum‑based approach allows strong input validation at the object creation level, where any value could be passed in, but only a `SingleDiceShaker` or a `DoubleDiceShaker` could be implemented, else an error occurs. This differs from the `Board` which assumes defined values for board size and creates the same `Board` every time, with given values. Dice are implemented using an approach where each new Die type would have a new class with it's hard-coded randomisation implementation in it's `roll` method.

Both designs were explored to evaluate their suitability for different parts of the game. While the Single-Factory is effective for the dice shaker given the above rationale, the Concrete Factory implementations are a better fit for board creation. The assignment's requirement for multiple boards but only one type of die makes each implementation of the Factory pattern suitable, maintainable, and aligned with the architectural goal of the Open-Closed Principle (OCP). My demonstration of both approaches highlights my understanding that design patterns should be applied **contextually** rather than **across-the-board**.

### Strategy
The strategy pattern enables interchangeable, or composite rules to be enabled within the game.
`RuleRegistry` is a register that maps any given string (e.g., "OvershootRule") to a concrete RuleStrategy implementation. This can be extended with any new rules and ensures the mapping of new rules, if required, is easy to add and would not affect any other domain code. This is specifically important due to the JSON game-read which includes a List of Rules
- Scenarios are defined in JSON as strings.
- The engine needs to convert these into concrete rule objects.
- The goal was to avoid if/else or switch logic for rule choices in the code, keeping it clean and extensible without modifying existing code. 

Decoupling rule creation from rule execution allowing new strategies to be added without modifying the engine and enabling dynamic selection of strategies at runtime

#### Composite Strategies
Because each rule is a strategy, and multiple rules may be used simultaneously in this game, I also demonstrated the use of the composite pattern as part of my Rule/Strategy design. 
In this implementation, the engine treats the collection of rules as a single “rule system” and avoids a single growing class of rules. Personal experience with a Rules Engine in the workplace made this pattern important to me, as I wanted to ensure the solution was extensible without extending the existing rule classes for any reason. They are concrete rules and should stay as such. 
Because of the dynamic, runtime composition of Rules in the Game Engine, adding a rule can extend the behaviour of the application without modifying existing rules or logic. The game also doesn't care how many, if any rules are used in a given scenario. This is a strong example of extensibility.

### Observer
The observer pattern allows objects to 'subscribe' to changes in other objects. THe pattern helps to decouple an event from it's handling. It also enables an event to trigger multiple handling scenarios. For the `Board` object, this is important as it must persist (save) turns, and log those turns simultaneously. 
My implementation example is in the game board, where the implementation of the `BoardObserver` interface enables both `onTurnCompleted` and `onBoardCompleted` events to save a turn, an entire game, log the turn or the end of the game, and is extensible with as many observers may be used.
Many observers can be added to the game if required, and depending on the scenario. In my implementation, the `RandomScenarioRunner` implements both the `LoggingBoardObserver` and the `PersistenceBoardObserver` as games must be saved, however the `ReplayScenarioRunner` only implements Logging as it is not required to re-save a saved game.

### State
The state pattern enables an object's behaviour to change without changing the underlying class itself.
This game has 3 states:
- `ReadyState`: The default state of the game which is applied before the Game Engine starts running the game
- `InPlayState`: The state of the game while turns are being taken, but before a player has won.
- `GameOverState`: The state of the game after the game has been won. Any subsequent turns taken will result in a Game Over message until there are no turns left to play. This state will only be called when replaying the game

#### State Machine Diagram
```mermaid
stateDiagram-v2
    [*] --> ReadyState

    ReadyState --> InPlayState: startGame()
    ReadyState --> ReadyState: playTurn()

    InPlayState --> InPlayState: startGame()
    InPlayState --> InPlayState: playTurn() \n Roll and Apply Rules
    InPlayState --> GameOverState: Winner notifies the game \nthat they have reached\nthe win position

    GameOverState --> GameOverState: ("Game Over")

    GameOverState --> [*]
```

### Data Access Object
- Used for Game Saving and Replay in `GameSaveDAO` and separates the persistence format from domain logic
- It makes JSON save/load predictable and stable by representing the structure of data passed between architectural layers

### Decorator Pattern
The Decorator Pattern was used to add additional functionality to an existing class. I demonstrated an implementation of the pattern in my `DiceShaker`. 
A `LoggingDiceShakerDecorator` was created, which calls the `shake()` method of the class it is wrapping (in this case, a `SingleDiceShaker` or `DoubleDiceShaker`). It then creates a log based on that class's return value and name, and finally returns the wrapped `DiceShaker` result.
```java  
    @Override
        public int shake() {
            int result = wrapped.shake();
            loggingPort.debug("Dice Roll: A " + result + " was rolled using the strategy " + wrapped.getClass().getSimpleName());
            return result;
        }
    }
```
The decorator is implemented in `RandomScenarioRunner` and `ResolveDiceShaker` in a similar way, for both random scenario generation, and resolving the chosen `DiceShaker` in a loaded game:
```java
RandomScenarioRunner.java & ResolveDiceShaker.java:
    DiceShaker shaker = new DiceShakerFactory(dice).createShaker(ShakerType.DOUBLE);
    shaker = new LoggingDiceShakerDecorator(shaker, loggingPort);
```

## SOLID Principles
### Single Responsibility Principle 
Each component of the application has one responsibility. The separation ensures each component is maintainable.
Testing and flexibility are improved by implementing this principle, as classes are easier to understand and modify
Examples:
- Each RuleStrategy enforces one rule.
- JsonFileHandler only handles JSON persistence.
- ScenarioService orchestrates scenario selection, but no game logic.
- GameEngine coordinates gameplay, but does not include persistence or logging.
- Each GameState represents one state machine state / flow

### Open/Closed Principle
The system and it's components are open for extension but closed for modification. Existing code would not need modification to add new features. The only time code would require a change is if the core functionality of a method changed.
This principle ensures that code is adaptable to changing requirements, extensible and stable.
Examples: 
- New board types can be added by creating a new BoardFactory implementation.
- New rules can be added by creating a new RuleStrategy and registering it.
- New dice shakers can be added by creating an Enum entry and a DiceShaker implementation.
- New logging, persistence or input can be implemented through a new adapter with the common ports.

### Liskov Substitution Principle
All abstractions of objects could be substituted with their implementations without breaking the behaviour of the application.
This principle ensures that subclasses meet the contract defined by their superclass, and ensures flexibility and reusability (polymorphism) in the code.
Examples:
- Any BoardFactory can create a board which the GameEngine can use.
- Any DiceShaker can be injected and decorated individually.
- Any Port implementation can be swapped in place of the relevant interface.

### Interface Segregation Principle
Interfaces are small, focused, and purpose‑specific throughout the application. This includes interfaces only containing the relevant methods, and with separation of concern.
This principle enables decoupling of dependencies, making code more modular and maintainable and ensuring code doesn't depend on modules it doesn't use.

### Dependency Inversion Principle
Met through the use of Spring & Ports and Adapters Architectural Design as explained above.
