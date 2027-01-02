package com.travel.utils;

import java.time.Duration;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.travel.base.BaseTest;
import com.travel.pages.SignupObjects;

// SignupMethods: all methods of the Signup page, separate for each test case.
public class SignupMethods extends BaseTest {

    // Wait up to 10 seconds
    private static WebDriverWait waitUp() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------------- Common: used by the Signup test cases ----------------

    // Open the Signup page and close the demo pop-up if it shows
    public static void Common_OpenSignupPage() {
        driver.get(SIGNUP_URL);
        LoginMethods.Common_CloseDemoPopup();
    }

    // Read the message that the browser shows for a box (for example "Please fill out this field")
    private static String Common_BrowserMessage(By box) {
        return (String) ((JavascriptExecutor) driver)
                .executeScript("return arguments[0].validationMessage;", driver.findElement(box));
    }

    // Turn a number written in digits or words into a number.
    // Examples: "24", "seven", "thirteen", "twenty-four", "twenty four"
    private static int Common_WordToNumber(String text) {
        text = text.trim().toLowerCase();

        // digits: use them directly
        if (text.matches("\\d+")) {
            return Integer.parseInt(text);
        }

        Map<String, Integer> units = Map.ofEntries(
                Map.entry("zero", 0), Map.entry("one", 1), Map.entry("two", 2), Map.entry("three", 3),
                Map.entry("four", 4), Map.entry("five", 5), Map.entry("six", 6), Map.entry("seven", 7),
                Map.entry("eight", 8), Map.entry("nine", 9), Map.entry("ten", 10), Map.entry("eleven", 11),
                Map.entry("twelve", 12), Map.entry("thirteen", 13), Map.entry("fourteen", 14),
                Map.entry("fifteen", 15), Map.entry("sixteen", 16), Map.entry("seventeen", 17),
                Map.entry("eighteen", 18), Map.entry("nineteen", 19));
        Map<String, Integer> tens = Map.ofEntries(
                Map.entry("twenty", 20), Map.entry("thirty", 30), Map.entry("forty", 40),
                Map.entry("fifty", 50), Map.entry("sixty", 60), Map.entry("seventy", 70),
                Map.entry("eighty", 80), Map.entry("ninety", 90));

        // words: add the pieces, for example "twenty-four" = 20 + 4
        int total = 0;
        for (String word : text.split("[\\s\\-\\u2010-\\u2015]+")) {
            if (word.isEmpty() || word.equals("and")) {
                continue;
            }
            if (units.containsKey(word)) {
                total += units.get(word);
            } else if (tens.containsKey(word)) {
                total += tens.get(word);
            } else if (word.equals("hundred")) {
                total = (total == 0 ? 1 : total) * 100;
            } else {
                throw new RuntimeException("Security Check: unknown number word: " + word + " (in: " + text + ")");
            }
        }
        return total;
    }

    // Read the question ("what is twenty-four minus nineteen?"), solve it, and type the answer
    public static void Common_SolveSecurityCheck() {
        String question = driver.findElement(SignupObjects.Common_SecurityQuestion).getText().toLowerCase();
        System.out.println("SECURITY QUESTION: " + question);   // TEMPORARY: shows the question in the Console

        // keep only the part between "what is" and the question mark
        int start = question.indexOf("what is") + 7;
        int end = question.indexOf("?");
        String sum = question.substring(start, end).trim();
        String[] tokens = sum.split("[\\s\\u00a0]+");    // for example: ["twenty-four", "minus", "nineteen"]

        // find the operator: the token that is plus, minus, times, and so on
        int operatorIndex = -1;
        for (int i = 1; i < tokens.length - 1; i++) {
            String token = tokens[i];
            if (token.equals("plus") || token.equals("+") || token.equals("minus") || token.equals("-")
                    || token.equals("\u2212") || token.equals("times") || token.equals("x")
                    || token.equals("*") || token.equals("\u00d7") || token.equals("\u00f7")
                    || token.equals("/")) {
                operatorIndex = i;
                break;
            }
        }
        if (operatorIndex == -1) {
            throw new RuntimeException("Security Check: no operator found in: " + question);
        }

        // everything before the operator is the first number, everything after is the second number
        String first = String.join(" ", java.util.Arrays.copyOfRange(tokens, 0, operatorIndex));
        String second = String.join(" ", java.util.Arrays.copyOfRange(tokens, operatorIndex + 1, tokens.length));
        int a = Common_WordToNumber(first);
        int b = Common_WordToNumber(second);

        int answer;
        switch (tokens[operatorIndex]) {
            case "plus":
            case "+":
                answer = a + b;
                break;
            case "minus":
            case "-":
            case "\u2212":                               // the long minus sign
                answer = a - b;
                break;
            case "times":
            case "x":
            case "*":
            case "\u00d7":                               // the multiplication sign ×
                answer = a * b;
                break;
            default:                                     // the division signs ÷ and /
                answer = a / b;
                break;
        }
        driver.findElement(SignupObjects.Common_SecurityAnswer).sendKeys(String.valueOf(answer));
    }

    // Tick the Terms checkbox: it is a styled box that another element covers,
    // so we scroll it into view and click it with JavaScript
    public static void Common_TickTerms() {
        WebElement terms = driver.findElement(SignupObjects.Common_TermsBox);
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", terms);
        if (!terms.isSelected()) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", terms);
        }
    }

    // ---------------- TC09 - Signup with valid details ----------------

    // TC09 step 1: Open the Signup page
    public static void TC09_OpenSignupPage() {
        Common_OpenSignupPage();
    }

    // TC09 steps 2 to 5: Fill the boxes with valid data
    public static void TC09_EnterFirstName(String value) {
        driver.findElement(SignupObjects.TC09_FirstName).sendKeys(value);
    }

    public static void TC09_EnterLastName(String value) {
        driver.findElement(SignupObjects.TC09_LastName).sendKeys(value);
    }

    public static void TC09_EnterPhone(String value) {
        driver.findElement(SignupObjects.TC09_Phone).sendKeys(value);
    }

    public static void TC09_EnterEmail(String value) {
        driver.findElement(SignupObjects.TC09_Email).sendKeys(value);
    }

    // TC09 steps 6 and 7: Enter the password and the same confirm password
    public static void TC09_EnterPassword(String value) {
        driver.findElement(SignupObjects.TC09_Password).sendKeys(value);
    }

    public static void TC09_EnterConfirmPassword(String value) {
        driver.findElement(SignupObjects.TC09_ConfirmPassword).sendKeys(value);
    }

    // TC09 step 8: Answer the Security Check question, and tick Terms
    public static void TC09_SolveSecurityCheckAndTickTerms() {
        Common_SolveSecurityCheck();
        Common_TickTerms();
    }

    // TC09 step 9: Click the Signup button
    public static void TC09_ClickCreateAccount() {
        waitUp().until(ExpectedConditions.elementToBeClickable(SignupObjects.TC09_CreateAccountButton)).click();
    }

    // TC09 expected result: a success message is shown
    public static boolean TC09_IsSuccessMessageShown() {
        try {
            // wait until the visible page text contains "registration successful"
            waitUp().until(d -> d.findElement(By.tagName("body")).getText().toLowerCase()
                    .contains("registration successful"));
            return true;
        } catch (TimeoutException e) {
            // TEMPORARY DIAGNOSTIC: print what the page shows
            String body = driver.findElement(By.tagName("body")).getText();
            System.out.println("TC09 DIAGNOSTIC - CURRENT ADDRESS: " + driver.getCurrentUrl());
            System.out.println("TC09 DIAGNOSTIC - PAGE TEXT (first 800 characters): "
                    + body.substring(0, Math.min(800, body.length())));
            return false;
        }
    }

    // ---------------- TC10 - Signup with all fields empty ----------------

    // TC10 step 1: Open the Signup page
    public static void TC10_OpenSignupPage() {
        Common_OpenSignupPage();
    }

    // TC10 step 3: Click the Signup button (step 2 is "leave all fields empty", so no code)
    public static void TC10_ClickCreateAccount() {
        waitUp().until(ExpectedConditions.elementToBeClickable(SignupObjects.TC10_CreateAccountButton)).click();
    }

    // TC10 expected result: a validation message is shown
    public static boolean TC10_IsValidationMessageShown() {
        return !Common_BrowserMessage(SignupObjects.TC10_FirstName).isEmpty();
    }

    // TC10 expected result: no account is created, we stay on the form
    public static boolean TC10_IsStillOnSignupForm() {
        return driver.findElement(SignupObjects.TC10_FirstName).isDisplayed();
    }

    // ---------------- TC11 - Signup with an invalid email format ----------------

    // TC11 step 1: Open the Signup page
    public static void TC11_OpenSignupPage() {
        Common_OpenSignupPage();
    }

    // TC11 step 1: Fill the boxes with valid data
    public static void TC11_EnterFirstName(String value) {
        driver.findElement(SignupObjects.TC11_FirstName).sendKeys(value);
    }

    public static void TC11_EnterLastName(String value) {
        driver.findElement(SignupObjects.TC11_LastName).sendKeys(value);
    }

    public static void TC11_EnterPhone(String value) {
        driver.findElement(SignupObjects.TC11_Phone).sendKeys(value);
    }

    public static void TC11_EnterPassword(String value) {
        driver.findElement(SignupObjects.TC11_Password).sendKeys(value);
    }

    public static void TC11_EnterConfirmPassword(String value) {
        driver.findElement(SignupObjects.TC11_ConfirmPassword).sendKeys(value);
    }

    // TC11 step 2: Enter an invalid email
    public static void TC11_EnterEmail(String value) {
        driver.findElement(SignupObjects.TC11_Email).sendKeys(value);
    }

    // TC11 step 3: Click the Signup button
    public static void TC11_ClickCreateAccount() {
        waitUp().until(ExpectedConditions.elementToBeClickable(SignupObjects.TC11_CreateAccountButton)).click();
    }

    // TC11 expected result: a validation message about the email ("@" is missing)
    public static boolean TC11_IsEmailMessageShown() {
        return Common_BrowserMessage(SignupObjects.TC11_Email).contains("@");
    }

    // ---------------- TC12 - Signup when password and confirm password do not match ----------------

    // TC12 step 1: Open the Signup page
    public static void TC12_OpenSignupPage() {
        Common_OpenSignupPage();
    }

    // TC12 step 1: Fill the boxes with valid data
    public static void TC12_EnterFirstName(String value) {
        driver.findElement(SignupObjects.TC12_FirstName).sendKeys(value);
    }

    public static void TC12_EnterLastName(String value) {
        driver.findElement(SignupObjects.TC12_LastName).sendKeys(value);
    }

    public static void TC12_EnterEmail(String value) {
        driver.findElement(SignupObjects.TC12_Email).sendKeys(value);
    }

    public static void TC12_EnterPhone(String value) {
        driver.findElement(SignupObjects.TC12_Phone).sendKeys(value);
    }

    // TC12 step 2: Enter the password
    public static void TC12_EnterPassword(String value) {
        driver.findElement(SignupObjects.TC12_Password).sendKeys(value);
    }

    // TC12 step 3: Enter a DIFFERENT confirm password
    public static void TC12_EnterConfirmPassword(String value) {
        driver.findElement(SignupObjects.TC12_ConfirmPassword).sendKeys(value);
    }

    // TC12 step 1: answer the Security Check, and tick Terms
    public static void TC12_SolveSecurityCheckAndTickTerms() {
        Common_SolveSecurityCheck();
        Common_TickTerms();
    }

    // TC12 step 4: Click the Signup button
    public static void TC12_ClickCreateAccount() {
        waitUp().until(ExpectedConditions.elementToBeClickable(SignupObjects.TC12_CreateAccountButton)).click();
    }

    // TC12 expected result: an error says the passwords do not match
    public static boolean TC12_IsMismatchMessageShown() {
        try {
            waitUp().until(ExpectedConditions.visibilityOfElementLocated(SignupObjects.TC12_ErrorMessage));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}