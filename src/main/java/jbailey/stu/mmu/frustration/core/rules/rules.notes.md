
Composite pattern: multiple rules combined into one strategy.
Fluent API: engine.addRule(...) makes configuration intuitive.
Strategy pattern: each rule is interchangeable.
No confusion: you don’t need to know about CompositeRuleStrategy externally — it’s hidden inside GameEngine.

Rules with Composite Strategy
The rules subsystem uses the Strategy and Composite patterns:
RuleStrategy defines the contract for rule enforcement.
OverShoot and HitRule are concrete strategies.
CompositeRuleStrategy combines multiple rules.
GameEngine exposes a fluent API (addRule) to add rules dynamically.

SOLID compliance:
SRP: Each rule enforces one rule only. 
OCP: New rules can be added without modifying existing code.
LSP: All rules are substitutable.
ISP: RuleStrategy interface is minimal.
DIP: Engine depends on RuleStrategy abstraction, not concrete rules.
This design makes rules extensible, configurable, and easy to use in scenarios.