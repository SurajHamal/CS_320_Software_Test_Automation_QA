package taskservice;

import org.junit.Test;
import static org.junit.Assert.*;

public class TaskTest {

    // Test successful creation of a Task object
    @Test
    public void testTaskCreationSuccess() {
        // Create a task with valid inputs
        Task task = new Task("001", "Groceries", "Buy milk and bread");
        // Verify each field matches what was passed in
        assertEquals("001", task.getTaskId());
        assertEquals("Groceries", task.getName());
        assertEquals("Buy milk and bread", task.getDescription());
    }

    // Test task ID longer than 10 characters should throw exception
    @Test(expected = IllegalArgumentException.class)
    public void testTaskIdTooLong() {
        new Task("12345678901", "Workout", "Go to the gym");
    }

    // Test name longer than 20 characters should throw exception
    @Test(expected = IllegalArgumentException.class)
    public void testNameTooLong() {
        new Task("002", "ThisTaskNameIsWayTooLongForValidation", "Do chores");
    }

    // Test description longer than 50 characters should throw exception
    @Test(expected = IllegalArgumentException.class)
    public void testDescriptionTooLong() {
        new Task("003", "Laundry",
                "This description is intentionally written to exceed the fifty character limit so it should fail.");
    }

    // Test updating task name successfully
    @Test
    public void testUpdateNameSuccess() {
        Task task = new Task("004", "Study", "Review notes");
        task.setName("Project"); // Update the name
        assertEquals("Project", task.getName()); // Verify update
    }

    // Test updating task description successfully
    @Test
    public void testUpdateDescriptionSuccess() {
        Task task = new Task("005", "Cleaning", "Vacuum the floor");
        task.setDescription("Mop the kitchen"); // Update description
        assertEquals("Mop the kitchen", task.getDescription()); // Verify update
    }
}