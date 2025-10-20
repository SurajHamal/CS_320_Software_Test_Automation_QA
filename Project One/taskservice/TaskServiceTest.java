package taskservice;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*; 

public class TaskServiceTest {
    private TaskService service; // Instance of TaskService for testing

    // Runs before each test to set up a fresh TaskService
    @Before
    public void setUp() {
        service = new TaskService();
    }

    // Test adding a new task successfully
    @Test
    public void testAddTaskSuccess() {
        Task task = new Task("101", "Shopping", "Order new shoes online");
        assertTrue(service.addTask(task)); // Task should be added
        assertEquals(task, service.getTask("101")); // Verify task is stored
    }

    // Test adding a duplicate task with same ID should fail
    @Test(expected = IllegalArgumentException.class)
    public void testAddDuplicateTask() {
        Task task1 = new Task("102", "Workout", "Run 5 kilometers");
        Task task2 = new Task("102", "Reading", "Finish history book");
        service.addTask(task1);
        service.addTask(task2); // Should throw exception
    }

    // Test deleting an existing task successfully
    @Test
    public void testDeleteTaskSuccess() {
        Task task = new Task("103", "Cooking", "Make pasta for dinner");
        service.addTask(task);
        assertTrue(service.deleteTask("103")); // Task should be deleted
        assertNull(service.getTask("103")); // Verify it's gone
    }

    // Test updating task name successfully
    @Test
    public void testUpdateTaskNameSuccess() {
        Task task = new Task("104", "Study", "Read lecture slides");
        service.addTask(task);
        assertTrue(service.updateTaskName("104", "Review")); // Update name
        assertEquals("Review", service.getTask("104").getName()); // Verify update
    }

    // Test updating task description successfully
    @Test
    public void testUpdateTaskDescriptionSuccess() {
        Task task = new Task("105", "Travel", "Book flight tickets");
        service.addTask(task);
        assertTrue(service.updateTaskDescription("105", "Reserve hotel room")); // Update description
        assertEquals("Reserve hotel room", service.getTask("105").getDescription()); // Verify update
    }
}
