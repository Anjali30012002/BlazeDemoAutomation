BlazeDemo Automation Framework

1. Project Overview

BlazeDemo Automation Framework is a Java-based web automation testing framework developed using Selenium WebDriver, TestNG and Maven.

The framework automates the flight booking functionality of the BlazeDemo demo application, covering flight search, flight selection, passenger details and end-to-end booking confirmation.

Application URL: https://blazedemo.com

GitHub Repository: https://github.com/Anjali30012002/BlazeDemoAutomation

2. Technologies Used

Java 11

Selenium WebDriver 4.27.0

TestNG 7.10.2

Maven

ExtentReports 5.1.2

Chrome Browser

IntelliJ IDEA

Git and GitHub

3. Framework Design

The project follows the Page Object Model (POM) design pattern to maintain reusable, readable and maintainable automation code.

Project Structure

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
│   └── Successful_Test_Execution.png
│
├── reports/
│   └── ExtentReport.html
│
├── testng.xml
├── pom.xml
└── README.md

4. Automated Test Scenarios

The framework currently executes the following test scenarios:

Verify Home Page Title.

Verify Flight Search Functionality.

Verify Flight Details and Prices.

Verify Complete Flight Booking.

Flight Booking Workflow

Open BlazeDemo application.

Select departure city.

Select destination city.

Search available flights.

Validate flight details.

Extract available flight prices.

Select the cheapest available flight.

Enter passenger details.

Enter payment information.

Complete flight booking.

Validate booking confirmation and booking ID.

5. Framework Features

Page Object Model (POM).

Reusable page classes and methods.

TestNG test execution.

Maven dependency management.

Configurable browser and application URL.

Explicit waits for synchronization.

Automatic browser setup and teardown.

TestNG listener implementation.

Automatic screenshots on test failures.

ExtentReports HTML execution report.

Flight price extraction and cheapest flight selection.

Assertions for functional validation.

Centralized configuration management.

Git and GitHub version control.

6. Configuration

Configuration is maintained in:

src/test/resources/config.properties

baseUrl=https://blazedemo.com
browser=chrome
explicitWait=15
headless=false

The configuration file allows the application URL, browser, explicit wait duration and headless execution setting to be maintained centrally.

7. How to Execute the Project

Prerequisites

Java JDK 11 or compatible version.

Maven installed and configured.

Google Chrome installed.

Matching ChromeDriver configured in the project environment.

Git installed.

Step 1: Clone the Repository

git clone https://github.com/Anjali30012002/BlazeDemoAutomation.git

Step 2: Navigate to Project Directory

cd BlazeDemoAutomation

Step 3: Execute Test Suite

mvn clean test

Step 4: Open Extent Report

xdg-open reports/ExtentReport.html

8. Test Execution Report

ExtentReports is integrated into the framework to generate an interactive HTML execution report.

Report Location:

reports/ExtentReport.html

The report provides:

Individual test case execution details.

PASS, FAIL and SKIP status.

Test execution information.

Failure details.

Screenshots attached to failed tests.

9. Execution Evidence

Screenshots and execution evidence are maintained in the screenshots/ directory.

The framework automatically captures screenshots when a test case fails through the TestNG listener.

Successful Test Execution

The following screenshot demonstrates the successful execution of the automated test suite.



10. Test Execution Results

Latest successful execution:

Metric

Result

Total Test Cases

4

Passed

4

Failed

0

Errors

0

Skipped

0

Build Status

SUCCESS

Execution Summary: All 4 automated test cases passed successfully.

11. Version Control

The project is maintained using Git and GitHub.

GitHub Repository:

https://github.com/Anjali30012002/BlazeDemoAutomation

Git is used for source code version control, while GitHub hosts the project and its documentation.

12. Conclusion

The BlazeDemo Automation Framework demonstrates a structured approach to web automation testing using Java, Selenium WebDriver, TestNG, Maven and the Page Object Model.

It covers flight search, flight detail validation, cheapest flight selection and end-to-end flight booking, supported by automated test execution reporting and screenshot evidence.

The framework is designed to be reusable, maintainable and extendable for additional automation scenarios.

Project Status: Successfully implemented and executed.