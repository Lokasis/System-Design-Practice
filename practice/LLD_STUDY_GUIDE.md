# LLD Study Guide - Java

## Folder Structure

```text
practice/
├── 01_SOLID_Principles/
├── 02_Design_Patterns/
└── 03_LLD_Problems/
```

## Overall Learning Path

- Phase 1: SOLID Principles — Week 1
- Phase 2: Design Patterns — Weeks 2–3
- Phase 3: LLD Problems — Week 4 and ongoing practice

## Phase 1: SOLID Principles

Goal: understand why good design matters before learning patterns.

For each principle: read the rule, compare bad and good code, then implement the example yourself.

### 1. Single Responsibility Principle (SRP)

**Rule:** A class should have only one reason to change.

If a class performs business logic, database work, and printing, a change in any responsibility forces changes to the same class. Split these into focused classes such as `Invoice`, `InvoicePrinter`, and `InvoiceRepository`.

**Implementation:** create `Invoice.java` with `calculateTotal()`, `InvoicePrinter.java` with `print(Invoice)`, `InvoiceRepository.java` with `save(Invoice)`, and wire them together from `Main.java`.

**Interview question:** Why is it bad for a class to do too many things?

### 2. Open/Closed Principle (OCP)

**Rule:** A class should be open for extension but closed for modification.

When adding a feature, extend the design instead of editing existing working code. Replace `if/else` logic for every discount type with a `DiscountStrategy` interface and implementations such as `SummerDiscount` and `FestivalDiscount`.

**Implementation:** create the `DiscountStrategy` interface, create discount implementations, create `InvoiceDiscountCalculator` accepting the strategy, and test each discount from `Main.java`.

**Interview question:** How would you add a new discount type without changing existing code?

### 3. Liskov Substitution Principle (LSP)

**Rule:** A subclass must be fully substitutable for its parent without breaking behavior.

The classic `Square extends Rectangle` example violates LSP when changing a rectangle’s width unexpectedly changes its height. Use a common `Shape` interface and implement `Rectangle` and `Square` independently.

**Implementation:** create `Shape` with `area()`, then implement `Rectangle` and `Square` independently.

**Interview question:** What is the Square-Rectangle problem and why does it violate LSP?

### 4. Interface Segregation Principle (ISP)

**Rule:** A class should not be forced to implement methods it does not need.

Do not create a large `RestaurantWorker` interface containing `cook()`, `serve()`, and `wash()` when a robot can cook and wash but cannot serve. Split it into `Cookable`, `Servable`, and `Washable`.

**Implementation:** create the three focused interfaces; make `HumanWorker` implement all three and `RobotWorker` implement only `Cookable` and `Washable`.

**Interview question:** What is wrong with one large interface versus several small interfaces?

### 5. Dependency Inversion Principle (DIP)

**Rule:** High-level modules should not depend on low-level modules. Both should depend on abstractions.

Avoid constructing `MySQLDatabase` directly inside `OrderService`. Define a `Database` abstraction, implement `MySQLDatabase` and `MongoDatabase`, and inject the dependency through the constructor.

**Implementation:** create `Database` with `save()` and `find()`, create both implementations, create `OrderService(Database)`, and switch implementations from `Main.java` without changing `OrderService`.

**Interview question:** How does dependency inversion help with unit testing?

## Phase 2: Design Patterns

Goal: learn reusable solutions to common design problems.

For each pattern: understand the problem, learn the structure, code it, and identify a real-world use.

### Creational Patterns

#### Singleton

Ensures only one instance exists globally, useful for a logger, configuration, or connection pool. Know private constructors, a static instance, `getInstance()`, eager/lazy initialization, double-checked locking, and enum-based Singleton. In Spring, a bean has Singleton scope by default.

#### Factory Method

Lets subclasses decide which object to create and decouples object creation from usage. The creator exposes `factoryMethod()`, while concrete creators return concrete products. A notification example can create email, SMS, or push notifications.

#### Abstract Factory

Creates families of related objects without specifying concrete classes. Unlike Factory Method, which creates one product, Abstract Factory creates a compatible family such as `Button`, `Checkbox`, and `TextField` for a light or dark theme.

#### Builder

Builds complex objects step by step and avoids constructors with too many parameters. Use a product, builder interface, concrete builder, and optional director. Typical Java examples include `StringBuilder`, Lombok `@Builder`, and `HttpRequest.newBuilder()`.

### Structural Patterns

#### Adapter

Makes incompatible interfaces work together, like a power-plug adapter. A `WeightMachineAdapter` can convert pounds to kilograms for a client that understands only kilograms. Related examples include `Arrays.asList()` and `InputStreamReader`.

#### Decorator

Adds behavior dynamically without changing the wrapped class or using inheritance. A `Coffee` interface can be wrapped by milk, sugar, and whipped-cream decorators. Java I/O streams are a common real-world example.

#### Facade

Provides a simple interface to a complex subsystem. A `HomeTheaterFacade` can coordinate an amplifier, DVD player, projector, and lights through `watchMovie()` and `endMovie()`.

#### Composite

Treats individual objects and groups uniformly in a tree structure. A file-system design can use a `FileSystemItem` interface, with `File` as a leaf and `Directory` containing other items.

### Behavioral Patterns

#### Observer

When a subject changes state, all registered dependents are notified automatically. The subject maintains observers and notifies them on changes; observers implement `update()`. Example: a `StockMarket` subject with `StockObserver`, `MobileApp`, and `WebApp`. Real-world examples include Java `EventListener`, Spring `ApplicationEvent`, and React state updates.

#### Strategy

Defines a family of algorithms, encapsulates each one, and makes them interchangeable. A `SortingContext` can use a `SortStrategy` implemented by `BubbleSortStrategy`, `QuickSortStrategy`, or `MergeSortStrategy`, and switch strategies at runtime. Java `Comparator` and e-commerce payment methods are common examples.

#### State

Allows an object to change behavior when its internal state changes and avoids large conditional chains. A `VendingMachine` can delegate to `IdleState`, `HasMoneyState`, `DispensingState`, and `OutOfStockState`; each state handles operations such as `insertMoney()`, `selectProduct()`, and `dispense()`.

#### Command

Encapsulates a request as an object, enabling `execute()`, `undo()`, queues, logging, and command history. A `LightOnCommand` or `LightOffCommand` can be invoked by a `RemoteControl`.

#### Template Method

Defines the skeleton of an algorithm in a base class while allowing subclasses to customize selected steps. A `DataProcessor` template can call abstract `readData()`, `processData()`, and `writeData()` methods; `CSVDataProcessor` and `JSONDataProcessor` override the steps.

## Phase 3: LLD Problems

Goal: apply SOLID and design patterns to real systems end to end.

For each problem: clarify requirements, identify entities, draw a class diagram, code the core design, and extend it.

### 1. Parking Lot

Patterns: Factory, Singleton, Strategy. Requirements include multiple floors, compact/large/motorcycle spots, car/truck/motorcycle vehicles, ticket issuance, fee calculation on exit, and multiple pricing strategies. Entities: `ParkingLot`, `ParkingFloor`, `ParkingSpot`, `Vehicle`, `Ticket`, and `PricingStrategy`.

### 2. Library Management System

Patterns: Observer, Singleton. Requirements include books, members, librarian, issue/return, late fees, notifications when reserved books become available, and search by title or ISBN.

### 3. LRU Cache

No design pattern required; focus on data structures. `get(key)` and `put(key, value)` must be `O(1)`, with eviction of the least-recently-used item when capacity is full. Use a `HashMap` and doubly linked list.

### 4. Elevator System

Patterns: State and Strategy. Requirements include multiple elevators and floors, outside and inside requests, idle/up/down/maintenance states, and nearest-elevator scheduling.

### 5. Hotel Booking System

Patterns: Builder, Observer, Strategy. Requirements include room types, booking, cancellation, check-in/check-out, seasonal pricing, and notifications when rooms become available.

### 6. ATM System

Patterns: State and Command. Requirements include no-card, card-inserted, PIN-entered, and transaction states; balance check, withdrawal, deposit, and transfer; and a cash dispenser supporting different note denominations.

### 7. Food Delivery App

Patterns: Observer, Strategy, Factory. Requirements include restaurants, menu items, orders, delivery partners, order states from placed to delivered, multiple payment strategies, and real-time customer/restaurant notifications.

### 8. Chess Game

Patterns: Command for move history/undo and Observer. Requirements include valid moves for all pieces, turn management, check/checkmate detection, and undoing the last move.

### 9. Ride Sharing (Uber)

Patterns: Strategy for matching and pricing, Observer, and Factory. Requirements include rider pickup/drop requests, driver matching, ride states from requested to completed, surge pricing, and ratings.

## Key Interview Tips

1. Clarify requirements first: functional versus non-functional.
2. Convert requirement nouns into potential classes.
3. Draw the class diagram before writing code.
4. Mention patterns by name and explain why they fit.
5. Discuss trade-offs instead of overengineering.
6. Think about extensibility: what changes if a new feature is added?
7. Keep the first design simple, then extend it when asked.

## Recommended Learning Resources

- Java Design Patterns & SOLID Design Principles — Dilip Oak: SOLID, patterns, and interview-focused coverage.
- Design Patterns in Java — Dmitri Nesteruk: deep pattern coverage.
- Java Masterclass — Tim Buchalka: Java refresh, especially Collections and Generics.

## Progress Tracker

### SOLID Principles

- [x] Single Responsibility Principle
- [x] Open/Closed Principle
- [x] Liskov Substitution Principle
- [x] Interface Segregation Principle
- [x] Dependency Inversion Principle

### Design Patterns - Creational

- [x] Singleton
- [x] Factory Method
- [x] Abstract Factory
- [x] Builder

### Design Patterns - Structural

- [x] Adapter
- [x] Decorator
- [x] Facade
- [x] Composite
- [ ] Proxy

### Design Patterns - Behavioral

- [x] Observer
- [x] Strategy
- [x] State
- [x] Command
- [x] Template Method

### LLD Problems

- [x] Parking Lot
- [x] Library Management System
- [x] LRU Cache
- [x] Elevator System
- [x] Hotel Booking System
- [x] ATM System
- [x] Food Delivery App
- [x] Chess Game
- [x] Ride Sharing / Uber
- [ ] Snake and Ladder
- [ ] Splitwise
- [ ] BookMyShow

## Study Method

- Explain theory first, then ask for implementation.
- Use simple real-world analogies.
- Ask the learner to implement before providing code.
- Review output correctness first, then code quality.
- Point out Java issues such as semicolons, braces, and public-class/file rules.
- Connect every pattern back to SOLID where appropriate.
