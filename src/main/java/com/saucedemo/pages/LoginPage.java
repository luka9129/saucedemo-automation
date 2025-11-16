package com.saucedemo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class LoginPage extends BasePage {

    private static final Logger logger = LoggerFactory.getLogger(LoginPage.class);

    private final By usernameInput = By.cssSelector("#user-name");
    private final By passwordInput = By.cssSelector("#password");
    private final By loginButton = By.cssSelector("#login-button");
    private final By errorMessageContainer = By.cssSelector("h3[data-test='error']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void enterUsername(String username) {
        logger.info("Entering username: {}", username);
        driver.findElement(usernameInput).sendKeys(username);
    }

    public void enterPassword(String password) {
        logger.info("Entering password: {}", password);
        driver.findElement(passwordInput).sendKeys(password);
    }

    public void clickLoginButton() {
        logger.info("Clicking login button");
        driver.findElement(loginButton).click();
    }

    public void clearUsername() {
        logger.info("Clearing username field");
        driver.findElement(usernameInput).clear();
    }

    public void clearPassword() {
        logger.info("Clearing password field");
        driver.findElement(passwordInput).clear();
    }

    public String getErrorMessage() {
        String errorText = driver.findElement(errorMessageContainer).getText();
        logger.info("Retrieved error message: {}", errorText);
        return errorText;
    }
}