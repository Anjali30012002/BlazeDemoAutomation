
package com.blazedemo.utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "flightSearchData")
    public static Object[][] flightSearchData() {

        return new Object[][] {
                {"Boston", "New York"},
                {"Paris", "London"},
                {"Portland", "Berlin"},
                {"San Diego", "Rome"}
        };
    }
}
