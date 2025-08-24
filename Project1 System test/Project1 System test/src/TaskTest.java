import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskTest {

    @Test
    public void testValidTaskCreation() {
        Task task = new Task("123", "Test Task", "This is a test task.");
        assertEquals("123", task.getTaskId());
        assertEquals("Test Task", task.getName());
        assertEquals("This is a test task.", task.getDescription());
    }

    @Test
    public void testInvalidTaskId() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task(null, "Task", "Description");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("12345678901", "Task", "Description");
        });
    }

    @Test
    public void testInvalidName() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", null, "Description");
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "This name is way too long for a task name", "Description");
        });
    }

    @Test
    public void testInvalidDescription() {
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Task", null);
        });
        assertThrows(IllegalArgumentException.class, () -> {
            new Task("123", "Task", "This description is way too long and should not be allowed since it exceeds the 50 character limit.");
        });
    }

    @Test
    public void testSetters() {
        Task task = new Task("123", "Name", "Description");
        task.setName("New Name");
        assertEquals("New Name", task.getName());

        task.setDescription("New Description");
        assertEquals("New Description", task.getDescription());
    }
}
