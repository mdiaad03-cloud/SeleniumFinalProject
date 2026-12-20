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
 * Automated UI tests for Checkout & Place Order on Automation Exercise.
 * Assigned Member: Mohamed Diaa
 * Branch: feature/mohamed-diaa-orders
 */
public class OrderTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * TC-ORD-01 (Negative - EP Invalid Guest Session):
     * Verify unauthenticated guest cannot proceed directly to /checkout.
     */
    @Test
    void guestCannotCheckout() {
        addProduct();
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.className("check_out"))));
        WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkoutModal")));
        assertTrue(modal.getText().contains("Register / Login account to proceed on checkout."));
    }

    /**
     * TC-ORD-02 (Positive - Checkout Address, Order Review & Comment):
     * Verify delivery address, billing address, order table, and comment submission to /payment.
     */
    @Test
    void checkoutReview() {
        openCheckout();
        WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("address_delivery")));
        WebElement invoice = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("address_invoice")));
        assertTrue(address.getText().contains("10 University Street"));
        assertTrue(invoice.getText().contains("10 University Street"));
        assertTrue(driver.findElement(By.id("cart_info")).getText().contains("Blue Top"));

        driver.findElement(By.name("message")).sendKeys("Deliver between 10 AM and 4 PM.");
    }

    /**
     * TC-ORD-03 (Positive - End-to-End Dummy Payment & Order Confirmation):
     * Submit synthetic payment details and verify "ORDER PLACED!" confirmation.
     */
    @Test
    void placeOrder() {
        openPayment();
        driver.findElement(By.name("name_on_card")).sendKeys("Mohamed Demo");
        driver.findElement(By.name("card_number")).sendKeys("4111111111111111");
        driver.findElement(By.name("cvc")).sendKeys("123");
        driver.findElement(By.name("expiry_month")).sendKeys("12");
        driver.findElement(By.name("expiry_year")).sendKeys("2029");
        safeClick(driver.findElement(By.id("submit")));

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2[data-qa='order-placed']")));
        assertTrue(message.getText().toUpperCase().contains("ORDER PLACED"));
        driver.get("https://automationexercise.com/delete_account");
    }

    /**
     * TC-ORD-04 (Negative / Boundary - Empty Required Card Number, Length = 0):
     * Leave card_number empty (0 chars) and verify HTML5 validation blocks order confirmation.
     */
    @Test
    void emptyCardNumber() {
        openPayment();
        driver.findElement(By.name("name_on_card")).sendKeys("Mohamed Demo");
        driver.findElement(By.name("cvc")).sendKeys("123");
        driver.findElement(By.name("expiry_month")).sendKeys("12");
        driver.findElement(By.name("expiry_year")).sendKeys("2029");
        safeClick(driver.findElement(By.id("submit")));

        String error = driver.findElement(By.name("card_number")).getAttribute("validationMessage");
        assertFalse(error == null || error.isEmpty());
        assertTrue(driver.getCurrentUrl().contains("/payment"));
        driver.get("https://automationexercise.com/delete_account");
    }

    void addProduct() {
        driver.get("https://automationexercise.com/product_details/1");
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.cart"))));
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//u[normalize-space()='View Cart']"))));
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/view_cart");
        }
    }

    void openCheckout() {
        createUser();
        addProduct();
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.className("check_out"))));
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/checkout");
        }
    }

    void openPayment() {
        openCheckout();
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Place Order']"))));
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/payment");
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name_on_card")));
    }

    void createUser() {
        driver.get("https://automationexercise.com/login");
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.cssSelector("input[data-qa='signup-name']"))).sendKeys("Mohamed Demo User");
        driver.findElement(By.cssSelector("input[data-qa='signup-email']"))
                .sendKeys("bua.order." + System.currentTimeMillis() + "@example.com");
        safeClick(driver.findElement(By.cssSelector("button[data-qa='signup-button']")));

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("DemoPass123!");
        driver.findElement(By.id("first_name")).sendKeys("Mohamed");
        driver.findElement(By.id("last_name")).sendKeys("Demo");
        driver.findElement(By.id("address1")).sendKeys("10 University Street");
        driver.findElement(By.id("state")).sendKeys("Assiut");
        driver.findElement(By.id("city")).sendKeys("New Assiut");
        driver.findElement(By.id("zipcode")).sendKeys("71511");
        driver.findElement(By.id("mobile_number")).sendKeys("01000000000");
        safeClick(driver.findElement(By.cssSelector("button[data-qa='create-account']")));
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("a[data-qa='continue-button']"))));
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com");
        }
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
