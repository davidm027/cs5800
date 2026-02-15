package service;

import db.repositories.StatusUpdateRepository;
import db.repositories.TaskRepository;
import java.sql.SQLException;
import java.util.List;
import model.task.StatusUpdate;
import model.task.Task;

public class TaskService {

    private final TaskRepository taskRepository;
    private final StatusUpdateRepository statusUpdateRepository;

    public TaskService(TaskRepository taskRepository,
        StatusUpdateRepository statusUpdateRepository) {
        this.taskRepository = taskRepository;
        this.statusUpdateRepository = statusUpdateRepository;
    }

    public int saveNewTask(int projectId, Task task) {
        try {
            return taskRepository.insertForProject(projectId, task);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert task", e);
        }
    }

    public void updateTaskStatus(int taskId, Task task) {
        try {
            taskRepository.updateStatus(taskId, task);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to update task status", e);
        }
    }

    public void saveStatusUpdate(Task task, StatusUpdate update) {
        try {
            statusUpdateRepository.insertForTask(task, update);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert status update", e);
        }
    }

    public List<Task> loadTasksForProject(int projectId) {
        try {
            return taskRepository.findByProjectId(projectId);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load tasks for project", e);
        }
    }
}
