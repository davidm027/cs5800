package db.repositories;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;
import model.user.TeamMember;
import model.user.User;

public class UserRepository {

    private final Connection connection;

    public UserRepository(Connection connection) {
        this.connection = connection;
    }

    public User findById(int id) throws SQLException {
        String sql = "SELECT first_name, last_name FROM users WHERE id = ?";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            st.setInt(1, id);
            ResultSet rs = st.executeQuery();
            if (!rs.next()) {
                return null;
            }

            String first = rs.getString("first_name");
            String last = rs.getString("last_name");
            return new TeamMember(first, last);
        }
    }

    public List<User> findAll() throws SQLException {
        List<User> result = new ArrayList<>();
        String sql = "SELECT id, first_name, last_name FROM users";
        try (PreparedStatement st = connection.prepareStatement(sql)) {
            ResultSet rs = st.executeQuery();
            while (rs.next()) {
                String first = rs.getString("first_name");
                String last = rs.getString("last_name");
                result.add(new TeamMember(first, last));
            }
        }
        return result;
    }

    public int insert(User user) throws SQLException {
        String sql = "INSERT INTO users(first_name, last_name) VALUES (?,?)";
        try (PreparedStatement st = connection.prepareStatement(sql,
            Statement.RETURN_GENERATED_KEYS)) {
            st.setString(1, user.getFirstName());
            st.setString(2, user.getLastName());
            st.executeUpdate();

            try (ResultSet keys = st.getGeneratedKeys()) {
                if (!keys.next()) {
                    throw new SQLException("No generated key for user insert");
                }
                int id = keys.getInt(1);

                if (user instanceof TeamMember tm) {
                    tm.setId(id);
                }

                return id;
            }
        }
    }
}
