package com.bua.automation;

import java.time.Duration;
import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.*;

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
		if (driver != null)
			driver.quit();
	}

	void addProduct() {
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.cart"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#cartModal a[href='/view_cart']"))).click();

	}

	@Test
	void addOneProduct() {
		addProduct();
		String quantity = wait.until(
				ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#product-1 .cart_quantity button")))
				.getText();
		assertEquals("1", quantity);
		assertTrue(driver.findElement(By.id("product-1")).getText().contains("Blue Top"));
	}

	@Test
	void removeProduct() {
		addProduct();
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("#product-1 .cart_quantity_delete"))).click();
		assertTrue(wait.until(ExpectedConditions.invisibilityOfElementLocated(By.id("product-1"))));
		assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("empty_cart"))).isDisplayed());
	}

	@Test
	void guestMustLoginToCheckout() {
		addProduct();
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".check_out"))).click();
		assertTrue(wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkoutModal"))).getText()
				.contains("Register / Login"));
	}
}
