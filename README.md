# SauceDemo Test Automation Framework

This project contains automated test framework for the website [https://www.saucedemo.com/](https://www.saucedemo.com/). It is built using TestNG and the Page Object Model (POM).

---

## Task Description

The framework is designed to automate and validate the following use cases for the login functionality:

*   **UC-1: Test Login form with empty credentials**
    *   Verifies that the correct error message ("Epic sadface: Username is required") is displayed when attempting to log in with no username or password.

*   **UC-2: Test Login form with an empty password**
    *   Verifies that the correct error message ("Epic sadface: Password is required") is displayed when a username is provided but the password field is left empty.

*   **UC-3: Test Login form with valid credentials**
    *   Uses a DataProvider to test successful login for all "Accepted usernames" listed on the site.
    *   Validates that after a successful login, the user is navigated to the dashboard and the page title is "Swag Labs".

## Technologies and Design Patterns

*   **Test Automation Tool:** Selenium WebDriver
*   **Project Builder:** Maven
*   **Test Runner:** TestNG
*   **Browsers:** Chrome, Firefox (Configured for parallel execution)
*   **Locators:** CSS Selectors
*   **Assertions:** AssertJ
*   **Logging:** SLF4J with Logback
*   **Design Patterns:**
    *   **Page Object Model (POM):** Separates UI locators and actions from test logic for maintainability.
    *   **Singleton:** Used in `DriverFactory` to ensure a single, controlled point for WebDriver creation.
    *   **Strategy:** Used in `DriverFactory` to cleanly manage the creation of different browser drivers (Chrome vs. Firefox).
    *   **Factory:** `DriverFactory` acts as a factory for creating WebDriver instances.

## Key Features

*   **Parallel Execution:** The `testng.xml` suite is configured to run tests on Chrome and Firefox simultaneously, significantly reducing execution time.
*   **Thread Safety:** The `DriverFactory` uses a `static ThreadLocal<WebDriver>` to ensure each parallel test thread gets its own isolated browser instance, preventing test interference.
*   **Data-Driven Testing:** A dedicated `DataProviders` class is used to supply test data, making it easy to manage and reuse data across tests.
*   **Centralized Configuration:** A `Constants` class is used to manage static test data like URLs and expected messages, making the framework easy to update.

## How to Run the Tests

1.  Ensure you have Java and Maven installed and configured on your system PATH.
2.  Clone the repository.
3.  Open a terminal or command prompt in the project's root directory.

#### **Run via Maven (Recommended)**
Execute the following command to clean the project and run the full test suite as defined in `testng.xml`:
```bash
mvn clean test