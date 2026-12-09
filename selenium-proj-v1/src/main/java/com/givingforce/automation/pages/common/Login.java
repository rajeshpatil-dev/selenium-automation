package com.givingforce.automation.pages.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Step;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class Login extends BasePage {

    @FindBy(xpath = "//input[@name='username']")
    WebElement userName;

    @FindBy(xpath = "//input[@name='password']")
    WebElement password;

    @FindBy(xpath = "//input[@value='Sign in']")
    WebElement submitButton;

    public Login(WebDriver driver) {
        this.driver = driver;
        driver.get(TestConfig.getProperty("application_url"));
        PageFactory.initElements(driver, this);
    }

    @Title("Login to application")
    @Description("Login application with valid username & password")
    @Features("Login")
    @Stories({ "Login with username password" })
    @Step("Logging")
    public Login doLogIn(@Parameter String username, @Parameter String passWord) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(userName));
        this.userName.clear();
        this.userName.sendKeys(username);
        wait.until(ExpectedConditions.visibilityOf(password));
        this.password.clear();
        this.password.sendKeys(passWord);
        wait.until(ExpectedConditions.elementToBeClickable(submitButton));
        Thread.sleep(1000);
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            submitButton.sendKeys("");
            submitButton.click();
        } else {
            submitButton.click();
        }
        if (otherSessionFound()) {
            logOutOfOtherSession();
            doLogIn(username, passWord);
        }
        return this;
    }

    public boolean otherSessionFound() {
        if (hasError()) {
            getErrorText().startsWith("You have another active ");
            return true;
        }
        return false;
    }

    @FindBy(linkText = "Sign out of the other session")
    WebElement signOutOtherSession;

    @Step("User already logged in, so logging out.")
    public void logOutOfOtherSession() {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(signOutOtherSession));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            signOutOtherSession.sendKeys("");
            signOutOtherSession.click();
        } else {
            signOutOtherSession.click();
        }

    }

}
