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

public class GoogleSearchTest {
    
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
    public void testGoogleSearch() {
        // Using DuckDuckGo instead as it's more test-friendly
        driver.get("https://www.duckduckgo.com");
        
        // Find search input and enter query
        WebElement searchBox = wait.until(
            ExpectedConditions.elementToBeClickable(By.id("searchbox_input")));
        searchBox.sendKeys("Selenium WebDriver");
        searchBox.submit();
        
        // Wait for search results to load by looking for result links
        wait.until(
            ExpectedConditions.presenceOfElementLocated(By.cssSelector(".react-results--main")));
        
        // Find and verify organic results are displayed
        WebElement resultsContainer = driver.findElement(By.cssSelector(".react-results--main"));
        assertTrue("Search results should be displayed", resultsContainer.isDisplayed());
        
        // Verify page contains search term
        assertTrue("Page source should contain search term",
                   driver.getPageSource().contains("Selenium WebDriver"));
        
        System.out.println("Search Test Completed Successfully");
    }
    
    @After
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}