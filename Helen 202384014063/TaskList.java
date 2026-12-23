// Name: Helen
// Student ID: 202384014063
package solid;

import java.util.ArrayList;
import java.util.List;

/**
 * SRP + DIP + OCP
 * ---------------------------------------------------------------
 * SRP  : this class only manages the collection of tasks (add / complete / remove).
 * DIP  : it receives a TaskStorage through the constructor, so it depends on
 *        the interface, not on a concrete class.
 * OCP  : new features (sorting, filtering) can be added without editing the
 *        existing add / complete / remove methods.
 */
public class TaskList {

    private final List<Task> tasks = new ArrayList<>();
    private final TaskStorage storage;

    public TaskList(TaskStorage storage) {
        this.storage = storage;
        this.tasks.addAll(storage.load());
    }

    public void add(String title) {
        tasks.add(new Task(title));
        storage.save(tasks);
    }

    /** Returns true when the task was found, false otherwise. */
    public boolean complete(int index) {
        Task task = get(index);
        if (task == null) {
            return false;
        }
        task.setCompleted(true);
        storage.save(tasks);
        return true;
    }

    /** Returns true when the task was found and removed. */
    public boolean remove(int index) {
        Task task = get(index);
        if (task == null) {
            return false;
        }
        tasks.remove(task);
        storage.save(tasks);
        return true;
    }

    /** Guard method: returns null instead of throwing on a bad index. */
    private Task get(int index) {
        if (index < 0 || index >= tasks.size()) {
            return null;
        }
        return tasks.get(index);
    }

    public List<Task> getAll() {
        return new ArrayList<>(tasks);
    }

    public int size() {
        return tasks.size();
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
