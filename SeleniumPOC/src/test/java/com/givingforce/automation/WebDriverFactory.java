package com.givingforce.automation;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

/**
 * Created by rajeshpatil on 28/02/17.
 */
public class WebDriverFactory {
    public static WebDriver getDriver(String type) {
        WebDriver driver = null;

        switch (type.toUpperCase()) {
            case "CHROME": WebDriverFactory.getChromeDriver();
                break;
            case "FIREFOX": WebDriverFactory.getFireFoxDriver();
                break;
            default:
                WebDriverFactory.getChromeDriver();
        }

        return driver;
    }

    public static WebDriver getChromeDriver() {
        System.setProperty("webdriver.chrome.driver)","//Users/rajeshpatil/Documents/workspace/chromedriver.exe");
        return new ChromeDriver();
    }
    public static WebDriver getFireFoxDriver() {
        System.setProperty("webdriver.gecko.driver","//Users/rajeshpatil/Documents/workspace/geckodriver");
        return new FirefoxDriver();
    }
}
