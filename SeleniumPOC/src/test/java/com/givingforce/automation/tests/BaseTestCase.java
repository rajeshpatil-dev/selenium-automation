package com.givingforce.automation.tests;

import com.kirwa.nxgreport.listners.NXGTestListner;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.Listeners;

/**
 * Created by rajeshpatil on 14/02/17.
 */
@Listeners({NXGTestListner.class})
public class BaseTestCase {
    public WebDriver driver;
    {
        System.setProperty("KIRWA.reporter.config", "Reporting.properties");
    }
}
