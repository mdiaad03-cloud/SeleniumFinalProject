# Live Presentation & Eclipse Lab Demonstration Guide

**Course:** Software Testing — Badr University in Assiut (BUA)  
**Target Website:** `https://automationexercise.com/`  
**Repository:** `https://github.com/mdiaad03-cloud/SeleniumFinalProject`

---

## 1. Pre-Discussion Setup on the Lab Computer (5 Minutes Before Presenting)

1. Clone or pull the final merged `main` branch:
   ```bash
   git clone https://github.com/mdiaad03-cloud/SeleniumFinalProject.git
   ```
2. Open **Eclipse IDE** -> `File -> Import -> Maven -> Existing Maven Projects` -> select `SeleniumFinalProject` -> **Finish**.
3. Right-click `SeleniumFinalProject` -> `Maven -> Update Project... -> OK`.
4. Open `LoginTests.java` in Eclipse and enter the disposable demo password for `kkman123@gmail.com` (or your demo account) **locally without committing** so `validLoginTest` and `logoutTest` pass alongside the other tests (currently `19/21` pass with blank password; `2` blocked when password is left `""`).

---

## 2. Speaker Order & Individual Talking Points

| Order | Speaker | Class to Run in Eclipse | Key EP/BVA & Selenium Points to Explain |
|---|---|---|---|
| **1** | **Mohamed Khaled** | `RegistrationTests.java` (4 tests) | Explain Signup EP classes (new unique email vs. duplicate email vs. invalid syntax), required-field boundary (`0` chars), `WebDriverWait`, and `@AfterEach` cleanup. |
| **2** | **Mohamed Arab Abdelghany** | `LoginTests.java` (5 tests) | Explain why `password` is left blank in Git (Responsible Testing Rules), EP classes (valid login, wrong password, unregistered email, empty fields, logout), and `ExpectedConditions.visibilityOfElementLocated`. |
| **3** | **Mohamed Raafat** | `ProductsTests.java` (4 tests) | Explain all 5 locator types (`By.id`, `By.name`, `By.className`, `By.cssSelector`, `By.xpath`), Search EP (`"Dress"` vs `"NonExistentItemXYZ999"`), and `0`-char email boundary on `Write Your Review`. |
| **4** | **Mohamed Abdelrasoul** | `CartTests.java` (4 tests) | Explain true numerical BVA on `input#quantity` (`min="1"`, tested At Boundary = `1` and Just Above = `2` -> `Rs. 1000`) plus `invisibilityOfElementLocated` when removing an item. |
| **5** | **Mohamed Diaa** | `OrderTests.java` (4 tests) + Full Package Run | Explain guest checkout block, self-contained synthetic user setup, E2E dummy payment (`4111...`), `0`-char `card_number` boundary, and run the **entire `com.bua.automation` package** (`Run As -> JUnit Test`). |
