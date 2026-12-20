package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;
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
 * Automated UI tests for Shopping Cart & Quantity on Automation Exercise.
 * Assigned Member: Mohamed Abdelrasoul
 * Branch: mohamed-abdalrasoul/cart
 */
public class CartTests {

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.get("https://automationexercise.com/product_details/1");
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    void addProduct() {
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.cart"))));
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#cartModal a[href='/view_cart']"))));
        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/view_cart");
        }
    }

    /**
     * TC-CRT-01 (Positive / BVA At Minimum Boundary = 1):
     * Add product with default minimum quantity (1) and verify item and quantity in Cart.
     */
    @Test
    void addOneProduct() {
        addProduct();
        String quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("#product-1 .cart_quantity button")))
                .getText();
        assertEquals("1", quantity);
        assertTrue(driver.findElement(By.id("product-1")).getText().contains("Blue Top"));
    }

    /**
     * TC-CRT-02 (Positive / BVA Just Above Minimum Boundary = 2):
     * Set product quantity input (#quantity, min="1") to 2, add to cart,
     * and verify cart displays quantity "2" and updated total "Rs. 1000".
     */
    @Test
    void addProductQuantityJustAboveMinimumBoundary() {
        WebElement quantityInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("quantity")));
        assertEquals("1", quantityInput.getAttribute("min"),
                "Product quantity input defines visible HTML min='1' boundary.");
        quantityInput.clear();
        quantityInput.sendKeys("2");

        addProduct();

        String quantity = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("#product-1 .cart_quantity button")))
                .getText();
        String totalPrice = driver.findElement(
                By.cssSelector("#product-1 .cart_total_price")).getText();

        assertEquals("2", quantity);
        assertEquals("Rs. 1000", totalPrice.trim());
    }

    /**
     * TC-CRT-03 (Positive - Cart Item Removal):
     * Add product to cart, click delete button, and verify row disappears and empty-cart state shows.
     */
    @Test
    void removeProduct() {
        addProduct();
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(
                By.cssSelector("#product-1 .cart_quantity_delete"))));
        assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("product-1"))));
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("empty_cart"))).isDisplayed());
    }

    /**
     * TC-CRT-04 (Negative - Guest Checkout Restriction from Cart):
     * Attempt Proceed To Checkout as an unauthenticated guest and verify Register/Login modal prompt.
     */
    @Test
    void guestMustLoginToCheckout() {
        addProduct();
        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".check_out"))));
        assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkoutModal")))
                .getText().contains("Register / Login"));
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
