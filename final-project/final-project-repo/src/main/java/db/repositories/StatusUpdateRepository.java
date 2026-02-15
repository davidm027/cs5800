package db.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import model.task.StatusUpdate;
import model.task.Task;

public class StatusUpdateRepository {

    private final Connection connection;

    public StatusUpdateRepository(Connection connection) {
        this.connection = connection;
    }

    public List<StatusUpdate> findByTaskId(int taskId) throws SQLException {
        List<StatusUpdate> updates = new ArrayList<>();
        String sql = "SELECT id, description, timestamp FROM status_updates WHERE task_id = ? ORDER BY id ASC";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, taskId);
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                String desc = rs.getString("description");
                String ts = rs.getString("timestamp");
                Instant instant = Instant.parse(ts);
                updates.add(new StatusUpdate(instant, desc));
            }
        }

        return updates;
    }

    public void insertForTask(Task task, StatusUpdate update) throws SQLException {
        if (task.getTaskId() == null) {
            throw new IllegalStateException("Task must have DB id before inserting updates.");
        }

        String sql = "INSERT INTO status_updates(task_id, description, timestamp) VALUES (?, ?, ?)";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, task.getTaskId());                 // ✅ DB id, matches tasks.id
            st.setString(2, update.getUpdateMessage());
            st.setString(3, update.getTimestamp().toString());
            st.executeUpdate();
        }

    }

    public void loadAndAttachUpdates(Task task, int taskId) throws SQLException {
        for (StatusUpdate su : findByTaskId(taskId)) {
            task.addStatusUpdate(su);
        }
    }
}
