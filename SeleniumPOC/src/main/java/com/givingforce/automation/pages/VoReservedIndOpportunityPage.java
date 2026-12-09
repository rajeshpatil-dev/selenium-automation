package com.givingforce.automation.pages;

import com.gargoylesoftware.htmlunit.ElementNotFoundException;
import com.kirwa.nxgreport.NXGReports;
import com.kirwa.nxgreport.logging.LogAs;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Created by rajeshpatil on 15/02/17.
 */
public class VoReservedIndOpportunityPage extends VoCreateReservedOpportunityPage {

    public VoReservedIndOpportunityPage(WebDriver driver) {
        super(driver);
    }

    public VoIndividualOpprtunity gotoIndividualOprtunity(){
        try {
            WebDriverWait wait = new WebDriverWait(driver, 2);
            wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[contains(@href,'/uservol/opp/add-own/type/I')]")));
            driver.findElement(By.xpath("//a[contains(@href,'/uservol/opp/add-own/type/I')]")).click();
            LOGGER.info("ReservedIndOpprutinty Page Constructor");
            NXGReports.addStep("Going to the Individual Opportunity page", LogAs.PASSED, null);
        }
        catch (ElementNotFoundException e)
        {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Going to the Individual Opportunity page", LogAs.FAILED, null);
        }

        return new VoIndividualOpprtunity(driver);
    }


}

