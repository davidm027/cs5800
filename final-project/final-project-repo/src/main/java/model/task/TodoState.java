package model.task;

public class TodoState implements TaskState {

    @Override
    public void handleStatusUpdate(Task task, StatusUpdate update) {
        task.setTaskState(new InProgressState());
        task.setStatus(TaskStatus.IN_PROGRESS);
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.TODO;
    }

    @Override
    public String toString() {
        return "TODO";
    }
}

