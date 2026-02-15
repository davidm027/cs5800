package model.project;

import java.util.ArrayList;
import java.util.List;
import model.task.StatusUpdate;
import model.task.Task;
import model.task.TaskFactory;
import model.task.TaskStatus;
import model.user.ProjectLead;
import model.user.TeamMember;
import model.user.User;

// mediator
public class Project {

    private final String name;
    private final List<User> members;
    private final List<Task> tasks;
    private final TaskFactory taskFactory;
    private ProjectLead lead;
    private Integer projectId;

    public Project(String name, ProjectLead lead) {
        this.name = name;
        this.lead = lead;
        this.members = new ArrayList<>();
        this.tasks = new ArrayList<>();
        this.taskFactory = new TaskFactory();
        this.projectId = null;
        addUserInternal(lead);
    }

    public ProjectLead getProjectLead() {
        return this.lead;
    }

    public List<Task> getTasks() {
        return this.tasks;
    }

    public List<User> getMembers() {
        return this.members;
    }

    public int getProjectId() {
        return this.projectId;
    }

    public void setProjectId(int id) {
        this.projectId = id;
    }

    public String getName() {
        return this.name;
    }

    public void addUser(User user) {
        if (this.members.contains(user)) {
            throw new IllegalArgumentException("This user is already part of the project.");
        }
        this.members.add(user);
        user.setProject(this);
    }

    public void addTask(Task task) {
        if (this.tasks.contains(task)) {
            throw new IllegalArgumentException(
                "Task '" + task.getTaskName() + "' is already part of the " +
                    "project.");
        }
        this.tasks.add(task);
    }

    public ProjectLead getLead() {
        return lead;
    }

    public void setLead(TeamMember user) {
        this.lead = new ProjectLead(user);
    }

    public List<User> getUsers() {
        return this.members;
    }

    private void addUserInternal(User newUser) {
        if (!this.members.contains(newUser)) {
            this.members.add(newUser);
        }
    }

    private void addTaskInternal(Task task) {
        if (!this.tasks.contains(task)) {
            this.tasks.add(task);
        }
    }

    public void addUser(User user, User newUser) {
        if (!isLead(user)) {
            throw new IllegalArgumentException("Only the project lead may add users.");
        }
        if (this.members.contains(newUser)) {
            throw new IllegalArgumentException(
                "User '" + newUser.getFullName() + "' is already part of the project.");
        }
        newUser.setProject(this);
        addUserInternal(newUser);
    }

    public void removeUser(User user, User userToRemove) {
        if (!isLead(user)) {
            throw new IllegalArgumentException("Only the project lead may remove users.");
        }
        if (!this.members.contains(user)) {
            throw new IllegalArgumentException("This user is does not exist.");
        }
        this.members.remove(userToRemove);
        userToRemove.setProject(null);
    }

    public void setLead(User user, ProjectLead newLead) {
        if (!isLead(user)) {
            throw new IllegalArgumentException("Only the current lead may change the lead.");
        }
        this.lead = newLead;
        addUserInternal(newLead);
    }

    private boolean isLead(User actor) {
        return actor == lead;
    }

    public Task createTask(User user, String description) {
        if (!isLead(user)) {
            throw new IllegalArgumentException("Only the project lead may create tasks.");
        }
        Task task = taskFactory.createTodoTask(description);
        addTaskInternal(task);
        return task;
    }

    public Task createTask(User user, String description, TaskStatus status) {
        if (!isLead(user)) {
            throw new IllegalArgumentException("Only the project lead may create tasks.");
        }
        Task task = taskFactory.createTodoTask(description, status);
        addTaskInternal(task);
        return task;
    }

    public StatusUpdate addStatusUpdate(User actor, Task task, String updateDescription) {
        if (!this.members.contains(actor)) {
            throw new IllegalArgumentException("User is not a member of this project.");
        }
        if (!this.tasks.contains(task)) {
            throw new IllegalArgumentException("Task does not belong to this project.");
        }
        StatusUpdate update = task.addUpdate(updateDescription);

        notifyUsers(task, update);

        return update;
    }

    private void notifyUsers(Task task, StatusUpdate update) {
        for (User user : this.members) {
            user.onStatusUpdate(this, task, update);
        }
    }

    public void addTaskFromPersistence(Task task) {
        addTaskInternal(task);
    }

    public String toString() {
        return this.getName();
    }
}
