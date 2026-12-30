package com.travel.pages;

import org.openqa.selenium.By;

// LoginObjects: the locators of the Login page, separate for each test case.
public class LoginObjects {

    // ---------------- Common: demo pop-up (shows before every test case) ----------------
    public static By Common_DemoPopup = By.id("demoWarningModal");
    public static By Common_DemoPopupButton = By.cssSelector("#demoWarningModal button");

    // ---------------- TC01 - Login with valid email and password ----------------
    public static By TC01_Email = By.cssSelector("input[type='email']");
    public static By TC01_Password = By.cssSelector("input[type='password']");
    public static By TC01_LoginButton = By.xpath("//button[contains(.,'Sign In')]");

    // ---------------- TC02 - Login with wrong password ----------------
    public static By TC02_Email = By.cssSelector("input[type='email']");
    public static By TC02_Password = By.cssSelector("input[type='password']");
    public static By TC02_LoginButton = By.xpath("//button[contains(.,'Sign In')]");
    public static By TC02_ErrorMessage = By.xpath("//*[contains(text(),'Invalid Credentials')]");

    // ---------------- TC03 - Login with an unregistered email ----------------
    public static By TC03_Email = By.cssSelector("input[type='email']");
    public static By TC03_Password = By.cssSelector("input[type='password']");
    public static By TC03_LoginButton = By.xpath("//button[contains(.,'Sign In')]");
    public static By TC03_ErrorMessage = By.xpath("//*[contains(text(),'Invalid Credentials')]");

    // ---------------- TC04 - Login with both fields empty ----------------
    public static By TC04_LoginButton = By.xpath("//button[contains(.,'Sign In')]");

    // ---------------- TC05 - Login with empty password ----------------
    public static By TC05_Email = By.cssSelector("input[type='email']");
    public static By TC05_LoginButton = By.xpath("//button[contains(.,'Sign In')]");
}