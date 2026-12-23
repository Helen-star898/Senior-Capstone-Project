// Name: Helen
// Student ID: 202384014063
package demos;

/**
 * Demo runner for the Singleton pattern.
 *
 * Run with:  java -cp out demos.Main
 */
public class Main {

    public static void main(String[] args) {

        // Two different parts of the app asking for the store...
        TodoStore storeA = TodoStore.getInstance();
        TodoStore storeB = TodoStore.getInstance();

        System.out.println("Are both references the same object? "
                + (storeA == storeB));   // true

        // ...but it is ONE store under the hood.
        storeA.addTask("Buy milk");
        storeB.addTask("Finish report");
        storeA.addTask("Call the bank");

        System.out.println();
        System.out.println("Tasks seen from A: " + storeA.getTasks());
        System.out.println("Tasks seen from B: " + storeB.getTasks());
        System.out.println("Count: " + storeB.count());

        storeA.removeTask("Buy milk");
        System.out.println();
        System.out.println("After A removes 'Buy milk', B sees: " + storeB.getTasks());

        // Show why the constructor is private: this would not compile.
        // TodoStore x = new TodoStore();
        System.out.println();
        System.out.println("(new TodoStore() is not allowed - constructor is private.)");
    }
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
