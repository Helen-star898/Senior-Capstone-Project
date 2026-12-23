// Name: Helen
// Student ID: 202384014063
package solid;

/**
 * LSP: a subclass that can stand in for TaskRepository anywhere.
 * Prints a numbered plain-text list.
 */
public class PlainTaskRepository extends TaskRepository {

    public PlainTaskRepository(TaskList taskList) {
        super(taskList);
    }

    @Override
    public String render() {
        if (tasks().isEmpty()) {
            return "No tasks yet.";
        }
        StringBuilder sb = new StringBuilder();
        int i = 1;
        for (Task task : tasks()) {
            sb.append(i++).append(". ").append(task).append('\n');
        }
        return sb.toString().trim();
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
