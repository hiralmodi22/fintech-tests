# Fintech Test Automation Framework

This repository contains a test automation framework developed for a hypothetical fintech company’s microservices architecture. The framework is built using Java, Selenium, Rest Assured, TestNG, Maven, and Allure reporting, following the Page Object Model (POM) design pattern. It supports API and UI testing. 

## Overview

The framework includes:
- **API Test Suite**: Tests CRUD operations, error scenarios, data validation, and authentication/authorization using Rest Assured.
- **UI Test Suite**: Validates user registration and transaction flows with Selenium, leveraging POM.
- **Test Utilities**: Provides API utilities, configuration loaders, Selenium helpers, and test data factories.
- **Reporting**: Generates Allure reports with screenshots for UI failures and API response logging.

## Prerequisites

- **Java 17** or higher
- **Maven** (for build and dependency management)
- **Chrome Browser** with compatible ChromeDriver

## Setup Instructions

1. **Clone the Repository and navigate to the directory**
   ```bash
   git clone git@github.com:hiralmodi22/fintech-tests.git # or 
   git clone https://github.com/hiralmodi22/fintech-tests.git
   cd fintech-test-framework
   ```

2. **Install Dependencies**
   Run the following command to download all required libraries:
   ```bash
   mvn clean install
   ```

3. **Configure Environment**
   - Update `src/test/resources/config_dev.properties` or `config_staging.properties` with your application details:
     ```
     base.url=http://localhost:3000
     api.key=api-key
     ```
   - Ensure ChromeDriver is installed and accessible in your system PATH.

4. **Run Tests**
   Execute the tests using Maven:
   ```bash
   mvn test -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml # defaults to dev env
   ```
   The tests can run on different environments like dev, staging
   ```bash
   mvn clean test -Pdev -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml # run tests on dev
   mvn clean test -Pstaging -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml # run tests on staging
   mvn clean test -Pdev -Dtest=com.fintech.tests.UI.UserUiTests -Dsurefire.suiteXmlFiles=src/test/resources/testng.xml # run a single test class on dev 
   ```
   To Run one test class
    ```bash
   mvn test -Dtest=com.fintech.tests.UI.UserUiTests 
   ```
   **Note:** Tests are expected to fail as there is no actual server running to test against.     


## Project Structure

- `src/main/java/`: Main application code.
- `src/test/java/com.fintech/`
  - `pages/`: Page Object Model classes `TransactionPage.java`, `UserRegistrationPage.java`.
  - `tests/API/`: API test classes `TransactionApiTests.java`, `UserApiTests.java`.
  - `tests/UI/`: UI test classes `BaseUiTest.java`, `TransactionUiTests.java`, `UserUiTests.java`.
  - `utils/`: Utility classes `APIUtils.java`, `ConfigLoader.java`, `SeleniumUtils.java`, `TestDataFactory.java`.
- `src/test/resources/`: Configuration and test files
  - `config_dev.properties`: Development environment settings.
  - `config_staging.properties`: Staging environment settings.
  - `log4j2.xml`: Logging configuration.
  - `testng.xml`: TestNG suite configuration.
- `pom.xml`: Maven build file with dependencies and plugins.
- `README.md`: Project documentation.

## Usage

### API Test Suite
- **CRUD Operations**: Tests `POST /api/users`, `GET /api/users/:id`, `POST /api/transactions`, and `GET /api/transactions/:userId` using Rest Assured.
- **Error Scenarios**: Validates error responses (e.g., invalid data, unauthorized access).
- **Data Validation**: Ensures correct JSON structure and data types.
- **Authentication/Authorization**: Tests API key or token-based access.

### UI Test Suite
- **User Registration Flow**: Automates registration using `UserRegistrationPage` and `UserUiTests`.
- **Transaction Creation Flow**: Validates transaction submission with `TransactionPage` and `TransactionUiTests`.
- **Error Message Validation**: Checks error messages for invalid inputs.

### Test Utilities
- **Test Data Factory**: Generates mock data for users, transactions in `TestDataFactory.java`.
- **Helper Functions**: Includes API request utilities `APIUtils.java` and Selenium helpers `SeleniumUtils.java`.
- **Environment Configuration**: Switches between environments via `ConfigLoader.java` and property files.
- **Custom Assertions**: Extended in test classes as needed.

### Reporting
- **Allure Reports**: Generated after test execution with detailed results.
- **Screenshots**: Captured for UI test failures via `SeleniumUtils`.
- **API Response Logging**: Logged using Log4j2 configuration.

To view the Allure report after running tests:
```bash
mvn allure:report
mvn allure:serve
```



