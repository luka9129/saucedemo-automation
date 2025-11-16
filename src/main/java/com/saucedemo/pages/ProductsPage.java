package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProductsPage extends BasePage {
    private static final Logger logger = LoggerFactory.getLogger(ProductsPage.class);

    public ProductsPage(WebDriver driver) {
        super(driver);
    }

    public String getPageTitle() {
        String pageTitle = driver.getTitle();
        logger.info("Retrieved HTML page title: {}", pageTitle);
        return pageTitle;
    }
}