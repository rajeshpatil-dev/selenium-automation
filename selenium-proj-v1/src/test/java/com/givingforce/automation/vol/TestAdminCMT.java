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

public class TestAdminCMT extends BaseTest {

    /*
     * Modification History : Date of change : 25-June-18 Usage : This method is
     * used for creating admin side CMT opportunity changed function : change
     * description : Added group names Modified By : Ashwini Ghuge
     */
    Logger LOGGER = Logger.getLogger(TestAdminCMT.class);

    @Test(groups = { "YBS", "ELC", "GUCCI", "Sanity" }, priority = 1, dataProvider = "getCMTTestData")
    @Features("Volunteering")
    @Stories({ "Create CMT Opportunity From Admin Side" })
    @Title("Admin side create open CMT Opportunity")
    @Description("This test case is used for creating open CMT opportunity from admin side ")
    public void test_createOpenCMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In opportunity creation method: CMT opportunity ");
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminCMTPage = overviewPage.clickOnCMT();
        adminCMTPage.oppTitle(data.get("Opp_Title"));
        adminCMTPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(3000);
        adminCMTPage.selectStartDate(adminCMTPage.getCurrentDate(1));
        adminCMTPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCMTPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCMTPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCMTPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        adminCMTPage.description_dropdown();
        adminCMTPage.describeOpp(data.get("Description"));
        adminCMTPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminCMTPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminCMTPage.enterMaxapplicants("3");
        adminCMTPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminCMTPage.selectOrgLevel();
        adminCMTPage.adminvolCodingTags();
        adminCMTPage.executeFileToGetCss(adminCMTPage.getCurrentPageUrl(), "D:\\Appium\\createCMTOpp.json");
        adminCMTPage.clickNext();
        adminCMTPage.clickSubmitAndFinish();
        adminCMTPage.validateOppCreation();
    }

    /*
     * Modification History : Date of change : 08-Aug-18 Usage : This method is
     * used for creating admin side Closed CMT opportunity changed function :
     * change description : Added group names Modified By : Ashwini Ghuge
     */
    @Test(groups = { "HSBC", "Sanity", "CloseCMT", "GUCCI" }, priority = 2, dataProvider = "getCMTTestData")
    @Features("Volunteering")
    @Stories({ "Admin side close CMT Opportunity" })
    @Title("Admin side create close CMT Opportunity")
    @Description("This test case is used for creating close CMT opportunity from admin side ")
    public void test_createCloseCMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In opportunity creation method: Admin Close CMT opportunity ");
        Overview overview = new Overview(driver);
        overview.switchToAdmin();
        AdminVolTest adminCMTPage = overview.clickOnClosedCMT();
        adminCMTPage.oppTitle(data.get("Opp_Title"));
        adminCMTPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(3000);
        adminCMTPage.selectStartDate(adminCMTPage.getCurrentDate(1));
        adminCMTPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCMTPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCMTPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCMTPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        adminCMTPage.description_dropdown();
        adminCMTPage.describeOpp(data.get("Description"));
        adminCMTPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminCMTPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminCMTPage.enterMaxapplicants("3");
        adminCMTPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminCMTPage.selectOrgLevel();
        adminCMTPage.adminvolCodingTags();
        adminCMTPage.clickNext();
        adminCMTPage.clickSubmitAndFinish();
        adminCMTPage.validateOppCreation();
    }

    /*
     * Modification History : Date of change : 3-September-18 Usage : This
     * method is used for creating admin side CMT opportunity changed function :
     * change description : Added group names Modified By : Aniket Jain
     */
    @Test(groups = { "YBS", "ELC", "Sanity", "GUCCI" }, priority = 8, dataProvider = "getCMTTestData")
    @Features("Volunteering")
    @Stories({ "Admin side Edit CMT Opportunity" })
    @Title("Admin side Edit open CMT Opportunity")
    @Description("This test case is used for Editing open CMT opportunity from admin side ")
    public void test_EditAdminCMT(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        SharedOpportunity sharedOpenTeamPage = new SharedOpportunity(driver);
        AdminVolTest adminCMTPage = overviewPage.clickOnCMT();
        String oppTitle = adminCMTPage.getUniqueStringData(data.get("Opp_Title"));
        adminCMTPage.oppTitle(oppTitle);
        adminCMTPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(3000);
        adminCMTPage.selectStartDate(adminCMTPage.getCurrentDate(1));
        Thread.sleep(1000);
        adminCMTPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCMTPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCMTPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCMTPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        adminCMTPage.description_dropdown();
        adminCMTPage.describeOpp(data.get("Description"));
        adminCMTPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminCMTPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminCMTPage.enterMaxapplicants("3");
        adminCMTPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminCMTPage.selectOrgLevel();
        adminCMTPage.adminvolCodingTags();
        adminCMTPage.clickNext();
        adminCMTPage.clickSubmitAndFinish();
        adminCMTPage.validateOppCreation();
        adminCMTPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        adminCMTPage.switchToAdmin();
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitle);
        String oppTitle1 = adminCMTPage.getUniqueStringData(data.get("Opp_Title"));
        adminCMTPage.oppTitle(oppTitle1);
        adminCMTPage.enterCharityName(data.get("EditCharityName"));
        adminCMTPage.executeFileToGetCss(adminCMTPage.getCurrentPageUrl(), "D:\\Appium\\editCMTOpp.json");
        adminCMTPage.clickOnSaveButton();
    }

    @Test(groups = { "Admin", "Validation" }, dataProvider = "getCMTTestData", priority = 3)
    @Title("Validate CMT Opportunity From Admin Side")
    @Features("Volunteering")
    @Stories({ "Validating all blank fields for Admin CMT Opportunity" })
    @Description("This test case is for Validating all blank fields for Admin CMT Opportunity")
    public void test_ValidateCMT(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AdminVolTest adminCMT = new AdminVolTest(driver);
        adminCMT.switchToAdmin();
        overviewPage.clickOnVolLink();
        adminCMT.clickOnAdminCreateOpp();
        adminCMT.clickOnCMT();
        Thread.sleep(1000);
        adminCMT.clickNext();
        Thread.sleep(1000);
        adminCMT.validateAdminPageOppTitle("Please enter title");
        adminCMT.validateAdminPageCharityName("Please enter organisation");
        adminCMT.validateAdminPageStartDate("Please enter opportunity start date");
        adminCMT.validateAdminPageStartTime("Please enter start time");
        adminCMT.validateAdminPageEndTime("The end time must be greater than the start time");
        adminCMT.validateAdminPageOppDesc("Please enter opportunity description");
        System.out.println("Validation on mandatory blank fields in Admin CMT Opportunity Successful");
    }

    @Test(groups = { "Admin", "Validation" }, dataProvider = "getValidationTestData", priority = 4)
    @Title("Validating Invalid Start Date fields for Admin CMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Start Date fields for Admin CMT Opportunity")
    @Description("This test case is used for Validating Invalid Start Date field of Admin CMT opportunity")
    public void test_ValidateStartDateCMT(@Parameter Map<String, String> data) throws Exception {
        AdminVolTest adminCMT = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminCMT.switchToAdmin();
        overviewPage.clickOnVolLink();
        adminCMT.clickOnAdminCreateOpp();
        adminCMT.clickOnCMT();
        adminCMT.oppTitle(data.get("Opp_Title"));
        adminCMT.enterCharityName(data.get("Charity_Name"));
        adminCMT.checkInvalidDate("abcs", "start_dts");
        adminCMT.clickNext();
        // adminCMT.validateAdminPageStartDate("Please enter opportunity start
        // date in valid format");
    }

    @Test(groups = { "Admin", "Validation" }, dataProvider = "getValidationTestData", priority = 5)
    @Title("Validating Invalid Start time and End time  fields for Admin CMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Start time and End time  fields for Admin CMT Opportunity")
    @Description("This test case is used for Validating Invalid Start time and End time  fields for Admin CMT Opportunity")
    public void test_test_ValidateStartTimeCMT(@Parameter Map<String, String> data) throws Exception {
        AdminVolTest adminCMT = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminCMT.switchToAdmin();
        overviewPage.clickOnVolLink();
        adminCMT.clickOnAdminCreateOpp();
        adminCMT.clickOnCMT();
        adminCMT.oppTitle(data.get("Opp_Title"));
        adminCMT.enterCharityName(data.get("Charity_Name"));
        adminCMT.selectStartDate(adminCMT.getCurrentDate(1));
        adminCMT.enterStartEndTime("9:00", "8:00");
        adminCMT.clickNext();
        adminCMT.validateAdminPageEndTime("The end time must be greater than the start time");
        Thread.sleep(1000);
    }

    @Test(groups = { "Admin", "Validation" }, dataProvider = "getValidationTestData", priority = 6)
    @Title("Validating Invalid Contact Email fields for Admin CMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Contact Email fields for Admin CMT Opportunity")
    @Description("This test case is used for Validating Invalid Contact Email field of Admin CMT opportunity")
    public void test_test_ValidateEmailCMT(@Parameter Map<String, String> data) throws Exception {
        AdminVolTest adminCMT = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminCMT.switchToAdmin();
        overviewPage.clickOnVolLink();
        adminCMT.clickOnAdminCreateOpp();
        adminCMT.clickOnCMT();
        adminCMT.oppTitle(data.get("Opp_Title"));
        adminCMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(1000);
        adminCMT.selectStartDate(adminCMT.getCurrentDate(1));
        adminCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminCMT.setVirtualVol();
        adminCMT.describeOpp(data.get("Description"));
        adminCMT.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("EmailValidation1"));
        adminCMT.clickNext();
        adminCMT.validateAdminPageOppContactMail("Please enter opportunity contact email");
        Thread.sleep(1000);
    }

    @Test(groups = { "Admin", "Validation" }, dataProvider = "getCMTTestData", priority = 7)
    @Title("Validating org level fields for Admin CMT Opportunity")
    @Features("Volunteering")
    @Stories("Validating org level fields for Admin CMT Opportunity")
    @Description("This test case is used for Validating org level field of Admin CMT opportunity")
    public void test_test_ValidateOrgLevelCMT(@Parameter Map<String, String> data) throws Exception {
        AdminVolTest adminCmtPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminCmtPage.switchToAdmin();
        overviewPage.clickOnVolLink();
        adminCmtPage.clickOnAdminCreateOpp();
        adminCmtPage.clickOnCMT();
        adminCmtPage.oppTitle(data.get("Opp_Title"));
        adminCmtPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(1000);
        adminCmtPage.selectStartDate(adminCmtPage.getCurrentDate(1));
        adminCmtPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminCmtPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminCmtPage.setVirtualVol();
        adminCmtPage.describeOpp(data.get("Description"));
        adminCmtPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminCmtPage.unSelectOrgLevel();
        adminCmtPage.unSelectOrgLevel();
        adminCmtPage.clickNext();
        adminCmtPage.validateAdminPageOrgLevel("Please select What Org Levels should see this");
        Thread.sleep(1000);
    }

    // @Test(dataProvider = "getCMTTestData", priority = 7, groups = { "Bigco",
    // "GUCCI", "Sanity", "search" })
    @Title("Create CMT Opportunity From Admin Side And Search And Apply From User Side")
    @Features("Volunteering")
    @Stories({ "Create CMT Opportunity From Admin Side And Search And Apply From User Side" })
    @Description("This test case is used to Create CMT Opportunity From Admin Side And Search And Apply From User Side")
    public void test_SearchAndApplyOpenCMT(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In opportunity creation method: CMT opportunity ");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = new SharedOpportunity(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminCMTPage = overviewPage.clickOnCMT();
        String opptitle = adminCMTPage.getUniqueStringData(data.get("Opp_Title"));
        adminCMTPage.oppTitle(opptitle);
        adminCMTPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(3000);
        adminCMTPage.selectStartDate(adminCMTPage.getCurrentDate(1));
        adminCMTPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminCMTPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminCMTPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminCMTPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        adminCMTPage.description_dropdown();
        adminCMTPage.describeOpp(data.get("Description"));
        adminCMTPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminCMTPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminCMTPage.enterMaxapplicants("3");
        adminCMTPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminCMTPage.selectOrgLevel();
        adminCMTPage.adminvolCodingTags();
        adminCMTPage.clickNext();
        adminCMTPage.clickSubmitAndFinish();
        adminCMTPage.validateOppCreation();
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        sharedOpenTeamPage.openSeachOppWithPagination(opptitle);
        adminCMTPage.moveOppToStage3Admin();
        adminCMTPage.moveOppToStage4Admin();
        adminCMTPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        sharedOpenTeamPage.openSeachOppWithPagination(opptitle);
        String fileName = "--fileName=D:\\Appium\\searchAndApplyCMTOpp.json";
        adminCMTPage.executeFileToGetCss(adminCMTPage.getCurrentPageUrl(), fileName);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.setEstimatedWorkLog(data.get("Estimated_Work_Hrs"), data.get("Estimated_Work_Min"));
        sharedOpenTeamPage.setEstimatedPersonalLog(data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("ContactName"), data.get("ContactNumber"),
                data.get("ContactName"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
    }

    @DataProvider(name = "getCMTTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideTestData.xlsx");
    }

    @DataProvider(name = "getEditCMTTestData")
    public Object[][] getTestData2() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminEMT.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}