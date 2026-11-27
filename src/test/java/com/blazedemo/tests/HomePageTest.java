package com.blazedemo.tests;

import com.blazedemo.base.BaseTest;
import org.testng.annotations.Test;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageTitle() {

        String actualTitle = driver.getTitle();

        System.out.println("Page Title: " + actualTitle);
    }
}