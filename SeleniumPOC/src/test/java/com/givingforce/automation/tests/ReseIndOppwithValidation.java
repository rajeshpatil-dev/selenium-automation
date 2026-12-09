package com.givingforce.automation.tests;
import com.givingforce.automation.pages.*;
import com.kirwa.nxgreport.NXGReports;
import configuration.GeneralConfig;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import java.util.concurrent.TimeUnit;

/**
 * Created by rajeshpatil on 09/02/17.
 */
public class ReseIndOppwithValidation extends BaseTestCase {


    HomePage homePage;
    //volunteer Vol;
    @BeforeClass
    public void doSetup(){
        String browserName = GeneralConfig.getParam("driver.browsername").toLowerCase();
        if(browserName.equals("firefox")){
            System.setProperty("webdriver.gecko.driver","//Users/rajeshpatil/Documents/workspace/geckodriver");
            driver=new FirefoxDriver();
            driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
          //  NXGReports.setWebDriver(driver);
            NXGReports.setTestCaseReqCoverage("100% Coverage");
            NXGReports.indexPageDescription ="This is trial Tests";
            SoftAssert s_assert = new SoftAssert();
        }
    }

    @BeforeMethod
    public void doLogin(){
         LoginPage loginPage = new LoginPage(driver);
         driver.manage().window().maximize();
        homePage = loginPage.logIn("dhruvam","sadmin");
    }

    @Test
    public void myBasicTest()  {


        VoOverviewPage voOverviewPage = homePage.gotoVolunteeringPage();
        VoCreateOpportunityPage voCreateOpportunityPage = voOverviewPage.gotoVoCreateOpportunityPage();
        VoCreateReservedOpportunityPage voCreateReservedOpportunityPage = voCreateOpportunityPage.gotoReservedOpportinity();
        VoReservedIndOpportunityPage voReservedIndOpportunityPage = voCreateReservedOpportunityPage.gotoVoReservedOpprtunityPage();
        VoIndividualOpprtunity voIndividualOpprtunity = voReservedIndOpportunityPage.gotoIndividualOprtunity(); //Click on Create New Individual opportunity
        try {
            voIndividualOpprtunity.addTermsConditions(true, true);  //Click on Terms & Conditions
        } catch (Exception e) {
            e.printStackTrace();
        }
        driver.findElement(By.xpath("//input[@id='charity_name']")).sendKeys("Mudlarks Community Garden");
        driver.findElement(By.className("ui-menu-item")).click();
        driver.findElement(By.name("start_dts")).click();
        WebElement cell = driver.findElement(By.cssSelector(".table-condensed .today"));
        cell.click();
        voIndividualOpprtunity.addOpprtunityDiscription("Automation Individaul Opportunity3","9:00","10:00");
              driver.findElement(By.xpath("//textarea[@id='description']")).sendKeys("Description");
              voIndividualOpprtunity.setOpportunityLocation("virtual","Desc");
              voIndividualOpprtunity.tagselect();
        voIndividualOpprtunity.setPersonInfo("Mahesh","98901737883","mahesh@givingforoce.com");


             driver.findElement(By.xpath("(//input[@name='continue'])[2]")).click();
             voIndividualOpprtunity.setPreferences(true, true,true);
             driver.findElement(By.xpath("//input[@name='continue']")).click();

            driver.findElement(By.xpath("//input[@class='btn btn-success']")).click();
           driver.findElement(By.xpath("//input[@name='Confirm']")).isEnabled();
        driver.findElement(By.xpath("//input[@name='Confirm']")).click();

        voIndividualOpprtunity.doConfirm();
        voIndividualOpprtunity.Thankyou();


    }

}
