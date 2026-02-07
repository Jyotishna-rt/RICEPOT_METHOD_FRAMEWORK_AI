package com.salesforce.tests;

import com.salesforce.pages.LoginPage;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import java.time.Duration;

public class InvalidLoginTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private LoginPage loginPage;
    private static final String BASE_URL = "https://login.salesforce.com/?locale=in";
    private static final String INVALID_USERNAME = "invalid_user@invalid.com";
    private static final String INVALID_PASSWORD = "InvalidPassword123";
    private static final String VALID_USERNAME = "valid_user@example.com";
    private static final String EMPTY_STRING = "";

    @BeforeTest
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");
        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void verifyLoginWithInvalidCredentials() {
        loginPage.doLogin(INVALID_USERNAME, INVALID_PASSWORD);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    @Test(priority = 2)
    public void verifyLoginWithEmptyUsername() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(EMPTY_STRING, INVALID_PASSWORD);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    @Test(priority = 3)
    public void verifyLoginWithEmptyPassword() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(INVALID_USERNAME, EMPTY_STRING);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    @Test(priority = 4)
    public void verifyLoginWithEmptyCredentials() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(EMPTY_STRING, EMPTY_STRING);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    @Test(priority = 5)
    public void verifyLoginWithInvalidUsernameValidPassword() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(INVALID_USERNAME, "ValidPassword123!");
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    @Test(priority = 6)
    public void verifyLoginWithValidUsernameInvalidPassword() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(VALID_USERNAME, INVALID_PASSWORD);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
    }

    @Test(priority = 7)
    public void verifyErrorMessageContent() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(INVALID_USERNAME, INVALID_PASSWORD);
        String errorMessage = loginPage.getErrorMessage();
        Assert.assertNotNull(errorMessage);
        Assert.assertFalse(errorMessage.isEmpty());
    }

    @Test(priority = 8)
    public void verifyUrlRemainsSameAfterInvalidLogin() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLogin(INVALID_USERNAME, INVALID_PASSWORD);
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login.salesforce.com"));
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
