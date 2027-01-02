package com.travel.pages;

import org.openqa.selenium.By;

// FlightObjects: the locators of the Flight Search form, separate for each test case.
public class FlightObjects {

    // ---------------- Common: used by TC06 and TC08 ----------------
    public static By Common_FromTrigger = By.id("fl_from_trigger");   // CONFIRMED from your screenshot
    public static By Common_ToTrigger = By.id("fl_to_trigger");       // CONFIRMED from your screenshot

    // The typing box exists only inside the box that is open (the page builds it when you click)
    public static By Common_AirportSearchBox =
            By.cssSelector("#fl_from_trigger input, #fl_to_trigger input");                            // based on the page's HTML

    // One airport in the list, found by its code, for example KLH or PNQ
    public static By Common_Airport(String airportCode) {
        return By.xpath("(//*[contains(normalize-space(text()),'" + airportCode + "')])[last()]");    // TO CONFIRM
    }

    public static By Common_DateBox = By.id("flights_departure_date");   // CONFIRMED from your screenshot            
    public static By Common_FutureDay =
            By.xpath("(//div[contains(@class,'datepicker')]//div["
                    + "contains(concat(' ',normalize-space(@class),' '),' day ') "
                    + "and not(contains(concat(' ',normalize-space(@class),' '),' disabled ')) "
                    + "and not(contains(concat(' ',normalize-space(@class),' '),' old ')) "
                    + "and not(contains(concat(' ',normalize-space(@class),' '),' new '))])[last()]");

    // ---------------- TC06 - Search with valid source, destination and date ----------------
    public static By TC06_SearchButton = By.cssSelector("button[aria-label='Search Flights']");       // CONFIRMED
    public static By TC06_NoFlightsMessage = By.xpath("//*[contains(text(),'No flights found')]");

    // ---------------- TC07 - Search with Arrival To empty ----------------
    public static By TC07_SearchButton = By.cssSelector("button[aria-label='Search Flights']");       // CONFIRMED
    public static By TC07_AirportMessage =
            By.cssSelector("div.alert-error p");   // CONFIRMED: the alert bar's message paragraph               // TO CONFIRM

    // ---------------- TC08 - Search a route that has no flights ----------------
    public static By TC08_SearchButton = By.cssSelector("button[aria-label='Search Flights']");       // CONFIRMED
    public static By TC08_NoFlightsMessage = By.xpath("//*[contains(text(),'No flights found')]");
}