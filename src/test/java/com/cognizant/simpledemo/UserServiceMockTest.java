package com.cognizant.simpledemo;

import java.sql.SQLException;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import static org.mockito.ArgumentMatchers.any;
import org.mockito.Mock;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;
import org.mockito.junit.jupiter.MockitoExtension;

/**
 * Very small and well-commented Mockito test to demonstrate mocking a database dependency.
 */
@ExtendWith(MockitoExtension.class) // tells JUnit to initialize Mockito annotations
class UserServiceMockTest {

    @Mock // this creates a mock implementation of UserRepository
    private UserRepository mockRepository;

    private UserService userService; // System Under Test (SUT)

    @BeforeEach
    void setUp() {
        // Inject the mock into the service. The service will call the mock instead of a real DB.
        userService = new UserService(mockRepository);
    }

    @Test
    @DisplayName("getUserById should return user when repository returns one")
    void testGetUserById_Success() throws SQLException {
        // Arrange: prepare data and stub the mock's behavior
        Integer userId = 1;
        User expected = new User(userId, "Alice", "alice@example.com");

        // when the repository's findById is called with 1, return Optional.of(expected)
        when(mockRepository.findById(userId)).thenReturn(Optional.of(expected));

        // Act: call the method under test
        Optional<User> result = userService.getUserById(userId);

        // Assert: check result and verify interactions with the mock
        assertTrue(result.isPresent(), "User should be present");
        assertEquals(expected, result.get(), "Returned user should match expected");

        // Verify the repository method was called exactly once with the given id
        verify(mockRepository, times(1)).findById(userId);
    }

    @Test
    @DisplayName("createUser should save a new user when email not taken")
    void testCreateUser_Success() throws SQLException {
        // Arrange
        User newUser = new User("Bob", "bob@example.com");

        // stub: repository.existsByEmail(...) will return false (email available)
        when(mockRepository.existsByEmail(newUser.getEmail())).thenReturn(false);

        // stub: repository.save(...) will pretend to insert and return 1 (rows affected)
        when(mockRepository.save(newUser)).thenReturn(1);

        // Act
        boolean created = userService.createUser(newUser);

        // Assert
        assertTrue(created, "User should be created successfully");

        // verify that both checks were called on the repository
        verify(mockRepository, times(1)).existsByEmail(newUser.getEmail());
        verify(mockRepository, times(1)).save(newUser);
    }

    @Test
    @DisplayName("createUser should throw when email already exists")
    void testCreateUser_EmailExists() throws SQLException {
        // Arrange
        User newUser = new User("Carol", "carol@example.com");
        when(mockRepository.existsByEmail(newUser.getEmail())).thenReturn(true);

        // Act & Assert: expect IllegalArgumentException because email exists
        assertThrows(IllegalArgumentException.class, () -> userService.createUser(newUser));

        // verify save was never called since we should fail early
        verify(mockRepository, never()).save(any());
    }

    @Test
    @DisplayName("deleteUser should return true when repository deletes row")
    void testDeleteUser_Success() throws SQLException {
        // Arrange
        Integer id = 5;
        when(mockRepository.deleteById(id)).thenReturn(1);

        // Act
        boolean deleted = userService.deleteUser(id);

        // Assert
        assertTrue(deleted);
        verify(mockRepository, times(1)).deleteById(id);
    }
}
