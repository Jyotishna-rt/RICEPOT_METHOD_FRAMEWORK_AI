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

public class ValidLoginTest {

    private WebDriver driver;
    private WebDriverWait wait;
    private LoginPage loginPage;
    private static final String BASE_URL = "https://login.salesforce.com/?locale=in";
    private static final String VALID_USERNAME = "your_valid_username@example.com";
    private static final String VALID_PASSWORD = "your_valid_password";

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
    public void verifyLoginPageElementsDisplayed() {
        Assert.assertTrue(loginPage.isUsernameFieldDisplayed());
        Assert.assertTrue(loginPage.isPasswordFieldDisplayed());
        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
    }

    @Test(priority = 2)
    public void verifyLoginPageTitle() {
        String pageTitle = loginPage.getPageTitle();
        Assert.assertTrue(pageTitle.contains("Login") || pageTitle.contains("Salesforce"));
    }

    @Test(priority = 3)
    public void verifyLoginPageUrl() {
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("login.salesforce.com"));
    }

    @Test(priority = 4)
    public void verifyValidLoginWithCredentials() {
        loginPage.doLogin(VALID_USERNAME, VALID_PASSWORD);
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("login.salesforce.com"));
    }

    @Test(priority = 5)
    public void verifyValidLoginWithRememberMe() {
        driver.get(BASE_URL);
        loginPage = new LoginPage(driver);
        loginPage.doLoginWithRememberMe(VALID_USERNAME, VALID_PASSWORD);
        String currentUrl = loginPage.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("login.salesforce.com"));
    }

    @AfterTest
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
