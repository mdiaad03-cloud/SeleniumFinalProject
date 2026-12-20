package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Automated UI tests for User Registration (Signup) on Automation Exercise.
 * Assigned Member: Mohamed Khaled
 * Branch: feature/mohamed-khaled-registration
 */
public class RegistrationTests {

    WebDriver driver;
    WebDriverWait wait;

    By name = By.cssSelector("[data-qa='signup-name']");
    By email = By.cssSelector("[data-qa='signup-email']");
    By button = By.cssSelector("[data-qa='signup-button']");

    @BeforeEach
    void open() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/login");
    }

    @AfterEach
    void close() {
        if (driver != null) {
            driver.quit();
        }
    }

    void fill(String id, String value) {
        WebElement field = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(id)));
        field.clear();
        field.sendKeys(value);
    }

    /**
     * TC-REG-01 (Positive - EP Valid New Registration Data):
     * Register a new user with valid synthetic details, verify "ACCOUNT CREATED!",
     * and delete the disposable test account afterward.
     */
    @Test
    void registerNewUser() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys("Test User");
        driver.findElement(email).sendKeys("bua.reg." + System.currentTimeMillis() + "@example.com");
        safeClick(driver.findElement(button));

        fill("password", "Test1234!");
        fill("first_name", "Test");
        fill("last_name", "User");
        fill("address1", "123 Test Street");
        fill("state", "Assiut");
        fill("city", "New Assiut");
        fill("zipcode", "71511");
        fill("mobile_number", "01000000000");

        WebElement createAccountBtn = wait.until(
                ExpectedConditions.elementToBeClickable(By.cssSelector("[data-qa='create-account']")));
        safeClick(createAccountBtn);

        WebElement createdHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("[data-qa='account-created']")));
        assertTrue(createdHeading.isDisplayed(), "Account Created confirmation should be displayed.");

        driver.get("https://automationexercise.com/delete_account");
    }

    /**
     * TC-REG-02 (Negative / Boundary - Empty Required Signup Name, Length = 0):
     * Attempt signup with 0 characters in required Name field; verify HTML5 validation blocks submit.
     */
    @Test
    void emptyName() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys("bua.emptyname@example.com");
        safeClick(driver.findElement(button));

        String validationMsg = driver.findElement(name).getAttribute("validationMessage");
        assertFalse(validationMsg == null || validationMsg.isEmpty(),
                "Empty required signup name field must trigger browser validation message.");
        assertTrue(driver.getCurrentUrl().contains("/login"),
                "User should remain on /login when signup name is empty.");
    }

    /**
     * TC-REG-03 (Negative - EP Malformed Email Format Without '@'):
     * Attempt signup with malformed email syntax; verify HTML5 email validation blocks submit.
     */
    @Test
    void invalidEmail() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys("Test User");
        driver.findElement(email).sendKeys("invalid-email");
        safeClick(driver.findElement(button));

        String validationMsg = driver.findElement(email).getAttribute("validationMessage");
        assertFalse(validationMsg == null || validationMsg.isEmpty(),
                "Malformed email missing '@' must trigger browser validation message.");
    }

    /**
     * TC-REG-04 (Negative - EP Already Registered Email Address):
     * Register a disposable account, log out, and attempt signup again with the same email;
     * verify server-side error "Email Address already exist!".
     */
    @Test
    void duplicateEmailShowsAlreadyExistsError() {
        String existingEmail = "bua.dup." + System.currentTimeMillis() + "@example.com";

        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys("Test User");
        driver.findElement(email).sendKeys(existingEmail);
        safeClick(driver.findElement(button));

        fill("password", "Test1234!");
        fill("first_name", "Test");
        fill("last_name", "User");
        fill("address1", "123 Test Street");
        fill("state", "Assiut");
        fill("city", "New Assiut");
        fill("zipcode", "71511");
        fill("mobile_number", "01000000000");

        safeClick(wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("[data-qa='create-account']"))));
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("[data-qa='account-created']")));

        driver.get("https://automationexercise.com/logout");
        wait.until(ExpectedConditions.urlContains("/login"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(name)).sendKeys("Duplicate User");
        driver.findElement(email).sendKeys(existingEmail);
        safeClick(driver.findElement(button));

        WebElement duplicateError = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//form[@action='/signup']//p[contains(text(),'Email Address already exist!')]")));
        assertTrue(duplicateError.isDisplayed(),
                "Submitting an existing email must display 'Email Address already exist!'.");
    }

    private void safeClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element);
        try {
            element.click();
        } catch (ElementClickInterceptedException e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }
}
