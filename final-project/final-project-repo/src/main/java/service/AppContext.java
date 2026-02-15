package service;

import db.ConnectionFactory;
import db.DummyDataLoader;
import db.repositories.ProjectRepository;
import db.repositories.StatusUpdateRepository;
import db.repositories.TaskRepository;
import db.repositories.UserRepository;
import db.schemas.SchemaInitializer;
import java.sql.Connection;
import java.sql.SQLException;

public class AppContext {

    private static AppContext INSTANCE;

    private final Connection connection;

    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final StatusUpdateRepository statusUpdateRepository;
    private final ProjectRepository projectRepository;

    private final UserService userService;
    private final TaskService taskService;
    private final ProjectService projectService;

    private AppContext() throws SQLException {
        this.connection = ConnectionFactory.getConnection();

        SchemaInitializer.initialize(connection);

        // Repositories
        this.userRepository = new UserRepository(connection);
        this.taskRepository = new TaskRepository(connection);
        this.statusUpdateRepository = new StatusUpdateRepository(connection);
        this.projectRepository = new ProjectRepository(connection);

        // Services
        this.userService = new UserService(userRepository);
        this.taskService = new TaskService(taskRepository, statusUpdateRepository);
        this.projectService = new ProjectService(projectRepository, taskRepository,
            statusUpdateRepository, userService, taskService);

        DummyDataLoader loader = new DummyDataLoader(projectService);
        loader.loadIfEmpty();
    }

    public static AppContext getInstance() {
        if (INSTANCE == null) {
            try {
                INSTANCE = new AppContext();
            } catch (SQLException e) {
                throw new RuntimeException("Failed to initialize AppContext", e);
            }
        }
        return INSTANCE;
    }

    public UserService getUserService() {
        return userService;
    }

    public TaskService getTaskService() {
        return taskService;
    }

    public ProjectService getProjectService() {
        return projectService;
    }

    public void shutdown() {
        try {
            connection.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
