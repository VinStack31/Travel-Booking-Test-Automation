package com.travel.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.travel.utils.LoginMethods;

// LoginTest: the test scripts of the Login page, one separate test per test case.
public class LoginTest extends LoginMethods {

    // ---------------------------------------------------------------
    // TC01 - Login with valid email and password
    // Expected result: Dashboard opens
    // ---------------------------------------------------------------
    @Test(description = "TC01 - Login with valid email and password")
    public void TC01_ValidLogin() {
        TC01_OpenLoginPage();                          // TC01 step 1: Open the login page
        TC01_EnterEmail("user@phptravels.com");       // TC01 step 2: Enter email
        TC01_EnterPassword("demouser"); // TC01 step 3: Enter password
        TC01_ClickLogin();                             // TC01 step 4: Click Login
        Assert.assertTrue(TC01_IsDashboardOpen(),      // TC01 expected: Dashboard opens
                "TC01 failed: still on the login page");
    }

    // ---------------------------------------------------------------
    // TC02 - Login with wrong password
    // Expected result: Login is rejected with an error message
    // NOTE: the site counts wrong attempts, so this test is switched off.
    //       Change enabled = false to enabled = true to run TC02 once.
    // ---------------------------------------------------------------
    @Test(description = "TC02 - Login with wrong password", enabled = false)
    public void TC02_WrongPassword() {
        TC02_OpenLoginPage();                          // TC02 step 1: Open the login page
        TC02_EnterEmail("user@phptravels.com");       // TC02 step 2: Enter your valid email
        TC02_EnterPassword("Wrong@123");               // TC02 step 3: Enter a wrong password
        TC02_ClickLogin();                             // TC02 step 4: Click Login
        Assert.assertTrue(TC02_IsErrorMessageShown(),  // TC02 expected: error message
                "TC02 failed: error message not shown");
    }

    // ---------------------------------------------------------------
    // TC03 - Login with an unregistered email
    // Expected result: Login is rejected with an error message
    // ---------------------------------------------------------------
    @Test(description = "TC03 - Login with an unregistered email")
    public void TC03_UnregisteredEmail() {
        TC03_OpenLoginPage();                          // TC03 step 1: Open the login page
        TC03_EnterEmail("notauser123@example.com");    // TC03 step 2: Enter an email that is not registered
        TC03_EnterPassword("Test@123");                // TC03 step 3: Enter any password
        TC03_ClickLogin();                             // TC03 step 4: Click Login
        Assert.assertTrue(TC03_IsErrorMessageShown(),  // TC03 expected: error message
                "TC03 failed: error message not shown");
    }

    // ---------------------------------------------------------------
    // TC04 - Login with both fields empty
    // Expected result: A validation message is shown, and you stay on the login page
    // ---------------------------------------------------------------
    @Test(description = "TC04 - Login with both fields empty")
    public void TC04_BothFieldsEmpty() {
        TC04_OpenLoginPage();                          // TC04 step 1: Open the login page
                                                       // TC04 step 2: Leave both fields empty
        TC04_ClickLogin();                             // TC04 step 3: Click Login
        Assert.assertTrue(TC04_IsStillOnLoginPage(),   // TC04 expected: stay on the login page
                "TC04 failed: left the login page");
    }

    // ---------------------------------------------------------------
    // TC05 - Login with empty password
    // Expected result: A validation message is shown for the password
    // ---------------------------------------------------------------
    @Test(description = "TC05 - Login with empty password")
    public void TC05_EmptyPassword() {
        TC05_OpenLoginPage();                          // TC05 step 1: Open the login page
        TC05_EnterEmail("user@phptravels.com");      // TC05 step 2: Enter an email (made-up)
                                                       // TC05 step 3: Leave the password empty
        TC05_ClickLogin();                             // TC05 step 4: Click Login
        Assert.assertTrue(TC05_IsStillOnLoginPage(),   // TC05 expected: stay on the login page
                "TC05 failed: left the login page");
    }
}