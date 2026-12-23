# Singleton Pattern — My Own P.O.C (Java)

**Student:** Helen (202384014063)

A proof-of-concept implementation of the **Singleton** design pattern, written
in the context of my Capstone project (a lightweight to-do list).

I studied the Singleton example from
[iluwatar/java-design-patterns · singleton](https://github.com/iluwatar/java-design-patterns/tree/master/singleton)
and adapted the idea to my own scenario.

## Pattern

**Singleton** ensures that a class has **only one instance** and provides a
global point of access to it.

**Where it fits my project:** a to-do app needs exactly **one task store**.
The boot screen, the task list and the statistics panel all read and write the
same list, so the store is implemented as a singleton.

## My Implementation

| File | Role |
| ---- | ---- |
| `src/demos/TodoStore.java` | The singleton — private constructor + `getInstance()` |
| `src/demos/Main.java` | Demo proving there is only one instance |

### Technique used: Initialization-on-demand holder

```java
public final class TodoStore {

    private TodoStore() { }                  // nobody can call new

    private static final class Holder {      // loaded only on first use
        private static final TodoStore INSTANCE = new TodoStore();
    }

    public static TodoStore getInstance() {  // global access point
        return Holder.INSTANCE;
    }
}
```

Why this version:

- **Lazy**: the instance is created only when `getInstance()` is first called.
- **Thread-safe**: the JVM guarantees the inner class is initialized exactly once.
- **Simple**: no double-checked locking, no `synchronized` keyword.

## How to Run

Requires Java 17 or newer.

```bash
javac -d out src/demos/*.java
java -cp out demos.Main
```

On Windows you can also double-click `run.bat`.

### Expected output

```
Are both references the same object? true

Tasks seen from A: [Buy milk, Finish report, Call the bank]
Tasks seen from B: [Buy milk, Finish report, Call the bank]
Count: 3

After A removes 'Buy milk', B sees: [Finish report, Call the bank]

(new TodoStore() is not allowed - constructor is private.)
```

## What the demo shows

1. `TodoStore.getInstance()` called twice returns **the same object**
   (`storeA == storeB` is `true`).
2. Adding a task through `storeA` is **immediately visible** through `storeB`.
3. Removing a task through `storeA` is **immediately reflected** in `storeB`.
4. The constructor is private, so `new TodoStore()` cannot be written.

## Comparison with the reference example

| Reference (`IvoryTower`) | My version (`TodoStore`) |
| ------------------------ | ------------------------ |
| Eager initialization (`private static final INSTANCE = new IvoryTower();`) | Lazy holder idiom |
| No fields or behaviour — pure pattern demo | Holds a real task list with add / remove / count |
| Uses reflection guard in constructor | Keeps the constructor minimal (my version is `final` and simple) |

## When to use Singleton (notes from the reference repo)

- There must be exactly one instance, accessible from a well-known point.
- Examples in real libraries: `Runtime.getRuntime()`, logging classes,
  configuration holders, connection pools.

## Trade-offs

- Harder to test, because the instance is global state.
- Needs careful handling in concurrent code (the holder idiom handles this).
