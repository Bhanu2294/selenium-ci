# Selenium CI Demo

A Java-only Selenium automation project built with Spring Boot, Selenium WebDriver, and JUnit 5.

## Project structure

- `pom.xml` - parent Maven project
- `java-backend/` - Spring Boot application with static UI pages and Selenium integration tests
- `Jenkinsfile` - Jenkins CI pipeline example

## Setup

1. Install Java 17+ and Maven.
2. Run the Maven build and tests:

```bash
mvn -q -pl java-backend clean test
```

3. To run the application manually:

```bash
cd java-backend
mvn spring-boot:run
```

4. Open the application in a browser:

- `http://localhost:8080/login.html`
- `http://localhost:8080/search.html`

## Testing

- Selenium tests are implemented in Java under `java-backend/src/test/java`
- Tests run with JUnit 5 and WebDriverManager
- The application starts automatically for integration tests using Spring Boot's test support

## Jenkins CI/CD integration

The `Jenkinsfile` runs Maven directly:

- `mvn -q -pl java-backend clean test`
- publishes test results from `java-backend/target/surefire-reports`

## Notes

- This project no longer includes Python code.
- The Selenium tests use a headless Chrome driver.
- Ensure the Jenkins agent has Chrome installed for browser-based test execution.
