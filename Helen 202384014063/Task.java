// Name: Helen
// Student ID: 202384014063
package solid;

/**
 * SRP (Single Responsibility Principle)
 * ---------------------------------------------------------------
 * This class has ONE job: hold the data of a single task.
 * It does not print, save or validate - other classes do that.
 */
public class Task {

    private final String title;
    private boolean completed;

    public Task(String title) {
        if (title == null || title.trim().isEmpty()) {
            throw new IllegalArgumentException("Task title cannot be empty.");
        }
        this.title = title.trim();
        this.completed = false;
    }

    public String getTitle() {
        return title;
    }

    public boolean isCompleted() {
        return completed;
    }

    public void setCompleted(boolean completed) {
        this.completed = completed;
    }

    @Override
    public String toString() {
        return (completed ? "[x] " : "[ ] ") + title;
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
