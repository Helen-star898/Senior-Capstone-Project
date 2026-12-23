// Name: Helen
// Student ID: 202384014063
package demos;

import java.util.ArrayList;
import java.util.List;

/**
 * SINGLETON PATTERN
 * ---------------------------------------------------------------
 * A to-do app needs exactly ONE task store. Every part of the app
 * (boot screen, search bar, statistics panel) must read and write
 * the SAME list of tasks, so the store is implemented as a singleton.
 *
 * Implementation: "Initialization-on-demand holder idiom"
 *   - Lazy: the instance is created only when getInstance() is first called.
 *   - Thread-safe: the JVM guarantees the Holder class is initialized once.
 *   - Simple: no double-checked locking needed.
 */
public final class TodoStore {

    /** Private constructor: nobody can call "new TodoStore()". */
    private TodoStore() {
    }

    /**
     * Holds the single instance. A static inner class is not loaded
     * until it is first referenced, which gives lazy initialization.
     */
    private static final class Holder {
        private static final TodoStore INSTANCE = new TodoStore();
    }

    /** Global access point: always returns the same object. */
    public static TodoStore getInstance() {
        return Holder.INSTANCE;
    }

    // ---- The actual application state (one list shared by everyone) ----
    private final List<String> tasks = new ArrayList<>();

    public void addTask(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        tasks.add(title.trim());
    }

    public boolean removeTask(String title) {
        return tasks.remove(title);
    }

    public List<String> getTasks() {
        return new ArrayList<>(tasks);
    }

    public int count() {
        return tasks.size();
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
