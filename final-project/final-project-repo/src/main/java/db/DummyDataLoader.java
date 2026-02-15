package db;

import java.sql.SQLException;
import java.util.List;
import model.project.Project;
import model.task.Task;
import model.task.TaskStatus;
import model.user.User;
import service.ProjectService;

public class DummyDataLoader {

    private final ProjectService projectService;

    public DummyDataLoader(ProjectService projectService) {
        this.projectService = projectService;
    }

    public void loadIfEmpty() throws SQLException {
        List<Project> existing = projectService.loadAllProjects();
        if (!existing.isEmpty()) {
            return;
        }

        Project p1 = projectService.createProject(
            "Website Redesign",
            "Alice",
            "Smith"
        );

        try {
            projectService.addUserToProject(p1, "Bob", "Jones");
            projectService.addUserToProject(p1, "Carol", "Nguyen");
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

        Task t1 = projectService.createTask(p1, "Design landing page");
        Task t2 = projectService.createTask(p1, "Implement login flow");
        Task t3 = projectService.createTask(p1, "Set up CI/CD", TaskStatus.IN_PROGRESS);

        User actor = p1.getLead();
        projectService.addStatusUpdate(p1, actor, t1, "Initial draft created.");
        projectService.addStatusUpdate(p1, actor, t2, "Starting implementation.");
        projectService.addStatusUpdate(p1, actor, t3, "CI pipeline partially working.");
    }
}
