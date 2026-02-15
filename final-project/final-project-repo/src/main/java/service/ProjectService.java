package service;

import db.repositories.ProjectRepository;
import db.repositories.StatusUpdateRepository;
import db.repositories.TaskRepository;
import java.sql.SQLException;
import java.util.List;
import model.project.Project;
import model.task.StatusUpdate;
import model.task.Task;
import model.task.TaskStatus;
import model.user.ProjectLead;
import model.user.TeamMember;
import model.user.User;

public class ProjectService {

    private final ProjectRepository projectRepository;
    private final TaskRepository taskRepository;
    private final StatusUpdateRepository statusUpdateRepository;
    private final UserService userService;
    private final TaskService taskService;

    public ProjectService(ProjectRepository projectRepository,
        TaskRepository taskRepository,
        StatusUpdateRepository statusUpdateRepository,
        UserService userService,
        TaskService taskService) {
        this.projectRepository = projectRepository;
        this.taskRepository = taskRepository;
        this.statusUpdateRepository = statusUpdateRepository;
        this.userService = userService;
        this.taskService = taskService;
    }

    public List<Project> loadAllProjects() {
        try {
            return projectRepository.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load projects", e);
        }
    }

    public Project createProject(String projectName,
        String leadFirstName,
        String leadLastName) {
        User baseLead = userService.createUser(leadFirstName, leadLastName);
        int leadId = baseLead.getId();
        ProjectLead lead = new ProjectLead((TeamMember) baseLead);

        Project project = new Project(projectName, lead);

        try {
            projectRepository.insert(project, leadId);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert project", e);
        }

        return project;
    }

    public void addUserToProject(Project project,
        String firstName,
        String lastName) throws SQLException {
        User user = userService.createUser(firstName, lastName);
        int userId = user.getId();

        project.addUser(project.getLead(), user);

        int projectId = project.getProjectId();
        try {
            projectRepository.insertProjectUser(projectId, userId);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to persist project membership", e);
        }
    }

    public Task createTask(Project project, String description) {
        Task task = project.createTask(project.getLead(), description);

        Integer projectId = project.getProjectId();
        if (projectId == null) {
            throw new IllegalStateException("Project must be persisted before adding tasks.");
        }

        try {
            taskRepository.insertForProject(projectId, task);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to persist project membership", e);
        }

        return task;
    }

    public Task createTask(Project project, String description, TaskStatus status) {
        Task task = project.createTask(project.getLead(), description, status);

        Integer projectId = project.getProjectId();
        if (projectId == null) {
            throw new IllegalStateException("Project must be persisted before adding tasks.");
        }

        try {
            taskRepository.insertForProject(projectId, task);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to persist project membership", e);
        }

        return task;
    }

    public void addStatusUpdate(Project project,
        User actor,
        Task task,
        String text) {

        StatusUpdate update = project.addStatusUpdate(actor, task, text);

        if (task.getTaskId() == null) {
            throw new IllegalStateException("Task must be persisted before adding status updates.");
        }

        try {
            statusUpdateRepository.insertForTask(task, update);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to persist project membership", e);
        }
    }

    private void loadProjectTasks(Project project, int projectId) throws SQLException {
        List<Task> tasks = taskRepository.findByProjectId(projectId);

        for (Task task : tasks) {
            project.addTaskFromPersistence(task);

            List<StatusUpdate> updates = statusUpdateRepository.findByTaskId(task.getTaskId());
            for (StatusUpdate u : updates) {
                task.addUpdateFromPersistence(u);
            }
        }
    }

}
