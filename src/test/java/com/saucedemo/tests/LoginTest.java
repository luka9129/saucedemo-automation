package com.saucedemo.tests;

import com.saucedemo.data.DataProviders;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class LoginTest extends BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(LoginTest.class);

    @Test(description = "UC-1 Test Login form with empty credentials")
    public void testLoginWithEmptyCredentials() {
        logger.info("Starting test: testLoginWithEmptyCredentials");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.clickLoginButton();

        assertThat(loginPage.getErrorMessage())
                .as("Error message for empty username should be correct")
                .isEqualTo(Constants.USERNAME_REQUIRED_ERROR);
    }

    @Test(description = "UC-2 Test Login form with empty password")
    public void testLoginWithEmptyPassword() {
        logger.info("Starting test: testLoginWithEmptyPassword");
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername("standard_user");
        loginPage.clickLoginButton();

        assertThat(loginPage.getErrorMessage())
                .as("Error message for empty password should be correct")
                .isEqualTo(Constants.PASSWORD_REQUIRED_ERROR);
    }

    @Test(
            description = "UC-3 Test Login form with valid credentials",
            dataProvider = "validUsers",
            dataProviderClass = DataProviders.class
    )
    public void testLoginWithValidCredentials(String username) {
        logger.info("Starting test: testLoginWithValidCredentials for user: {}", username);
        LoginPage loginPage = new LoginPage(driver);

        loginPage.enterUsername(username);
        loginPage.enterPassword(Constants.SECRET_SAUCE_PASSWORD);
        loginPage.clickLoginButton();

        ProductsPage productsPage = new ProductsPage(driver);
        assertThat(productsPage.getPageTitle())
                .as("Page title after successful login should be 'Swag Labs'")
                .isEqualTo(Constants.DASHBOARD_PAGE_TITLE);
    }
}