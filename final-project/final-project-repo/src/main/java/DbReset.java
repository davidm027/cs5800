import db.ConnectionFactory;
import java.sql.Connection;
import java.sql.SQLException;
import java.sql.Statement;

public class DbReset {

    public static void main(String[] args) throws SQLException {
        try (Connection conn = ConnectionFactory.getConnection();
            Statement st = conn.createStatement()) {

            // If you use foreign keys, make sure they're enforced:
            st.execute("PRAGMA foreign_keys = ON;");

            st.executeUpdate("DELETE FROM status_updates;");
            st.executeUpdate("DELETE FROM tasks;");
            st.executeUpdate("DELETE FROM project_users;");
            st.executeUpdate("DELETE FROM projects;");
            st.executeUpdate("DELETE FROM users;");

            System.out.println("Database cleared.");
        }
    }
}
