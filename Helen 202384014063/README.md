# SOLID Principles Demo (Java)

A small Java console program that shows how the five SOLID design principles
are applied to a simple to-do list.

**Student:** Helen (202384014063)

## Quick Start

Requires Java 17 or newer.

```bash
javac -d out src/solid/*.java
java -cp out solid.Main
```

On Windows you can also double-click `run.bat`.

**Expected output**

```
--- Plain view ---
1. [ ] Read the SOLID notes
2. [ ] Write the demo code
3. [ ] Upload to GitHub

--- Countdown view ---
=== To-Do (3 open) ===
  [ ] Read the SOLID notes
  [ ] Write the demo code
  [ ] Upload to GitHub

After completing task #1:
=== To-Do (2 open) ===
  [x] Read the SOLID notes
  [ ] Write the demo code
  [ ] Upload to GitHub

After removing task #3:
1. [x] Read the SOLID notes
2. [ ] Write the demo code

Edge cases:
  complete(99) -> false
  remove(-1)  -> false
  add(blank)  -> rejected: Task title cannot be empty.
```

## Project Structure

```
src/solid/
├── Task.java                     # Data of one task
├── TaskStorage.java              # Interface for saving / loading
├── MemoryTaskStorage.java        # Concrete storage (in memory)
├── TaskList.java                 # Business logic: add / complete / remove
├── TaskRepository.java           # Abstract base for rendering
├── PlainTaskRepository.java      # Numbered plain list
├── CountdownTaskRepository.java  # List with a remaining-count header
└── Main.java                     # Demo entry point
```

## The Five SOLID Principles

### S - Single Responsibility Principle

*One class, one reason to change.*

| Class | Its single job |
| ----- | -------------- |
| `Task` | Hold the data of one task (title + completed flag) |
| `TaskList` | Manage the collection: add / complete / remove |
| `TaskRepository` | Decide how the task list is displayed |
| `TaskStorage` | Save and load the list |

`Task` never prints anything; `TaskRepository` never changes the list.

**Where to look:** `Task.java` (data only), `TaskList.java` (logic only).

### O - Open/Closed Principle

*Open for extension, closed for modification.*

`TaskRepository` is abstract. To add a new display style we write a new subclass
and leave the existing classes untouched.

`CountdownTaskRepository` was added **without editing** `TaskRepository`,
`PlainTaskRepository` or `TaskList`. That is the principle in action.

**Where to look:** `TaskRepository.java`, `CountdownTaskRepository.java`.

### L - Liskov Substitution Principle

*Every subclass must be usable wherever the base class is expected.*

`Main.print(TaskRepository repository)` accepts any repository and never checks
which subclass it got:

```java
print(new PlainTaskRepository(taskList));
print(new CountdownTaskRepository(taskList));
```

Both calls work with identical client code.

**Where to look:** the `print` method in `Main.java`.

### I - Interface Segregation Principle

*Clients should not be forced to depend on methods they do not use.*

`TaskStorage` exposes exactly two methods (`save`, `load`) - nothing about
rendering, sorting or printing. Nothing else is bolted onto the interface.

**Where to look:** `TaskStorage.java`.

### D - Dependency Inversion Principle

*Depend on abstractions, not on concrete classes.*

`TaskList` stores a `TaskStorage` reference, not a `MemoryTaskStorage`:

```java
public TaskList(TaskStorage storage) { ... }
```

`Main` decides which implementation to inject:

```java
TaskList taskList = new TaskList(new MemoryTaskStorage());
```

To switch to file storage later, we only add a new class that implements
`TaskStorage` - `TaskList` does not change.

**Where to look:** `TaskList.java` constructor, `Main.java` first line.

## Summary

| Principle | File(s) |
| --------- | ------- |
| SRP | `Task.java`, `TaskList.java` |
| OCP | `TaskRepository.java`, `CountdownTaskRepository.java` |
| LSP | `Main.java` (`print` method) |
| ISP | `TaskStorage.java` |
| DIP | `TaskList.java` constructor, `Main.java` |

## Known Limitations

This is a teaching demo, not a production application:

- Storage is in memory only, so data is lost when the program exits.
- There is no user interface beyond the console.
- Error handling is intentionally simple (bad indexes return `false`).
