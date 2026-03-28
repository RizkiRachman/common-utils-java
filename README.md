# Common Utils Java

[![Java 17+](https://img.shields.io/badge/Java-17%2B-blue)](https://openjdk.org/projects/jdk/17/)
[![Maven](https://img.shields.io/badge/Maven-3.6%2B-red)](https://maven.apache.org/)
[![License: MIT](https://img.shields.io/badge/License-MIT-yellow.svg)](https://opensource.org/licenses/MIT)

A lightweight, framework-agnostic utility library for Java microservices. Provides common functionality without external dependencies (except for testing).

## Features

- **Zero External Dependencies** - Pure Java 17+, no runtime dependencies
- **Framework Agnostic** - Works with Spring Boot, Quarkus, or plain Java
- **Thread-Safe** - All utilities are immutable and thread-safe
- **Well Tested** - 90%+ code coverage with comprehensive test suite
- **Well Documented** - Every method has JavaDoc with examples
- **Production Ready** - Battle-tested patterns, null-safe, defensive programming

## Installation

### Maven

```xml
<dependency>
    <groupId>com.dev</groupId>
    <artifactId>common-utils-java</artifactId>
    <version>1.0.0</version>
</dependency>
```

### Gradle

```groovy
implementation 'com.dev:common-utils-java:1.0.0'
```

## Modules

### 1. StringUtils

String manipulation utilities for common microservice operations.

```java
// ID Generation
String fastId = StringUtils.generateFastId();     // "aB3xK9mP2nQ5rT8w"
String uuid = StringUtils.generateUUID();         // Standard UUID v4
String compactUuid = StringUtils.generateUUIDCompact(); // Without dashes

// Validation
boolean isEmpty = StringUtils.isEmpty(str);
boolean isBlank = StringUtils.isBlank(str);
boolean isValidEmail = StringUtils.isValidEmail("user@example.com");
boolean isValidPhone = StringUtils.isValidPhone("+62 812-3456-7890");
boolean isNumeric = StringUtils.isNumeric("12345");

// Transformation
String slug = StringUtils.toSlug("Hello World");  // "hello-world"
String titleCase = StringUtils.toTitleCase("hello world"); // "Hello World"
String truncated = StringUtils.truncate("Very long text...", 50);
String reversed = StringUtils.reverse("hello");   // "olleh"

// Security
String maskedEmail = StringUtils.maskEmail("john@example.com"); // "jo***@example.com"
String maskedPhone = StringUtils.maskPhone("081234567890");    // "********7890"
String escaped = StringUtils.escapeHtml("<script>");           // "&lt;script&gt;"
String stripped = StringUtils.stripHtml("<p>Text</p>");        // "Text"

// Utilities
String cleaned = StringUtils.removeWhitespace("a b  c"); // "abc"
String joined = StringUtils.join(",", "a", "b", "c");    // "a,b,c"
String repeated = StringUtils.repeat("ab", 3);           // "ababab"
String defaultStr = StringUtils.defaultIfBlank(null, "default");
```

### 2. Pagination (Page & Pageable)

Pagination support for database queries and API responses.

```java
// Creating a Page
List<User> users = userRepository.findUsers(offset, limit);
Page<User> page = new Page<>(users, totalCount, pageNumber, pageSize);

// Accessing page data
List<User> content = page.getContent();
long totalElements = page.getTotalElements();
int totalPages = page.getTotalPages();
int currentPage = page.getPageNumber();
boolean hasNext = page.hasNext();
boolean hasPrevious = page.hasPrevious();

// Creating Pageable
Pageable pageable = Pageable.of(0, 20);     // Page 0, 20 items
Pageable first = Pageable.first();           // Page 0, default size
Pageable next = pageable.next();             // Increment page
Pageable previous = pageable.previous();     // Decrement page

// Using with repositories
public Page<User> findUsers(Pageable pageable) {
    int offset = pageable.getOffset();
    int limit = pageable.getPageSize();
    List<User> users = userRepository.findAll(offset, limit);
    long total = userRepository.count();
    return new Page<>(users, total, pageable.getPageNumber(), limit);
}
```

### 3. ValidationUtils

Common validation utilities.

```java
// String validation
boolean validEmail = ValidationUtils.isValidEmail("user@example.com");
boolean validPhone = ValidationUtils.isValidPhone("+1234567890");
boolean validUrl = ValidationUtils.isValidUrl("https://example.com");
boolean validUuid = ValidationUtils.isValidUuid("550e8400-e29b-41d4-a716-446655440000");

// Format validation
boolean isAlpha = ValidationUtils.isAlphabetic("Hello");
boolean isNumeric = ValidationUtils.isNumeric("12345");
boolean isAlphaNum = ValidationUtils.isAlphanumeric("Hello123");

// Null/Empty checks
boolean isEmpty = ValidationUtils.isEmpty(str);
boolean isBlank = ValidationUtils.isBlank(str);
boolean isNull = ValidationUtils.isNull(obj);
boolean allNotNull = ValidationUtils.allNotNull(obj1, obj2, obj3);

// Collection validation
boolean emptyList = ValidationUtils.isEmpty(Collections.emptyList());
boolean emptyMap = ValidationUtils.isEmpty(Collections.emptyMap());
boolean emptyArray = ValidationUtils.isEmpty(new Object[]{});

// Range validation
boolean inRange = ValidationUtils.isInRange(value, 0, 100);
```

## Building

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Python 3 (for test report generation)

### Build Commands

```bash
# Compile
mvn clean compile

# Run tests (generates HTML report automatically)
mvn test

# Build JAR
mvn clean package

# Install to local Maven repository
mvn clean install

# Generate coverage report
mvn jacoco:report
# Report location: target/site/jacoco/index.html
```

### Test Report

When you run `mvn test`, an HTML test report is automatically generated:

- **Location**: `target/test-report/index.html`
- **Features**:
  - Test summary with pass/fail statistics
  - Visual charts showing test distribution
  - Detailed results by test class
  - Category-based test organization
  - Searchable and filterable interface
  - Auto-opens in browser after test completion

To manually generate the report:
```bash
python3 generate-test-report.py
```

## Testing

The library has comprehensive test coverage:

- **328+ test cases**
- **90%+ code coverage** (enforced)
- **JUnit 5** with parameterized tests
- **Edge case coverage** for null, empty, and boundary values

Run tests:
```bash
mvn test
```

View coverage report:
```bash
mvn jacoco:report
open target/site/jacoco/index.html
```

View HTML test report:
```bash
open target/test-report/index.html
```

## Design Principles

### 1. Thread Safety
All utility classes are immutable and thread-safe. No shared mutable state.

### 2. Null Safety
Methods handle null inputs gracefully without throwing NullPointerException.

```java
StringUtils.isEmpty(null);        // returns true
StringUtils.toSlug(null);         // returns ""
StringUtils.reverse(null);        // returns null
```

### 3. Defensive Programming
Validate inputs and fail fast with meaningful error messages.

```java
StringUtils.generateFastId(-1);   // throws IllegalArgumentException
new Page<>(null, 10, 0, 10);     // throws IllegalArgumentException
```

### 4. Performance
- Use `ThreadLocalRandom` for fast ID generation
- Use `StringBuilder` for string operations
- Cache compiled regex patterns
- Document time complexity in JavaDoc

### 5. Framework Agnostic
No dependencies on Spring, Jakarta EE, or any framework. Use in any Java project.

## API Stability

This library follows semantic versioning:
- **MAJOR**: Breaking changes to public API
- **MINOR**: New features, backward compatible
- **PATCH**: Bug fixes, backward compatible

## Contributing

### Before Submitting PR

1. **All tests must pass**:
   ```bash
   mvn test
   ```

2. **Coverage must be 90%+**:
   ```bash
   mvn jacoco:report
   ```

3. **No compilation warnings**:
   ```bash
   mvn clean compile
   ```

4. **Follow existing patterns**:
   - Utility classes are `final` with private constructor
   - Use static methods only
   - Write comprehensive JavaDoc
   - Add tests for new functionality

### Code Style

- Follow existing code style
- Use meaningful variable names
- Add JavaDoc for all public methods
- Include `@since` tags for version tracking
- Write descriptive test method names

## License

MIT License - see [LICENSE](LICENSE) file for details.

## Support

For issues, questions, or contributions, please use GitHub Issues and Pull Requests.

---

**Note**: This is a native Java library with zero external runtime dependencies. Do not add Spring, Jakarta EE, or other framework dependencies to keep it lightweight and portable.
