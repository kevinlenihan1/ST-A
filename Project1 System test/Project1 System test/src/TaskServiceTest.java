import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class TaskServiceTest {
    private TaskService service;

    @BeforeEach
    public void setUp() {
        service = new TaskService();
    }

    @Test
    public void testAddTask() {
        service.addTask("1", "Task1", "Description1");
        Task task = service.getTask("1");
        assertNotNull(task);
        assertEquals("Task1", task.getName());
    }

    @Test
    public void testAddDuplicateTaskId() {
        service.addTask("1", "Task1", "Description1");
        assertThrows(IllegalArgumentException.class, () -> {
            service.addTask("1", "Task2", "Description2");
        });
    }

    @Test
    public void testDeleteTask() {
        service.addTask("2", "Task2", "Description2");
        service.deleteTask("2");
        assertNull(service.getTask("2"));
    }

    @Test
    public void testDeleteNonexistentTask() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.deleteTask("fakeID");
        });
    }

    @Test
    public void testUpdateName() {
        service.addTask("3", "Task3", "Description3");
        service.updateTaskName("3", "Updated Name");
        assertEquals("Updated Name", service.getTask("3").getName());
    }

    @Test
    public void testUpdateDescription() {
        service.addTask("4", "Task4", "Description4");
        service.updateTaskDescription("4", "Updated Description");
        assertEquals("Updated Description", service.getTask("4").getDescription());
    }

    @Test
    public void testUpdateInvalidTaskId() {
        assertThrows(IllegalArgumentException.class, () -> {
            service.updateTaskName("nonexistent", "NewName");
        });
    }
}
