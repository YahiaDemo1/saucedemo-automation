# Sauce Demo Automation Framework

This project is a robust test automation framework for [Sauce Demo](https://www.saucedemo.com/), built using **Selenium WebDriver**, **TestNG**, and **Maven**. It follows the **Page Object Model (POM)** design pattern and integrates **Allure Report** for comprehensive test reporting.

## 🛠️ Technology Stack
- **Language:** Java 11+
- **Build Tool:** Maven
- **Test Framework:** TestNG
- **Web Automation:** Selenium WebDriver (v4.x)
- **Reporting:** Allure Report
- **Browser Management:** WebDriverManager

## 🚀 Prerequisites
Ensure you have the following installed on your machine:
- Java JDK 11 or higher
- Apache Maven
- Chrome Browser (latest version recommended)

## 📂 Project Structure
```
saucedemo-automation/
├── src/
│   ├── main/java/com/saucedemo/pages/    # Page Objects (Locators & Actions)
│   └── test/java/com/saucedemo/
│       ├── base/                         # BaseTest (Setup/Teardown)
│       └── tests/                        # Test Classes
├── pom.xml                               # Dependencies & Plugins
├── testng.xml                            # Test Suite Configuration
└── README.md                             # Project Documentation
```

## 🏃‍♂️ How to Run Tests

### Run All Tests
Navigate to the project directory and run:
```bash
mvn test
```

### Run Specific Test Class
```bash
mvn -Dtest=LoginTest test
```

## 📊 Generating Reports

### Serve Report (Recommended)
This command generates the Allure report and opens it in your default browser automatically.
```bash
mvn allure:serve
```

### Generate Static Report
To generate the report files in `target/site/allure-maven-plugin`:
```bash
mvn allure:report
```
*Note: Opening the static `index.html` directly from the file system might not render correctly in some browsers due to security restrictions. Use `mvn allure:serve` for the best experience.*

## 📝 Test Scenarios Covered
- **Valid Login:** Verifies successful login and redirection to inventory.
- **Invalid Login:** Verifies error messages for incorrect credentials.
- **Locked Out User:** Verifies handling of locked-out accounts.
