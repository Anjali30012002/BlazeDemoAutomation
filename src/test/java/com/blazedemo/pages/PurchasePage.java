
package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PurchasePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By pageHeading =
            By.tagName("h2");

    private By nameField = By.id("inputName");
    private By addressField = By.id("address");
    private By cityField = By.id("city");
    private By stateField = By.id("state");
    private By zipCodeField = By.id("zipCode");

    private By cardNumberField = By.id("creditCardNumber");
    private By cardMonthField = By.id("creditCardMonth");
    private By cardYearField = By.id("creditCardYear");
    private By nameOnCardField = By.id("nameOnCard");

    private By cardTypeDropdown = By.id("cardType");
    private By rememberMeCheckbox = By.id("rememberMe");

    private By purchaseFlightButton =
            By.cssSelector("input[value='Purchase Flight']");

    public PurchasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getPageHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)).getText();
    }

    public void enterName(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                nameField)).sendKeys(name);
    }

    public void enterAddress(String address) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                addressField)).sendKeys(address);
    }

    public void enterCity(String city) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                cityField)).sendKeys(city);
    }

    public void enterState(String state) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                stateField)).sendKeys(state);
    }

    public void enterZipCode(String zipCode) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                zipCodeField)).sendKeys(zipCode);
    }

    public void enterCardNumber(String cardNumber) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                cardNumberField)).sendKeys(cardNumber);
    }

    public void enterCardMonth(String month) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        cardMonthField));

        element.clear();
        element.sendKeys(month);
    }

    public void enterCardYear(String year) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        cardYearField));

        element.clear();
        element.sendKeys(year);
    }

    public void enterNameOnCard(String name) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                nameOnCardField)).sendKeys(name);
    }

    public void selectCardType(String cardType) {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        cardTypeDropdown));

        new Select(dropdown).selectByValue(cardType);
    }

    public void selectRememberMe() {
        WebElement checkbox = wait.until(
                ExpectedConditions.elementToBeClickable(
                        rememberMeCheckbox));

        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    public boolean isPurchaseButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        purchaseFlightButton)).isDisplayed();
    }

    public void clickPurchaseFlight() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        purchaseFlightButton)).click();
    }

    public void fillPassengerDetails(
            String name,
            String address,
            String city,
            String state,
            String zipCode,
            String cardNumber,
            String month,
            String year,
            String nameOnCard,
            String cardType) {

        enterName(name);
        enterAddress(address);
        enterCity(city);
        enterState(state);
        enterZipCode(zipCode);
        enterCardNumber(cardNumber);
        enterCardMonth(month);
        enterCardYear(year);
        enterNameOnCard(nameOnCard);
        selectCardType(cardType);
    }
}
