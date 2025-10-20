package taskservice;

import java.util.HashMap;
import java.util.Map;

public class TaskService {
    // Data structure to store tasks in memory
    // Using a HashMap because we can look up tasks quickly by ID
    private final Map<String, Task> tasks = new HashMap<>();

    // Add a task if the ID does not already exist
    public boolean addTask(Task task) {
        if (tasks.containsKey(task.getTaskId())) {
            // If ID already exists, reject
            throw new IllegalArgumentException("Duplicate task ID");
        }
        tasks.put(task.getTaskId(), task); // Store the task in the map
        return true;
    }

    // Delete a task by ID
    public boolean deleteTask(String taskId) {
        // remove() returns the object removed, or null if not found
        return tasks.remove(taskId) != null;
    }

    // Update task name if task exists
    public boolean updateTaskName(String taskId, String newName) {
        Task task = tasks.get(taskId); // Get the task by ID
        if (task != null) {
            task.setName(newName); // Call Task's setter for validation
            return true;
        }
        return false; // Task not found
    }

    // Update task description if task exists
    public boolean updateTaskDescription(String taskId, String newDescription) {
        Task task = tasks.get(taskId); // Get the task by ID
        if (task != null) {
            task.setDescription(newDescription); // Call Task's setter for validation
            return true;
        }
        return false; // Task not found
    }

    // Helper method to get a task by ID (used in tests)
    public Task getTask(String taskId) {
        return tasks.get(taskId);
    }
}
