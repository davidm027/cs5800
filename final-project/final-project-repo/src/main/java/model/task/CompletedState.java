package model.task;

public class CompletedState implements TaskState {

    @Override
    public void handleStatusUpdate(Task task, StatusUpdate update) {
        // no need to change the status of a completed task
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.COMPLETED;
    }

    @Override
    public String toString() {
        return "COMPLETED";
    }
}

