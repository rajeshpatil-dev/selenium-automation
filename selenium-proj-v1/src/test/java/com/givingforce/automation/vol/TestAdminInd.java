package com.givingforce.automation.vol;

import java.io.IOException;
import java.util.Map;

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

public class TestAdminInd extends BaseTest {
    /*
     * Modification History Date of change:27 Jun 2018 Usage: This method is
     * usedfor Creating Individual Opportunity in volunteering module author:
     * Ashwini Ghuge Modified By:Ashwini Ghuge
     */

    @Test(groups = { "Bigco", "Admin", "IND", "GUCCI" }, priority = 1, dataProvider = "getAdminIndTestData")
    @Title("Create Ind Opportunity from admin side")
    @Features("Volunteering")
    @Stories("Create voluntering Individual opportunity from admin side")
    @Description("This test case is used for Create Ind Opportunity from admin side")
    public void test_createIND(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        adminIndPage.oppTitle(data.get("Opp_Title"));
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        adminIndPage.selectStartDate(adminIndPage.getCurrentDate(1));
        Thread.sleep(1000);
        adminIndPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminIndPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminIndPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminIndPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminIndPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        Thread.sleep(1000);
        adminIndPage.description_dropdown();
        adminIndPage.describeOpp(data.get("Description"));
        adminIndPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminIndPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminIndPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminIndPage.selectOrgLevel();
        adminIndPage.adminvolCodingTags();
        adminIndPage.executeFileToGetCss(adminIndPage.getCurrentPageUrl(), "D:\\Appium\\CreateAdminInd1.json");
        adminIndPage.clickNext();
        adminIndPage.executeFileToGetCss(adminIndPage.getCurrentPageUrl(), "D:\\Appium\\CreateAdminInd2.json");
        adminIndPage.clickSubmitAndFinish();
        adminIndPage.validateOppCreation();
    }

    @Test(dataProvider = "getAdminIndTestData", priority = 7, groups = { "Bigco", "Edit", "Admin", "GUCCI", "Sanity" })
    @Title("Edit Individual Opportunity From Admin Side")
    @Features("Volunteering")
    @Stories({ "Edit Individual Opportunity From Admin Side" })
    @Description("This test case is use for Admin Side Edit Individual opportunity")
    public void test_AdminEditInd(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        String oppTitle = adminIndPage.getUniqueStringData(data.get("Opp_Title"));
        adminIndPage.oppTitle(oppTitle);
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        adminIndPage.selectStartDate(adminIndPage.getCurrentDate(1));
        Thread.sleep(1000);
        adminIndPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminIndPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminIndPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminIndPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminIndPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        Thread.sleep(1000);
        adminIndPage.description_dropdown();
        adminIndPage.describeOpp(data.get("Description"));
        adminIndPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminIndPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminIndPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminIndPage.selectOrgLevel();
        adminIndPage.adminvolCodingTags();
        adminIndPage.clickNext();
        adminIndPage.clickSubmitAndFinish();
        adminIndPage.validateOppCreation();
        adminIndPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        adminIndPage.openSeachOppWithPagination(oppTitle);
        String oppTitle1 = adminIndPage.getUniqueStringData(data.get("Opp_Title"));
        adminIndPage.oppTitle(oppTitle1);
        adminIndPage.enterCharityName(data.get("EditCharityName"));
        adminIndPage.executeFileToGetCss(adminIndPage.getCurrentPageUrl(), "D:\\Appium\\EditAdminInd.json");
        adminIndPage.clickOnSaveButton();
    }

    @Test(dataProvider = "getAdminIndTestData", priority = 7, groups = { "Bigco", "Admin", "GUCCI", "Sanity" })
    @Title("Create Individual Opportunity From Admin Side And Search And Apply From User Side")
    @Features("Volunteering")
    @Stories({ "Create Individual Opportunity From Admin Side And Search And Apply From User Side" })
    @Description("This test case is used to Create Individual Opportunity From Admin Side And Search And Apply From User Side")
    public void test_AdminSearchAndApply(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        SharedOpportunity sharedOpenTeamPage = new SharedOpportunity(driver);
        String oppTitle = adminIndPage.getUniqueStringData(data.get("Opp_Title"));
        adminIndPage.oppTitle(oppTitle);
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        adminIndPage.selectStartDate(adminIndPage.getCurrentDate(1));
        Thread.sleep(1000);
        adminIndPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        adminIndPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        adminIndPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        adminIndPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminIndPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        Thread.sleep(1000);
        adminIndPage.description_dropdown();
        adminIndPage.describeOpp(data.get("Description"));
        adminIndPage.clickOnfeatureOpp(data.get("featureOPP"));
        adminIndPage.clickOnOfficialOpp(data.get("displayBadge"));
        adminIndPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminIndPage.selectOrgLevel();
        adminIndPage.adminvolCodingTags();
        adminIndPage.clickNext();
        adminIndPage.clickSubmitAndFinish();
        adminIndPage.validateOppCreation();
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        adminIndPage.openSeachOppWithPagination(oppTitle);
        adminIndPage.moveOppToStage3Admin();
        adminIndPage.moveOppToStage4Admin();
        adminIndPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitle);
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

    @Test(groups = { "Validation", "Admin", "IND" }, priority = 2, dataProvider = "getAdminIndTestData")
    @Title("Validating all blank fields for Admin Individual Opportunity")
    @Features("Volunteering")
    @Stories("Validating blank fields for Admin Individual Opportunity")
    @Description("This test case is used for Validating all blank field of Admin Individual opportunity")
    public void test_ValidateIND(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        adminIndPage.clickNext();
        adminIndPage.validateAdminPageOppTitle("Please enter title");
        adminIndPage.validateAdminPageCharityName("Please enter organisation");
        adminIndPage.validateAdminPageStartDate("Please enter opportunity start date");
        adminIndPage.validateAdminPageStartTime("Please enter start time");
        adminIndPage.validateAdminPageEndTime("The end time must be greater than the start time");
        adminIndPage.validateAdminPageOppDesc("Please enter opportunity description");
        System.out.println("Validation on mandatory blank fields in Admin Individual Opportunity Successful");
    }

    @Test(groups = { "Validation", "Admin", "IND" }, priority = 3, dataProvider = "getValidationTestData")
    @Title("Validating Invalid Start Date fields for Admin Individual Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Start Date fields for Admin Individual Opportunity")
    @Description("This test case is used for Validating Invalid Start Date field of Admin Individual opportunity")
    public void test_ValidateStartDateIND(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        adminIndPage.oppTitle(data.get("Opp_Title"));
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        adminIndPage.checkInvalidDate("dsffds", "start_dts");
        adminIndPage.clickNext();
    }

    // @Test(groups = { "Validation", "Admin", "IND" }, priority = 4,
    // dataProvider =
    // "getValidationTestData")
    @Title("Validating Invalid Start time and End time  fields for Admin Individual Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Start time and End time  fields for Admin Individual Opportunity")
    @Description("This test case is used for Validating Invalid Start time and End time  fields for Admin Individual Opportunity")

    public void test_test_ValidateStartTimeIND(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        adminIndPage.oppTitle(data.get("Opp_Title"));
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        adminIndPage.selectStartDate(adminIndPage.getCurrentDate(1));
        adminIndPage.enterStartEndTime("9:00", "10:00");
        adminIndPage.clickNext();
        adminIndPage.validateAdminPageEndTime("The end time must be greater than the start time");
    }

    @Test(groups = { "Validation", "Admin", "IND" }, priority = 5, dataProvider = "getValidationTestData")
    @Title("Validating Invalid Contact Email fields for Admin Individual Opportunity")
    @Features("Volunteering")
    @Stories("Validating Invalid Contact Email fields for Admin Individual Opportunity")
    @Description("This test case is used for Validating Invalid Contact Email field of Admin Individual opportunity")
    public void test_test_ValidateEmailIND(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        adminIndPage.oppTitle(data.get("Opp_Title"));
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(1000);
        adminIndPage.selectStartDate(adminIndPage.getCurrentDate(1));
        adminIndPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminIndPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminIndPage.setVirtualVol();
        adminIndPage.description_dropdown();
        adminIndPage.describeOpp(data.get("Description"));
        adminIndPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("EmailValidation1"));
        adminIndPage.clickNext();
        adminIndPage.validateAdminPageOppContactMail("Please enter opportunity contact email");
    }

    @Test(groups = { "Validation", "Admin", "IND" }, priority = 6, dataProvider = "getValidationTestData")
    @Title("Validating org level fields for Admin Individual Opportunity")
    @Features("Volunteering")
    @Stories("Validating org level fields for Admin Individual Opportunity")
    @Description("This test case is used for Validating org level field of Admin Individual opportunity")
    public void test_test_ValidateOrgLevelIND(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.switchToAdmin();
        AdminVolTest adminIndPage = overviewPage.clickOnIND();
        adminIndPage.oppTitle(data.get("Opp_Title"));
        adminIndPage.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(1000);
        adminIndPage.selectStartDate(adminIndPage.getCurrentDate(1));
        adminIndPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminIndPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminIndPage.setVirtualVol();
        adminIndPage.describeOpp(data.get("Description"));
        adminIndPage.addOppContactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminIndPage.unSelectOrgLevel();
        adminIndPage.unSelectOrgLevel();
        adminIndPage.clickNext();
        adminIndPage.validateAdminPageOrgLevel("Please select What Org Levels should see this");
    }

    @DataProvider(name = "getAdminIndTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideTestData.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}
