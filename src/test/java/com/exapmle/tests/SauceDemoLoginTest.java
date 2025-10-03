package com.exapmle.tests;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import io.github.bonigarcia.wdm.WebDriverManager;
import java.time.Duration;
import static org.junit.Assert.assertTrue;

public class SauceDemoLoginTest {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    @Before
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        driver = new ChromeDriver();
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
    }
    
    @Test
    public void testSuccessfulLogin() {
        driver.get("https://www.saucedemo.com/");
        
        WebElement usernameField = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("user-name")));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        
        usernameField.sendKeys("standard_user");
        passwordField.sendKeys("secret_sauce");
        loginButton.click();
        
        WebElement productsTitle = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.className("title")));
        
        assertTrue("Should be on products page after login",
                   productsTitle.isDisplayed());
        assertTrue("Products title should contain correct text",
                   productsTitle.getText().contains("Products"));
        
        WebElement inventoryContainer = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.className("inventory_container")));
        
        assertTrue("Inventory should be displayed", 
                   inventoryContainer.isDisplayed());
        
        System.out.println("SauceDemo Login Test Completed Successfully");
    }
    
    @Test
    public void testFailedLogin() {
        driver.get("https://www.saucedemo.com/");
        
        WebElement usernameField = wait.until(
            ExpectedConditions.presenceOfElementLocated(By.id("user-name")));
        WebElement passwordField = driver.findElement(By.id("password"));
        WebElement loginButton = driver.findElement(By.id("login-button"));
        
        usernameField.sendKeys("invalid_user");
        passwordField.sendKeys("wrong_password");
        loginButton.click();
        
        WebElement errorMessage = wait.until(
            ExpectedConditions.presenceOfElementLocated(
                By.xpath("//h3[@data-test='error']")));
        
        assertTrue("Error message should be displayed", 
                   errorMessage.isDisplayed());
        assertTrue("Error message should contain correct text",
                   errorMessage.getText().contains("Username and password do not match"));
        
        System.out.println("Failed Login Test Completed Successfully");
    }
    
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}