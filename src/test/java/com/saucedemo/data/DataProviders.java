package com.saucedemo.data;

import org.testng.annotations.DataProvider;

public class DataProviders {

    /**
     * Provides a set of valid usernames for the login test.
     * The method is static so it can be accessed without creating an instance of the class.
     */
    @DataProvider(name = "validUsers")
    public static Object[][] validUsersProvider() {
        return new Object[][]{
                {"standard_user"},
                {"problem_user"},
                {"performance_glitch_user"},
                {"error_user"},
                {"visual_user"}
        };
    }
}