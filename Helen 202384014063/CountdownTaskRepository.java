// Name: Helen
// Student ID: 202384014063
package solid;

/**
 * LSP + OCP: a second implementation of TaskRepository.
 * It was added WITHOUT touching TaskRepository, PlainTaskRepository or
 * TaskList - that is exactly what "open for extension, closed for
 * modification" means.
 */
public class CountdownTaskRepository extends TaskRepository {

    public CountdownTaskRepository(TaskList taskList) {
        super(taskList);
    }

    @Override
    public String render() {
        if (tasks().isEmpty()) {
            return "Nothing left to do.";
        }
        StringBuilder sb = new StringBuilder();
        int remaining = 0;
        for (Task task : tasks()) {
            if (!task.isCompleted()) {
                remaining++;
            }
        }
        sb.append("=== To-Do (").append(remaining).append(" open) ===\n");
        for (Task task : tasks()) {
            sb.append("  ").append(task).append('\n');
        }
        return sb.toString().trim();
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
