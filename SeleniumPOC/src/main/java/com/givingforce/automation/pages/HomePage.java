package com.givingforce.automation.pages;

import com.kirwa.nxgreport.NXGReports;
import com.kirwa.nxgreport.logging.LogAs;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Created by rajeshpatil on 09/02/17.
 * Dashboard Page
 */
public class HomePage extends MasterPage {

    Logger LOGGER = Logger.getLogger(this.getClass());
    public HomePage(WebDriver driver) {
        super(driver);
        LOGGER.debug("in HomePage constructor");
        String name = driver.findElement(By.cssSelector("strong > a")).getText();
        NXGReports.addStep("Login to Application","","Logged In with User "+name+" Sucessfully", LogAs.PASSED,null);

        if (!driver.findElement(By.xpath("//ul[contains(@class,'navigation')]/li[contains(@class,'active')]")).getText().equalsIgnoreCase("home")) {
            IllegalStateException e = new IllegalStateException("Not on Home Page");
            NXGReports.addStep("Login to Application","","","Not abel to Logged in", LogAs.PASSED,null);

            LOGGER.error(e);
            throw e ;
        }

    }


}
