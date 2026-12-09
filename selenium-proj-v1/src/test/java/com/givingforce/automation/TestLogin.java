package com.givingforce.automation;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.givingforce.automation.pages.common.Home;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.util.TestConfig;
import com.givingforce.automation.util.WebDriverFactory;

import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Stories;

public class TestLogin {
    WebDriver driver;

    @BeforeTest(groups = { "login" })
    public void setup() {
        driver = WebDriverFactory.getDriver();
        driver.manage().timeouts().implicitlyWait(2, TimeUnit.SECONDS);
        driver.get(TestConfig.getProperty("application_url"));
        driver.manage().window().maximize();
    }

    @Test(priority = 0, groups = { "login" })
    @Features("Login")
    @Stories("Login")
    public void test_Login() throws InterruptedException {
        // Create Login Page object
        Login loginPage = new Login(driver);
        // login to application
        loginPage.doLogIn(TestConfig.getProperty("username"), TestConfig.getProperty("password"));
        // go the next page
        // Verify home page
        System.out.println("Login Page Driver is " + driver);
        Home homePage = new Home(driver);
        Assert.assertTrue(homePage.getLoggedInUserName().toLowerCase()
                .equals(TestConfig.getProperty("userNameText").toLowerCase()));
    }
}