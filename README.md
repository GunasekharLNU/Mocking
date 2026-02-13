
# Database Mocking Demo (simplified)

This repository contains a minimal Java demo that shows how to mock a database dependency using Mockito and JUnit 5. The project has been reduced to a tiny, self-contained demo so it's easy to explain in a class.

## Current project layout

```
Mocking/
├── pom.xml
├── README.md
└── src/
    ├── main/
    │   └── java/
    │       └── com/cognizant/simpledemo/
    │           ├── User.java
    │           ├── UserRepository.java
    │           └── UserService.java
    └── test/
        └── java/
            └── com/cognizant/simpledemo/
                └── UserServiceMockTest.java
```

Files to focus on when teaching:
- `UserService` — the System Under Test (business logic)
- `UserRepository` — interface that represents DB operations (this is what we mock)
- `User` — simple POJO used as test data
- `UserServiceMockTest` — the short, well-commented Mockito test you can demo live

## Quick prerequisites
- Java 11 or newer
- Maven 3.6 or newer

## Run the demo tests

Run only the demo test class (fast):

```powershell
cd "c:\Users\2460592\OneDrive - Cognizant\Desktop\Mocking"
mvn -Dtest=com.cognizant.simpledemo.UserServiceMockTest test
```

Run all tests (also fast for this tiny project):

```powershell
mvn test
```

## What to show in class (suggested flow)
1. Open `UserServiceMockTest` and explain the Arrange–Act–Assert pattern:
   - `@Mock` creates a fake `UserRepository`.
   - `when(...).thenReturn(...)` tells the mock what to return.
   - Call the `UserService` method (SUT).
   - Assert results and `verify(...)` interactions.
2. Open `UserService` to show where the repository is used and why constructor injection makes mocking simple.
3. Run the demo test and show the console summary: `BUILD SUCCESS` and test counts.
4. Optionally, make a small change to the stubbing to show a failing test and re-run to demonstrate how tests catch issues.

## Short explanation to read aloud
“Mocks are lightweight fakes for dependencies. They let us test business logic without a real database, so tests are fast and deterministic. In the demo, `UserService` is our class under test and `UserRepository` is mocked with Mockito. We stub the repository’s behavior and verify interactions.”

## Next steps (optional)
- I can produce a 1-page speaker script or 2-slide PDF for your presentation.
- I can also add a pre-made failing-change so you can switch between passing and failing demos live.

---

If you'd like me to add the speaker script or slide snippets, tell me which one and I'll create it.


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
