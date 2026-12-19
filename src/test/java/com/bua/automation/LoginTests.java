package com.bua.automation;

import static org.junit.jupiter.api.Assertions.assertEquals;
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

class LoginTests {

    // Your account on automationexercise.com
    String email = "kkman123@gmail.com";
    String password = "";   // write the password of your test account between the quotes

    WebDriver driver;
    WebDriverWait wait;

    @BeforeEach
    void setUp() {
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get("https://automationexercise.com/login");
    }

    // TC1 - Valid login
    @Test
    void validLoginTest() {
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        WebElement loggedIn = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logged in as')]")));

        assertTrue(loggedIn.getText().contains("Logged in as"));
    }

    // TC2 - Wrong password
    @Test
    void wrongPasswordTest() {
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys("WrongPassword123");
        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".login-form p")));

        assertEquals("Your email or password is incorrect!", message.getText());
    }

    // TC3 - Email that is not registered
    @Test
    void unregisteredEmailTest() {
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys("not.registered.bua@example.com");
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys("123456");
        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        WebElement message = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".login-form p")));

        assertEquals("Your email or password is incorrect!", message.getText());
    }

    // TC4 - Empty email and password
    @Test
    void emptyFieldsTest() {
        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        // The fields are required, so the page does not change
        assertTrue(driver.getCurrentUrl().contains("/login"));
        assertTrue(driver.findElements(By.xpath("//a[contains(text(),'Logged in as')]")).isEmpty());
    }

    // TC5 - Logout after login
    @Test
    void logoutTest() {
        driver.findElement(By.cssSelector("input[data-qa='login-email']")).sendKeys(email);
        driver.findElement(By.cssSelector("input[data-qa='login-password']")).sendKeys(password);
        driver.findElement(By.cssSelector("button[data-qa='login-button']")).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//a[contains(text(),'Logged in as')]")));

        driver.findElement(By.cssSelector("a[href='/logout']")).click();

        wait.until(ExpectedConditions.urlContains("/login"));
        WebElement heading = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//h2[text()='Login to your account']")));

        assertTrue(heading.isDisplayed());
    }

    @AfterEach
    void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
