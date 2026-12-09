package com.givingforce.automation.util;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Capabilities;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.ie.InternetExplorerDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriver;
import org.openqa.selenium.phantomjs.PhantomJSDriverService;
import org.openqa.selenium.remote.DesiredCapabilities;

import io.github.bonigarcia.wdm.DriverManagerType;
import io.github.bonigarcia.wdm.WebDriverManager;
public class WebDriverFactory {
    public static WebDriver driver;

    public static WebDriver getDriver() {
        TestConfig.checkSetup();

        String type = System.getProperty("driver");

        switch (type.toUpperCase()) {
        case "CHROME":
            driver = WebDriverFactory.getChromeDriver();
            break;
        case "FIREFOX":
            driver = WebDriverFactory.getFireFoxDriver();
            break;
        case "EDGE":
            driver = WebDriverFactory.getEdgeDriver();
            break;
        case "IE":
            driver = WebDriverFactory.getIEDriver();
            break;
        case "PHANTOM":
            driver = WebDriverFactory.getPhantomDriver();
            break;
        default:
            driver = WebDriverFactory.getChromeDriver();
        }

        return driver;
    }

    public static WebDriver getChromeDriver() {
    	ChromeOptions options = new ChromeOptions();
        options.addArguments("headless");
        options.addArguments("window-size=1200x600");
        WebDriverManager.getInstance(DriverManagerType.CHROME).setup();
        
         driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.manage().window().maximize();

        return driver;
    }

    public static WebDriver getFireFoxDriver() {
        System.setProperty("webdriver.gecko.driver", TestConfig.getProperty("firefox_driver"));
        // if (driver == null)
        driver = new FirefoxDriver();

        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        return driver;
    }

    public static WebDriver getEdgeDriver() {
        System.setProperty("webdriver.edge.driver", TestConfig.getProperty("edge_driver"));
        driver = new EdgeDriver();
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        return driver;
    }

    public static WebDriver getIEDriver() {
        System.setProperty("webdriver.ie.driver", TestConfig.getProperty("ie_driver"));
        
        DesiredCapabilities ieCapabilities = DesiredCapabilities.internetExplorer();
        ieCapabilities.setCapability("nativeEvents", false);
        ieCapabilities.setCapability("unexpectedAlertBehaviour", "accept");
        ieCapabilities.setCapability("ignoreProtectedModeSettings", true);
        ieCapabilities.setCapability("disable-popup-blocking", true);
        ieCapabilities.setCapability("enablePersistentHover", true);
        ieCapabilities.setCapability(InternetExplorerDriver.REQUIRE_WINDOW_FOCUS, false);
        ieCapabilities.setCapability("ignoreZoomSetting", true);
        ieCapabilities.setCapability(InternetExplorerDriver.IGNORE_ZOOM_SETTING, true);
        driver = new InternetExplorerDriver(ieCapabilities);
        driver.manage().timeouts().implicitlyWait(5, TimeUnit.SECONDS);
        driver.manage().window().maximize();
        return driver;
    }

    public static WebDriver getPhantomDriver() {
        System.setProperty("webdriver.phantom.driver", TestConfig.getProperty("phantomjs_driver"));
        Capabilities caps = new DesiredCapabilities();
        String[] phantomArgs = new String[] { "--webdriver-loglevel=NONE" };
        ((DesiredCapabilities) caps).setJavascriptEnabled(true);
        ((DesiredCapabilities) caps).setCapability("takesScreenshot", true);
        ((DesiredCapabilities) caps).setCapability(PhantomJSDriverService.PHANTOMJS_CLI_ARGS, phantomArgs);
        driver = new PhantomJSDriver(caps);
        driver.manage().window().setSize(new Dimension(1280, 1024));
        return driver;
    }
}