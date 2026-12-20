
package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.Duration;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RegistrationTests {
	WebDriver driver;
	By name = By.cssSelector("[data-qa='signup-name']");
	By email = By.cssSelector("[data-qa='signup-email']");
	By button = By.cssSelector("[data-qa='signup-button']");

	@BeforeEach
	void open() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://automationexercise.com/login");
	}

	@AfterEach
	void close() {
		driver.quit();
	}

	void fill(String id, String value) {
		driver.findElement(By.id(id)).sendKeys(value);
	}

	@Test
	void registerNewUser() {
		driver.findElement(name).sendKeys("Test User");
		driver.findElement(email).sendKeys("test" + System.currentTimeMillis() + "@example.com");
		driver.findElement(button).click();
		fill("password", "Test1234");
		fill("first_name", "Test");
		fill("last_name", "User");
		fill("address1", "123 Test Street");
		fill("state", "California");
		fill("city", "Test City");
		fill("zipcode", "12345");
		fill("mobile_number", "1234567890");
		driver.findElement(By.cssSelector("[data-qa='create-account']")).click();
		assertTrue(driver.findElement(By.cssSelector("[data-qa='account-created']")).isDisplayed());
		driver.get("https://automationexercise.com/delete_account");
	}

	@Test
	void emptyName() {
		driver.findElement(email).sendKeys("test@example.com");
		driver.findElement(button).click();
		assertFalse(driver.findElement(name).getAttribute("validationMessage").isEmpty());
	}

	@Test
	void invalidEmail() {
		driver.findElement(name).sendKeys("Test User");
		driver.findElement(email).sendKeys("invalid-email");
		driver.findElement(button).click();
		assertFalse(driver.findElement(email).getAttribute("validationMessage").isEmpty());
	}
}
```
