MeghaBank E2E Tests (Cucumber + Selenium)

This project contains end-to-end tests that exercise the React UI (http://localhost:3000) and backend.

Prerequisites:
 - Java 17
 - Maven
 - Chrome browser (for WebDriver) - WebDriverManager will download matching driver automatically
 - Ensure the backend (Spring Boot) is running on http://localhost:8080 and the React UI is running on http://localhost:3000

Run tests:
  mvn -U test

Notes:
 - Tests run Chrome in headless mode by default. Remove headless flags in UiSteps.java to see browser.
 - If tests cannot find elements, ensure the UI structure matches the selectors (placeholders and response-area class).
