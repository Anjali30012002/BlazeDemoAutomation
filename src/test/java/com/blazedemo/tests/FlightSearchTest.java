
package com.blazedemo.tests;

import com.blazedemo.base.BaseTest;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.ReservePage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightSearchTest extends BaseTest {

    @Test
    public void verifyFlightSearch() {

        HomePage homePage = new HomePage(driver);

        homePage.selectDepartureCity("Boston");
        homePage.selectDestinationCity("New York");

        homePage.clickFindFlights();

        ReservePage reservePage = new ReservePage(driver);

        Assert.assertTrue(
                reservePage.isFlightTableDisplayed(),
                "Flight table is not displayed!"
        );

        Assert.assertTrue(
                reservePage.getFlightRowCount() > 0,
                "No flights are available!"
        );

        System.out.println("Flight Search Successful");
        System.out.println("Available Flights: "
                + reservePage.getFlightRowCount());
    }

    @Test
    public void verifyFlightDetails() {

        HomePage homePage = new HomePage(driver);

        homePage.searchFlights("Boston", "New York");

        ReservePage reservePage = new ReservePage(driver);

        Assert.assertTrue(
                reservePage.isFlightTableDisplayed(),
                "Flight details are not displayed!"
        );

        Assert.assertFalse(
                reservePage.getAirlineNames().isEmpty(),
                "Airline names are missing!"
        );

        Assert.assertFalse(
                reservePage.getFlightPrices().isEmpty(),
                "Flight prices are missing!"
        );

        System.out.println("Airline Names: "
                + reservePage.getAirlineNames());

        System.out.println("Flight Prices: "
                + reservePage.getFlightPrices());
    }
}
