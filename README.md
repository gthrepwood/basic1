# Spring Boot Demo Application

A simple Spring Boot application demonstrating a RESTful Time Service and Playwright integration for end-to-end testing.

## Features

- **Time Service**: Returns the current system date and time via a REST endpoint.
- **Security**: Configured to allow public access to the time endpoint while maintaining default security for other resources.
- **Testing**: Includes Playwright tests with automatic screenshot capture.

## Requirements

- **Java**: 25 (Required for this project configuration)
- **Gradle**: Wrapper included in the project

## Getting Started

### Running the Application

To start the application, run the following command in the project root:

```bash
# Windows
.\gradlew bootRun

# Linux/macOS
./gradlew bootRun
```

The application will start on port `8080`.

### API Usage

#### Get Current Time

**Endpoint:** `GET /time`

**Request:**
```http
GET http://localhost:8080/time
```

**Response:**
Returns the current local date and time in ISO format.
```text
2026-02-03T23:03:28.2407263
```

## Testing

This project uses **Playwright** for end-to-end testing.

### Running Tests

To run the full test suite, including Playwright tests:

```bash
.\gradlew test
```

### Test Artifacts

- **Screenshots**: Tests are configured to capture screenshots upon execution. You can find them in:
  `build/screenshots/`

## Configuration Notes

- **Java Version**: The `build.gradle.kts` is explicitly configured for Java 25.
- **Security**: `SecurityConfig.java` permits all requests to `/time`.
