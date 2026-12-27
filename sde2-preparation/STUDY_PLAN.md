# SDE 2 System Design Study Plan

This plan turns [ROADMAP.md](ROADMAP.md) into a repeatable weekly routine. It is a separate preparation track; the transferred exercises and notes in `practice/` remain the source of truth for completed work.

## How to use this plan

- Keep a steady pace of 90 minutes on weekdays and one longer weekend session.
- Treat the durations below as estimates. Finish the outputs before moving on.
- Each session should end with a runnable implementation, a design sketch, or a short written explanation.
- Update [PROGRESS.md](PROGRESS.md) after each session. Record design decisions in [DECISION_LOG.md](DECISION_LOG.md).
- Start with the existing gaps in `../practice/MY_GAPS.md` and use `../practice/LLD_PROGRESS.md` to avoid repeating completed exercises unnecessarily.

## Suggested sequence

| Week | Focus | Weekday work | Weekend deliverable |
|---|---|---|---|
| 1 | SOLID refresh | One principle per day: recall it, inspect a flawed design, refactor it, explain the trade-off | Five short explanations and five unfamiliar refactors |
| 2 | Creational and structural patterns | Singleton, Factory Method, Abstract Factory, Builder, Adapter, Decorator, Facade, Composite, Proxy | Reimplement patterns needing the most review; compare related patterns |
| 3 | Behavioral patterns | Observer, Strategy, State, Command with undo/history, Template Method | Implement and explain each pattern without copying |
| 4 | Java fluency reset | Collections, generics, immutability, equality, exceptions, Big-O; solve two small exercises per day | Implement LRU cache independently; revisit `practice/MY_GAPS.md` |
| 5 | LLD foundations | Parking Lot, Library, LRU Cache | One timed LLD round and review |
| 6 | LLD state and resources | Elevator, Hotel Booking, ATM | One timed LLD round; focus on guards, rollback, and resource lifecycle |
| 7 | LLD workflows | Food Delivery, Chess | One timed LLD round; add an extension to one design |
| 8 | LLD practice | Ride Sharing, Snake and Ladder | One timed LLD round; review ownership and state transitions |
| 9 | LLD capstone | Splitwise, BookMyShow | One timed LLD round; summarize recurring mistakes |
| 10 | HLD fundamentals | Requirements, estimation, APIs, stateless services, load balancing, caching | Design a URL shortener and rate limiter |
| 11 | HLD data and events | SQL/NoSQL, indexes, replication, partitioning, consistency, queues, retries, idempotency | Design notification and file storage services |
| 12 | HLD reliability and practice | CDN, search, availability, observability, security, disaster recovery | Design a news feed plus one booking or ride matching system |
| 13+ | Interview simulation | Each week: LLD, HLD, Java/OOP, and code review | Alternate timed rounds and targeted remediation |

The roadmap groups 12 LLD systems. The existing handoff notes show several are already completed; mark them as reviewed or timed practice instead of treating the table as a requirement to repeat every problem from scratch. Since you are restarting with SOLID, it is fine to postpone LLD until the SOLID and pattern refresh feels solid.

## 90-minute weekday session

1. 20 minutes: read a focused section of *Head First Design Patterns* or a relevant Java reference.
2. Up to 15 minutes: watch one explanation only when a concept remains unclear.
3. 40 minutes: implement or design from a blank file/page.
4. 15 minutes: explain the result aloud and note one decision, one trade-off, and one open question.

For HLD sessions, replace pattern reading with a focused architecture topic. Attempt the design before watching a walkthrough.

## Weekend session

- Complete one design problem from requirements through a core flow.
- Review one prior mistake and update the decision log or gaps list when useful.
- Every second weekend, use a 45–60 minute timer and score the round with [SESSION_TEMPLATE.md](SESSION_TEMPLATE.md).

## Exit checks

Move on from a phase when its outputs are complete and you can explain the choices without relying on notes. Start interview simulation when you can complete a timed LLD round, cover trade-offs and edge cases, and communicate clearly. Keep revisiting weak areas as they appear.
