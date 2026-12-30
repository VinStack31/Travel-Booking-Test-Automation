package com.travel.utils;

import java.time.Duration;

import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.travel.base.BaseTest;
import com.travel.pages.LoginObjects;

// LoginMethods: all methods of the Login page, separate for each test case.
public class LoginMethods extends BaseTest {

    // ---------------- Common: used before every test case ----------------

    // Wait up to 10 seconds
    private static WebDriverWait waitUp() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Close the demo pop-up if it shows (it blocks the clicks)
    public static void Common_CloseDemoPopup() {
        try {
            new WebDriverWait(driver, Duration.ofSeconds(5))
                    .until(ExpectedConditions.visibilityOfElementLocated(LoginObjects.Common_DemoPopup));
            waitUp().until(ExpectedConditions.elementToBeClickable(LoginObjects.Common_DemoPopupButton)).click();
            waitUp().until(ExpectedConditions.invisibilityOfElementLocated(LoginObjects.Common_DemoPopup));
        } catch (TimeoutException e) {
            // no pop-up appeared, nothing to close
        }
    }

    // ---------------- TC01 - Login with valid email and password ----------------

    // TC01 step 1: Open the login page
    public static void TC01_OpenLoginPage() {
        driver.get(LOGIN_URL);
        Common_CloseDemoPopup();
    }

    // TC01 step 2: Enter email
    public static void TC01_EnterEmail(String email) {
        driver.findElement(LoginObjects.TC01_Email).sendKeys(email);
    }

    // TC01 step 3: Enter password
    public static void TC01_EnterPassword(String password) {
        driver.findElement(LoginObjects.TC01_Password).sendKeys(password);
    }

    // TC01 step 4: Click Login
    public static void TC01_ClickLogin() {
        waitUp().until(ExpectedConditions.elementToBeClickable(LoginObjects.TC01_LoginButton)).click();
    }

    // TC01 expected result: Dashboard opens (the address no longer has "login")
    public static boolean TC01_IsDashboardOpen() {
        try {
            waitUp().until(ExpectedConditions.not(ExpectedConditions.urlContains("login")));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------------- TC02 - Login with wrong password ----------------

    // TC02 step 1: Open the login page
    public static void TC02_OpenLoginPage() {
        driver.get(LOGIN_URL);
        Common_CloseDemoPopup();
    }

    // TC02 step 2: Enter your valid email
    public static void TC02_EnterEmail(String email) {
        driver.findElement(LoginObjects.TC02_Email).sendKeys(email);
    }

    // TC02 step 3: Enter a wrong password
    public static void TC02_EnterPassword(String password) {
        driver.findElement(LoginObjects.TC02_Password).sendKeys(password);
    }

    // TC02 step 4: Click Login
    public static void TC02_ClickLogin() {
        waitUp().until(ExpectedConditions.elementToBeClickable(LoginObjects.TC02_LoginButton)).click();
    }

    // TC02 expected result: Login is rejected with an error message
    public static boolean TC02_IsErrorMessageShown() {
        try {
            waitUp().until(ExpectedConditions.visibilityOfElementLocated(LoginObjects.TC02_ErrorMessage));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------------- TC03 - Login with an unregistered email ----------------

    // TC03 step 1: Open the login page
    public static void TC03_OpenLoginPage() {
        driver.get(LOGIN_URL);
        Common_CloseDemoPopup();
    }

    // TC03 step 2: Enter an email that is not registered
    public static void TC03_EnterEmail(String email) {
        driver.findElement(LoginObjects.TC03_Email).sendKeys(email);
    }

    // TC03 step 3: Enter any password
    public static void TC03_EnterPassword(String password) {
        driver.findElement(LoginObjects.TC03_Password).sendKeys(password);
    }

    // TC03 step 4: Click Login
    public static void TC03_ClickLogin() {
        waitUp().until(ExpectedConditions.elementToBeClickable(LoginObjects.TC03_LoginButton)).click();
    }

    // TC03 expected result: Login is rejected with an error message
    public static boolean TC03_IsErrorMessageShown() {
        try {
            waitUp().until(ExpectedConditions.visibilityOfElementLocated(LoginObjects.TC03_ErrorMessage));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------------- TC04 - Login with both fields empty ----------------

    // TC04 step 1: Open the login page
    public static void TC04_OpenLoginPage() {
        driver.get(LOGIN_URL);
        Common_CloseDemoPopup();
    }

    // TC04 step 3: Click Login (step 2 is "leave both fields empty", so no code)
    public static void TC04_ClickLogin() {
        waitUp().until(ExpectedConditions.elementToBeClickable(LoginObjects.TC04_LoginButton)).click();
    }

    // TC04 expected result: a validation message is shown, and we stay on the login page
    public static boolean TC04_IsStillOnLoginPage() {
        return driver.getCurrentUrl().contains("login");
    }

    // ---------------- TC05 - Login with empty password ----------------

    // TC05 step 1: Open the login page
    public static void TC05_OpenLoginPage() {
        driver.get(LOGIN_URL);
        Common_CloseDemoPopup();
    }

    // TC05 step 2: Enter an email (made-up)
    public static void TC05_EnterEmail(String email) {
        driver.findElement(LoginObjects.TC05_Email).sendKeys(email);
    }

    // TC05 step 4: Click Login (step 3 is "leave the password empty", so no code)
    public static void TC05_ClickLogin() {
        waitUp().until(ExpectedConditions.elementToBeClickable(LoginObjects.TC05_LoginButton)).click();
    }

    // TC05 expected result: a validation message is shown, and we stay on the login page
    public static boolean TC05_IsStillOnLoginPage() {
        return driver.getCurrentUrl().contains("login");
    }
}