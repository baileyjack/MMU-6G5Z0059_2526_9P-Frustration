Logging uses the Singleton pattern which ensures that one unified logger is used throughout the Application.

An ENUM defines the allowable logging levels and this can be extended, allowing extensibility as usual.

A 'static holder' for the Logging is created in LoggerManager

The Enum is a 'heirarchical' type, which means that logging levels will include any of the given and any lower logging levels

SOLID:
S: The FrustrationLogger formats and outputs messages and can be modified independently without changing any of the implementations of the logger. The loggerManager handles the actual management of the logger throughout the application,. keeping the implementation decouples from the concrete class
O: New log levels can be added easily without modifying ay existing code
L: Different logger implementations can be created easily by implementing the FrustrationLogger in a different way. This can be transparrent and wouldnt effect the implementation currently in place
I: There is only relevant logging methods in the classes. An interface is not needed here as there is only a single implenentation of the class
D: Game classes depend on the loggers abstraction, which enables the logger to be used anywhere without having to drely on frameworks to run the logging. Previously I was using Slf4J which is potentially not easily transportable to other frameworks without making midofication which the goal is to avoid here
