package service;

import db.repositories.UserRepository;
import java.sql.SQLException;
import java.util.List;
import model.user.TeamMember;
import model.user.User;

public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User createUser(String firstName, String lastName) {
        User user = new TeamMember(firstName, lastName);
        try {
            userRepository.insert(user);
        } catch (SQLException e) {
            throw new RuntimeException("Failed to insert user", e);
        }
        return user;
    }

    public List<User> loadAllUsers() {
        try {
            return userRepository.findAll();
        } catch (SQLException e) {
            throw new RuntimeException("Failed to load users", e);
        }
    }
}
