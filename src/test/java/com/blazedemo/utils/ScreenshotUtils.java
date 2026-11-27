
package com.blazedemo.utils;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class ScreenshotUtils {

    public static String takeScreenshot(WebDriver driver, String testName) {

        if (driver == null) {
            System.out.println("Screenshot not captured: WebDriver is null.");
            return null;
        }

        try {
            // Create screenshots folder
            Path screenshotDirectory = Paths.get("screenshots");

            Files.createDirectories(screenshotDirectory);

            // Generate timestamp
            String timestamp = LocalDateTime.now().format(
                    DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss")
            );

            // Clean test name
            String cleanTestName = testName.replaceAll("[^a-zA-Z0-9_-]", "_");

            // Screenshot filename
            String fileName = cleanTestName + "_" + timestamp + ".png";

            Path destination = screenshotDirectory.resolve(fileName);

            // Capture screenshot
            File source = ((TakesScreenshot) driver)
                    .getScreenshotAs(OutputType.FILE);

            // Copy screenshot to destination
            Files.copy(
                    source.toPath(),
                    destination,
                    StandardCopyOption.REPLACE_EXISTING
            );

            String screenshotPath = destination.toAbsolutePath().toString();

            System.out.println("Screenshot saved: " + screenshotPath);

            return screenshotPath;

        } catch (IOException e) {
            System.out.println("Unable to capture screenshot: " + e.getMessage());
            return null;
        }
    }
}
