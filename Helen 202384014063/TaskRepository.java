// Name: Helen
// Student ID: 202384014063
package solid;

import java.util.List;

/**
 * OCP (Open/Closed Principle) + LSP (Liskov Substitution Principle)
 * ---------------------------------------------------------------
 * TaskRepository is an ABSTRACT base class. Each subclass formats the list
 * in its own way. Client code that works with a TaskRepository does not
 * need to know which subclass it receives, and every subclass can replace
 * the base class without breaking anything.
 */
public abstract class TaskRepository {

    protected final TaskList taskList;

    protected TaskRepository(TaskList taskList) {
        this.taskList = taskList;
    }

    /** Each subclass decides how to present the task list. */
    public abstract String render();

    protected List<Task> tasks() {
        return taskList.getAll();
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
