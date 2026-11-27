# BlazeDemo Automation Framework

## 1. Project Overview

BlazeDemo Automation Framework is a Java-based web automation testing framework developed using Selenium WebDriver, TestNG and Maven.

The framework automates the flight booking functionality of the BlazeDemo demo application.

**Application URL:** https://blazedemo.com

## 2. Technologies Used

- Java 11
- Selenium WebDriver 4.27.0
- TestNG 7.10.2
- Maven
- ExtentReports 5.1.2
- Chrome Browser
- IntelliJ IDEA
- Git and GitHub

## 3. Framework Design

The project follows the Page Object Model (POM) design pattern to maintain reusable, readable and maintainable automation code.

### Project Structure

```text
BlazeDemoAutomation/
│
├── src/
│   └── test/
│       ├── java/
│       │   └── com/
│       │       └── blazedemo/
│       │           ├── base/
│       │           │   └── BaseTest.java
│       │           │
│       │           ├── listeners/
│       │           │   └── TestListener.java
│       │           │
│       │           ├── pages/
│       │           │   ├── HomePage.java
│       │           │   ├── ReservePage.java
│       │           │   ├── PurchasePage.java
│       │           │   └── ConfirmationPage.java
│       │           │
│       │           ├── tests/
│       │           │   ├── HomePageTest.java
│       │           │   ├── FlightSearchTest.java
│       │           │   └── FlightBookingTest.java
│       │           │
│       │           └── utils/
│       │               ├── ConfigReader.java
│       │               ├── ScreenshotUtils.java
│       │               └── TestDataProvider.java
│       │
│       └── resources/
│           └── config.properties
│
├── screenshots/
├── reports/
│   └── ExtentReport.html
│
├── testng.xml
├── pom.xml
└── README.md
```

## 4. Automated Test Scenarios

The framework currently executes the following test scenarios:

1. Verify Home Page Title
2. Verify Flight Search Functionality
3. Verify Flight Details and Prices
4. Verify Complete Flight Booking

### Flight Booking Workflow

- Open BlazeDemo application.
- Select departure city.
- Select destination city.
- Search available flights.
- Validate flight details.
- Select the cheapest available flight.
- Enter passenger details.
- Enter payment information.
- Complete flight booking.
- Validate booking confirmation and booking ID.

## 5. Framework Features

- Page Object Model (POM).
- Reusable page classes and methods.
- TestNG test execution.
- Maven dependency management.
- Configurable browser and application URL.
- Explicit waits for synchronization.
- Automatic browser setup and teardown.
- TestNG listener implementation.
- Automatic screenshots on test failures.
- ExtentReports HTML execution report.
- Flight price extraction and cheapest flight selection.
- Assertions for functional validation.

## 6. Configuration

Configuration is maintained in:

`src/test/resources/config.properties`

```properties
baseUrl=https://blazedemo.com
browser=chrome
explicitWait=15
headless=false
```

## 7. How to Execute the Project

### Prerequisites

- Java JDK 11 or compatible version.
- Maven installed and configured.
- Google Chrome installed.
- Matching ChromeDriver configured in the project environment.
- Git installed.

### Step 1: Clone the Repository

```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
```

### Step 2: Navigate to Project Directory

```bash
cd BlazeDemoAutomation
```

### Step 3: Execute Test Suite

```bash
mvn clean test
```

## 8. Test Execution Report

ExtentReports is integrated into the framework to generate an interactive HTML report.

**Report location:**

`reports/ExtentReport.html`

Open the report using:

```bash
xdg-open reports/ExtentReport.html
```

The report provides:

- Individual test case details.
- PASS, FAIL and SKIP status.
- Test execution information.
- Failure details.
- Screenshots attached to failed tests.

## 9. Screenshot Management

Screenshots are stored in the `screenshots/` directory.

The framework automatically captures screenshots when a test case fails through the TestNG listener.

## 10. Execution Results

Latest successful execution:

| Metric | Result |
|---|---:|
| Total Test Cases | 4 |
| Passed | 4 |
| Failed | 0 |
| Errors | 0 |
| Skipped | 0 |
| Build Status | SUCCESS |

## 11. Conclusion

The BlazeDemo Automation Framework demonstrates practical implementation of Selenium WebDriver automation using Java, TestNG, Maven and Page Object Model.

It covers flight search, flight detail validation, cheapest flight selection and end-to-end flight booking with automated test reporting.

The framework is designed to be reusable, maintainable and extendable for additional test scenarios.

