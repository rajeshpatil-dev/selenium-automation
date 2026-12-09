package com.givingforce.automation.pages;

import com.kirwa.nxgreport.NXGReports;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

/**
 * Created by rajeshpatil on 14/02/17.
 * All the Volunteering tab shown on this page
 */
public class VoulenteeringMasterPage extends MasterPage {

    public VoulenteeringMasterPage(WebDriver driver) {
       super(driver);
        NXGReports.setWebDriver(driver);
        NXGReports.setTestCaseReqCoverage("100% Coverage");
        NXGReports.indexPageDescription ="This is trial Tests";
//        String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
//        NXGReports.setAuthorInfo("Rajesh Patil",date,"1.0");
    }

    public VoOverviewPage gotoVoOverviewPage(){
        return new VoOverviewPage(driver);
    }
//Click on Create Opportunity link
    public VoCreateOpportunityPage gotoVoCreateOpportunityPage(){
        driver.findElement(By.xpath("//a[@href='/uservol/opp/create']")).click();
        return new VoCreateOpportunityPage(driver);

    }

}
