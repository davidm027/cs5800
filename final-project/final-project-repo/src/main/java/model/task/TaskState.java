package model.task;

public interface TaskState {

    void handleStatusUpdate(Task task, StatusUpdate update);

    TaskStatus getStatus();
}

