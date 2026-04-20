package com.example.backend.selenium;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
class SeleniumIntegrationTest {
    private static WebDriver driver;

    @LocalServerPort
    private int port;

    @BeforeAll
    static void setUpClass() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new");
        options.addArguments("--no-sandbox");
        options.addArguments("--disable-dev-shm-usage");
        options.addArguments("--window-size=1920,1080");
        driver = new ChromeDriver(options);
    }

    @AfterAll
    static void tearDownClass() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    void testSuccessfulLogin() {
        LoginPage loginPage = new LoginPage(driver, baseUrl());
        loginPage.load();
        loginPage.login("admin", "password123");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(loginPage.getMessageLocator(), "Login successful"));
        assertEquals("Login successful", loginPage.getMessage());
    }

    @Test
    void testSearchResults() {
        SearchPage searchPage = new SearchPage(driver, baseUrl());
        searchPage.load();
        searchPage.search("selenium");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.textToBePresentInElementLocated(searchPage.getResultsLocator(), "Selenium"));

        String results = searchPage.getResults();
        assertTrue(results.contains("Selenium"));
        assertTrue(!results.contains("No results found"));
    }

    private String baseUrl() {
        return "http://localhost:" + port;
    }
}
