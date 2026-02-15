package model.task;

import java.util.ArrayList;
import java.util.List;
import model.user.User;

public class Task {

    private final String taskName;
    private final User owner;
    private final List<StatusUpdate> statusUpdates;
    private TaskStatus taskStatus;
    private Integer taskId;
    private TaskState currentState;

    public Task(String taskName) {
        this.taskName = taskName;
        this.taskStatus = TaskStatus.TODO;
        this.currentState = new TodoState();
        this.owner = null;
        this.taskId = null;
        this.statusUpdates = new ArrayList<>(List.of(new StatusUpdate("(task created)")));
    }

    public Task(String taskName, TaskStatus status) {
        this.taskName = taskName;
        this.taskStatus = status;
        this.currentState = getStateFromStatus(status);
        this.owner = null;
        this.taskId = null;
        this.statusUpdates = new ArrayList<>(List.of(new StatusUpdate("(task created)")));
    }

    public String getTaskName() {
        return this.taskName;
    }

    public TaskStatus getTaskStatus() {
        return this.taskStatus;
    }

    public List<StatusUpdate> getStatusUpdates() {
        return this.statusUpdates;
    }

    public User getOwner() {
        return this.owner;
    }

    public Integer getTaskId() {
        return this.taskId;
    }

    public void addUpdate(String updateMessage, TaskStatus updateStatus) {
        this.statusUpdates.add(new StatusUpdate(updateMessage));
        this.taskStatus = updateStatus;
    }

    public StatusUpdate addUpdate(String text) {
        StatusUpdate update = new StatusUpdate(text);
        statusUpdates.add(update);
        currentState.handleStatusUpdate(this, update);
        return update;
    }

    // Used when loading from DB
    public void addUpdateFromPersistence(StatusUpdate update) {
        statusUpdates.add(update);
    }

    public void setStatus(TaskStatus taskStatus) {
        this.taskStatus = taskStatus;
    }

    public void setTaskState(TaskState state) {
        this.currentState = state;
    }

    private TaskState getStateFromStatus(TaskStatus status) {
        TaskState state = null;

        switch (status) {
            case TODO -> state = new TodoState();
            case IN_PROGRESS -> state = new InProgressState();
            case COMPLETED -> state = new CompletedState();
        }

        return state;
    }

    public void addStatusUpdate(StatusUpdate su) {
        this.addUpdate(su.getUpdateMessage());
    }

    public void setId(int id) {
        this.taskId = id;
    }

    public String toString() {
        return this.getTaskName();
    }

}