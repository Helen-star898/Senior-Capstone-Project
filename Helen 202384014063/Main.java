// Name: Helen
// Student ID: 202384014063
package solid;

/**
 * Demo runner: shows the SOLID principles in action.
 *
 * Run with:  java -cp out solid.Main
 */
public class Main {

    public static void main(String[] args) {

        // DIP in action: Main decides which storage to use.
        TaskList taskList = new TaskList(new MemoryTaskStorage());

        taskList.add("Read the SOLID notes");
        taskList.add("Write the demo code");
        taskList.add("Upload to GitHub");

        System.out.println("--- Plain view ---");
        print(new PlainTaskRepository(taskList));

        System.out.println();
        System.out.println("--- Countdown view ---");
        print(new CountdownTaskRepository(taskList));

        taskList.complete(0);
        System.out.println();
        System.out.println("After completing task #1:");
        print(new CountdownTaskRepository(taskList));

        taskList.remove(2);
        System.out.println();
        System.out.println("After removing task #3:");
        print(new PlainTaskRepository(taskList));

        System.out.println();
        System.out.println("Edge cases:");
        System.out.println("  complete(99) -> " + taskList.complete(99));
        System.out.println("  remove(-1)  -> " + taskList.remove(-1));
        try {
            taskList.add("   ");
        } catch (IllegalArgumentException e) {
            System.out.println("  add(blank)  -> rejected: " + e.getMessage());
        }
    }

    /**
     * LSP in action: any TaskRepository works here.
     * The method never checks which subclass it received.
     */
    private static void print(TaskRepository repository) {
        System.out.println(repository.render());
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
