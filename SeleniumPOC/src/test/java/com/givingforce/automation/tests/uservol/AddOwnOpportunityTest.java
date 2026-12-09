package com.givingforce.automation.tests.uservol;

import com.givingforce.automation.WebDriverFactory;
import com.givingforce.automation.pages.*;
import com.givingforce.automation.tests.BaseTestCase;
import com.givingforce.automation.util.ExcelReader;
import com.kirwa.nxgreport.NXGReports;
import configuration.GeneralConfig;
import org.apache.log4j.Logger;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;



public class AddOwnOpportunityTest extends BaseTestCase {

    LoginPage loginPage;
    Logger LOGGER = Logger.getLogger(this.getClass());


    @BeforeClass
    public void doSetup() {
        String browserName = GeneralConfig.getParam("driver.browsername").toLowerCase();

        driver = WebDriverFactory.getChromeDriver();

        driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
        NXGReports.setWebDriver(driver);
        NXGReports.setTestCaseReqCoverage("100% Coverage");
        NXGReports.indexPageDescription = "Reserved Individual Opportunity";
    }

    @BeforeMethod
    public void doLogin() {
        loginPage = new LoginPage(driver);

        driver.manage().window().maximize();

    }

    @DataProvider(name = "getTestData")
    public Object[][] getTestData() throws IOException {
        try {
            ExcelReader excelReader = new ExcelReader("//Users/rajeshpatil/Downloads/4810_TestData.xls");
            int rowCount = excelReader.getRowCount("Sheet1");

            Object[][] data = new Object[rowCount - 1][1];
            for (int i = 1; i < excelReader.getRowCount("Sheet1"); i++) {
                Map<String, String> dataMap = new HashMap<String, String>();
                for (int j = 0; j < excelReader.getColumnCount("Sheet1", 0); j++) {
                    dataMap.put(excelReader.getCellStringData("Sheet1", 0, j), excelReader.getCellStringData("Sheet1", i, j));
                }
                data[i - 1][0] = dataMap;
            }
            return data;
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    @Test(dataProvider = "getTestData")
    public void runTest(Map<String, String> myData) {

        // HomePage homePage = loginPage.logIn(data.get("username"),data.get("password"));
        HomePage homePage = loginPage.logIn("dhruvam", "sadmin");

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


        voIndividualOpprtunity.addCharityDetails(myData.get("Charity_Name"));

        voIndividualOpprtunity.addOpprtunityDiscription(myData.get("Description"), "9:00", "10:00");

        voIndividualOpprtunity.addDiscription(myData.get("Description"));

        voIndividualOpprtunity.setOpportunityLocation("virtual", myData.get("Physical_req"));

        voIndividualOpprtunity.tagselect();

        voIndividualOpprtunity.setPersonInfo(myData.get("Contact"), myData.get("C_Number"), myData.get("C_Mail"));

       // voIndividualOpprtunity.submitOpprtunityDetails(myData.get("Assert_Error_Message"));
        voIndividualOpprtunity.clickContinue1();

       // driver.findElement(By.xpath("(//input[@name='continue'])[2]")).click();

        voIndividualOpprtunity.setPreferences(true, true, true);

        voIndividualOpprtunity.clickContinueButton();

        voIndividualOpprtunity.doConfirm();

    }
}

