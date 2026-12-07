# Telecom REST API Automation Framework

##  Project Overview

This project is a **REST API Automation Framework** developed using Java, REST Assured, TestNG and Maven to automate API testing for a Telecom application.

The framework includes automated test classes for User and Contact modules, demonstrating API test organization, test execution using TestNG, and reporting integration using Extent Reports.

The project focuses on building practical API automation skills, validating service behavior and organizing reusable API test scripts.

##  Technology Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| REST Assured 5.5.0 | REST API automation |
| TestNG 7.7.1 | Test execution and assertions |
| Maven | Dependency management |
| JSON | Request and response data handling |
| JSON Schema Validator | JSON schema validation support |
| Extent Reports 5.0.9 | Test execution reporting |
| Apache POI | Excel file handling |
| Log4j 2 | Logging |
| Eclipse IDE | Development environment |

## Key Features

- **REST API Automation:** Automates API testing using REST Assured.
- **User Module Testing:** Includes automated test coverage for User-related API operations.
- **Contact Module Testing:** Includes automated test coverage for Contact-related API operations.
- **TestNG Integration:** Organizes and executes test classes using TestNG.
- **Extent Reports:** Integrates Extent Reports for execution reporting.
- **JSON Handling:** Supports JSON request and response data processing.
- **JSON Schema Validation:** Includes the REST Assured JSON Schema Validator dependency.
- **Maven Integration:** Manages project dependencies and libraries.
- **Logging Support:** Uses Log4j for logging.

##  Project Structure

```text
TeleComRestAssuredFramework-n-/
│
├── src/
│   └── test/
│       └── java/
│           └── com/
│               ├── tests/
│               │   ├── UserTest.java
│               │   └── ContactTest.java
│               │
│               └── listeners/
│                   └── ExtentTestNGListener.java
│
├── Reports/
│
├── test-output/
│
├── pom.xml
│
└── testng.xml
```

##  Prerequisites

Ensure the following tools are installed:

- Java JDK
- Eclipse IDE or another Java IDE
- Apache Maven
- TestNG plugin (if executing through Eclipse)

##  How to Execute the Tests

### Step 1: Clone the Repository

```bash
git clone https://github.com/HarshiniDiwakar/TeleComRestAssuredFramework-n-.git
```

### Step 2: Import the Project into Eclipse

1. Open Eclipse IDE.
2. Navigate to File → Import.
3. Select Existing Maven Projects.
4. Browse and select the cloned repository.
5. Click Finish.

### Step 3: Update Maven Dependencies

1. Right-click the project.
2. Select Maven → Update Project.
3. Wait for Maven to download the required dependencies.

### Step 4: Execute the TestNG Suite

1. Locate `testng.xml` in the project.
2. Right-click the file.
3. Select Run As → TestNG Suite.

The TestNG suite executes the following test classes:

- `UserTest`
- `ContactTest`

### Step 5: Review Test Execution Results

- Check the TestNG execution results.
- Review the generated Extent Reports.
- Examine test output and execution details.

## 🧪 Test Suite Configuration

The project uses `testng.xml` to configure test execution.

The suite includes:

- Suite name: `TelecomRestAssuredSuite`
- User API test class: `UserTest`
- Contact API test class: `ContactTest`
- Extent reporting listener: `ExtentTestNGListener`

##  Reporting

Extent Reports is integrated with TestNG through a custom listener.

The reporting integration supports organized test execution reporting. Generated report location and naming depend on the listener configuration.

##  Learning Outcomes

Through this project, I gained practical experience in:

- Automating REST API tests using REST Assured and Java.
- Organizing API test scripts using TestNG.
- Managing project dependencies using Maven.
- Working with JSON data in API testing.
- Understanding JSON Schema Validation.
- Integrating Extent Reports with TestNG listeners.
- Organizing API automation test suites.
- Working with logging and supporting test utilities.

##  Author

**Harshini Diwakar**

QA Engineer | Manual & Automation Testing

- GitHub: [HarshiniDiwakar](https://github.com/HarshiniDiwakar)
- LinkedIn: [Harshini Diwakar](https://www.linkedin.com/in/harshini-diwakar-059727201/)

---

⭐ If you find this project useful, feel free to explore the repository!
