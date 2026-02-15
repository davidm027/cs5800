package db.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.task.Task;
import model.task.TaskFactory;
import model.task.TaskStatus;

public class TaskRepository {

    private final Connection connection;
    private final TaskFactory taskFactory;

    public TaskRepository(Connection connection) {
        this.connection = connection;
        this.taskFactory = new TaskFactory();
    }

    public List<Task> findByProjectId(int projectId) throws SQLException {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT id, description, status FROM tasks WHERE project_id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, projectId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                int id = rs.getInt("id");
                String desc = rs.getString("description");
                String stat = rs.getString("status");

                Task task = new Task(desc, TaskStatus.valueOf(stat));
                task.setId(id);

                tasks.add(task);
            }
        }
        return tasks;
    }

    public int insertForProject(int projectId, Task task) throws SQLException {
        String sql = "INSERT INTO tasks(project_id, description, status) VALUES (?, ?, ?)";
        int id;
        try (PreparedStatement st =
            connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            st.setInt(1, projectId);
            st.setString(2, task.getTaskName());
            st.setString(3, task.getTaskStatus().name());
            st.executeUpdate();

            try (ResultSet keys = st.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("No generated key for task insert");
                }
                id = keys.getInt(1);
            }
        }
        task.setId(id);
        return id;
    }

    public void updateStatus(int taskId, Task task) throws SQLException {
        String sql = "UPDATE tasks SET status = ? WHERE id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setString(1, task.getTaskStatus().name());
            st.setInt(2, taskId);
            st.executeUpdate();
        }
    }
}
