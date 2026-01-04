# API Test Automation Framework

A comprehensive REST API test automation framework built with Java, RestAssured, and TestNG for testing booking management systems and product APIs.

## 📊 Framework Rating: 3.5/5

### Strengths ✅
- **Solid Architecture**: Service layer pattern for clean separation of concerns
- **RestAssured Integration**: Excellent for API testing with fluent API
- **TestNG Framework**: Robust test execution and reporting
- **Sonar Compliance**: Code follows quality standards
- **Token-based Authentication**: Built-in token generation for secured endpoints
- **Request/Response Specifications**: Consistent API interaction patterns

### Areas for Improvement 🔧
- Missing comprehensive test data management strategy
- No API response schema validation
- Lacks detailed logging configuration
- No retry mechanism for flaky tests
- Limited environment configuration management
- Minimal error handling and custom exceptions
- No test reporting (HTML/Allure)
- Missing API documentation mapping
- No performance testing capabilities
- Lacks integration with CI/CD pipelines

---

## 📋 Framework Stack

| Component | Version | Purpose |
|-----------|---------|---------|
| Java | 11+ | Programming Language |
| Maven | 3.6+ | Build Tool |
| RestAssured | 5.3+ | API Testing Library |
| TestNG | 7.4+ | Test Framework |
| SLF4J | 1.7+ | Logging Framework |

---

## 🏗️ Project Structure

```
API_RestAssured_Automation/
├── pom.xml                          # Maven dependencies
├── README.md                         # This file
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   ├── base/
│   │   │   │   ├── APIControlActions.java     # Base API methods
│   │   │   │   └── ApplicationConfig.java     # Configuration setup
│   │   │   ├── constants/
│   │   │   │   ├── FilePaths.java             # File paths constants
│   │   │   │   └── StatusCode.java            # HTTP status codes
│   │   │   ├── entity/
│   │   │   │   ├── CreateBookingFlow/         # Booking POJO classes
│   │   │   │   └── token/                     # Token POJO classes
│   │   │   ├── services/
│   │   │   │   ├── CreateBookingServices.java
│   │   │   │   ├── UpdateBookingServices.java
│   │   │   │   ├── DeleteBookingServices.java
│   │   │   │   └── GenerateToken.java
│   │   │   └── utility/
│   │   │       ├── ObjectToJson.java          # JSON conversion
│   │   │       └── PropertyUtil.java          # Property file handling
│   │   └── resources/
│   │       └── config/
│   └── test/
│       ├── java/
│       │   ├── restFullTestScript/            # Booking API Tests
│       │   │   ├── AssertionsFrameworkTest.java
│       │   │   ├── CreateBookingTest.java
│       │   │   ├── UpdateBookingTest.java
│       │   │   ├── DeleteBookingTest.java
│       │   │   └── [Other test classes]
│       │   └── testScript/                    # Product API Tests
│       │       ├── AddNewProductTest.java
│       │       ├── GetAllProductsCategoryTest.java
│       │       └── [Other test classes]
│       └── resources/
│           └── testng.xml                     # TestNG configuration
└── target/                          # Compiled classes (generated)
```

---

## 🚀 Getting Started

### Prerequisites

- **JDK 11 or higher** installed
- **Maven 3.6+** installed
- **IntelliJ IDEA 2025.2+** (or any Java IDE)
- **Git** for version control

### Installation Steps

#### 1. Clone the Repository
```bash
git clone <repository-url>
cd API_RestAssured_Automation
```

#### 2. Install Dependencies
```bash
mvn clean install
```

#### 3. Verify Installation
```bash
mvn --version
java -version
```

---

## 🧪 Running Tests

### From IntelliJ IDEA

1. **Run All Tests**
   - Right-click on `src/test/java` folder
   - Select `Run 'All Tests'`

2. **Run Specific Test Class**
   - Right-click on test class (e.g., `AssertionsFrameworkTest.java`)
   - Select `Run 'ClassName'`

3. **Run Single Test Method**
   - Right-click on test method
   - Select `Run 'methodName()'`

### From Command Line

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=AssertionsFrameworkTest

# Run tests with specific pattern
mvn test -Dtest=*BookingTest

# Run with detailed output
mvn test -X

# Skip tests during build
mvn clean install -DskipTests
```

---

## 📝 Test Cases Overview

### Booking Management Tests

| Test Class | Purpose | Base URL |
|-----------|---------|----------|
| `CreateBookingTest` | Create new booking | https://restful-booker.herokuapp.com |
| `UpdateBookingTest` | Update existing booking | https://restful-booker.herokuapp.com |
| `DeleteBookingTest` | Delete booking | https://restful-booker.herokuapp.com |
| `GetBookingTest` | Retrieve single booking | https://restful-booker.herokuapp.com |
| `GetBookingIDsTest` | Get all booking IDs | https://restful-booker.herokuapp.com |

### Product API Tests

| Test Class | Purpose | Base URL |
|-----------|---------|----------|
| `GetAllProductsCategoryTest` | Get product categories | https://dummyjson.com |
| `AddNewProductTest` | Create new product | https://dummyjson.com |
| `UpdateAProductTest` | Update product | https://dummyjson.com |
| `GetProductsTest` | Retrieve products | https://dummyjson.com |

### Key Test Methods in AssertionsFrameworkTest

```java
✓ getAllBookings()           → Validates retrieval of all bookings (Status: 200)
✓ createNewBooking()         → Validates booking creation (Status: 200)
✓ updateABooking()           → Validates full booking update (Status: 200)
✓ partialUpdateBooking()     → Validates partial booking update (Status: 200)
✓ deleteBookingTest()        → Validates booking deletion (Status: 201)
```

---

## 🔑 Core Components

### 1. Service Layer Pattern

Each API endpoint has a dedicated service class:

```java
// Example: CreateBookingServices.java
public class CreateBookingServices extends APIControlActions {
    public Response createBooking() {
        return given()
            .baseUri("https://restful-booker.herokuapp.com")
            .body(payload)
            .post("/booking")
            .then()
            .extract()
            .response();
    }
}
```

### 2. Entity/POJO Classes

Strong typing for request/response bodies:

```java
// CreateBookingFlow/ contains booking-related POJOs
// token/ contains token-related POJOs
```

### 3. Base Configuration

`APIControlActions.java` - Base class with common API operations
`ApplicationConfig.java` - Application-wide configuration setup

### 4. Constants Management

```java
// FilePaths.java - Manages test data file paths
// StatusCode.java - HTTP status code constants
```

### 5. Utilities

```java
// ObjectToJson.java - Convert objects to JSON
// PropertyUtil.java - Read configuration from properties files
```

---

## 🔐 Authentication

### Token Generation

Protected endpoints require a token before operations:

```java
@Test
public void updateABooking() {
    generateToken.generateToken();  // Generate token first
    int bookingId = createBookingServices.createBooking()
        .jsonPath()
        .getInt("bookingid");
    Response response = updateBookingServices.updateBooking(bookingId);
    Assert.assertEquals(response.getStatusCode(), 200);
}
```

### Token Service

`GenerateToken.java` handles authentication token generation and management.

---

## ✨ Best Practices Implemented

✅ **Sonar Compliance** - No code smells or violations
✅ **Service Layer Pattern** - Clean separation of concerns
✅ **Private Final Fields** - Immutable service instances
✅ **HTTP Status Constants** - Avoid magic numbers
✅ **SLF4J Logging** - Professional logging instead of System.out
✅ **Descriptive Assertions** - Clear failure messages
✅ **RequestSpecBuilder** - Consistent request configuration
✅ **ResponseSpecBuilder** - Consistent response validation

---

## 📊 Request/Response Specifications

The framework uses RestAssured builders for consistency:

```java
@BeforeClass
public void setup() {
    RequestSpecBuilder requestSpecBuilder = new RequestSpecBuilder()
        .setContentType(ContentType.JSON);
    
    ResponseSpecBuilder responseSpecBuilder = new ResponseSpecBuilder()
        .expectContentType(ContentType.JSON);
    
    RestAssured.requestSpecification = requestSpecBuilder.build();
    RestAssured.responseSpecification = responseSpecBuilder.build();
}
```

---

## 🐛 Troubleshooting

### Issue: 403 Forbidden Error

**Cause**: Missing or expired authentication token

**Solution**:
```java
// Always generate token before protected operations
generateToken.generateToken();
```

### Issue: 404 Not Found

**Cause**: Wrong endpoint path or base URL

**Solution**:
- Verify base URL in service classes
- Check endpoint paths match API documentation
- Ensure API server is running

### Issue: Connection Timeout

**Cause**: Network issues or slow API response

**Solution**:
```java
// Increase timeout in RequestSpecBuilder
requestSpecBuilder.setConnectionTimeout(Duration.ofSeconds(10));
```

### Issue: Test Failures Due to Flaky Tests

**Solution**: Implement retry mechanism (recommended enhancement)

---

## 🎯 Recommended Enhancements (Priority Order)

### 1. **Test Data Management** (High Priority)
   - Implement Builder Pattern for test data
   - Create JSON fixtures for payloads
   - Use DataProviders for parameterized tests

### 2. **Environment Configuration** (High Priority)
   - Create `application.properties` files per environment
   - Support multiple environments (dev, staging, prod)
   - Externalize URLs and credentials

Example:
```properties
# config/dev.properties
api.base.url=https://restful-booker.herokuapp.com
api.timeout=5000
```

### 3. **API Response Schema Validation** (Medium Priority)
   - Integrate json-schema-validator
   - Validate response contracts
   - Ensure data consistency

### 4. **Enhanced Logging** (Medium Priority)
   - Configure SLF4J with Logback
   - Add request/response interceptors
   - Create detailed test execution logs

### 5. **Test Reporting** (Medium Priority)
   - Integrate ExtentReports for HTML reports
   - Add Allure Reports for detailed analytics
   - Include screenshots and logs in reports

### 6. **Retry Mechanism** (Medium Priority)
   - Implement TestNG IRetryAnalyzer
   - Handle flaky test failures automatically
   - Track retry statistics

### 7. **Custom Exceptions** (Low Priority)
   - Create custom exception classes
   - Improve error handling
   - Better failure diagnostics

### 8. **Performance Testing** (Low Priority)
   - Add response time assertions
   - Monitor API performance metrics
   - Create performance baselines

### 9. **CI/CD Integration** (High Priority)
   - GitHub Actions workflow
   - Jenkins pipeline integration
   - Automated test execution on commits

### 10. **API Documentation** (Low Priority)
   - Document all endpoints
   - Create API usage guide
   - Maintain endpoint specifications

---

## 🔄 CI/CD Integration

### GitHub Actions Example

Create `.github/workflows/test.yml`:

```yaml
name: Run API Tests

on:
  push:
    branches: [ main, develop ]
  pull_request:
    branches: [ main ]

jobs:
  test:
    runs-on: ubuntu-latest
    
    steps:
    - uses: actions/checkout@v2
    
    - name: Set up JDK 11
      uses: actions/setup-java@v2
      with:
        java-version: '11'
    
    - name: Run tests
      run: mvn clean test
    
    - name: Publish test results
      if: always()
      uses: EnricoMi/publish-unit-test-result-action@v1
      with:
        files: target/surefire-reports/*.xml
```

---

## 📚 Code Examples

### Creating a New Test Class

```java
package testScript;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import services.CreateBookingServices;

public class MyNewApiTest {

    private CreateBookingServices bookingService;

    @BeforeClass
    public void setup() {
        bookingService = new CreateBookingServices();
    }

    @Test
    public void testGetBooking() {
        Response response = bookingService.getBooking(1);
        
        Assert.assertEquals(response.getStatusCode(), 200);
        Assert.assertNotNull(response.jsonPath().get("firstname"));
    }
}
```

### Creating a New Service Class

```java
package services;

import base.APIControlActions;
import io.restassured.response.Response;

public class MyNewApiServices extends APIControlActions {

    public Response getMyData(int id) {
        return given()
            .baseUri("https://api.example.com")
            .when()
            .get("/endpoint/" + id)
            .then()
            .extract()
            .response();
    }
}
```

---

## 📞 Support & Contribution

### Contributing Guidelines

1. Follow the existing service layer pattern
2. Maintain Sonar code quality compliance
3. Use SLF4J for logging (no System.out.println)
4. Add meaningful assertion messages
5. Write descriptive test method names
6. Document complex test scenarios

### Code Review Checklist

- [ ] No hardcoded values (use constants)
- [ ] SLF4J logging implemented
- [ ] Sonar warnings resolved
- [ ] Assertions have meaningful messages
- [ ] Service layer pattern followed
- [ ] No unused imports
- [ ] No commented-out code

### Contact

For issues or questions:
- Contact the QA team
- Create an issue in the repository
- Review existing documentation

---

## 📄 License

[Add your license information here]

---

## 🙏 Acknowledgments

Built with:
- RestAssured for API testing
- TestNG for test execution
- Maven for build management
- IntelliJ IDEA for development

---

## 📅 Last Updated

December 15, 2025

---

## Quick Reference Cheat Sheet

```bash
# Build
mvn clean install

# Run all tests
mvn test

# Run specific test
mvn test -Dtest=AssertionsFrameworkTest

# View logs
mvn test -X

# Generate reports
mvn surefire-report:report

# Skip tests
mvn install -DskipTests

# Clean build
mvn clean
```

---

**Happy Testing! 🚀**

