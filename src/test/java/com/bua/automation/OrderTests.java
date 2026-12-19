package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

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
		driver.quit();
	}

	@Test
	void guestCannotCheckout() {
		addProduct();
		wait.until(ExpectedConditions.elementToBeClickable(By.className("check_out"))).click();
		WebElement modal = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("checkoutModal")));
		assertTrue(modal.getText().contains("Register / Login account to proceed on checkout."));
	}

	@Test
	void checkoutReview() {
		openCheckout();
		WebElement address = wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("address_delivery")));
		assertTrue(address.getText().contains("10 University Street"));
		assertTrue(driver.findElement(By.id("cart_info")).getText().contains("Blue Top"));
	}

	@Test
	void placeOrder() {
		openPayment();
		driver.findElement(By.name("name_on_card")).sendKeys("Mohamed Diaa");
		driver.findElement(By.name("card_number")).sendKeys("4111111111111111");
		driver.findElement(By.name("cvc")).sendKeys("123");
		driver.findElement(By.name("expiry_month")).sendKeys("12");
		driver.findElement(By.name("expiry_year")).sendKeys("2029");
		driver.findElement(By.id("submit")).click();
		WebElement message = wait
				.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h2[data-qa='order-placed']")));
		assertTrue(message.getText().toUpperCase().contains("ORDER PLACED"));
	}

	@Test
	void emptyCardNumber() {
		openPayment();
		driver.findElement(By.name("name_on_card")).sendKeys("Mohamed Diaa");
		driver.findElement(By.name("cvc")).sendKeys("123");
		driver.findElement(By.name("expiry_month")).sendKeys("12");
		driver.findElement(By.name("expiry_year")).sendKeys("2029");
		driver.findElement(By.id("submit")).click();
		String error = driver.findElement(By.name("card_number")).getAttribute("validationMessage");
		assertFalse(error.isEmpty());
	}

	void addProduct() {
		driver.get("https://automationexercise.com/product_details/1");
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("button.cart"))).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//u[normalize-space()='View Cart']"))).click();
	}

	void openCheckout() {
		createUser();
		addProduct();
		wait.until(ExpectedConditions.elementToBeClickable(By.className("check_out"))).click();
	}

	void openPayment() {
		openCheckout();
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Place Order']"))).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("name_on_card")));
	}

	void createUser() {
		driver.get("https://automationexercise.com/login");
		driver.findElement(By.cssSelector("input[data-qa='signup-name']")).sendKeys("Mohamed Diaa");
		driver.findElement(By.cssSelector("input[data-qa='signup-email']"))
				.sendKeys("mdiaad03+" + System.currentTimeMillis() + "@gmail.com");
		driver.findElement(By.cssSelector("button[data-qa='signup-button']")).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("password"))).sendKeys("DemoPass123!");
		driver.findElement(By.id("first_name")).sendKeys("Mohamed");
		driver.findElement(By.id("last_name")).sendKeys("Diaa");
		driver.findElement(By.id("address1")).sendKeys("10 University Street");
		driver.findElement(By.id("state")).sendKeys("Cairo");
		driver.findElement(By.id("city")).sendKeys("Cairo");
		driver.findElement(By.id("zipcode")).sendKeys("11724");
		driver.findElement(By.id("mobile_number")).sendKeys("01068646465");
		driver.findElement(By.cssSelector("button[data-qa='create-account']")).click();
		wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector("a[data-qa='continue-button']"))).click();
	}
}
