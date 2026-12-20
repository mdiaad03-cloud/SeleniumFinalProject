<div align="center">

# 🧪 Automation Exercise — Selenium Web UI Test Suite

### JUnit 5 · Selenium WebDriver · Equivalence Partitioning · Boundary Value Analysis

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://adoptium.net/)
[![Selenium](https://img.shields.io/badge/Selenium-4.54.0-43B02A?style=for-the-badge&logo=selenium&logoColor=white)](https://www.selenium.dev/)
[![JUnit 5](https://img.shields.io/badge/JUnit%205-24%20Test%20Cases-25A162?style=for-the-badge&logo=junit5&logoColor=white)](https://junit.org/junit5/)
[![Maven](https://img.shields.io/badge/Maven-3.9.9-C71A36?style=for-the-badge&logo=apachemaven&logoColor=white)](https://maven.apache.org/)
[![Eclipse](https://img.shields.io/badge/Eclipse-2026--09-2C2255?style=for-the-badge&logo=eclipseide&logoColor=white)](https://www.eclipse.org/)
[![Chrome](https://img.shields.io/badge/Google%20Chrome-WebDriver-4285F4?style=for-the-badge&logo=googlechrome&logoColor=white)](https://www.google.com/chrome/)

**An integrated 5-member Web UI test automation suite for the BUA Software Testing course. Every student owns one distinct functional module of [Automation Exercise](https://automationexercise.com/), covering 24 independent JUnit 5 + Selenium WebDriver tests designed with Equivalence Partitioning (EP) and Boundary Value Analysis (BVA).**

*Badr University in Assiut (BUA) — School of Artificial Intelligence & Data Management*

[Architecture](#-test-architecture) •
[Customer Flow](#-e-commerce-journey-under-test) •
[Team & PRs](#-team--feature-allocation) •
[24 Test Cases](#-complete-test-coverage-24-tests) •
[EP & BVA](#-test-design-ep--bva) •
[Quick Start](#-quick-start-guide) •
[Git Workflow](#-git-workflow)

</div>

---

## 🏗️ Test Architecture

Each of the 5 test classes under `src/test/java/com/bua/automation` runs in isolated browser sessions (`@BeforeEach` → `@Test` → `@AfterEach`), so every test is repeatable in any execution order with zero shared browser state.

```mermaid
flowchart TB
    subgraph Suite["JUnit 5 Test Suite — com.bua.automation (24 Tests)"]
        Reg["📝 RegistrationTests (3)<br/>Signup & HTML5 Validation"]
        Log["🔐 LoginTests (5)<br/>Authentication & Logout"]
        Prd["🛍️ ProductsTests (8)<br/>Catalog, Search & Reviews"]
        Crt["🛒 CartTests (4)<br/>Cart State & Quantity BVA"]
        Ord["💳 OrderTests (4)<br/>Checkout & Dummy Payment"]
    end

    subgraph Lifecycle["Independent Per-Test Lifecycle"]
        Before["@BeforeEach<br/>new ChromeDriver() · Waits · Window Setup"]
        Test["@Test<br/>DOM Locators → Waits → JUnit 5 Assertions"]
        After["@AfterEach<br/>driver.quit()"]
    end

    SUT[("🌐 https://automationexercise.com<br/>Approved Practice E-Commerce Platform")]

    Suite --> Before --> Test --> After
    Test -->|Selenium WebDriver 4.54.0 + Selenium Manager| SUT
```

---

## 🔄 E-Commerce Journey Under Test

```mermaid
sequenceDiagram
    actor User as 👤 Synthetic Test User
    participant Site as 🌐 automationexercise.com

    User->>Site: /login → /signup — Create & delete disposable account (RegistrationTests)
    User->>Site: /login → /logout — Valid/invalid sign-in & session logout (LoginTests)
    User->>Site: /products → /product_details/1 — Catalog, search filters & reviews (ProductsTests)
    User->>Site: /product_details/1 → /view_cart — Add, min="1" quantity BVA & delete (CartTests)
    User->>Site: /checkout → /payment — Address review & synthetic card order (OrderTests)
    Site-->>User: "ORDER PLACED!" confirmation
```

---

## 👥 Team & Feature Allocation

All **5/5 modules** are implemented by their assigned team members and merged into `main` via GitHub Pull Requests:

| # | Team Member | GitHub Account | Assigned Functional Area | Routes | Test Class | Tests | Branch & Merged PR |
| :---: | :--- | :--- | :--- | :--- | :--- | :---: | :--- |
| 1 | **Mohamed Khaled** | `mohamedkhaled3062006s-creator` | **User Registration** | `/login`, `/signup` | `RegistrationTests.java` | **3** | `mohamed-khaled/RegistrationTests` (PR #9, #10) |
| 2 | **Mohamed Arab Abdelghany** | `araby4359-create` | **Login & Logout** | `/login`, `/logout` | `LoginTests.java` | **5** | `feature/mohamed-arab-login` (PR #2) |
| 3 | **Mohamed Rafat** | `0xRafat` | **Products, Search & Review** | `/products`, `/product_details/1` | `ProductsTests.java` | **8** | `feature/mohamed-rafat-products` (PR #8) |
| 4 | **Mohamed Abdelrasoul** | `m7mddgg` | **Shopping Cart & Quantity** | `/product_details/1`, `/view_cart` | `CartTests.java` | **4** | `mohamed-abdalrasoul/cart` (PR #3, #4) |
| 5 | **Mohamed Diaa** | `mdiaad03-cloud` | **Checkout & Place Order** | `/view_cart`, `/checkout`, `/payment` | `OrderTests.java` | **4** | `feature/mohamed-diaa-orders` (PR #1) |

---

## ✅ Complete Test Coverage (24 Tests)

### 📝 1. `RegistrationTests` — Mohamed Khaled (3 Tests)
| Method | Type | Verification Summary |
| :--- | :---: | :--- |
| `registerNewUser` | Positive | Creates a unique synthetic `@example.com` user, verifies `account-created`, and deletes the account |
| `emptyName` | Negative / BVA | Leaves required `signup-name` empty (`0` chars) and asserts non-empty HTML5 `validationMessage` |
| `invalidEmail` | Negative | Enters `"invalid-email"` (missing `@`) and asserts browser email validation blocks submission |

### 🔐 2. `LoginTests` — Mohamed Arab Abdelghany (5 Tests)
| Method | Type | Verification Summary |
| :--- | :---: | :--- |
| `validLoginTest` | Positive | Logs in with valid account credentials and asserts `"Logged in as"` in header |
| `wrongPasswordTest` | Negative | Submits wrong password and asserts `"Your email or password is incorrect!"` |
| `unregisteredEmailTest` | Negative | Submits unknown email and asserts `"Your email or password is incorrect!"` |
| `emptyFieldsTest` | Negative / BVA | Clicks Login with empty fields (`0` chars) and verifies URL stays on `/login` |
| `logoutTest` | Positive | Logs in, clicks `/logout`, and verifies `"Login to your account"` heading returns |

### 🛍️ 3. `ProductsTests` — Mohamed Rafat (8 Tests)
| Method | Type | Verification Summary |
| :--- | :---: | :--- |
| `viewProductDetails` | Positive | Opens `/product_details/1` and verifies `Blue Top`, Category, `Rs. 500`, and `In Stock` |
| `searchExistingProduct` | Positive (EP) | Searches `"Blue Top"` and asserts `SEARCHED PRODUCTS` returns product ID `1` |
| `searchMissingProduct` | Negative (EP) | Searches `"zzzznotaproduct123"` and asserts empty result list (`0` items) |
| `reviewWithEmptyEmail` | Negative / BVA | Submits product review with empty `#email` (`0` chars) and asserts HTML5 validation blocks it |
| `searchOneCharacter` | Positive (EP) | Searches `"a"` (`1` char) and verifies catalog is filtered (`0 < found < allProducts`) |
| `searchIgnoresLetterCase` | Positive (EP) | Searches `"bLUE tOP"` and verifies case-insensitive match for product ID `1` |
| `searchEmptyKeyword` | Positive (EP) | Submits empty search `""` and verifies `ALL PRODUCTS` full catalog remains intact |
| `reviewWithValidData` | Positive (EP) | Submits complete review (`bua.review@example.com`) and asserts `"Thank you for your review."` |

### 🛒 4. `CartTests` — Mohamed Abdelrasoul (4 Tests)
| Method | Type | Verification Summary |
| :--- | :---: | :--- |
| `addOneProduct` | Positive / BVA | Adds Product #1 at minimum boundary `quantity = 1` and verifies cart row `#product-1` |
| `addProductQuantityJustAboveMinimumBoundary` | Positive / BVA | Sets `#quantity` (`min="1"`) to `2` and verifies cart quantity `"2"` and total `"Rs. 1000"` |
| `removeProduct` | Positive | Deletes `#product-1`, waits for row invisibility, and asserts `#empty_cart` is visible |
| `guestMustLoginToCheckout` | Negative (EP) | Clicks `.check_out` as guest and asserts `#checkoutModal` requires `Register / Login` |

### 💳 5. `OrderTests` — Mohamed Diaa (4 Tests)
| Method | Type | Verification Summary |
| :--- | :---: | :--- |
| `guestCannotCheckout` | Negative (EP) | Verifies guest cannot proceed to `/checkout` and sees `"Register / Login account to proceed on checkout."` |
| `checkoutReview` | Positive (EP) | Verifies delivery & billing addresses (`10 University Street`), `Blue Top`, and comment box |
| `placeOrder` | Positive (E2E) | Submits synthetic card (`4111111111111111`, `123`, `12/2029`) and asserts `"ORDER PLACED!"` |
| `emptyCardNumber` | Negative / BVA | Leaves `card_number` empty (`0` chars) and asserts browser `validationMessage` blocks payment |

---

## 📐 Test Design: EP & BVA

All partitions and boundaries come strictly from visible DOM rules and server behavior on `automationexercise.com` — no artificial limits are invented.

| Feature / Input | Equivalence Partitions (Valid vs. Invalid) | Boundary Value Analysis (BVA) |
| :--- | :--- | :--- |
| **Registration (`/signup`)** | Valid unique `@example.com` profile vs. empty name / malformed email (`"invalid-email"`) | Required `signup-name`: `0` chars rejected (`emptyName`), `≥ 1` char accepted |
| **Login (`/login`)** | Valid credentials & active logout vs. wrong password / unregistered email / empty inputs | Required login inputs: `0` chars blocked on `/login` (`emptyFieldsTest`) |
| **Product Search (`/products`)** | Exact match (`"Blue Top"`), mixed case (`"bLUE tOP"`), 1-char (`"a"`), empty (`""`) vs. unmatched (`"zzzznotaproduct123"`) | **Not Applicable** — search box defines no `minlength` or `maxlength` constraint |
| **Product Review (`/product_details/1`)** | Complete review (`bua.review@example.com`) vs. missing required `#email` | Required `#email`: `0` chars rejected (`reviewWithEmptyEmail`), valid email accepted |
| **Cart Quantity (`input#quantity`)** | Positive quantity (`1`, `2`) & item removal vs. unauthenticated guest checkout | **Min = `1`** (`min="1"`, no `max`): tested **At Min = `1`** (`Rs. 500`) & **Just Above = `2`** (`Rs. 1000`) |
| **Checkout & Payment (`/payment`)** | Authenticated customer + synthetic card data vs. guest session / missing `card_number` | Required `card_number`: `0` chars rejected (`emptyCardNumber`); 16-digit Luhn limit = **Not Applicable** |

---

## ⚙️ Technology Stack

| Layer | Technologies |
| :--- | :--- |
| **Language** | Java 17 (OpenJDK Eclipse Temurin 17.0.17) |
| **Browser Automation** | Selenium WebDriver `4.54.0` (built-in Selenium Manager resolves ChromeDriver automatically) |
| **Testing Framework** | JUnit Jupiter `5.14.5` (`@BeforeEach`, `@Test`, `@AfterEach`, Assertions) |
| **Build & Reports** | Apache Maven `3.9.9` + `maven-surefire-plugin:3.5.2` |
| **IDE** | Eclipse IDE for Java Developers (`2026-09`) |
| **Locators** | `By.id` · `By.name` · `By.className` · `By.tagName` · `By.cssSelector` · `By.xpath` |

---

## 📁 Project Structure

```text
SeleniumFinalProject/
├── pom.xml                                  # Java 17, Selenium 4.54.0, JUnit 5.14.5, Surefire 3.5.2
├── README.md                                # Project overview, architecture & execution guide
├── CartTestReport.md                        # Cart module summary report (Mohamed Abdelrasoul)
├── OrderTestReport.md                       # Orders module summary report (Mohamed Diaa)
└── src/
    └── test/java/com/bua/automation/
        ├── RegistrationTests.java           # 3 tests — User Registration (Mohamed Khaled)
        ├── LoginTests.java                  # 5 tests — Login & Logout (Mohamed Arab Abdelghany)
        ├── ProductsTests.java               # 8 tests — Products, Search & Review (Mohamed Rafat)
        ├── CartTests.java                   # 4 tests — Shopping Cart & Quantity BVA (Mohamed Abdelrasoul)
        └── OrderTests.java                  # 4 tests — Checkout & Place Order (Mohamed Diaa)
```

---

## 🚀 Quick Start Guide

### Prerequisites
- **JDK 17+** ([Eclipse Temurin](https://adoptium.net/))
- **Apache Maven 3.9+**
- **Google Chrome**
- **Eclipse IDE for Java Developers**

### 1. Clone the Repository
```bash
git clone https://github.com/mdiaad03-cloud/SeleniumFinalProject.git
cd SeleniumFinalProject
```

### 2. Import & Run in Eclipse IDE
1. Open Eclipse → `File → Import... → Maven → Existing Maven Projects → Next`.
2. Browse to `SeleniumFinalProject`, keep `pom.xml` checked, and click **Finish**.
3. Right-click the project → `Maven → Update Project... → OK`.
4. Right-click `src/test/java → com.bua.automation` → `Run As → JUnit Test`.

### 3. Run via Maven CLI
```bash
# Run all 24 JUnit 5 tests across all 5 modules
mvn test

# Run a single module
mvn test -Dtest=RegistrationTests
mvn test -Dtest=LoginTests
mvn test -Dtest=ProductsTests
mvn test -Dtest=CartTests
mvn test -Dtest=OrderTests
```

> [!IMPORTANT]
> `LoginTests.java` intentionally keeps `String password = "";` blank in version control so no credentials are committed to Git. Before running `validLoginTest` and `logoutTest` during the live lab demo, enter the demo password locally in Eclipse without committing it.

---

## 🌿 Git Workflow

```bash
git checkout main
git pull origin main
git checkout -b feature/<member-name>-<page-name>

git add src/test/java/com/bua/automation/<Module>Tests.java
git commit -m "Add JUnit 5 Selenium tests for <module>"
git push -u origin feature/<member-name>-<page-name>
```

Open a **Pull Request** into `main`, have a teammate review it, resolve any conflicts, and merge.

---

## 🛡️ Responsible Testing Rules

- Only the approved practice site (`https://automationexercise.com/`) is automated.
- Only synthetic test data (`@example.com` emails, dummy card `4111111111111111`) is used — never real personal data, passwords, or payment cards.
- Disposable registered accounts are deleted immediately after verification (`/delete_account`).
- No load, stress, excessive-loop, or parallel traffic tests are executed.

---

<div align="center">

**BUA Software Testing — Selenium Web UI Automation Final Project · December 2026**

</div>
