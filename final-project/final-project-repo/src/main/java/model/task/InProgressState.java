package model.task;

public class InProgressState implements TaskState {

    @Override
    public void handleStatusUpdate(Task task, StatusUpdate update) {
        String desc = update.getUpdateMessage().toLowerCase();
        if (desc.contains("done") || desc.contains("complete") || desc.contains("finished")) {
            task.setTaskState(new CompletedState());
            task.setStatus(TaskStatus.COMPLETED);
        }
    }

    @Override
    public TaskStatus getStatus() {
        return TaskStatus.IN_PROGRESS;
    }

    @Override
    public String toString() {
        return "IN_PROGRESS";
    }
}

