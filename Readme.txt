The Template Method pattern is a behavioral design pattern that defines the skeleton of an algorithm in a base clss,
deferring some steps to subclasses - without changing the algorithm's overall structure


Pros and cons of the Template Method pattern in tabular format:
| Pros                                      | Cons                                      |
|-------------------------------------------|-------------------------------------------|
| Promotes code reuse by defining common    | Can lead to a rigid class hierarchy if too many steps are defined in the base class. |
| algorithm structure in a single place.       |                                           |
| Allows subclasses to override specific     | Subclasses may have to override methods that they don't need, leading to unnecessary code. |
| steps without changing the overall algorithm. | |                                           |
| Encourages the use of inheritance, which can lead to better organization and structure of code. | Can make it difficult to understand the flow of the algorithm, especially for new developers.
| Provides a clear template for subclasses to follow, which can improve consistency and reduce errors. |

Eliminates code duplication - common algoirthm steps live once in the base class
Open/Closed principle - Add new variants (subclass) wihtout touching existing code
Enforces a contract - subclasses must implement specific steps of the algorithm or varying steps in a specific way
Hook methods - optional steps that subclasses can override to extend or modify the algorithm without changing its structure
Easier testing- Test the template method once; test each step independently

Cons:
Inheritance coupling - Subclasses are tightly coupled to the base class, making it difficult to change the base class without affecting all subclasses
Limited flexibility - The template method defines a fixed algorithm structure, which may not be suitable for all
Liskov violations risk - Subclasses may violate the Liskov Substitution Principle if they don't properly implement the required steps, leading to unexpected behavior when using polymorphism
Proliferation of subclasses - If there are many variations of the algorithm, it can lead to a large number of subclasses, making the codebase harder to maintain and understand
HArd to read - Flow jumps between the base class and subclasses, making it harder to understand the overall algorithm, especially for new developers.
Composition ignored - The pattern relies heavily on inheritance, which can lead to a rigid class hierarchy and may not take advantage of composition, which can provide more flexibility and better code reuse in some cases.

