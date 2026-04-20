package com.example.backend.selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

public class SearchPage {
    private final WebDriver driver;
    private final String baseUrl;

    private static final By QUERY = By.id("query");
    private static final By SEARCH_BUTTON = By.id("search-button");
    private static final By RESULTS = By.id("search-results");

    public SearchPage(WebDriver driver, String baseUrl) {
        this.driver = driver;
        this.baseUrl = baseUrl;
    }

    public void load() {
        driver.get(baseUrl + "/search.html");
    }

    public void search(String text) {
        driver.findElement(QUERY).clear();
        driver.findElement(QUERY).sendKeys(text);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", driver.findElement(SEARCH_BUTTON));
    }

    public String getResults() {
        return driver.findElement(RESULTS).getText();
    }

    public By getResultsLocator() {
        return RESULTS;
    }
}
