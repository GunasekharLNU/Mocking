package com.cognizant.simpledemo;

import java.sql.SQLException;
import java.util.Optional;

/**
 * Simple service that uses UserRepository to perform business logic.
 * This is the System Under Test (SUT) in our unit tests.
 */
public class UserService {
    private final UserRepository repository;

    public UserService(UserRepository repository) {
        this.repository = repository;
    }

    // Get user by id - validates input and delegates to repository
    public Optional<User> getUserById(Integer id) throws SQLException {
        if (id == null || id <= 0) {
            throw new IllegalArgumentException("ID must be a positive integer");
        }
        return repository.findById(id);
    }

    // Create a user after simple validation and uniqueness check
    public boolean createUser(User user) throws SQLException {
        if (user == null) throw new IllegalArgumentException("User cannot be null");
        if (user.getEmail() == null || user.getEmail().trim().isEmpty())
            throw new IllegalArgumentException("Email is required");

        // Check if email already exists in DB (repository). In tests we will mock this check.
        if (repository.existsByEmail(user.getEmail())) {
            throw new IllegalArgumentException("Email already exists");
        }

        int rows = repository.save(user);
        return rows > 0;
    }

    // Delete user by id
    public boolean deleteUser(Integer id) throws SQLException {
        if (id == null || id <= 0) throw new IllegalArgumentException("ID must be positive");
        int rows = repository.deleteById(id);
        return rows > 0;
    }
}
