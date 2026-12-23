// Name: Helen
// Student ID: 202384014063
package solid;

import java.util.List;

/**
 * DIP (Dependency Inversion Principle) + ISP (Interface Segregation Principle)
 * ---------------------------------------------------------------
 * Business logic depends on this small interface, NOT on a concrete
 * storage class. The interface exposes only the operations the business
 * logic actually needs - nothing more.
 */
public interface TaskStorage {

    void save(List<Task> tasks);

    List<Task> load();
}

// AI declaration: Part of this code was generated with the assistance of DeepSeek AI.
