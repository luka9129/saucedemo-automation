package com.saucedemo.tests;

import com.saucedemo.driver.DriverFactory;
import com.saucedemo.utils.Constants;
import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import java.time.Duration;

public class BaseTest {

    private static final Logger logger = LoggerFactory.getLogger(BaseTest.class);
    protected WebDriver driver;

    @Parameters("browser")
    @BeforeMethod
    public void setUp(String browser) {
        logger.info("Setting up WebDriver for {} browser.", browser);

        driver = DriverFactory.getInstance().getDriver(browser);

        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();
        driver.get(Constants.BASE_URL);
        logger.info("Navigated to saucedemo.com");
    }

    @AfterMethod
    public void tearDown() {
        logger.info("Tearing down WebDriver.");
        DriverFactory.getInstance().quitDriver();
    }
}