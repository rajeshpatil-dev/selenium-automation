package com.givingforce.automation.pages;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Created by rajeshpatil on 15/02/17.
 * Code for New Reserved Indvidual & Reserved Team Opportinity
 */
public class VoCreateReservedOpportunityPage extends VoulenteeringMasterPage {
    Logger LOGGER = Logger.getLogger(this.getClass());

    public VoCreateReservedOpportunityPage (WebDriver driver){

        super(driver);
/*        if(!driver.findElement(By.xpath(".//a[contains(@href, '/uservol/opp/content-addown')]")).getText().equalsIgnoreCase("Choose this"));
        IllegalStateException e = new IllegalStateException("Reserved Individual Opportinity Not Found");
        LOGGER.error(e);
        throw e;
*/
    }
//clicking on Reserved Opportinity
    public VoReservedIndOpportunityPage gotoVoReservedOpprtunityPage(){
        driver.findElement(By.xpath(".//a[contains(@href, '/uservol/opp/content-addown')]")).click();
        LOGGER.info("CreateReservedOpportuityPage Constructor");
        return new VoReservedIndOpportunityPage (driver);
        //return new VoReservedTeamOpportunityPage(driver);
    }
    public VoReservedTeamOpportunityPage gotoVoReservedTeamOpprtunityPage(){
        driver.findElement(By.xpath(".//a[contains(@href, '/uservol/opp/content-addown')]")).click();
        LOGGER.info("CreateReservedOpportuityPage Constructor");
        return new VoReservedTeamOpportunityPage(driver);
        //return new VoReservedTeamOpportunityPage(driver);
    }

}
