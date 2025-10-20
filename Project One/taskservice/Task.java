package taskservice;

public class Task {
    // Fields (variables inside the object)
    private final String taskId;   // Unique task ID, not updatable once set
    private String name;           // Task name (updatable)
    private String description;    // Task description (updatable)

    // Constructor (called when creating a Task object)
    public Task(String taskId, String name, String description) {
        // Validate taskId: must not be null and max length 10
        if (taskId == null || taskId.length() > 10) {
            throw new IllegalArgumentException("Invalid task ID");
        }
        // Validate name: must not be null and max length 20
        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Invalid task name");
        }
        // Validate description: must not be null and max length 50
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid task description");
        }

        // Assign values if all checks passed
        this.taskId = taskId;
        this.name = name;
        this.description = description;
    }

    // Getters (read-only access to fields)
    public String getTaskId() { return taskId; }         // taskId cannot change
    public String getName() { return name; }             // return name
    public String getDescription() { return description; } // return description

    // Setters (update methods for fields that can change)

    public void setName(String name) {
        // Validate before updating
        if (name == null || name.length() > 20) {
            throw new IllegalArgumentException("Invalid task name");
        }
        this.name = name; // Update name
    }

    public void setDescription(String description) {
        // Validate before updating
        if (description == null || description.length() > 50) {
            throw new IllegalArgumentException("Invalid task description");
        }
        this.description = description; // Update description
    }
}
