# SauceDemo Automation Framework 🚀

This project contains an **automation testing framework** for [SauceDemo](https://www.saucedemo.com/) built using **Selenium WebDriver**, **Java**, and **TestNG**.  
It is designed with a modular structure following Page Object Model (POM) to ensure **scalability**, **readability**, and **maintainability**.

---

## 🔧 Tech Stack
- **Java 11+**
- **Selenium WebDriver**
- **TestNG** (or JUnit, update if using)
- **Maven** (for dependency management & build)
- **Page Object Model (POM)**
- **Extent Reports** (optional if added for reporting)
- **GitHub Actions / Jenkins** (for CI/CD integration)

---

## 📂 Project Structure

saucedemo-automation/ │── src/test/java/ │   ├── pages/          # Page classes (POM design) │   ├── tests/          # Test classes │   ├── utils/          # Utility classes (driver setup, helpers, config) │── src/test/resources/ │   ├── testng.xml      # TestNG suite file │   ├── config.properties # Environment configurations │── pom.xml             # Maven dependencies │── README.md           # Project documentation

---

## ⚙️ Setup Instructions

### 1. Clone the repo
```bash
git clone https://github.com/<your-username>/saucedemo-automation.git
cd saucedemo-automation

2. Install dependencies

Make sure you have Java 11+ and Maven installed:

mvn clean install

3. Run tests

You can execute all tests using:

mvn test

Or run a specific suite via TestNG:

mvn test -DsuiteXmlFile=testng.xml


---

📊 Test Reports

After execution, reports will be generated under:

/test-output/index.html

(or /reports if using ExtentReports/Allure)


---

✅ Scenarios Covered

Login with valid & invalid credentials

Add products to cart

Remove products from cart

Checkout flow

Logout functionality

Sorting products



---

🚀 CI/CD Integration

This framework can be integrated with GitHub Actions, Jenkins, or any CI tool for automated test execution on each commit.

Example GitHub Actions workflow:

name: Run Selenium Tests

on: [push, pull_request]

jobs:
  test:
    runs-on: ubuntu-latest
    steps:
      - name: Checkout code
        uses: actions/checkout@v3
      - name: Set up JDK 11
        uses: actions/setup-java@v3
        with:
          java-version: '11'
          distribution: 'temurin'
      - name: Run Tests
        run: mvn clean test


---

🤝 Contribution

Feel free to fork this repo, raise issues, or submit pull requests to enhance the framework.


---

📜 License

This project is licensed under the MIT License.

👉 You just need to update:
- Whether you’re using **TestNG** or **JUnit**  
- Any extra tools (like **Allure** or **Extent Reports**)  
- Your GitHub repo link  

---
