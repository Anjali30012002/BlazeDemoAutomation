
package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

public class HomePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By pageHeading =
            By.cssSelector("div.jumbotron h1");

    private By brandLink =
            By.cssSelector("a.brand[href='index.php']");

    private By homeLink =
            By.cssSelector("a.brand[href='home']");

    private By departureDropdown =
            By.cssSelector("select[name='fromPort']");

    private By destinationDropdown =
            By.cssSelector("select[name='toPort']");

    private By findFlightsButton =
            By.cssSelector("input[value='Find Flights']");

    private By flightSearchForm =
            By.cssSelector("form[action='reserve.php']");

    private By vacationLink =
            By.cssSelector("a[href='vacation.html']");

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public String getHomePageHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)).getText();
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public boolean isDepartureDropdownDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        departureDropdown)).isDisplayed();
    }

    public boolean isDestinationDropdownDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        destinationDropdown)).isDisplayed();
    }

    public boolean isFindFlightsButtonDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        findFlightsButton)).isDisplayed();
    }

    public boolean isFlightSearchFormDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        flightSearchForm)).isDisplayed();
    }

    public List<String> getDepartureCityOptions() {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        departureDropdown));

        return new Select(dropdown).getOptions().stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public List<String> getDestinationCityOptions() {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        destinationDropdown));

        return new Select(dropdown).getOptions().stream()
                .map(WebElement::getText)
                .collect(Collectors.toList());
    }

    public void selectDepartureCity(String city) {
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        departureDropdown));

        new Select(dropdown).selectByVisibleText(city);
    }

    public void selectDestinationCity(String city) {
        WebElement dropdown = wait.until(
                ExpectedConditions.elementToBeClickable(
                        destinationDropdown));

        new Select(dropdown).selectByVisibleText(city);
    }

    public String getSelectedDepartureCity() {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        departureDropdown));

        return new Select(dropdown)
                .getFirstSelectedOption().getText();
    }

    public String getSelectedDestinationCity() {
        WebElement dropdown = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        destinationDropdown));

        return new Select(dropdown)
                .getFirstSelectedOption().getText();
    }

    public void clickFindFlights() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        findFlightsButton)).click();
    }

    public void searchFlights(String departureCity,
                              String destinationCity) {
        selectDepartureCity(departureCity);
        selectDestinationCity(destinationCity);
        clickFindFlights();
    }

    public void clickBrandLink() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        brandLink)).click();
    }

    public void clickHomeLink() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        homeLink)).click();
    }

    public void clickVacationLink() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        vacationLink)).click();
    }
}
