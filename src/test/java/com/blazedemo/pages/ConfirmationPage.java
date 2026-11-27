
package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ConfirmationPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By successHeading =
            By.cssSelector("div.container h1");

    private By confirmationTable =
            By.cssSelector("table.table");

    public ConfirmationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getSuccessHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        successHeading)).getText();
    }

    public boolean isConfirmationTableDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        confirmationTable)).isDisplayed();
    }

    private String getConfirmationValue(String label) {
        By valueLocator = By.xpath(
                "//table[@class='table']//tr[td[1][normalize-space()='" +
                        label + "']]/td[2]");

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        valueLocator)).getText();
    }

    public String getBookingId() {
        return getConfirmationValue("Id");
    }

    public String getBookingStatus() {
        return getConfirmationValue("Status");
    }

    public String getBookingAmount() {
        return getConfirmationValue("Amount");
    }

    public String getCardNumber() {
        return getConfirmationValue("Card Number");
    }

    public String getCardExpiration() {
        return getConfirmationValue("Expiration");
    }

    public String getAuthCode() {
        return getConfirmationValue("Auth Code");
    }

    public String getBookingDate() {
        return getConfirmationValue("Date");
    }

    public String getConfirmationHeading() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("div.container h1")
                )
        ).getText().trim();
    }
}
