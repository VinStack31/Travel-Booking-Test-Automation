package com.travel.pages;

import org.openqa.selenium.By;

// SignupObjects: the locators of the Signup page, separate for each test case.
public class SignupObjects {

    // ---------------- Common: the Security Check and the Terms box (TC09 and TC12) ----------------
    public static By Common_SecurityQuestion = By.cssSelector("label[for='captcha_answer']");   // CONFIRMED
    public static By Common_SecurityAnswer = By.id("captcha_answer");                           // CONFIRMED
    public static By Common_TermsBox = By.id("terms");                                          // CONFIRMED

    // ---------------- TC09 - Signup with valid details ----------------
    public static By TC09_FirstName = By.id("first_name");                                      // CONFIRMED
    public static By TC09_LastName = By.id("last_name");                                        // CONFIRMED
    public static By TC09_Phone = By.id("phone");                                               // CONFIRMED
    public static By TC09_Email = By.id("email");                                               // CONFIRMED
    public static By TC09_Password = By.id("password");                                         // CONFIRMED
    public static By TC09_ConfirmPassword = By.id("confirm_password");                          // CONFIRMED
    public static By TC09_CreateAccountButton =
            By.xpath("//button[@type='submit' and contains(.,'Create Account')]");               // CONFIRMED
    // The success message: an element whose OWN text contains "Registration successful". TO CONFIRM.
    public static By TC09_SuccessMessage =
            By.xpath("//*[not(self::script) and not(self::style) and text()[contains(.,'Registration successful')]]");

    // ---------------- TC10 - Signup with all fields empty ----------------
    public static By TC10_FirstName = By.id("first_name");                                      // CONFIRMED
    public static By TC10_CreateAccountButton =
            By.xpath("//button[@type='submit' and contains(.,'Create Account')]");               // CONFIRMED

    // ---------------- TC11 - Signup with an invalid email format ----------------
    public static By TC11_FirstName = By.id("first_name");                                      // CONFIRMED
    public static By TC11_LastName = By.id("last_name");                                        // CONFIRMED
    public static By TC11_Phone = By.id("phone");                                               // CONFIRMED
    public static By TC11_Email = By.id("email");                                               // CONFIRMED
    public static By TC11_Password = By.id("password");                                         // CONFIRMED
    public static By TC11_ConfirmPassword = By.id("confirm_password");                          // CONFIRMED
    public static By TC11_CreateAccountButton =
            By.xpath("//button[@type='submit' and contains(.,'Create Account')]");               // CONFIRMED

    // ---------------- TC12 - Signup when password and confirm password do not match ----------------
    public static By TC12_FirstName = By.id("first_name");                                      // CONFIRMED
    public static By TC12_LastName = By.id("last_name");                                        // CONFIRMED
    public static By TC12_Email = By.id("email");                                               // CONFIRMED
    public static By TC12_Phone = By.id("phone");                                               // CONFIRMED
    public static By TC12_Password = By.id("password");                                         // CONFIRMED
    public static By TC12_ConfirmPassword = By.id("confirm_password");                          // CONFIRMED
    public static By TC12_CreateAccountButton =
            By.xpath("//button[@type='submit' and contains(.,'Create Account')]");               // CONFIRMED
    // The error message: an element whose OWN text contains the word "match".
    public static By TC12_ErrorMessage =
            By.xpath("//*[not(self::script) and not(self::style) and text()[contains(translate(.,'MATCH','match'),'match')]]");
}