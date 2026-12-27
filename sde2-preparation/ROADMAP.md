# SDE 2 System Design Preparation Roadmap

This roadmap is for a separate preparation track. The `practice/` folder remains the transferred study material from the previous machine.

## Current Foundation

You already have a useful foundation:

- Java development experience.
- Exposure to SOLID principles and common design patterns.
- Hands-on practice with several LLD problems.
- Existing notes covering design decisions, gaps, and review mistakes.
- Familiarity with entities, state transitions, observers, strategies, builders, and basic data structures.

The main gap is not starting from zero. It is rebuilding fluency after the break, improving Java precision, and repeatedly designing systems end to end without depending on memorized patterns.

## Study Rules

- Use *Head First Design Patterns* as the primary conceptual source.
- Use YouTube only to clarify a difficult concept or see another implementation.
- Code every important concept in Java.
- Do not watch multiple explanations passively; stop and implement after each concept.
- For every LLD problem, clarify requirements, identify entities, define relationships, choose patterns only where useful, and discuss extensions.
- Keep a short decision log: what changed, why it changed, and what trade-off it introduces.

## Phase 0: Reset and Java Fluency

Duration: 1 week

Review:

- Classes, interfaces, abstract classes, access modifiers, inheritance, composition.
- Collections: `List`, `Set`, `Map`, `ArrayList`, `HashMap`, `LinkedHashMap`, `TreeMap`.
- Generics, enums, exceptions, immutability, `equals()`, `hashCode()`, and `toString()`.
- Java syntax habits: one public class per file, naming, braces, semicolons, and collection access.
- Basic Big-O analysis and common data structures.

Output:

- Solve 10 small Java exercises.
- Implement an LRU cache independently.
- Review the gaps listed in `practice/MY_GAPS.md`.

## Phase 1: SOLID and Object-Oriented Design

Duration: 1 week

Study sequence:

1. Single Responsibility Principle.
2. Open/Closed Principle.
3. Liskov Substitution Principle.
4. Interface Segregation Principle.
5. Dependency Inversion Principle.

For each principle:

1. Read the relevant chapter or section.
2. Watch one short explanation only if needed.
3. Identify the problem in a bad design.
4. Refactor it in Java.
5. Explain the design in interview language.

Output:

- Explain each principle in under two minutes.
- Refactor one unfamiliar example for each principle.
- Connect each principle to a real LLD problem.

## Phase 2: Design Patterns

Duration: 2 weeks

### Week 1: Creational and Structural

Study from the book, then implement:

- Singleton, including thread-safety concerns.
- Factory Method.
- Abstract Factory.
- Builder and immutability.
- Adapter.
- Decorator.
- Facade.
- Composite.
- Proxy.

### Week 2: Behavioral

- Observer.
- Strategy.
- State.
- Command with undo/history.
- Template Method.

For every pattern, record:

- The problem it solves.
- The core participants.
- The simplest Java implementation.
- When not to use it.
- One real-world example.
- One SOLID principle it supports.

Output:

- Implement each pattern without copying code.
- Explain the difference between similar patterns.
- Choose a pattern from a problem statement rather than from its name.

## Phase 3: LLD Problem Practice

Duration: 4–6 weeks

Solve in this order:

1. Parking Lot.
2. Library Management.
3. LRU Cache.
4. Elevator System.
5. Hotel Booking.
6. ATM System.
7. Food Delivery App.
8. Chess Game.
9. Ride Sharing / Uber.
10. Snake and Ladder.
11. Splitwise.
12. BookMyShow.

Use this process for every problem:

1. Clarify functional and non-functional requirements.
2. Define the minimum viable scope.
3. Extract nouns as candidate entities.
4. Identify ownership and state-transition authority.
5. Draw the class/interface relationships.
6. Implement the core flow.
7. Add one extension without breaking existing code.
8. Discuss concurrency, persistence, failure handling, and scaling where relevant.
9. Review naming, state guards, resource lifecycle, and testability.

## Phase 4: High-Level System Design Foundation

Duration: 3 weeks

Study topics:

- Requirements and capacity estimation.
- APIs and contracts.
- Load balancers and stateless services.
- Caching and cache invalidation.
- Databases: SQL, NoSQL, indexes, replication, partitioning, and consistency.
- Queues, event-driven design, retries, idempotency, and dead-letter queues.
- Object storage, CDNs, search, rate limiting, and notifications.
- Availability, reliability, observability, security, and disaster recovery.

Practice systems:

- URL shortener.
- Rate limiter.
- Notification service.
- File storage service.
- News feed.
- Ride matching service.
- Food delivery platform.
- Booking or ticketing platform.

Use YouTube for architecture walkthroughs only after attempting your own design.

## Phase 5: Interview Simulation

Duration: 2 weeks, then ongoing

Weekly practice:

- One timed LLD round: 45–60 minutes.
- One timed HLD round: 45–60 minutes.
- One Java/OOP round.
- One code-review session using previous mistakes.

Evaluate each round on:

- Requirement clarification.
- Design structure and ownership.
- Correct use of abstractions.
- Extensibility and trade-offs.
- Correctness and edge cases.
- Communication and time management.

## Weekly Schedule

For a 90-minute weekday session:

- 20 minutes: book reading.
- 15 minutes: YouTube clarification, only if needed.
- 40 minutes: implementation or design exercise.
- 15 minutes: explanation aloud and notes.

For a weekend session:

- One complete design problem.
- One review of mistakes and gaps.
- One timed interview simulation every second weekend.

## Completion Criteria

You are ready to move toward interviews when you can:

- Explain SOLID and the core patterns without notes.
- Implement common patterns in clean Java.
- Design the 12 LLD systems with clear ownership and state transitions.
- Handle a new LLD problem without forcing patterns into it.
- Explain trade-offs and likely extensions.
- Complete a timed LLD design while communicating clearly.
