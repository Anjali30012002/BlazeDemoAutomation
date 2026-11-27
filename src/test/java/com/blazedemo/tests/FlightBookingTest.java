
package com.blazedemo.tests;

import com.blazedemo.base.BaseTest;
import com.blazedemo.pages.HomePage;
import com.blazedemo.pages.ReservePage;
import com.blazedemo.pages.PurchasePage;
import com.blazedemo.pages.ConfirmationPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class FlightBookingTest extends BaseTest {

    @Test
    public void verifyCompleteFlightBooking() {

        // Step 1: Open Home Page and Search Flights
        HomePage homePage = new HomePage(driver);

        homePage.searchFlights("Boston", "New York");

        // Step 2: Select Cheapest Flight
        ReservePage reservePage = new ReservePage(driver);

        Assert.assertTrue(
                reservePage.getFlightRowCount() > 0,
                "No flights available for booking!"
        );

        reservePage.chooseCheapestFlight();

        // Step 3: Enter Passenger Details
        PurchasePage purchasePage = new PurchasePage(driver);

        purchasePage.fillPassengerDetails(
                "Test Passenger",
                "123 Test Street",
                "Bengaluru",
                "Karnataka",
                "560001",
                "4111111111111111",
                "11",
                "2028",
                "Test Passenger",
                "visa"
        );

        // Step 4: Verify Purchase Button
        Assert.assertTrue(
                purchasePage.isPurchaseButtonDisplayed(),
                "Purchase button is not displayed!"
        );

        // Step 5: Complete Booking
        purchasePage.clickPurchaseFlight();

        // Step 6: Verify Confirmation Page
        ConfirmationPage confirmationPage =
                new ConfirmationPage(driver);

        Assert.assertEquals(
                confirmationPage.getConfirmationHeading(),
                "Thank you for your purchase today!",
                "Booking confirmation message is incorrect!"
        );

        Assert.assertTrue(
                confirmationPage.isConfirmationTableDisplayed(),
                "Confirmation details are not displayed!"
        );

        Assert.assertFalse(
                confirmationPage.getBookingId().isEmpty(),
                "Booking ID is missing!"
        );

        System.out.println("Flight Booking Successful!");
        System.out.println("Booking ID: "
                + confirmationPage.getBookingId());

        System.out.println("Booking Status: "
                + confirmationPage.getBookingStatus());
    }
}
