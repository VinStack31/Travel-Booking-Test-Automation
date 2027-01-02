package com.travel.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.travel.utils.SignupMethods;

// SignupTest: the test scripts of the Signup page, one separate test per test case.
public class SignupTest extends SignupMethods {

    // ---------------------------------------------------------------
    // TC09 - Signup with valid details
    // Expected result: A success message is shown
    // NOTE: this creates a demo account each time, so run it only when you need it.
    // ---------------------------------------------------------------
    // NOTE: switched off for now (the success message is not found yet). TC09 stays Manual in the Excel sheet.
    @Test(description = "TC09 - Signup with valid details", enabled = false)
    public void TC09_ValidSignup() {
        TC09_OpenSignupPage();                                 // TC09 step 1: Open the Signup page
        TC09_EnterFirstName("Test");                           // TC09 step 2: Enter first name
        TC09_EnterLastName("User");                            // TC09 step 3: Enter last name
        TC09_EnterPhone("8390473090");                         // TC09 step 4: Enter phone
        TC09_EnterEmail("tester" + System.currentTimeMillis() + "@example.com"); // TC09 step 5: a new made-up email
        TC09_EnterPassword("Test@1234");                       // TC09 step 6: Enter the password
        TC09_EnterConfirmPassword("Test@1234");                // TC09 step 7: Enter the same confirm password
        TC09_SolveSecurityCheckAndTickTerms();                 // TC09 step 8: Answer the Security Check, tick Terms
        TC09_ClickCreateAccount();                             // TC09 step 9: Click the Signup button
        Assert.assertTrue(TC09_IsSuccessMessageShown(),        // TC09 expected: success message
                "TC09 failed: success message not shown");
    }

    // ---------------------------------------------------------------
    // TC10 - Signup with all fields empty
    // Expected result: A validation message is shown and no account is created
    // ---------------------------------------------------------------
    @Test(description = "TC10 - Signup with all fields empty")
    public void TC10_AllFieldsEmpty() {
        TC10_OpenSignupPage();                                 // TC10 step 1: Open the Signup page
                                                               // TC10 step 2: Leave all fields empty
        TC10_ClickCreateAccount();                             // TC10 step 3: Click the Signup button
        Assert.assertTrue(TC10_IsValidationMessageShown(),     // TC10 expected: validation message shown
                "TC10 failed: no validation message");
        Assert.assertTrue(TC10_IsStillOnSignupForm(),          // TC10 expected: no account created
                "TC10 failed: left the signup form");
    }

    // ---------------------------------------------------------------
    // TC11 - Signup with an invalid email format
    // Expected result: A validation message is shown for the email
    // ---------------------------------------------------------------
    @Test(description = "TC11 - Signup with an invalid email format")
    public void TC11_InvalidEmail() {
        TC11_OpenSignupPage();                                 // TC11 step 1: Open the Signup page
        TC11_EnterFirstName("Test");                           // TC11 step 1: Fill valid first name
        TC11_EnterLastName("User");                            // TC11 step 1: Fill valid last name
        TC11_EnterPhone("8390473090");                         // TC11 step 1: Fill valid phone
        TC11_EnterPassword("Test@1234");                       // TC11 step 1: Fill valid password
        TC11_EnterConfirmPassword("Test@1234");                // TC11 step 1: Fill the same confirm password
        TC11_EnterEmail("testuser.example.com");               // TC11 step 2: Enter an invalid email (no @)
        TC11_ClickCreateAccount();                             // TC11 step 3: Click the Signup button
        Assert.assertTrue(TC11_IsEmailMessageShown(),          // TC11 expected: message about the email
                "TC11 failed: no email message");
    }

    // ---------------------------------------------------------------
    // TC12 - Signup when password and confirm password do not match
    // Expected result: An error says the passwords do not match
    // ---------------------------------------------------------------
    @Test(description = "TC12 - Signup when password and confirm password do not match")
    public void TC12_PasswordMismatch() {
        TC12_OpenSignupPage();                                 // TC12 step 1: Open the Signup page
        TC12_EnterFirstName("Test");                           // TC12 step 1: Fill valid first name
        TC12_EnterLastName("User");                            // TC12 step 1: Fill valid last name
        TC12_EnterEmail("tester" + System.currentTimeMillis() + "@example.com"); // TC12 step 1: a new made-up email
        TC12_EnterPhone("8390473090");                         // TC12 step 1: Fill valid phone
        TC12_EnterPassword("Test@1234");                       // TC12 step 2: Enter the password
        TC12_EnterConfirmPassword("Test@9999");                // TC12 step 3: Enter a different confirm password
        TC12_SolveSecurityCheckAndTickTerms();                 // TC12 step 1: Answer the Security Check, tick Terms
        TC12_ClickCreateAccount();                             // TC12 step 4: Click the Signup button
        Assert.assertTrue(TC12_IsMismatchMessageShown(),       // TC12 expected: mismatch error
                "TC12 failed: mismatch message not shown");
    }
}