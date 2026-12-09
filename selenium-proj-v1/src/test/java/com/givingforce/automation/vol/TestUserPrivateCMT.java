package com.givingforce.automation.vol;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.pages.vol.SharedOpportunity;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestUserPrivateCMT extends BaseTest {
    private Logger LOGGER = Logger.getLogger(TestUserPrivateCMT.class);

    @Test(dataProvider = "privateCMTData", priority = 1, groups = { "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Creating & Signing up Private CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Creating Private CMT Opportunity (Submit & SignUp)" })
    @Description("Create Private CMT Opportunity Submit & SignUp")
    public void test_PrivateCMTSubmitAndSignup(Map<String, String> data) throws Exception {
        LOGGER.info("Create Private CMT Opp Submit and Signup");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        sharedPrivatCMT.oppTitle(sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title")));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(0));
        sharedPrivatCMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedPrivatCMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedPrivatCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedPrivatCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedPrivatCMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpenOpportunity(data.get("Description"));
        sharedPrivatCMT.entermaxApplicntForOppAdd(data.get("maxApplicant"));
        sharedPrivatCMT.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.isTrainingProvoided(data.get("Training_Detail"));
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.AccessablityTesting(driver, "privateCMTSubmitFinish", sharedPrivatCMT.getCurrentPageUrl());
        sharedPrivatCMT.executeFileToGetCss(sharedPrivatCMT.getCurrentPageUrl(),
                "D:\\Appium\\createPrivateCmtOpp.json");
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.clickSubmitAndSignUp();
        sharedPrivatCMT.enterLineManagerDetails("a@gmail.com");
        sharedPrivatCMT.verifySignupWithCorrectUser(sharedPrivatCMT.getLoggedInUserName());
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.enterOpenEstimatedAndPersonHours(data.get("Estimated_Hours"), data.get("Estimated_Min"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.selectPreferencesCheckBoxs();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.AccessablityTesting(driver, "privateCMTSubmitAndSignUp", sharedPrivatCMT.getCurrentPageUrl());
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
    }

    @Test(dataProvider = "privateCMTData", priority = 3, groups = { "HSBC", "YBS", "Sanity" })
    @Title("Edit Private CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Edit Private CMT Opportunity with Opp title,Charity Name,Start time,End Time" })
    @Description("Edit Private CMT Opportunity with Opp title,Charity Name,Start time,EndTime")
    public void test_EditPrivateCMT(Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        String oppTitle = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitle);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(0));
        sharedPrivatCMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedPrivatCMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedPrivatCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedPrivatCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedPrivatCMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpenOpportunity(data.get("Description"));
        sharedPrivatCMT.entermaxApplicntForOppAdd(data.get("maxApplicant"));
        sharedPrivatCMT.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.isTrainingProvoided(data.get("Training_Detail"));
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.AccessablityTesting(driver, "EditprivateCMT", sharedPrivatCMT.getCurrentPageUrl());
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.clickOnEditLink();
        sharedPrivatCMT.oppTitle(data.get("Opp_Title"));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.clickOnUpdateBtn();
        sharedPrivatCMT.AccessablityTesting(driver, "updateprivateCMt", sharedPrivatCMT.getCurrentPageUrl());
        sharedPrivatCMT.validateOppCreation();
    }

    @Test(dataProvider = "privateCMTData", priority = 27, groups = { "Validation" })
    @Title("Validate all blank fields for Private CMT opportunity")
    @Features("Volunteering")
    @Description("Creating an Private CMT Opportunity and Validate all blank fields for Private CMT opportunity")
    @Stories({ "Creating an Private CMT Opportunity and Validate all blank fields for Private CMT opportunity" })
    public void test_ValidateBlankFieldCMTOpp(@Parameter Map<String, String> data) throws InterruptedException {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateOppTitle("Please provide a title for the volunteering opportunity");
        sharedPrivatCMT.validateCharityName("Please enter an organisation");
        sharedPrivatCMT.validateStartDate("Please enter the opportunity start date");
        sharedPrivatCMT.validateStartAndEndTime("Please enter end time");
        sharedPrivatCMT.validateDescription("Please enter the description");
        sharedPrivatCMT.validateContactDetails("Please enter a contact name", "Please enter a contact phone number",
                "Please enter email");
    }

    // @Test(dataProvider = "getValidationTestData", priority = 14, groups = {
    // "Validation" })
    @Title("Validating Start Date fields for Private CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start Date fields for Private CMT Opportunity" })
    @Description("This test case is used for Validating Start Date fields for Private CMT Opportunity")
    public void test_ValidateStartDateCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        sharedPrivatCMT.oppTitle(data.get("Opp_Title"));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateStartDate("Please enter start date in correct format");
        System.out.println("Validation of start date  fields for Private CMT opp successfully");
    }

    // @Test(dataProvider = "getValidationTestData", priority = 15, groups = {
    // "Validation" })
    @Title("Validating Start Date fields for Private CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start time And End time fields for Private CMT Opportunity" })
    @Description("This test case is used for Validating Start time And End time fields for Private CMT Opportunity")
    public void test_ValidateStartAndEndTimePrivateCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        sharedPrivatCMT.oppTitle(data.get("Opp_Title"));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateStartDate("Please enter start date in correct format");
    }

    @Test(dataProvider = "getValidationTestData", priority = 16, groups = { "Validation" })
    @Title("Validating Contact Email for Private CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Contact Email fields for Private CMT Opportunity" })
    @Description("This test case is used for Validating Contact Email for Private CMT Opportunity")
    public void test_ValidateContactEmailPrivateCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        String oppTitleWithTimestamp = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitleWithTimestamp);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
        sharedPrivatCMT.setVirtualVol();
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpenOpportunity(data.get("Description"));
        sharedPrivatCMT.addOpenOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("invalidMail"));
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateContactEmail(data.get("invalidMailMsg"));
    }

    @Test(dataProvider = "getValidationTestData", priority = 17, groups = { "Validation2" })
    @Title("Validating Team Member Size Field for Private CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Team Member Size fields for Private CMT Opportunity" })
    @Description("This test case is used for Validating Team Member Size for Private CMT Opportunity")
    public void test_ValidateTeamSizeOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.selectStartDate(sharedPrivatCMT.getCurrentDate(2));
        sharedPrivatCMT.enterStartAndEndTimeOpen(data.get("Start_Time"), data.get("End_Time"));
        sharedPrivatCMT.enterApplyByForOppAdd(sharedPrivatCMT.getCurrentDate(2));
        sharedPrivatCMT.setVirtualVol();
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpenOpportunity(data.get("Description"));
        sharedPrivatCMT.enterTeamSize(data.get("teamCount"));
        sharedPrivatCMT.addOpenOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("ContactMail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.addOpenAdminNote(data.get("Admin_Note"));
        sharedPrivatCMT.isTrainingProvoided(data.get("trainingDetails"));
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateMaxTeamSizeField(data.get("teamMemberWarning"));
    }

    // @Test(dataProvider = "privateCMTData", priority = 9, groups = { "HSBC",
    // "GUCCI" })
    @Title("Employee create opp - Allow org-levels Based On Setting")
    @Features("Volunteering")
    @Stories({ "Employee create opp - Allow org-levels Based On Setting" })
    public void test_PrivateCMT(Map<String, String> data) throws Exception {
        LOGGER.info("Create Private CMT Opp Submit and Finish");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPrivateCMT();
        String oppTitle = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title")));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(0));
        sharedPrivatCMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedPrivatCMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Thread.sleep(800);
        sharedPrivatCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedPrivatCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedPrivatCMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpenOpportunity(data.get("Description"));
        sharedPrivatCMT.entermaxApplicntForOppAdd(data.get("maxApplicant"));
        sharedPrivatCMT.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.isTrainingProvoided(data.get("Training_Detail"));
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.openOverviewPage();
        overviewPage.clickOnadminsearch();
        sharedPrivatCMT.openSeachOppWithPagination(oppTitle);
        sharedPrivatCMT.enableOrDisableOrgLevel("Disable", "Pensioners-UK");
        Thread.sleep(1000);
        sharedPrivatCMT.enableOrDisableOrgLevel("Disable", "Default");
        Thread.sleep(1000);
        sharedPrivatCMT.enableOrDisableOrgLevel("Disable", "Wealth-UK");
        Thread.sleep(2000);
        sharedPrivatCMT.clickOnSaveButton();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.openOverviewPage();
        overviewPage.clickOnSharedSearchOpp();
        sharedPrivatCMT.openSeachOppWithPagination(oppTitle);
        String str = sharedPrivatCMT.shareThisOppLink();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        driver.get(str);
    }

    @DataProvider(name = "privateCMTData")

    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "OpenIndividual.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}
