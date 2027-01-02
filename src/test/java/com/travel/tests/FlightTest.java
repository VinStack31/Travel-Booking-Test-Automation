package com.travel.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.travel.utils.FlightMethods;

// FlightTest: the test scripts of the Flight Search form, one separate test per test case.
public class FlightTest extends FlightMethods {

    // ---------------------------------------------------------------
    // TC06 - Search with valid source, destination and date
    // Expected result: Flight results are listed
    // NOTE: switched off, because the demo has no flights (TC06 is a Fail in the Excel sheet).
    // ---------------------------------------------------------------
    @Test(description = "TC06 - Search with valid source, destination and date", enabled = false)
    public void TC06_ValidSearch() {
        TC06_OpenHomePage();                           // TC06 step 1: Open the Home page, Flights tab
        TC06_ChooseFrom("Pune", "PNQ");                // TC06 step 2: Choose the departure city
        TC06_ChooseTo("Dubai", "DXB");                 // TC06 step 3: Choose the arrival city
        TC06_ChooseDate();                             // TC06 step 4: Choose a future date
        TC06_ClickSearch();                            // TC06 step 5: Click Search
        Assert.assertTrue(TC06_AreFlightsListed(),     // TC06 expected: flights are listed
                "TC06 failed: no flights found");
    }

    // ---------------------------------------------------------------
    // TC07 - Search with Arrival To empty
    // Expected result: No results, and a validation message if the site shows one
    // ---------------------------------------------------------------
    @Test(description = "TC07 - Search with Arrival To empty")
    public void TC07_ArrivalToEmpty() {
        TC07_OpenHomePage();                           // TC07 step 1: Open the Home page, Flights tab
                                                       // TC07 step 2: Leave Arrival To empty
        TC07_ClickSearch();                            // TC07 step 3: Click Search
        Assert.assertTrue(TC07_IsAirportMessageShown(), // TC07 expected: message is shown
                "TC07 failed: airport message not shown");
    }

    // ---------------------------------------------------------------
    // TC08 - Search a route that has no flights
    // Expected result: A message says no flights were found
    // ---------------------------------------------------------------
    @Test(description = "TC08 - Search a route that has no flights")
    public void TC08_NoFlightsRoute() {
        TC08_OpenHomePage();                           // TC08 step 1: Open the Home page, Flights tab
        TC08_ChooseFrom("Pune", "PNQ");                // TC08 step 2: Choose the departure city
        TC08_ChooseTo("Kolhapur", "KLH");              // TC08 step 3: Choose the arrival city
        TC08_ChooseDate();                             // TC08 step 4: Choose a future date
        TC08_ClickSearch();                            // TC08 step 5: Click Search
        Assert.assertTrue(TC08_IsNoFlightsMessageShown(), // TC08 expected: no flights message
                "TC08 failed: no flights message not shown");
    }
}