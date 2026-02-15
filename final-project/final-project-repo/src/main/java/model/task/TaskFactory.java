package model.task;

public class TaskFactory {

    public Task createTodoTask(String description) {
        return new Task(description);
    }

    public Task createTodoTask(String description, TaskStatus status) {
        return new Task(description, status);
    }

}

