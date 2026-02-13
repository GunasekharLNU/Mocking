# Database Mocking Demo Project

A comprehensive Java project demonstrating database mocking techniques using **Mockito** and **JUnit 5**.

## Project Structure

```
Mocking/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── cognizant/
    │               ├── database/
    │               │   ├── DatabaseConnection.java
    │               │   └── DatabaseConnectionImpl.java
    │               ├── model/
    │               │   ├── User.java
    │               │   └── Product.java
    │               ├── repository/
    │               │   ├── UserRepository.java
    │               │   └── ProductRepository.java
    │               └── service/
    │                   ├── UserService.java
    │                   └── ProductService.java
    └── test/
        └── java/
            └── com/
                └── cognizant/
                    ├── database/
                    │   └── DatabaseConnectionTest.java
                    ├── repository/
                    │   ├── UserRepositoryTest.java
                    │   └── ProductRepositoryTest.java
                    └── service/
                        ├── UserServiceTest.java
                        └── ProductServiceTest.java
```

## Technologies Used

- **Java 11**
- **Maven** - Build and dependency management
- **JUnit 5** - Testing framework
- **Mockito 5** - Mocking framework
- **H2 Database** - In-memory database (optional for integration tests)

## Key Features

### 1. **Database Interface Abstraction**
- `DatabaseConnection` interface for easy mocking
- Supports queries, updates, batch operations, and transactions

### 2. **Comprehensive Test Coverage**
- **Repository Layer Tests**: Mock database connections and ResultSet
- **Service Layer Tests**: Mock repository dependencies
- **Database Connection Tests**: Mock JDBC components

### 3. **Mockito Features Demonstrated**
- `@Mock` annotation for creating mocks
- `@ExtendWith(MockitoExtension.class)` for JUnit 5 integration
- `when().thenReturn()` for stubbing method calls
- `verify()` for verifying method invocations
- `times()`, `never()`, `any()`, `eq()` argument matchers
- Exception throwing with `thenThrow()`
- `doNothing()` for void methods

### 4. **Test Scenarios Covered**
- ✅ Successful database operations
- ✅ Handling empty results
- ✅ Exception handling and error scenarios
- ✅ Input validation
- ✅ Transaction management (commit/rollback)
- ✅ Batch operations
- ✅ Parameterized tests

## Setup Instructions

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher

### Installation

1. **Clone or navigate to the project directory**:
   ```bash
   cd "c:\Users\2460592\OneDrive - Cognizant\Desktop\Mocking"
   ```

2. **Build the project**:
   ```bash
   mvn clean install
   ```

3. **Run all tests**:
   ```bash
   mvn test
   ```

4. **Run specific test class**:
   ```bash
   mvn test -Dtest=UserRepositoryTest
   mvn test -Dtest=ProductServiceTest
   ```

5. **Run with coverage** (if jacoco plugin added):
   ```bash
   mvn clean test jacoco:report
   ```

## Test Examples

### Example 1: Mocking Database Query
```java
@Test
void testFindById_Success() throws SQLException {
    // Arrange
    when(mockDatabaseConnection.executeQuery(anyString(), eq(userId)))
            .thenReturn(mockResultSet);
    when(mockResultSet.next()).thenReturn(true);
    when(mockResultSet.getInt("id")).thenReturn(1);
    when(mockResultSet.getString("name")).thenReturn("John Doe");

    // Act
    Optional<User> result = userRepository.findById(userId);

    // Assert
    assertTrue(result.isPresent());
    assertEquals("John Doe", result.get().getName());
    verify(mockDatabaseConnection, times(1)).executeQuery(anyString(), eq(userId));
}
```

### Example 2: Mocking Repository in Service Layer
```java
@Test
void testCreateUser_Success() throws SQLException {
    // Arrange
    User newUser = new User("Test User", "test@example.com", "5555555555");
    when(mockUserRepository.existsByEmail(newUser.getEmail())).thenReturn(false);
    when(mockUserRepository.save(newUser)).thenReturn(1);

    // Act
    boolean result = userService.createUser(newUser);

    // Assert
    assertTrue(result);
    verify(mockUserRepository, times(1)).save(newUser);
}
```

### Example 3: Testing Exception Scenarios
```java
@Test
void testFindById_SQLException() throws SQLException {
    // Arrange
    when(mockDatabaseConnection.executeQuery(anyString(), eq(userId)))
            .thenThrow(new SQLException("Database connection failed"));

    // Act & Assert
    assertThrows(SQLException.class, () -> userRepository.findById(userId));
}
```

## Running Tests in IDE

### IntelliJ IDEA
1. Right-click on `src/test/java` folder
2. Select "Run 'All Tests'"

### Eclipse
1. Right-click on the project
2. Select "Run As" → "JUnit Test"

### VS Code
1. Install "Java Test Runner" extension
2. Click on the test method or class
3. Click "Run Test" that appears above the method

## Key Concepts Demonstrated

### 1. **Mock vs Stub**
- **Mocks**: Verify behavior (method calls, interactions)
- **Stubs**: Provide predefined responses

### 2. **Test Organization**
- **Arrange**: Set up test data and configure mocks
- **Act**: Execute the code under test
- **Assert**: Verify results and interactions

### 3. **Dependency Injection**
- Constructor injection used throughout for easy mocking
- Interface-based design for flexibility

### 4. **Test Isolation**
- Each test is independent
- `@BeforeEach` sets up fresh mocks
- No shared state between tests

## Common Mockito Methods

| Method | Purpose |
|--------|---------|
| `@Mock` | Create a mock object |
| `when().thenReturn()` | Stub method to return value |
| `when().thenThrow()` | Stub method to throw exception |
| `verify()` | Verify method was called |
| `times(n)` | Verify method called n times |
| `never()` | Verify method never called |
| `any()` | Match any argument |
| `eq(value)` | Match exact value |
| `anyString()` | Match any String |
| `doNothing()` | Stub void method |

## Best Practices Demonstrated

1. ✅ **Use interfaces for dependencies** - Makes mocking easier
2. ✅ **Constructor injection** - Better than field injection for testing
3. ✅ **Test one thing at a time** - Single responsibility per test
4. ✅ **Descriptive test names** - Clear intent with `@DisplayName`
5. ✅ **Verify interactions** - Ensure methods are called correctly
6. ✅ **Test edge cases** - Null values, empty results, exceptions
7. ✅ **Keep tests independent** - No shared state
8. ✅ **Use meaningful assertions** - Clear failure messages

## Additional Resources

- [Mockito Documentation](https://javadoc.io/doc/org.mockito/mockito-core/latest/org/mockito/Mockito.html)
- [JUnit 5 User Guide](https://junit.org/junit5/docs/current/user-guide/)
- [Maven Surefire Plugin](https://maven.apache.org/surefire/maven-surefire-plugin/)

## License

This project is for educational purposes.

## Author

Cognizant - Database Mocking Demo
