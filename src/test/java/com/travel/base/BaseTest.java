package com.travel.base;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

// BaseTest: runs before and after EVERY test case in the Excel sheet.
public class BaseTest {

    // The browser. Shared with the method and test classes.
    public static WebDriver driver;

    // Login page address. Used by Login test cases TC01 to TC05.
    // Paste your Login page address between the quotes.
    protected static final String LOGIN_URL = "https://phptravels.net/login";

    // Runs BEFORE each test case: opens a fresh Chrome window.
    @BeforeMethod
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
    }

    // Runs AFTER each test case, even when it fails: closes Chrome.
    @AfterMethod(alwaysRun = true)
    public void tearDown() {
        driver.quit();
    }
}