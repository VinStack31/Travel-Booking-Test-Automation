package com.travel.utils;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.travel.base.BaseTest;
import com.travel.pages.FlightObjects;

// FlightMethods: all methods of the Flight Search form, separate for each test case.
public class FlightMethods extends BaseTest {

    // Wait up to 10 seconds
    private static WebDriverWait waitUp() {
        return new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ---------------- Common: used by TC06, TC07 and TC08 ----------------

    // Open the Home page (Flights tab) and close the demo pop-up if it shows
    public static void Common_OpenHomePage() {
        driver.get(HOME_URL);
        LoginMethods.Common_CloseDemoPopup();
    }

    // Choose an airport: click the box, type the city, click the result with that airport code
    public static void Common_ChooseAirport(By triggerBox, String city, String airportCode) {
        waitUp().until(ExpectedConditions.elementToBeClickable(triggerBox)).click();
        waitUp().until(ExpectedConditions.visibilityOfElementLocated(FlightObjects.Common_AirportSearchBox))
                .sendKeys(city);
        waitUp().until(ExpectedConditions.elementToBeClickable(FlightObjects.Common_Airport(airportCode))).click();
    }

    // All calendar days that can be clicked AND are visible on the screen
    private static List<WebElement> getVisibleDays() {
        List<WebElement> visibleDays = new ArrayList<>();
        for (WebElement day : driver.findElements(By.cssSelector("div.day:not(.disabled):not(.old):not(.new)"))) {
            if (day.isDisplayed()) {
                visibleDays.add(day);
            }
        }
        return visibleDays;
    }

    // Choose a future departure date: the calendar may already be open, so click a visible day
    public static void Common_ChooseFutureDate() {
        try {
            waitUp().until(ExpectedConditions.elementToBeClickable(FlightObjects.Common_DateBox)).click();
        } catch (ElementClickInterceptedException e) {
            // the calendar is already open, so there is no need to click the date box
        }
        // wait until the calendar shows at least one day
        waitUp().until(d -> !getVisibleDays().isEmpty());
        List<WebElement> days = getVisibleDays();
        // click the 10th visible day (about 10 days from today), or the last one if there are fewer
        days.get(Math.min(9, days.size() - 1)).click();
    }

    // ---------------- TC06 - Search with valid source, destination and date ----------------

    // TC06 step 1: Open the Home page, Flights tab
    public static void TC06_OpenHomePage() {
        Common_OpenHomePage();
    }

    // TC06 step 2: Choose the departure city
    public static void TC06_ChooseFrom(String city, String airportCode) {
        Common_ChooseAirport(FlightObjects.Common_FromTrigger, city, airportCode);
    }

    // TC06 step 3: Choose the arrival city
    public static void TC06_ChooseTo(String city, String airportCode) {
        Common_ChooseAirport(FlightObjects.Common_ToTrigger, city, airportCode);
    }

    // TC06 step 4: Choose a future date
    public static void TC06_ChooseDate() {
        Common_ChooseFutureDate();
    }

    // TC06 step 5: Click Search
    public static void TC06_ClickSearch() {
        waitUp().until(ExpectedConditions.elementToBeClickable(FlightObjects.TC06_SearchButton)).click();
    }

    // TC06 expected result: flights are listed (the "No flights found" message is NOT shown)
    public static boolean TC06_AreFlightsListed() {
        try {
            waitUp().until(ExpectedConditions.visibilityOfElementLocated(FlightObjects.TC06_NoFlightsMessage));
            return false;
        } catch (TimeoutException e) {
            return true;
        }
    }

    // ---------------- TC07 - Search with Arrival To empty ----------------

    // TC07 step 1: Open the Home page, Flights tab
    public static void TC07_OpenHomePage() {
        Common_OpenHomePage();
    }

    // TC07 steps 2 and 3: leave Arrival To empty, then click Search
    public static void TC07_ClickSearch() {
        waitUp().until(ExpectedConditions.elementToBeClickable(FlightObjects.TC07_SearchButton)).click();
    }

    // TC07 expected result: a message asks to select both airports
    public static boolean TC07_IsAirportMessageShown() {
        try {
            String text = waitUp()
                    .until(ExpectedConditions.visibilityOfElementLocated(FlightObjects.TC07_AirportMessage))
                    .getText();
            return text.contains("select both departure and arrival");
        } catch (TimeoutException e) {
            return false;
        }
    }

    // ---------------- TC08 - Search a route that has no flights ----------------

    // TC08 step 1: Open the Home page, Flights tab
    public static void TC08_OpenHomePage() {
        Common_OpenHomePage();
    }

    // TC08 step 2: Choose the departure city
    public static void TC08_ChooseFrom(String city, String airportCode) {
        Common_ChooseAirport(FlightObjects.Common_FromTrigger, city, airportCode);
    }

    // TC08 step 3: Choose the arrival city
    public static void TC08_ChooseTo(String city, String airportCode) {
        Common_ChooseAirport(FlightObjects.Common_ToTrigger, city, airportCode);
    }

    // TC08 step 4: Choose a future date
    public static void TC08_ChooseDate() {
        Common_ChooseFutureDate();
    }

    // TC08 step 5: Click Search
    public static void TC08_ClickSearch() {
        waitUp().until(ExpectedConditions.elementToBeClickable(FlightObjects.TC08_SearchButton)).click();
    }

    // TC08 expected result: a "No flights found" message is shown
    public static boolean TC08_IsNoFlightsMessageShown() {
        try {
            waitUp().until(ExpectedConditions.visibilityOfElementLocated(FlightObjects.TC08_NoFlightsMessage));
            return true;
        } catch (TimeoutException e) {
            return false;
        }
    }
}