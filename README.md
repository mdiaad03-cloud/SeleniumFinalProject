# Selenium Web UI Automation — Automation Exercise

**Badr University in Assiut (BUA)**  
*School of Artificial Intelligence & Data Management — Software Testing Final Project*

---

## 1. Selected Website & Project Scope

- **Target Website:** [Automation Exercise](https://automationexercise.com/)
- **Domain:** Full-featured E-Commerce practice web application designed for UI test automation.
- **Objective:** Design, implement, execute, and document an integrated **21-test JUnit 5 + Selenium WebDriver** suite across all 5 core E-Commerce functional areas, applying **Equivalence Partitioning (EP)** and **Boundary Value Analysis (BVA)**.

---

## 2. Tech Stack & Test Environment

| Component | Version / Specification |
|---|---|
| **Programming Language** | Java 17 (OpenJDK Temurin 17.0.17) |
| **Build & Dependency Manager** | Apache Maven 3.9.9 (`pom.xml`) |
| **Browser Automation** | `org.seleniumhq.selenium:selenium-java:4.54.0` (Selenium Manager) |
| **Testing Framework** | `org.junit.jupiter:junit-jupiter:5.14.5` (`@BeforeEach`, `@Test`, `@AfterEach`) |
| **Test Runner Plugin** | `maven-surefire-plugin:3.5.2` |
| **IDE** | Eclipse IDE for Java Developers (2026-09) |
| **Target Browser** | Google Chrome (Desktop Maximized) |

---

## 3. Team Structure & Feature Allocation (5 Students — All 5 Modules Integrated)

Each of the 5 team members owns one distinct functional area, developed on a dedicated Git branch and merged via Pull Request into `main` (21 total JUnit 5 test cases across the team):

| # | Team Member | Assigned Functional Area | Target Routes | Test Class (`src/test/java/com/bua/automation`) | Tests | Git Branch & PR |
|---|---|---|---|---|---|---|
| 1 | **Mohamed Khaled** | **User Registration (Signup)** | `/login`, `/signup` | `RegistrationTests.java` | 4 | `feature/mohamed-khaled-registration` (PR #6 — Merged) |
| 2 | **Mohamed Arab Abdelghany** | **User Login & Logout** | `/login`, `/logout` | `LoginTests.java` | 5 | `feature/mohamed-arab-login` (PR #2 — Merged) |
| 3 | **Mohamed Raafat** | **Products, Search & Review** | `/products`, `/product_details/1` | `ProductsTests.java` | 4 | `feature/mohamed-raafat-products` (PR #5 — Merged) |
| 4 | **Mohamed Abdelrasoul** | **Shopping Cart & Quantity** | `/product_details/1`, `/view_cart` | `CartTests.java` | 4 | `mohamed-abdalrasoul/cart` (PR #3 & #4 — Merged) |
| 5 | **Mohamed Diaa** | **Checkout & Place Order** | `/view_cart`, `/checkout`, `/payment` | `OrderTests.java` | 4 | `feature/mohamed-diaa-orders` (PR #1 — Merged) |

---

## 4. Project Structure

```text
SeleniumFinalProject/
├── pom.xml
├── README.md
├── BUA_Selenium_Final_Project_Report.pdf
├── CartTestReport.md
├── OrderTestReport.md
├── docs/
│   ├── BUA_Selenium_Final_Project_Report.pdf
│   ├── BUA_Selenium_Automation_Presentation.pptx
│   ├── BUA_Selenium_Automation_Presentation.html
│   ├── PRESENTATION_SPEAKER_GUIDE.md
│   └── evidence/
└── src/
    └── test/java/com/bua/automation/
        ├── RegistrationTests.java  # User Registration (4 tests) - Mohamed Khaled
        ├── LoginTests.java         # User Login & Logout (5 tests) - Mohamed Arab Abdelghany
        ├── ProductsTests.java      # Products, Search & Review (4 tests) - Mohamed Raafat
        ├── CartTests.java          # Shopping Cart & Quantity BVA (4 tests) - Mohamed Abdelrasoul
        └── OrderTests.java         # Checkout & Place Order (4 tests) - Mohamed Diaa
```

---

## 5. Setup & Importing into Eclipse

1. **Clone the Repository:**
   ```bash
   git clone https://github.com/mdiaad03-cloud/SeleniumFinalProject.git
   cd SeleniumFinalProject
   ```
2. **Import into Eclipse IDE:**
   - Ensure **JDK 17** is configured under `Window -> Preferences -> Java -> Installed JREs`.
   - Go to `File -> Import... -> Maven -> Existing Maven Projects -> Next`.
   - Select the `SeleniumFinalProject` directory, keep `pom.xml` checked, and click **Finish**.
   - Right-click the project -> `Maven -> Update Project... -> OK`.
3. **Note on `LoginTests.java` Credentials Policy:**
   - Per Responsible Testing Rules (never committing credentials to Git), `LoginTests.java` intentionally leaves `String password = "";` blank in version control.
   - Before running `validLoginTest` and `logoutTest` during live lab demonstration, enter the disposable demo-account password locally in Eclipse without committing it.

---

## 6. How to Run the Tests

### Option A — Eclipse IDE (Recommended for Live Lab Demonstration)
1. Expand `src/test/java` -> `com.bua.automation` in **Package Explorer**.
2. Right-click `com.bua.automation` (to run the full 21-test integrated suite) or right-click any individual `*Tests.java` class.
3. Choose `Run As -> JUnit Test` and inspect results in the **JUnit View**.

### Option B — Maven CLI
```bash
# Run the complete integrated 5-class suite (21 JUnit 5 tests)
mvn test

# Run an individual member's test class
mvn test -Dtest=RegistrationTests
mvn test -Dtest=LoginTests
mvn test -Dtest=ProductsTests
mvn test -Dtest=CartTests
mvn test -Dtest=OrderTests
```
