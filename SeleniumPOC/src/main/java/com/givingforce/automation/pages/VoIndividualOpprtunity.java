package com.givingforce.automation.pages;

import com.gargoylesoftware.htmlunit.ElementNotFoundException;
import com.kirwa.nxgreport.NXGReports;
import com.kirwa.nxgreport.logging.LogAs;
import org.apache.commons.lang.StringUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.text.SimpleDateFormat;
import java.util.*;
import java.util.concurrent.TimeUnit;

import static com.kirwa.nxgreport.logging.LogAs.FAILED;
import static com.kirwa.nxgreport.logging.LogAs.PASSED;
import static org.openqa.selenium.By.xpath;

/**
 * Created by rajeshpatil on 16/02/17.
 */
public class VoIndividualOpprtunity extends VoulenteeringMasterPage {



    private boolean errorOnField;

    public VoIndividualOpprtunity(WebDriver driver) {
        super(driver);
        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        NXGReports.setWebDriver(driver);
        NXGReports.setTestCaseReqCoverage("100% Coverage");
        NXGReports.indexPageDescription ="This is trial Tests";
        String date = new SimpleDateFormat("dd-MM-yyyy").format(new Date());
        NXGReports.setAuthorInfo("Rajesh Patil",date,"1.0");;
        Logger LOGGER = Logger.getLogger(this.getClass());
        WebDriverWait wait = new WebDriverWait(driver, 10);
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        wait.until(ExpectedConditions.elementToBeClickable(xpath("//input[@id='checklist1']")));
    }

    public void addTermsConditions(boolean guideline, boolean discussion) throws Exception {
        Logger LOGGER = Logger.getLogger(this.getClass());

            if (guideline) {
                this.checkCheckBox(xpath("//input[@id='checklist1']"));
            } else {
                this.uncheckCheckBox(xpath("//input[@id='checklist1']"));
            }
            if (discussion) {
                this.checkCheckBox(xpath("//input[@id='checklist2']"));
            } else {
                this.uncheckCheckBox(xpath("//input[@id='checklist2']"));
            }
        try {
             NXGReports.addStep("Clicking on Terms & Conditions", PASSED, null);
        }
        catch (Exception e){
                e.printStackTrace();
            NXGReports.addStep("Clicking on Terms & Conditions", LogAs.FAILED, null);
            LOGGER.error("Exception on Terms & Condition "+e);
            }


    }

    public void setPersonInfo(String contact, String contactnumber, String emailid) {
        Logger LOGGER = Logger.getLogger(this.getClass());
        try {
            driver.findElement(xpath(".//*[@id='contact_name']")).clear();
            driver.findElement(xpath(".//*[@id='contact_name']")).sendKeys(contact);
            driver.findElement(xpath(".//*[@id='contact_tel']")).clear();
            driver.findElement(xpath(".//*[@id='contact_tel']")).sendKeys(contactnumber);
            driver.findElement(xpath(".//*[@id='contact_email']")).clear();
            driver.findElement(xpath(".//*[@id='contact_email']")).sendKeys(emailid);
            NXGReports.addStep("Enter Personal Information", "Contact:" + contact + ", Number:" + contactnumber + ", Emailid:" + emailid, PASSED, null);
        }
        catch (Exception e) {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Enter Personal Information", "Contact:" + contact + ", Number:" + contactnumber + ", Emailid:" + emailid, LogAs.FAILED, null);

        }
    }

    public void addCharityDetails(String charityname) {
        Logger LOGGER = Logger.getLogger(this.getClass());
        //LogAs result;
        try{
        driver.findElement(By.xpath("//input[@id='charity_name']")).sendKeys(charityname);
        driver.findElement(By.className("ui-menu-item")).click();
        String d = driver.findElement(By.xpath("//input[@id='charity_name']")).getText();
        String s = driver.findElement(By.xpath("//input[@id='charity_name']")).getAttribute("class");
        //if(driver.findElement(By.xpath("//input[@name='programme_id']")).isEnabled())
        //{
         //   driver.findElement(By.xpath("//input[@name='programme_id']")).click();
        //}
            // result = LogAs.PASSED;
            NXGReports.addStep("Enter & Select Charity", charityname, PASSED, null);
        }
        catch (NoSuchElementException e){
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Enter & Select Charity", charityname, LogAs.FAILED, null);
           // result = LogAs.FAILED;

        }
      //  NXGReports.addStep("Enter & Select Charity","Mudlarks Community Garden", result,null);



        //System.out.println("'"+element.getCssValue("border-color")+"'");

    }



    public void addOpprtunityDiscription(String Indoppname, String starttime, String endtime) {
        try {
            //driver.findElement(By.xpath("//input[@id='charity_name']")).clear();
            //driver.findElement(By.xpath("//input[@id='charity_name']")).sendKeys(charityname);
            driver.findElement(By.name("start_dts")).click();
            WebElement cell = driver.findElement(By.cssSelector(".table-condensed .today"));
            cell.click();
            driver.findElement((xpath("//input[@id='title']"))).clear();
            driver.findElement((xpath("//input[@id='title']"))).sendKeys(Indoppname);
            driver.findElement((xpath("//input[@id='start_time']"))).clear();
            driver.findElement((xpath("//input[@id='start_time']"))).sendKeys(starttime);
            driver.findElement((xpath("//input[@id='end_time']"))).clear();
            driver.findElement((xpath("//input[@id='end_time']"))).sendKeys(endtime);
            // NXGReports.addStep("Add Opportunity Descrption","Starttime:"+starttime+"  EndTime"+endtime+"  Opportunity Name"+Indoppname,LogAs.PASSED,null);
            NXGReports.addStep("Add Opportunity Descrption", "Start Time:" + starttime + " EndTime:" +endtime+ " Opportunity Name" +Indoppname, PASSED, null);
        }
        catch (ElementNotFoundException e)
        {
           e.printStackTrace();
           LOGGER.error(e);
            NXGReports.addStep("Add Opportunity Descrption", "Start Time:" + starttime + " EndTime:" +endtime+ " Opportunity Name" +Indoppname, LogAs.FAILED, null);

        }
    }

   @Test
   public void setOpportunityLocation(String location, String physical_requirements) {
        if (location == "virtual") {
            try {
                driver.findElement(xpath("//input[@id='physical_location2']")).click();
                WebDriverWait wait = new WebDriverWait(driver, 100);
                wait.until(ExpectedConditions.visibilityOfElementLocated(xpath("//input[@id='physical_requirements']")));
                driver.findElement(xpath("//input[@id='physical_requirements']")).sendKeys(physical_requirements);
                NXGReports.addStep("Select Opportunity Type", "Type:"+location+" Physical Requirments"+physical_requirements, PASSED, null);

            }
            catch (ElementNotFoundException e)
            {
               e.printStackTrace();
               LOGGER.error(e);
                NXGReports.addStep("Select Opportunity Type", "Type:"+location+" Physical Requirments"+physical_requirements, LogAs.FAILED, null);

            }
        } else

        {
            driver.findElement(xpath("//input[@id='physical_location1']")).click();
            //WebDriverWait wait = new WebDriverWait(driver,60)
            //      wait.until(driver.findElement(By.xpath("//a[@id='manualAddressEntry']")).isDisplayed());
            if (driver.findElement(xpath("//a[@id='manualAddressEntry']")).isEnabled()) {
                xpath("//a[@id='manualAddressEntry']']").findElement(driver).click();
            }

        }
      // NXGReports.addStep("Select Opportunity Type","Type: "+location+"  Physical Requirments"+physical_requirements,"",LogAs.INFO,null);

   }

    public void tagselect() {
        try {
            driver.findElement(xpath(".//*[@id='coding_1_chzn']/ul/li/input")).click();
            driver.findElement(By.cssSelector("#coding_1_chzn_o_0")).click();
            driver.findElement(xpath(".//*[@id='coding_2_chzn']/ul")).click();
            driver.findElement(By.cssSelector("#coding_2_chzn_o_0")).click();
            NXGReports.addStep("Select Tags", LogAs.PASSED, null);
        }
        catch (Exception e)
        {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Select Tags", LogAs.FAILED, null);
        }
        }

    public void setPreferences(boolean recognise, boolean support, boolean encourage) {

        if (recognise) {
            this.checkCheckBox(xpath("//input[@id='checkbox4']"));
        } else {
            this.uncheckCheckBox(xpath("//input[@id='checkbox4']"));
        }
        if (support) {
            this.checkCheckBox(xpath("//input[@id='checkbox5']"));
        } else {
            this.uncheckCheckBox(xpath("//input[@id='checkbox5']"));
        }
        if (encourage) {
            this.checkCheckBox(xpath("//input[@id='is_anonymous']"));
        } else {
            this.uncheckCheckBox(xpath("//input[@id='is_anonymous']"));
        }
NXGReports.addStep("Click on Prefernces", LogAs.PASSED,null);
        }

    public boolean iserrorpresentonpage(){
        boolean present;
        try{
        WebElement element = driver.findElement(By.xpath(".error-message.help-block"));
        present = true;
    } catch(NoSuchElementException e) {
        present = false;

    }
        return present;
    }

    public void addDiscription(String description) {
        try {
            driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys(description);
            NXGReports.addStep("Adding Description", description, PASSED, null);

        }
        catch (ElementNotFoundException e)
        {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Adding Description", description, LogAs.FAILED, null);

        }
    }

    public void doConfirm() {
        try {
            driver.findElement(By.cssSelector("input[name=\"Confirm\"]")).click();
            //driver.findElement(By.xpath("input[@name='Confirm']")).click();
            //driver.findElement(By.cssSelector("body > section > div > div.wrapper > div.row.clearfix > form > div > div.col-md-12.voffset3 > div > input.btn.btn-success")).click();
            //driver.findElement(By.xpath("div[@class=\"thanks\"]")).isDisplayed();
            //driver.findElement(By.cssSelector("div[@class=\"thanks\"]")).isDisplayed();
           ///NXGReports.addStep("Click on Confirm", PASSED,null);
           // String actualTitle = driver.getTitle();
           // String expectedTitle = "Barclays - GivingForce";
            if (driver.getPageSource().contains("Thank you")) {
                Logger LOGGER = Logger.getLogger(this.getClass());
                System.out.println("Record is Present");
                String volnum = driver.findElement(By.cssSelector("body > section > div > div.wrapper > div.row.clearfix > form > div > div.static.process-thanks.clearfix > p:nth-child(4) > a")).getText();
                LOGGER.debug("Reserve Individual Opportunity Created:" + volnum);
                NXGReports.addStep("Verify Reserve Individual Opportunity is created","Opportunity should be created", "Opportunity"+ volnum + " created sucessfully", PASSED, null);

            } else {
                System.out.println("Reserve Individual Opportunity is not Created");
                NXGReports.addStep("Verify Reserve Individual Opportunity is created","Opportunity should be created", "Opportunity Not able to created", FAILED, null);
            }

        }
        catch (ElementNotFoundException e)
        {
            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Verify Reserve Individual Opportunity is created","Opportunity should be created","Exception encountered",LogAs.FAILED,null);
        }



    }

    public void clickContinue1()
    {
        driver.findElement(By.xpath("(//input[@name='continue'])[2]")).click();
    }

    public boolean submitOpprtunityDetails(String s) {
        Logger LOGGER = Logger.getLogger(this.getClass());

            List<String> expectedErrors = Arrays.asList(s.split(","));
            List<String> actualErrors = new ArrayList<String>();
            driver.findElement(By.xpath("(//input[@name='continue'])[2]")).click();
            for (WebElement errorElement : driver.findElements(By.xpath("//span[@class='error-message help-block']"))) {
                actualErrors.add(errorElement.getText());
                LOGGER.info("Click Contiune Button");

            }
            Collections.sort(expectedErrors);
            Collections.sort(actualErrors);
            // Assert.assertEquals(expectedErrors,actualErrors);   Enabled assesrtion only if when we want to stop run on continue

        try{
            Assert.assertEquals(expectedErrors, actualErrors);
            //System.out.println("Equal lists");
            NXGReports.addStep("Click on Continue Button", StringUtils.join(expectedErrors,","),StringUtils.join(actualErrors,","), LogAs.PASSED, null);

        }catch(Throwable e){

            e.printStackTrace();
            LOGGER.error(e);
            NXGReports.addStep("Click on Continue Button", StringUtils.join(expectedErrors,","),StringUtils.join(actualErrors,","), LogAs.FAILED, null);
            //System.err.println("Lists are not equal. "+e.getMessage());
        }

        return expectedErrors.size() == 0;
       /* Validation of the title*/
            // errorOnField = this.isErrorOnField(By.xpath("//input[@id='title']"));
            // LOGGER.info(errorOnField);
            //Assert.assertEquals(errorOnField, String.valueOf(false));
//        Assert.assertEquals(this.isErrorOnField(By.xpath("//input[@id='title']")),2);
//        if (errorOnField == false)
//          //LogAs result = LogAs.FAILED;
//            NXGReports.addStep("Validation for Title Field","Mudlark Community",String.valueOf(errorOnField), String.valueOf(false),LogAs.FAILED,null);
//
//        else
//                    //  LogAs result = LogAs.PASSED;
//        NXGReports.addStep("Validation for Title Field","Mudlark Community",String.valueOf(errorOnField), String.valueOf(false),LogAs.PASSED,null);


            // Returns the found error count

    }


    public boolean isErrorOnField(By by)
    {
        boolean present;
        WebElement element= driver.findElement(by);
        Logger LOGGER = Logger.getLogger(this.getClass());

        WebElement parent = element.findElement(By.xpath(".."));
        LOGGER.info("This is Log inof for charity"+ parent.getAttribute("class"));
        String parnetclass = parent.getAttribute("class");
           if  (parnetclass == "form-group has-error"){
            present = true;
            LOGGER.info("Field "+element.getText()+" is mandatory");
            }
            else
            {
            present = false;
            LOGGER.info("Field "+element.getText()+" is filled");
            }
        return present;
       // Logger LOGGER = Logger.getLogger(this.getClass());
        //LOGGER.info("This is Log inof for charity'"+ parent.getAttribute("class"));
    }
    public void Thankyou() {
        if (driver.getPageSource().contains("Thank you")) {
            Logger LOGGER = Logger.getLogger(this.getClass());
            System.out.println("Record is Present");
            String volnum = driver.findElement(By.cssSelector("body > section > div > div.wrapper > div.row.clearfix > form > div > div.static.process-thanks.clearfix > p:nth-child(4) > a")).getText();
            LOGGER.debug("Reserve Individual Opportunity Created:" + volnum);
            NXGReports.addStep("Reserve Individual Opportunity " + volnum + " created sucessfully", PASSED, null);

        } else {
            System.out.println("Reserve Individual Opportunity is not Created");
            NXGReports.addStep("Sorry, Reserve Individual Opportunity not created", LogAs.FAILED, null);
        }

    }
        public void clickContinueButton()
    {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 5);
            WebElement button = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='continue']")));
            button.click();
        NXGReports.addStep("Click on Contiune Button", LogAs.PASSED,null);
        }
        catch (ElementNotFoundException e)
        {
             e.printStackTrace();
             LOGGER.error(e);
            NXGReports.addStep("Click on Continue Button", LogAs.FAILED,null);
        }
    }

}
