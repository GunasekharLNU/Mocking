package com.cognizant.simpledemo;

import java.sql.SQLException;
import java.util.Optional;

/**
 * Repository interface that represents database operations for User.
 * In production this would have a real JDBC/ORM implementation; in tests we mock it.
 */
public interface UserRepository {
    Optional<User> findById(Integer id) throws SQLException;
    Optional<User> findByEmail(String email) throws SQLException;
    boolean existsByEmail(String email) throws SQLException;
    int save(User user) throws SQLException; // returns affected rows or generated id in real impl
    int deleteById(Integer id) throws SQLException; // returns rows affected
}
