
package com.blazedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ReservePage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By pageHeading =
            By.cssSelector("div.container h3");

    private By flightTable =
            By.cssSelector("table.table");

    private By flightRows =
            By.cssSelector("table.table tbody tr");

    public ReservePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15));
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getFlightHeading() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        pageHeading)).getText();
    }

    public boolean isFlightTableDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        flightTable)).isDisplayed();
    }

    public int getNumberOfFlights() {
        wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(
                flightRows));

        return driver.findElements(flightRows).size();
    }

    public int getFlightRowCount() {
        return driver.findElements(flightRows).size();
    }

    public List<String> getAirlineNames() {
        List<WebElement> elements = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        By.cssSelector(
                                "table.table tbody tr td:nth-child(3)")));

        List<String> airlines = new ArrayList<>();

        for (WebElement element : elements) {
            airlines.add(element.getText());
        }

        return airlines;
    }

    // Extract price by identifying the cell containing $
    private WebElement getPriceCell(WebElement row) {

        List<WebElement> cells =
                row.findElements(By.tagName("td"));

        for (WebElement cell : cells) {

            String text = cell.getText().trim();

            if (text.matches("\\$\\s*[\\d,]+(\\.\\d{1,2})?")) {
                return cell;
            }
        }

        throw new IllegalStateException(
                "Price cell not found in flight row: "
                        + row.getText());
    }

    // Convert the actual price text into a numeric value
    private double parseFlightPrice(WebElement row) {

        String priceText = getPriceCell(row)
                .getText()
                .replace("$", "")
                .replace(",", "")
                .trim();

        return Double.parseDouble(priceText);
    }

    public List<Double> getFlightPrices() {

        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        flightRows));

        List<Double> prices = new ArrayList<>();

        for (WebElement row : rows) {
            prices.add(parseFlightPrice(row));
        }

        return prices;
    }

    public String getFlightNumber(int rowIndex) {
        return getRow(rowIndex).findElement(
                By.cssSelector("td:nth-child(2)")).getText();
    }

    public String getAirline(int rowIndex) {
        return getRow(rowIndex).findElement(
                By.cssSelector("td:nth-child(3)")).getText();
    }

    public String getDepartureTime(int rowIndex) {
        return getRow(rowIndex).findElement(
                By.cssSelector("td:nth-child(4)")).getText();
    }

    public String getArrivalTime(int rowIndex) {
        return getRow(rowIndex).findElement(
                By.cssSelector("td:nth-child(5)")).getText();
    }

    public String getPrice(int rowIndex) {
        return getPriceCell(getRow(rowIndex)).getText();
    }

    private WebElement getRow(int rowIndex) {

        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        flightRows));

        if (rowIndex < 0 || rowIndex >= rows.size()) {
            throw new IndexOutOfBoundsException(
                    "Invalid flight row index: " + rowIndex);
        }

        return rows.get(rowIndex);
    }

    public void chooseFlight(int rowIndex) {

        WebElement button = getRow(rowIndex).findElement(
                By.cssSelector(
                        "input[value='Choose This Flight']"));

        wait.until(ExpectedConditions.elementToBeClickable(button))
                .click();
    }

    public void chooseFirstFlight() {
        chooseFlight(0);
    }

    public void chooseCheapestFlight() {

        List<WebElement> rows = wait.until(
                ExpectedConditions.visibilityOfAllElementsLocatedBy(
                        flightRows));

        int cheapestIndex = 0;
        double lowestPrice = Double.MAX_VALUE;

        for (int i = 0; i < rows.size(); i++) {

            double price = parseFlightPrice(rows.get(i));

            if (price < lowestPrice) {
                lowestPrice = price;
                cheapestIndex = i;
            }
        }

        System.out.println("Cheapest Flight Price: $" + lowestPrice);

        chooseFlight(cheapestIndex);
    }
}
