package com.givingforce.automation.vol;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.AdminVolTest;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.pages.vol.SharedOpportunity;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminEMT extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestAdminEMT.class);

    @Test(dataProvider = "getTestAdminEMTData", priority = 1, groups = { "Bigco", "GUCCI", "Sanity" })
    @Title("Create EMT Opportunity From Admin Side")
    @Features("Volunteering")
    @Stories({ "Create EMT Opportunity From Admin Side" })
    @Description("This test case is for Admin Side EMT opportunity")
    public void test_CreateEMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside Create Admin Side EMT opportunity test case");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminCreateEMT = overviewPage.clickOnEMT();
        adminCreateEMT.oppTitle(data.get("Opp_Title"));
        adminCreateEMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        adminCreateEMT.selectStartDate(adminCreateEMT.getCurrentDate(1));
        Thread.sleep(1000);
        adminCreateEMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCreateEMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCreateEMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCreateEMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminCreateEMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        Thread.sleep(1000);
        adminCreateEMT.description_dropdown();
        adminCreateEMT.describeOpp(data.get("Description"));
        adminCreateEMT.clickOnfeatureOpp(data.get("featureOPP"));
        adminCreateEMT.clickOnOfficialOpp(data.get("displayBadge"));
        adminCreateEMT.enterMaxTeamCount("Y", "5");
        adminCreateEMT.enterMinAndMaxTeamSize("Y", "1", "5");
        adminCreateEMT.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("ContactMail"));
        adminCreateEMT.selectOrgLevel();
        adminCreateEMT.adminvolCodingTags();
        adminCreateEMT.executeFileToGetCss(adminCreateEMT.getCurrentPageUrl(), "D:\\Appium\\AdminEmt.json");
        adminCreateEMT.clickNext();
        adminCreateEMT.clickSubmitAndFinish();
        adminCreateEMT.validateOppCreation();
    }

    /*
     * Modification History : Date of change : 1-Sep-18 Usage : This method is
     * used for Create and Edit Admin Side EMT Opportunity in volunteering
     * module changed function Description : used to Edit Admin side EMT
     * opportunity By :Ashwini Ghuge
     */

    @Test(dataProvider = "getTestAdminEMTData", priority = 2, groups = { "Bigco", "GUCCI", "Sanity" })
    @Title("Edit EMT Opportunity From Admin Side")
    @Features("Volunteering")
    @Stories({ "Edit EMT Opportunity From Admin Side" })
    @Description("This test case is use for Admin Side Edit EMT opportunity")
    public void test_AdminEditEMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside Create Admin Side EMT opportunity test case");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminCreateEMT = overviewPage.clickOnEMT();
        String oppTitle = adminCreateEMT.getUniqueStringData(data.get("Opp_Title"));
        adminCreateEMT.oppTitle(oppTitle);
        adminCreateEMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        adminCreateEMT.selectStartDate(adminCreateEMT.getCurrentDate(1));
        Thread.sleep(1000);
        adminCreateEMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCreateEMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCreateEMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCreateEMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminCreateEMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        Thread.sleep(1000);
        adminCreateEMT.description_dropdown();
        adminCreateEMT.describeOpp(data.get("Description"));
        adminCreateEMT.clickOnfeatureOpp(data.get("featureOPP"));
        adminCreateEMT.clickOnOfficialOpp(data.get("displayBadge"));
        adminCreateEMT.enterMaxTeamCount("Y", "5");
        adminCreateEMT.enterMinAndMaxTeamSize("Y", "1", "5");
        adminCreateEMT.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("ContactMail"));
        adminCreateEMT.selectOrgLevel();
        adminCreateEMT.adminvolCodingTags();
        adminCreateEMT.clickNext();
        adminCreateEMT.clickSubmitAndFinish();
        adminCreateEMT.validateOppCreation();
        adminCreateEMT.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        adminCreateEMT.executeFileToGetCss(adminCreateEMT.getCurrentPageUrl(), "D:\\Appium\\EditAdminEmtOpp.json");
        adminCreateEMT.openSeachOppWithPagination(oppTitle);
        String oppTitle1 = adminCreateEMT.getUniqueStringData(data.get("Opp_Title"));
        adminCreateEMT.oppTitle(oppTitle1);
        adminCreateEMT.clickOnSaveButton();
    }

    @Test(dataProvider = "getTestAdminEMTData", priority = 7, groups = { "Bigco", "GUCCI", "Sanity" })
    @Title("Create EMT Opportunity From Admin Side And Search And Apply From User Side")
    @Features("Volunteering")
    @Stories({ "Create EMT Opportunity From Admin Side And Search And Apply From User Side" })
    @Description("This test case is used to Create EMT Opportunity From Admin Side And Search And Apply From User Side")
    public void test_AdminSearchAndApply(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside Create Admin Side EMT opportunity test case");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = new SharedOpportunity(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminCreateEMT = overviewPage.clickOnEMT();
        String oppTitle = adminCreateEMT.getUniqueStringData(data.get("Opp_Title"));
        adminCreateEMT.oppTitle(oppTitle);
        adminCreateEMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        adminCreateEMT.selectStartDate(adminCreateEMT.getCurrentDate(1));
        Thread.sleep(1000);
        adminCreateEMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCreateEMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCreateEMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCreateEMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminCreateEMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        Thread.sleep(1000);
        adminCreateEMT.description_dropdown();
        adminCreateEMT.describeOpp(data.get("Description"));
        adminCreateEMT.clickOnfeatureOpp(data.get("featureOPP"));
        adminCreateEMT.clickOnOfficialOpp(data.get("displayBadge"));
        adminCreateEMT.enterMaxTeamCount("Y", "5");
        adminCreateEMT.enterMinAndMaxTeamSize("Y", "1", "5");
        adminCreateEMT.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("ContactMail"));
        adminCreateEMT.selectOrgLevel();
        adminCreateEMT.adminvolCodingTags();
        adminCreateEMT.clickNext();
        adminCreateEMT.clickSubmitAndFinish();
        adminCreateEMT.validateOppCreation();
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        adminCreateEMT.openSeachOppWithPagination(oppTitle);
        adminCreateEMT.moveOppToStage3Admin();
        Thread.sleep(500);
        adminCreateEMT.moveOppToStage4Admin();
        Thread.sleep(500);
        adminCreateEMT.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitle);
        String fileName = "--fileName=D:\\Appium\\searchAndApplyAdminEmtOpp.json";
        adminCreateEMT.executeFileToGetCss(adminCreateEMT.getCurrentPageUrl(), fileName);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.setEstimatedWorkLog(data.get("Estimated_Work_Hrs"), data.get("Estimated_Work_Min"));
        sharedOpenTeamPage.setEstimatedPersonalLog(data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("ContactNumber"),
                data.get("ContactMail"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
    }

    @Test(dataProvider = "getValidationTestData", priority = 3, groups = { "Validation", "EMT", "Admin" })
    @Title("Validate all blank fields for Admin EMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating all blank fields for Admin EMT Opportunity" })
    @Description("This test case is for Validating all blank fields for Admin EMT Opportunity")
    public void test_ValidateEMT(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminEMT = overviewPage.clickOnEMT();
        adminEMT.clickNext();
        adminEMT.validateAdminPageOppTitle("Please enter title");
        adminEMT.validateAdminPageCharityName("Please enter organisation");
        adminEMT.validateAdminPageStartDate("Please enter opportunity start date");
        adminEMT.validateAdminPageStartTime("Please enter start time");
        adminEMT.validateAdminPageEndTime("The end time must be greater than the start time");
        adminEMT.validateAdminPageOppDesc("Please enter opportunity description");
    }

    // @Test(groups = { "Validation", "Admin", "EMT" }, priority = 4,
    // dataProvider = "getValidationTestData")
    @Title("Validating Invalid Start Date  fields for Admin EMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Start Date for characters fields for Admin EMT Opportunity")
    @Description("This test case is used for Validating Invalid Start Date field of Admin EMT opportunity")
    public void test_ValidateStartDateEMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside Validate start fields  for Admin EMT Opportunity");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminEMT = overviewPage.clickOnEMT();
        adminEMT.oppTitle(data.get("Opp_Title"));
        adminEMT.enterCharityName(data.get("Charity_Name"));
        adminEMT.checkInvalidDate("1111", "start_dts");
        adminEMT.clickNext();
    }

    @Test(groups = { "Validation", "Admin", "EMT" }, priority = 5, dataProvider = "getValidationTestData")
    @Title("Validating Invalid Start time and End time  fields for Admin EMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Start time and End time  fields for Admin EMT Opportunity")
    @Description("This test case is used for Validating Invalid Start time and End time  fields for Admin EMT Opportunity")
    public void test_test_ValidateStartTimeEMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside Validate Start time and End time fields  for Admin EMT Opportunity");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminEMT = overviewPage.clickOnEMT();
        adminEMT.oppTitle(data.get("Opp_Title"));
        adminEMT.enterCharityName(data.get("Charity_Name"));
        adminEMT.selectStartDate(adminEMT.getCurrentDate(1));
        adminEMT.enterStartEndTime(data.get("startTime"), data.get("endTime"));
        adminEMT.clickNext();
        adminEMT.validateAdminPageEndTime("The end time must be greater than the start time");
    }

    @Test(groups = { "Validation", "Admin", "EMT" }, priority = 6, dataProvider = "getValidationTestData")
    @Title("Validating Invalid Contact Email fields for Admin EMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Contact Email fields for Admin EMT Opportunity")
    @Description("This test case is used for Validating Invalid Contact Email field of Admin EMT opportunity")
    public void test_test_ValidateEmailEMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside validate Invalid Contact Email fields for Admin EMT Opportunity ");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminEMT = overviewPage.clickOnEMT();
        adminEMT.oppTitle(data.get("Opp_Title"));
        adminEMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(1000);
        adminEMT.selectStartDate(adminEMT.getCurrentDate(1));
        adminEMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminEMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminEMT.setVirtualVol();
        adminEMT.describeOpp(data.get("Description"));
        adminEMT.description_dropdown();
        adminEMT.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("invalidMail"));
        adminEMT.clickNext();
        adminEMT.validateAdminPageOppContactMail("Please enter valid opportunity contact email");
    }

    @Test(groups = { "Validation", "Admin", "EMT" }, priority = 7, dataProvider = "getValidationTestData")
    @Title("Validating org level fields for Admin EMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating org level fields for Admin EMT Opportunity")
    @Description("This test case is used for Validating org level field of Admin EMT opportunity")
    public void test_test_ValidateOrgLevelEMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("Inside validate org level fields for Admin EMT Opportunity ");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminEMT = overviewPage.clickOnEMT();
        adminEMT.oppTitle(data.get("Opp_Title"));
        adminEMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(1000);
        adminEMT.selectStartDate(adminEMT.getCurrentDate(1));
        adminEMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminEMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminEMT.setVirtualVol();
        adminEMT.describeOpp(data.get("Description"));
        adminEMT.description_dropdown();
        adminEMT.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminEMT.unSelectOrgLevel();
        adminEMT.unSelectOrgLevel();
        adminEMT.clickNext();
        adminEMT.validateAdminPageOrgLevel("Please select What Org Levels should see this");
    }

    @DataProvider(name = "getTestAdminEMTData")
    public Object[][] getTestData1() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideTestData.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}
