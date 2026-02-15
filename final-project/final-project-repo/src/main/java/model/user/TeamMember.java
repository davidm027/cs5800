package model.user;

import java.util.ArrayList;
import java.util.List;
import model.project.Project;
import model.task.Task;

public class TeamMember implements User {

    private final String firstName;
    private final String lastName;
    private final List<Task> currentTasks;
    private Integer id;
    private Project currentProject;

    public TeamMember(String firstName, String lastName) {
        this.id = null;
        this.firstName = firstName;
        this.lastName = lastName;
        this.currentProject = null;
        this.currentTasks = new ArrayList<>();
    }

    public String getFirstName() {
        return this.firstName;
    }

    public String getLastName() {
        return this.lastName;
    }

    public int getId() {
        return this.id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public List<Task> getCurrentTasks() {
        return this.currentTasks;
    }

    public Project getCurrentProject() {
        return this.currentProject;
    }

    @Override
    public void setProject(Project project) {
        this.currentProject = project;
    }

    @Override
    public String toString() {
        return this.getFirstName() + " " + this.getLastName();
    }

}
