package model.user;

import java.util.List;
import model.project.Project;
import model.task.StatusUpdate;
import model.task.Task;

public interface User extends StatusObserver {

    String toString();

    String getFirstName();

    String getLastName();

    int getId();

    List<Task> getCurrentTasks();

    Project getCurrentProject();

    void setProject(Project project);

    default String getFullName() {
        return getFirstName() + " " + getLastName();
    }

    @Override
    default void onStatusUpdate(Project project, Task task, StatusUpdate update) {
        System.out.printf(
            "[Notification for %s] Project: %s | Task: %s | Update: %s%n",
            getFullName(),
            project.getName(),
            task.getTaskName(),
            update.getUpdateMessage()
        );
    }
}

