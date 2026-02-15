package db.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.project.Project;
import model.task.StatusUpdate;
import model.task.Task;
import model.user.ProjectLead;
import model.user.TeamMember;
import model.user.User;

public class ProjectRepository {

    private final Connection connection;
    private final UserRepository userRepository;
    private final TaskRepository taskRepository;
    private final StatusUpdateRepository statusUpdateRepository;

    public ProjectRepository(Connection connection) {
        this.connection = connection;
        this.userRepository = new UserRepository(connection);
        this.taskRepository = new TaskRepository(connection);
        this.statusUpdateRepository = new StatusUpdateRepository(connection);
    }

    public List<Project> findAll() throws SQLException {
        List<Project> projects = new ArrayList<>();

        String sql = "SELECT id, name, lead_user_id FROM projects";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                int projectId = rs.getInt("id");
                String name = rs.getString("name");
                int leadId = rs.getInt("lead_user_id");

                User leadBase = userRepository.findById(leadId);
                if (leadBase == null) {
                    throw new SQLException("Lead user not found for project id=" + projectId);
                }
                ProjectLead lead = new ProjectLead((TeamMember) leadBase);

                Project project = new Project(name, lead);

                loadProjectUsers(project, projectId, leadId);

                loadProjectTasks(project, projectId);

                projects.add(project);
            }
        }

        return projects;
    }

    private void loadProjectUsers(Project project, int projectId, int leadUserId)
        throws SQLException {
        String sql = "SELECT user_id FROM project_users WHERE project_id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, projectId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                int userId = rs.getInt("user_id");

                if (userId == leadUserId) {
                    // This is the lead; already handled separately
                    continue;
                }

                User u = userRepository.findById(userId);
                if (u == null) {
                    continue;
                }

                project.addUser(project.getLead(), u);
            }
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

    public int insert(Project project, int leadUserId) throws SQLException {
        String sql = "INSERT INTO projects(name, lead_user_id) VALUES (?, ?)";
        int projectId;
        try (PreparedStatement st = connection.prepareStatement(sql,
            Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, project.getName());
            st.setInt(2, leadUserId);
            st.executeUpdate();
            try (ResultSet keys = st.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("No generated key for project insert");
                }
                projectId = keys.getInt(1);
            }
        }

        project.setProjectId(projectId);

        for (User u : project.getMembers()) {
            if (u == project.getLead()) {
                continue;
            }

            int memberUserId = u.getId();
            insertProjectUser(projectId, memberUserId);
        }

        return projectId;

    }

    public void insertProjectUser(int projectId, User user) throws SQLException {
        int userId = userRepository.insert(user);
        String sql = "INSERT INTO project_users(project_id, user_id) VALUES (?,?)";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, projectId);
            st.setInt(2, userId);
            st.executeUpdate();
        }
    }

    public void insertProjectUser(int projectId, int userId) throws SQLException {
        String sql = "INSERT INTO project_users(project_id, user_id) VALUES (?, ?)";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, projectId);
            st.setInt(2, userId);
            st.executeUpdate();
        }
    }
}
