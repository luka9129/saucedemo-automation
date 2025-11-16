package com.saucedemo.driver;

import com.saucedemo.strategy.BrowserStrategy;
import com.saucedemo.strategy.ChromeStrategy;
import com.saucedemo.strategy.FirefoxStrategy;
import org.openqa.selenium.WebDriver;

import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    private static final DriverFactory instance = new DriverFactory();
    private DriverFactory() {}
    public static DriverFactory getInstance() {
        return instance;
    }

    private static final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    private static final Map<String, BrowserStrategy> strategyMap = new HashMap<>();
    static {
        strategyMap.put("chrome", new ChromeStrategy());
        strategyMap.put("firefox", new FirefoxStrategy());
    }

    public WebDriver getDriver(String browser) {
        if (driver.get() == null) {
            BrowserStrategy strategy = strategyMap.get(browser.toLowerCase());
            if (strategy == null) {
                throw new IllegalArgumentException("Invalid browser name provided: " + browser);
            }
            driver.set(strategy.createDriver());
        }
        return driver.get();
    }

    public void quitDriver() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }
}