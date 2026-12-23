// Name: Helen
// Student ID: 202384014063
package solid;

import java.util.ArrayList;
import java.util.List;

/**
 * DIP: one concrete implementation of TaskStorage.
 * Swapping this for a FileTaskStorage needs NO change in TaskList.
 */
public class MemoryTaskStorage implements TaskStorage {

    private List<Task> tasks = new ArrayList<>();

    @Override
    public void save(List<Task> tasks) {
        // Copy the list so later changes in TaskList do not leak into storage
        this.tasks = new ArrayList<>(tasks);
    }

    @Override
    public List<Task> load() {
        return new ArrayList<>(tasks);
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
