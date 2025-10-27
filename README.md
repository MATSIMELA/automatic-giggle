SauceDemo Playwright Automation Framework

Tech Stack: Java 17 • Playwright 1.47 • TestNG 7.9.0 • Allure 2.26.0 • Maven 3.9+

Overview

This project is a UI automation framework built for smoke-testing the web app
https://www.saucedemo.com/v1/

It demonstrates:

Functional web automation using Playwright for Java

Modular Page Object Model (POM) structure

Execution with TestNG

Dual reporting: Allure HTML dashboard + TestNG emailable report

Configurable browsers (Chromium / Chrome / Edge / Firefox / WebKit) and headless mode

Project Structure
saucedemo-playwright/
│
├── pom.xml
├── README.md
│
├── src/
│   ├── main/java/utils/
│   │   ├── BrowserFactory.java
│   │   └── ConfigReader.java
│   │
│   └── test/java/
│       ├── base/TestBase.java
│       ├── listeners/AllureListener.java
│       ├── pages/
│       │   ├── LoginPage.java
│       │   ├── HomePage.java
│       │   └── CartPage.java
│       └── tests/
│           ├── LoginTest.java
│           ├── AddToCartTest.java
│           └── LogoutTest.java
│
└── src/test/resources/
    ├── config.properties
    └── testng.xml

Configuration

Edit src/test/resources/config.properties to control execution:

baseUrl=https://www.saucedemo.com/v1/
browser=chrome        # options: chrome, edge, chromium, firefox, webkit
headless=false        # set true for CI or silent runs
username=standard_user
password=secret_sauce

Installation & Setup
Prerequisites
Tool	Version	Notes
Java JDK	≥ 17	Add to PATH
Maven	≥ 3.8	Verify with mvn -v
Node.js + npm	≥ 18	Required for Allure (npm -v)
Allure CLI	—	Install via npm install -g allure-commandline
Verify setup
java -version
mvn -v
node -v
npm -v
allure --version

Execution
Run all tests
mvn clean test

Run a single suite/class
mvn clean test -Dtest=LoginTest

Run with parameters (e.g., headless mode)

Edit config.properties or override via Maven:

mvn clean test -Dheadless=true

 Reporting
 1. TestNG Built-In Report

After execution, results are stored in:

target/surefire-reports/


Open either file in your browser:

File	Description
emailable-report.html	Compact summary — perfect for submissions
index.html	Detailed report with class-wise breakdowns

PowerShell shortcut:

cd "target\surefire-reports"
start emailable-report.html

2. Allure HTML Report

If Allure CLI is installed:

allure serve allure-results


This command launches an interactive HTML dashboard showing:

Step-by-step logs

Attached screenshots on failure

Execution timeline & environment details

Smoke Test Coverage
ID	Test	Description
SMK-01	LoginTest	Valid & invalid login verification
SMK-02	AddToCartTest	Add first product to cart and confirm
SMK-03	LogoutTest	Logout from cart page and verify login screen
Screenshots

Captured automatically on test failure by AllureListener

Stored in /allure-results

Linked to corresponding failed steps in the Allure dashboard

Tips

Use browser=chrome for real Chrome; chromium for Playwright’s default build.

Set headless=true for faster CI runs.

To clean old results before each run:

mvn clean


Combine execution + report in one line:

mvn clean test && allure serve allure-results

Expected Output
Launching default Chromium browser...
Menu button clicked!
Logout link clicked!
Successfully logged out — login form visible again!
[INFO] BUILD SUCCESS


Then open the HTML report (TestNG or Allure) to review the test summary and screenshots.

Author: Jerry Moloi