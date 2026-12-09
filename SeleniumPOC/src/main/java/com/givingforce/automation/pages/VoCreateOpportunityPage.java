package com.givingforce.automation.pages;

import com.kirwa.nxgreport.NXGReports;
import com.kirwa.nxgreport.logging.LogAs;
import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;

/**
 * Created by rajeshpatil on 14/02/17.
 * on overview
 */
public class VoCreateOpportunityPage extends VoulenteeringMasterPage{
    Logger LOGGER = Logger.getLogger(this.getClass());

    public VoCreateOpportunityPage(WebDriver driver) {
        super(driver);

      /*  if(!driver.findElement(By.xpath(".(.//a[contains(text(),'Create')])[2]")).getText().equalsIgnoreCase("Create")); {
            IllegalStateException e = new IllegalStateException("Create Opportunity Button Not Exists");
            LOGGER.error(e);
            throw e ;
        }
*/

    }
    //Clicking on Reserved Opportinity
    public VoCreateReservedOpportunityPage gotoReservedOpportinity (){
        try {
            driver.get("http://barclays.givingforce.local/uservol/opp/create");
            //driver.findElement(By.xpath(".(.//a[contains(text(),'Create')])[2]")).click();
            LOGGER.info("On CreateOpportunity_Page_Constructor");
            NXGReports.addStep("Going to Reserved Opportunity", LogAs.PASSED,null);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Going to Reserved Opportunity",LogAs.FAILED,null);
        }
        return new VoCreateReservedOpportunityPage(driver);

    }


}
