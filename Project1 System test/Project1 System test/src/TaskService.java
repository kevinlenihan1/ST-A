import java.util.HashMap;
import java.util.Map;

public class TaskService {
    private Map<String, Task> taskMap = new HashMap<>();

    public void addTask(String taskId, String name, String description) {
        if (taskMap.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID already exists");
        }
        Task task = new Task(taskId, name, description);
        taskMap.put(taskId, task);
    }

    public void deleteTask(String taskId) {
        if (!taskMap.containsKey(taskId)) {
            throw new IllegalArgumentException("Task ID not found");
        }
        taskMap.remove(taskId);
    }

    public void updateTaskName(String taskId, String newName) {
        Task task = taskMap.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found");
        }
        task.setName(newName);
    }

    public void updateTaskDescription(String taskId, String newDescription) {
        Task task = taskMap.get(taskId);
        if (task == null) {
            throw new IllegalArgumentException("Task ID not found");
        }
        task.setDescription(newDescription);
    }

    public Task getTask(String taskId) {
        return taskMap.get(taskId);
    }
}
