package com.givingforce.automation.pages;

import com.kirwa.nxgreport.NXGReports;
import com.kirwa.nxgreport.logging.LogAs;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Created by rajeshpatil on 14/02/17.
 */
public class MasterPage {
    WebDriver driver;

//Click on Volunteering Link
    public MasterPage(WebDriver driver){
        this.driver=driver;
    }
    org.apache.log4j.Logger LOGGER = org.apache.log4j.Logger.getLogger(this.getClass());

    public VoOverviewPage gotoVolunteeringPage(){
        try{
            driver.findElement(By.linkText("Volunteering")).click();
            NXGReports.addStep("Click on Volunteering Menu", LogAs.PASSED,null);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Click on Volunteering Menu",LogAs.FAILED,null);
        }

        return new VoOverviewPage(driver);
    }
//Click on Home Link
    public HomePage gotoHomePage(){
        driver.findElement(By.linkText("Home")).click();
        return new HomePage(driver);
    }

    public void checkCheckBox(By by){
        if(!driver.findElement(by).isSelected()){
            driver.findElement(by).click();
        }
    }
    public void uncheckCheckBox(By by){
        if(driver.findElement(by).isSelected()){
            driver.findElement(by).click();
        }
        LOGGER.trace("On Master Page");
    }



}
