The Strategy pattern defines a family of algorithms, encapsulates each one, and makes them interchangeable.
 It allows the algorithm to vary independently from clients that use it.

 Key points:
 - Strategy interface - declares the algorithm contract
 - Concrete Strategies- implement different variations of the algorithm
 - Context - maintains a reference to a Strategy object and delegates the algorithm execution to it
 - Clients interact with the Context, which uses the Strategy to execute the algorithm without needing to know
 - Strategies can be swapped at runtime,
    allowing for dynamic behavior changes without modifying the client code.
    (without changing the context)

 When to use:
 - you have multiple variants of an algorhtm
 - you want to avoid conditional statements for selecting algorithms (if/switch)
 - you want to isolate algorithm logic from the class that uses it, promoting separation of concerns

 Limitations:
    - Can lead to an increase in the number of classes, as each strategy requires its own class.
    - Clients must be aware of the different strategies to select the appropriate one, which can increase complexity.
    - If the strategies are not designed carefully, it can lead to code duplication across different strategy
    -No Shared State - Strategies typically do not share state, which can lead to challenges if there is a need for shared data or communication between strategies.
    -Interface pollution - If the Strategy interface is not designed carefully, it can lead to an interface that is too broad or too narrow, making it difficult for clients to use effectively.
 when not to use in tabular pattern with colum situation and why to avoid (make it short):
| Situation                                      | Why to Avoid                                 |
|-----------------------------------------------|----------------------------------------------|
| Only one algorithm variant is needed.          | The Strategy pattern adds unnecessary complexity when there is only one algorithm variant, as it requires creating multiple classes and interfaces without providing any real benefit. |
| Algorithms are closely related and share a lot of code. | If the algorithms are closely related and share a lot of code, using the Strategy pattern can lead to code duplication across different strategy classes, which can make maintenance more difficult. |
| Stategies need heavy shared state or communication. | The Strategy pattern typically does not support shared state or communication between strategies, which can lead to challenges if there is a need for shared data or communication between strategies. In such cases, other design patterns that support shared state may be more appropriate. |
|The algorithm never changes at runtime. | If the algorithm never changes at runtime, there is no need for the flexibility provided by the Strategy pattern, and it may be more efficient to implement the algorithm directly in the client code without the overhead of additional classes and interfaces. |

Simpler Alternatives
- If you only have a few variations of an algorithm and they are closely related, consider using conditional statements (if/switch) to select the appropriate algorithm instead of implementing the Strategy pattern.
- If the algorithms are simple and do not require complex behavior, consider implementing them directly in the client code without the overhead of additional classes and interfaces.
- If the algorithms are closely related and share a lot of code, consider using inheritance to create a base class that contains the shared code and then creating subclasses for each specific algorithm variant, rather than implementing the Strategy pattern, which can lead to code duplication across different strategy classes.
- If the algorithms require heavy shared state or communication, consider using a different design pattern that supports shared state, such as the Observer pattern or the Mediator pattern, rather than the Strategy pattern, which typically does not support shared state or communication between strategies.
-Template Method pattern can be a simpler alternative to the Strategy pattern when you have a fixed algorithm structure with some steps that can be overridden by subclasses, as it allows you to define the common algorithm structure in a base class and then create subclasses for each specific algorithm variant without the need for additional classes and interfaces.
- Lamda expressions or function pointers can be a simpler alternative to the Strategy pattern when you have simple algorithms that can be represented as functions, as it allows you to pass the algorithm as a parameter without the need for additional classes and interfaces.


Rule of thumb: Apply Strategy pattern when you have 3+ interchangeable behaviours that are likely to grow or change independently



