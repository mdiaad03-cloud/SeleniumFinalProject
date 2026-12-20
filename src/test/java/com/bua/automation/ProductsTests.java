package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;
import java.util.List;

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
 * Automated UI tests for Products Catalog, Search & Product Review on Automation Exercise.
 * Assigned Member: Mohamed Raafat
 * Branch: feature/mohamed-raafat-products
 */
public class ProductsTests {

    WebDriver driver;
    WebDriverWait wait;

    private static final String PRODUCTS_URL = "https://automationexercise.com/products";

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().window().maximize();
        driver.get(PRODUCTS_URL);
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    /**
     * TC-PRD-01 (Positive - Catalog & Product Details Verification):
     * Verify that All Products loads and clicking "View Product" displays
     * product name, category, price, and stock availability on /product_details/1.
     */
    @Test
    void viewAllProductsAndOpenProductDetailsTest() {
        WebElement productsContainer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("features_items")));
        assertTrue(productsContainer.isDisplayed(),
                "All Products catalog container should be visible on /products.");

        WebElement viewFirstProductLink = wait.until(
                ExpectedConditions.elementToBeClickable(
                        By.cssSelector("a[href='/product_details/1']")));
        safeClick(viewFirstProductLink);

        if (driver.getCurrentUrl().contains("google_vignette")) {
            driver.get("https://automationexercise.com/product_details/1");
        }

        WebElement productInfoSection = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.className("product-information")));
        String detailsText = productInfoSection.getText();

        assertTrue(driver.getCurrentUrl().contains("/product_details/1"));
        assertTrue(detailsText.contains("Blue Top"));
        assertTrue(detailsText.contains("Category:"));
        assertTrue(detailsText.contains("Rs."));
        assertTrue(detailsText.contains("Availability:"));
    }

    /**
     * TC-PRD-02 (Positive - EP Valid Matching Search Keyword):
     * Search for "Dress" and verify "SEARCHED PRODUCTS" displays matching items.
     */
    @Test
    void searchExistingProductReturnsMatchingResultsTest() {
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        searchInput.clear();
        searchInput.sendKeys("Dress");

        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.id("submit_search"))));

        WebElement searchedHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(@class,'title') and contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SEARCHED PRODUCTS')]")));
        assertTrue(searchedHeading.isDisplayed());

        List<WebElement> resultTitles = driver.findElements(
                By.cssSelector(".features_items .productinfo p"));
        assertFalse(resultTitles.isEmpty(),
                "Searching for 'Dress' should return matching products.");

        boolean hasMatchingTitle = resultTitles.stream()
                .anyMatch(item -> item.getText().toLowerCase().contains("dress"));
        assertTrue(hasMatchingTitle);
    }

    /**
     * TC-PRD-03 (Negative - EP Invalid Non-Existent Search Keyword):
     * Search for "NonExistentItemXYZ999" and verify 0 product cards are returned.
     */
    @Test
    void searchNonExistentProductReturnsEmptyListTest() {
        WebElement searchInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("search_product")));
        searchInput.clear();
        searchInput.sendKeys("NonExistentItemXYZ999");

        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.id("submit_search"))));

        WebElement searchedHeading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.xpath("//h2[contains(@class,'title') and contains(translate(normalize-space(),'abcdefghijklmnopqrstuvwxyz','ABCDEFGHIJKLMNOPQRSTUVWXYZ'),'SEARCHED PRODUCTS')]")));
        assertTrue(searchedHeading.isDisplayed());

        List<WebElement> productCards = driver.findElements(
                By.cssSelector(".features_items .product-image-wrapper"));
        assertTrue(productCards.isEmpty(),
                "Non-existent search keyword must return 0 product cards.");
    }

    /**
     * TC-PRD-04 (Negative / Boundary - Product Review Empty Required Email, Length = 0):
     * Leave required #email empty (0 chars) in "Write Your Review" and verify validation blocks submission.
     */
    @Test
    void productReviewRejectedWhenEmailEmptyBoundaryTest() {
        driver.get("https://automationexercise.com/product_details/1");

        WebElement reviewerName = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("name")));
        reviewerName.sendKeys("Mohamed Raafat");

        WebElement reviewerEmail = driver.findElement(By.id("email"));
        reviewerEmail.clear();

        driver.findElement(By.name("review"))
                .sendKeys("Automated boundary test review on product details page.");

        safeClick(wait.until(ExpectedConditions.elementToBeClickable(By.id("button-review"))));

        String validationMessage = reviewerEmail.getAttribute("validationMessage");
        assertFalse(validationMessage == null || validationMessage.isEmpty());

        WebElement successAlert = driver.findElement(
                By.cssSelector("#review-section .alert-success"));
        assertFalse(successAlert.isDisplayed());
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
