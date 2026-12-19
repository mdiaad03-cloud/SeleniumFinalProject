# Selenium Web UI Automation — Automation Exercise

**Badr University in Assiut (BUA)**  
*School of Artificial Intelligence & Data Management — Software Testing Final Project*

---

## 1. Selected Website & Project Scope

- **Target Website:** [Automation Exercise](https://automationexercise.com/)
- **Domain:** Full-featured E-Commerce practice web application designed for UI test automation.
- **Objective:** Design, implement, execute, and document independent JUnit 5 + Selenium WebDriver automated UI tests covering 5 core functional areas using **Equivalence Partitioning (EP)** and **Boundary Value Analysis (BVA)**.

---

## 2. Tech Stack & Prerequisites

| Tool / Library | Version / Requirement |
|---|---|
| **Java (JDK)** | Java 17 |
| **Build Tool** | Apache Maven |
| **Selenium WebDriver** | `org.seleniumhq.selenium:selenium-java:4.54.0` |
| **Test Framework** | `org.junit.jupiter:junit-jupiter:5.14.5` |
| **IDE** | Eclipse IDE for Java Developers |
| **Browser** | Google Chrome (driver managed automatically by Selenium Manager) |

---

## 3. Team Structure & Feature Allocation

Each team member owns one distinct functional area, works on a dedicated `feature/<member-name>-<page-name>` branch, and implements **at least 3 independent JUnit 5 test cases** (Positive, Negative, and Boundary where applicable):

| # | Team Member | Assigned Page / Functional Area | Target Routes | Test Class (`src/test/java/com/bua/automation`) | Git Feature Branch |
|---|---|---|---|---|---|
| 1 | *Mohamed Khaled* | **User Registration (Signup)** | `/login`, `/signup` | `RegistrationTests.java` | `feature/mohamed-khaled-registration` |
| 2 | **Mohamed Arab Abdelghany** | **User Login & Logout** | `/login` | `LoginTests.java` | `feature/mohamed-arab-login` |
| 3 | **Mohamed Raafat** | **Products & Search** | `/products`, `/product_details/{id}` | `ProductsTests.java` | `feature/mohamed-raafat-products` |
| 4 | **Mohamed Abdelrasoul** | **Shopping Cart & Quantity** | `/product_details/{id}`, `/view_cart` | `CartTests.java` | `feature/mohamed-abdelrasoul-cart` |
| 5 | **Mohamed Diaa** | **Checkout & Place Order** | `/view_cart`, `/checkout`, `/payment`, `/payment_done` | `OrderTests.java` | `feature/mohamed-diaa-orders` |

---

## 4. Project Structure

```text
SeleniumFinalProject/
├── pom.xml
├── README.md
└── src/
    ├── main/java/com/bua/automation/
    └── test/java/com/bua/automation/
        ├── RegistrationTests.java
        ├── LoginTests.java
        ├── ProductsTests.java
        ├── CartTests.java
        └── OrderTests.java
```

---

## 5. Setup & Importing into Eclipse

1. **Clone the Repository:**
   ```bash
   git clone https://github.com/mdiaad03-cloud/SeleniumFinalProject.git
   cd SeleniumFinalProject
   ```
2. **Import into Eclipse:**
   - Open **Eclipse IDE** (ensure **JDK 17** is configured under `Window -> Preferences -> Java -> Installed JREs`).
   - Go to `File -> Import... -> Maven -> Existing Maven Projects -> Next`.
   - Click **Browse**, select the cloned `SeleniumFinalProject` folder, keep `pom.xml` checked, and click **Finish**.
   - Right-click the project -> `Maven -> Update Project... -> OK` to ensure all dependencies are downloaded.

---

## 6. How to Run the Tests

### Option A — From Eclipse IDE (Recommended for Lab Presentation)
1. In **Project Explorer**, expand `src/test/java` -> `com.bua.automation`.
2. Right-click an individual test class (e.g., `OrderTests.java`) or right-click the whole `com.bua.automation` package to run the integrated suite.
3. Choose `Run As -> JUnit Test`.
4. View passed (green) and failed (red) assertions in the **JUnit View**.

### Option B — From Terminal (Maven CLI)
```bash
# Run the complete test suite
mvn test

# Run a single member's test class
mvn test -Dtest=OrderTests
```

---

## 7. Required Team GitHub Workflow & Testing Rules

> **Important:** Do **NOT** push directly to `main`. Every member must work on their own feature branch and merge via a reviewed Pull Request.

1. **Sync `main` and create your feature branch:**
   ```bash
   git checkout main
   git pull origin main
   git checkout -b feature/yourname-pagename
   ```
2. **Implement your test class under `src/test/java/com/bua/automation/`:**
   - Use JUnit 5 lifecycle annotations (`@BeforeEach`, `@Test`, `@AfterEach`).
   - Use **Explicit Waits** (`WebDriverWait` + `ExpectedConditions`) — avoid `Thread.sleep()`.
   - Ensure every test is **independent** and closes the browser (`driver.quit()`) in `@AfterEach`.
   - Use only **dummy/test data** (never enter real personal data, passwords, or payment details).
3. **Commit, Push, and Open a Pull Request:**
   ```bash
   git add src/test/java/com/bua/automation/YourPageTests.java
   git commit -m "Add JUnit 5 Selenium tests for <your-page>"
   git push -u origin feature/yourname-pagename
   ```
4. Open a **Pull Request (PR)** into `main` on GitHub, ask a teammate to review and approve it, then merge.
