package model.user;

import model.project.Project;
import model.task.StatusUpdate;
import model.task.Task;

public interface StatusObserver {
    void onStatusUpdate(Project project, Task task, StatusUpdate update);
}
