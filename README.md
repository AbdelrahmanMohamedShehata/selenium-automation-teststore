🧪 Test Store Web Automation Testing
📌 Project Overview
The Test Store Automation Testing Framework is a comprehensive, maintainable, and scalable automated testing solution designed to validate the Test Store e-commerce web application.

🛠 Tech Stack
Technology / Tool	Purpose
Java	Main programming language
Selenium WebDriver	Web UI automation
TestNG	Test execution and management
Maven	Build automation and dependency management
Allure Reports	Rich and interactive reporting
Log4j2	Logging framework
Git	Version control and code collaboration
JSON	Data-driven testing

✅ Key Features
Modular design with Page Object Model (POM): clean, reusable, and maintainable codebase.
Centralized Driver Factory: supports cross-browser setup and configuration.
Custom Listeners: integrated with TestNG for logging, screenshot capture, and reporting.
Data-driven testing with JSON: flexible and easy test data management.
Parallel test execution: reduces overall execution time.
Profile-based execution (Maven Profiles): run targeted suites like E2E, Smoke, Valid, Invalid, or Parallel.
Integrated logging with Log4j2: structured logs for better debugging.
Utility classes for common actions: reusable methods for waits, configurations, screenshots, and data handling.
Allure Reporting: detailed, interactive reports with screenshots and logs.
Jenkins CI/CD pipeline: automated build and test execution.
Scalable TestNG XML suites: multiple suites for regression, smoke, and scenario-based testing.
🔍 Test Coverage
This section summarizes the key modules and functionalities tested in the project to ensure the application works as expected.

Login: Valid/invalid login, error messages, successful login.
Home Page: Page verification, navigation, product overview.
Search : valid/invalid search.
Product : valid/invalid quantity validation.
Shopping Cart: Add/update/remove products.
Checkout : Multi-step checkout, user details, payment simulation.
Order confirmation: Review order summary and success order message.
Logout : logout the user successfully.

⚙️ Prerequisites
Before running the tests, make sure you have the following installed on your machine:

Java 21 (set JAVA_HOME properly).
Maven 3.9+ for build & test execution.
Allure Commandline for generating test reports.
Git for cloning the repository.

▶️ How to Run
Clone the repository:
git clone https://github.com/AbdelrahmanMohamedShehata/selenium-automation-teststore.git

📊 Allure Reports :
To generate and view Allure reports after test execution, run:

 allure serve test-results/allure-results
To generate and view Allure reports after test execution, run:

mvn allure:serve
