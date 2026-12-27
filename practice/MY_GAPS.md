# My Knowledge Gaps - Things to Study Later

## Java Fundamentals

- [ ] **Only one public class per Java file** — the public class name must match the filename. Other classes can be in the same file but should be package-private. Missed in the OCP exercise by writing `public class Invoice` in `Main.java`.
- [ ] **Top-level class indentation** — top-level classes start at column 0; they are not inner or nested classes. Missed in the OCP exercise when classes had inconsistent leading spaces.
- [ ] **Semicolons after `}`** — closing braces for methods and classes do not need semicolons; semicolons are used after single-line statements. Missed in the OCP exercise by adding `;` after method bodies.

## OOP / Design Concepts

- [ ] **Use abstraction in client code** — with Strategy, client code such as `main` should depend on the abstraction, not call a concrete class like `winterDiscount` directly. Missed in the OCP exercise.
- [ ] **`List` is an interface** — use `new LinkedList<>()` or `new ArrayList<>()`; do not use `new List<>()`. Missed in the LSP exercise.
- [ ] **List access syntax versus array access syntax** — arrays use `arr[i]` and `arr.length`; lists use `list.get(i)` and `list.size()`. Missed in the LSP exercise by using `l[i]` instead of `l.get(i)`.
- [ ] **Enhanced for-loop for collections** — prefer `for (Shape s : list)` over an index-based loop for readability. Missed in the LSP exercise.
- [ ] **Java naming conventions** — class and interface names start with uppercase, such as `Shape`, not `shape`. Missed in the LSP exercise.
- [ ] **Inner classes versus top-level classes** — unless intentionally nested, classes should be top-level and outside `public class Main`. Missed in the OCP and LSP exercises.

## Patterns / Concepts to Revisit After Practice

- [ ] **Multithreading** — the current Singleton implementation is not thread-safe. Study `synchronized`, `volatile`, and double-checked locking after completing the LLD problems.
- [ ] **Factory and Builder combination** — Factory abstracts the type while Builder allows customization. When both are needed, pass the Builder to the Factory or accept the type and build internally. Explored in the Template Method exercise with tea, coffee, and milk.
- [ ] **Class Adapter versus Object Adapter** — Class Adapter uses inheritance (`extends`); Object Adapter uses composition. In Java, prefer Object Adapter because Java does not support multiple inheritance. Explored in the Adapter exercise.
- [ ] **Interface versus abstract class** — an interface is a pure contract with no state and supports multiple implementations; an abstract class can have state and concrete methods but only one inheritance chain. Use an abstract class for shared implementation, such as Template Method. Initially defined `Drink` as an interface in the Template Method exercise.
- [ ] **`this` inside a class** — `this` refers to the current object instance. Passing `this` to another class enables two-way communication, such as a State pattern machine passing itself to a state so the state can call `machine.setState()`.
- [ ] **`final` fields for immutability** — declare fields `private final` when using Builder so the object cannot be modified after `build()` is called. Demonstrated in the Builder pattern.

## Interview Weak Areas to Practice

- [ ] **LLD problems end to end** — can identify patterns but needs practice combining them in a full system design such as Parking Lot, Library, and Elevator.
- [ ] **Choosing patterns** — understands and can implement patterns, but needs more practice deciding which pattern fits a problem statement from scratch.

## Gaps Found During Hotel Booking and LRU Cache

- [ ] **Who owns state transitions** — `Room` should never call `setRoomStatus()` on itself. The orchestrator, `HotelManagement`, owns all state changes. The same principle applies to `BookCopy`: it should not trigger notifications. Rule: the managing class controls state; the entity exposes getters and setters only. Initially reverted `cleanRoom()` to set its own status.
- [ ] **Method naming convention** — Java methods start with lowercase: `checkOut`, not `CheckOut`. Initially wrote `CheckOut()` in `HotelManagement`.
- [ ] **`put()` on an existing key** — always check whether the key already exists before inserting. In an LRU cache, `put(key, newValue)` on an existing key updates in place and moves it to the front instead of creating a duplicate node.
- [ ] **Pointer update order in linked-list operations** — in `addToFront()`, update the old first node's `prev` before updating `dummyHead.next`; otherwise the node loses the reference. Order: old previous = node, node next = old, node previous = head, head next = node.
- [ ] **Java syntax versus C++ for linked lists** — the logic is identical, but syntax differs: C++ uses `node->prev->next`; Java uses `node.prev.next`.

## Gaps Found During Elevator System and ATM System

- [ ] **`List.remove(int)` versus `List.remove(Object)`** — `list.remove(x)` where `x` is an `int` removes by index. To remove by value, use `list.remove(Integer.valueOf(x))`. Missed in `ATM CashDispenser`, causing the wrong note to be removed.
- [ ] **Builder pattern scope** — Builder is for truly immutable objects with many fields set at construction, not objects that change state over time such as an `Order` in Food Delivery. A `Card` in ATM is a correct Builder use because all fields are final and never change.
- [ ] **Using `TreeMap` with `Collections.reverseOrder()`** — use `new TreeMap<>(Collections.reverseOrder())` when the largest key should come first, such as dispensing larger cash denominations first.
- [ ] **Rollback pattern** — when an operation has multiple steps that can fail, restore the original state if a later step fails. Applied to `ATM.withdraw()`: if the dispenser fails, add the balance back.
- [ ] **State guards in orchestrator methods** — every orchestrator method should validate the current state before proceeding. Check `order.getStatus()`, return early with an accurate message, and prevent invalid transitions.
- [ ] **Observer registration timing matters** — adding an observer before or after `setStatus()` determines whether it receives that notification. A customer added after `PLACED` should not be notified for `PLACED`; this is intentional.
- [ ] **Who owns state transitions, reinforced** — `SwiggyApp` owns all `setStatus()` calls. Observers only implement `update()` and react; they never call `setStatus()`. This rule recurs in every LLD problem: the orchestrator controls state.
- [ ] **Freeing resources after completion** — after `deliverOrder()`, the rider should be added back to the available rider pool. Resource lifecycle management is important and was initially missed in the Food Delivery App.

## Gaps Found During Code Reviews (Behavioral)

- [ ] **Read code before reviewing** — always reread the exact file lines before commenting. Reviewing from memory caused incorrect corrections during Food Delivery reviews.
- [ ] **Error messages should reflect actual state** — an error such as `Order cannot be assigned since not confirmed` is wrong when the status is actually `RIDER_ASSIGNED`. Print `order.getStatus()` in error messages so they remain accurate regardless of which state guard failed.
