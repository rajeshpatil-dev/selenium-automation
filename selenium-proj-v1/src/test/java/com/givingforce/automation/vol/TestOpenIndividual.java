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

public class TestOpenIndividual extends BaseTest {

    /*
     * Modification History : Date of change : 24-Jul-18 Usage : This method is
     * used for Creating Open Ind Opportunity in volunteering module changed
     * function : change description : Added test with new approach Modified By
     * :Ashwini Ghuge
     */

    @Test(dataProvider = "getTestOpenIndData", priority = 1, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Creating & Signing up Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Creating Open Individual Opportunity (Submit & SignUp)" })
    @Description("This test case is used for creating & Signing up Open Individual Opportunity")
    public void test_OpenIndOppSubmitAndSignup(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        sharedOppInd.oppTitle(data.get("Opp_Title"));
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.AccessablityTesting(driver, "openIndividualsubmitAndSignUp", sharedOppInd.getCurrentPageUrl());
        sharedOppInd.executeFileToGetCss(sharedOppInd.getCurrentPageUrl(), "D:\\Appium\\createOpenIndOpp.json");
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndSignUp();
        sharedOppInd.enterLineManagerDetails("a@gmail.com");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.enterOpenEstimatedAndPersonHours(data.get("EstimatedWorkHours"), data.get("EstimatedWorkMin"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedOppInd.executeFileToGetCss(sharedOppInd.getCurrentPageUrl(),
                "D:\\Appium\\OpenIndAppSubmitAndFinish.json");
        sharedOppInd.clickContinue();
        sharedOppInd.selectPreferencesCheckBoxs();
        sharedOppInd.clickContinue();
        sharedOppInd.checkAppRiskAssesmentForm();
        sharedOppInd.clickonContinueBtn();
        sharedOppInd.doConfirmOpen();
        sharedOppInd.validateOppCreation();
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 2, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Creating an Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Creating Open Individual Opportunity (Submit & Finish)" })
    @Description("This test case is used for creating Open Individual Opportunity (Submit & Finish)")
    public void test_OpenIndOppSubmitAndFinish(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        sharedOppInd.oppTitle(data.get("Opp_Title"));
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.AccessablityTesting(driver, "openIndividualsubmitAndFinish", sharedOppInd.getCurrentPageUrl());
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndFinish();
        sharedOppInd.validateOppCreation();
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 3, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Update and Verify User Side Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Update and Verify User Side Open Individual Opportunity" })
    @Description("This test case is used for Update and Verify  Opp title,Charityname,Start time,End time")
    public void test_EditOpenIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        String oppTitleWithTimestamp = sharedOppInd.getUniqueStringData(data.get("Opp_Title"));
        sharedOppInd.oppTitle(oppTitleWithTimestamp);
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.AccessablityTesting(driver, "updateOpenIndividual", sharedOppInd.getCurrentPageUrl());
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndFinish();
        sharedOppInd.validateOppCreation();
        sharedOppInd.clickOnSearchOppLink();
        sharedOppInd.openSeachOppWithPagination(oppTitleWithTimestamp);
        sharedOppInd.clickOnEditOppBtn();
        sharedOppInd.oppTitle("Test");
        sharedOppInd.enterCharityName("Mudlarks Community Garden");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.clickNext();
        sharedOppInd.verifyOppOnConfirmationPage("Test", data.get("Charity_Name"), data.get("Start_Time"),
                data.get("End_Time"));
        sharedOppInd.clickOnUpdateBtn();
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 4, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Search and apply User Side Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Search and apply User Side Open Individual Opportunity" })
    @Description("This test case is used for Search and apply User Side Open Individual Opportunity")
    public void test_SearchAndApplyOpenIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        String oppTitleWithTimestamp = sharedOppInd.getUniqueStringData(data.get("Opp_Title"));
        sharedOppInd.oppTitle(oppTitleWithTimestamp);
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndFinish();
        sharedOppInd.validateOppCreation();
        sharedOppInd.clickOnSearchOppLink();
        sharedOppInd.openSeachOppWithPagination(oppTitleWithTimestamp);
        sharedOppInd.executeFileToGetCss(sharedOppInd.getCurrentPageUrl(), "D:\\Appium\\searchAndApplyOpenIndApp.json");
        sharedOppInd.clickOnApply();
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.enterOpenEstimatedAndPersonHours(data.get("EstimatedWorkHours"), data.get("EstimatedWorkMin"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedOppInd.clickContinue();
        sharedOppInd.selectPreferencesCheckBoxs();
        sharedOppInd.clickContinue();
        sharedOppInd.checkAppRiskAssesmentForm();
        sharedOppInd.clickonContinueBtn();
        sharedOppInd.AccessablityTesting(driver, "searchAndApplyOpenIndividual", sharedOppInd.getCurrentPageUrl());
        sharedOppInd.doConfirmOpen();
        sharedOppInd.validateOppCreation();
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 5, groups = { "Bigco" })
    @Title("Cancel Application From Admin side")
    @Features("Volunteering")
    @Stories({ "Cancel Application From Admin side" })
    @Description("This test case is used for Canceling Application From Admin side")
    public void test_CancelAppFromAdmin(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        String oppTitle = sharedOppInd.getUniqueStringData(data.get("Opp_Title"));
        sharedOppInd.oppTitle(oppTitle);
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndSignUp();
        sharedOppInd.enterLineManagerDetails("a@gmail.com");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.enterOpenEstimatedAndPersonHours(data.get("EstimatedWorkHours"), data.get("EstimatedWorkMin"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedOppInd.clickContinue();
        sharedOppInd.selectPreferencesCheckBoxs();
        sharedOppInd.clickContinue();
        sharedOppInd.checkAppRiskAssesmentForm();
        sharedOppInd.clickonContinueBtn();
        sharedOppInd.doConfirmOpen();
        sharedOppInd.validateOppCreation();
        sharedOppInd.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOppInd.switchToAdmin();
        AdminVolTest adminPage = overviewPage.clickOnApplicationSearch();
        adminPage.searchAppWithGivenAction(oppTitle, "Opportunity", adminPage.getCurrentDate(1),
                adminPage.getCurrentDate(2));
        String fileName2 = "D:\\Appium\\cancelOpenIndApp.json";
        sharedOppInd.executeFileToGetCss(sharedOppInd.getCurrentPageUrl(), fileName2);
        adminPage.adminCancelApp(oppTitle, data.get("appCancleMsg"));
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 6, groups = { "Bigco", "Sanity111" })
    @Title("Add Super Note For Open Individual Application")
    @Features("Volunteering")
    @Stories({ "Add Super Note For Open Individual Application" })
    @Description("This test case is used to Add,Edit,Delete Super Note For Open Individual Application")
    public void test_AddSuperNote(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        String oppTitle = sharedOppInd.getUniqueStringData(data.get("Opp_Title"));
        sharedOppInd.oppTitle(oppTitle);
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        Thread.sleep(1000);
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndSignUp();
        sharedOppInd.enterLineManagerDetails("a@gmail.com");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.enterOpenEstimatedAndPersonHours(data.get("EstimatedWorkHours"), data.get("EstimatedWorkMin"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedOppInd.clickContinue();
        sharedOppInd.selectPreferencesCheckBoxs();
        sharedOppInd.clickContinue();
        sharedOppInd.checkAppRiskAssesmentForm();
        sharedOppInd.clickonContinueBtn();
        sharedOppInd.doConfirmOpen();
        sharedOppInd.validateOppCreation();
        sharedOppInd.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOppInd.switchToAdmin();
        AdminVolTest adminPage = overviewPage.clickOnApplicationSearch();
        adminPage.searchAppWithGivenAction(oppTitle, "Opportunity", adminPage.getCurrentDate(1),
                adminPage.getCurrentDate(2));
        adminPage.clickOnApplication(oppTitle);
        adminPage.makeNote("Note");
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 7, groups = { "YBS", "Open", "Team", "InLineMF", "Sanity" })
    @Title("Creating & Signing up Open Individual Opportunity with Inline MF")
    @Features("Volunteering")
    @Stories({ "Creating Open Individual Opportunity (Submit & SignUp) with Inline MF" })
    @Description("This test case is used for creating & Signing up Open Individual Opportunity with Inline MF")
    public void test_OpenIndOppSubmitAndSignupWithInlineMF(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        sharedOppInd.oppTitle(data.get("Opp_Title"));
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOppInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOppInd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOppInd.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOppInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOppInd.volCodingTags();
        sharedOppInd.isTrainingProvoided("Training Detail");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.clickNext();
        sharedOppInd.clickSubmitAndSignUp();
        sharedOppInd.enterLineManagerDetails("a@gmail.com");
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.enterOpenEstimatedAndPersonHours(data.get("EstimatedWorkHours"), data.get("EstimatedWorkMin"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedOppInd.clickContinue();
        sharedOppInd.selectPreferencesCheckBoxs();
        sharedOppInd.clickContinue();
        sharedOppInd.checkAppRiskAssesmentForm();
        sharedOppInd.clickonContinueBtn();
        sharedOppInd.doConfirmOpen();
        sharedOppInd.validateOppCreation();
        sharedOppInd.clickApplyForMatch();
        sharedOppInd.enterRequestForMatch(data.get("amount"), data.get("requestForMatchLink"));
    }

    @Test(dataProvider = "getTestOpenIndData", priority = 8, groups = { "Validation" })
    @Title("Validating All blank fields for Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating All blank fields for Open Individual Opportunity" })
    @Description("This test case is used for Validating All blank fields for Open Individual Opportunity")
    public void test_ValidateBlankFieldsOpenIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        sharedOppInd.clickNext();
        sharedOppInd.validateOppTitle("Please provide a title for the volunteering opportunity");
        sharedOppInd.validateCharityName("Please enter an organisation");
        sharedOppInd.validateStartDate("Please enter the opportunity start date");
        sharedOppInd.validateStartAndEndTime("Please enter end time");
        sharedOppInd.validateDescription("Please enter the description");
        sharedOppInd.validateContactDetails("Please enter a contact name", "Please enter a contact phone number",
                "Please enter email");

    }

    // @Test(dataProvider = "getValidationTestData", priority = 9, groups = {
    // "Validation" })
    @Title("Validating Start Date fields for Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start Date fields for Open Individual Opportunity" })
    @Description("This test case is used for Validating Start Date fields for Open Individual Opportunity")
    public void test_ValidateStartDateOpenIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        sharedOppInd.oppTitle(data.get("Opp_Title"));
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        sharedOppInd.clickNext();
        sharedOppInd.validateStartDate("Please enter start date in correct format");
        System.out.println("Validation of start date  fields for open Team opp successfully");
    }

    @Test(dataProvider = "getValidationTestData", priority = 10, groups = { "Validation" })
    @Title("Validating Start Time  fields for Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start time And End time fields for Open Individual Opportunity" })
    @Description("This test case is used for Validating Start time And End time fields for Open Individual Opportunity")
    public void test_ValidateStartAndEndTimeOpenIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        String oppTitleWithTimestamp = sharedOppInd.getUniqueStringData(data.get("Opp_Title"));
        sharedOppInd.oppTitle(oppTitleWithTimestamp);
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.enterStartAndEndTimeOpen(data.get("startTime"), data.get("endTime"));
        sharedOppInd.clickNext();
        sharedOppInd.validateStartAndEndTime(data.get("invalidEndDate"));
    }

    @Test(dataProvider = "getValidationTestData", priority = 11, groups = { "Validation" })
    @Title("Validating Contact Email for Open Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Contact Email fields for Open Individual Opportunity" })
    @Description("This test case is used for Validating Contact Email for Open Individual Opportunity")
    public void test_ValidateContactEmailOpenIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOppInd = overviewPage.clickOnOpenIndOpp();
        String oppTitleWithTimestamp = sharedOppInd.getUniqueStringData(data.get("Opp_Title"));
        sharedOppInd.oppTitle(oppTitleWithTimestamp);
        sharedOppInd.enterCharityName(data.get("Charity_Name"));
        sharedOppInd.enterStartDts(sharedOppInd.getCurrentDate(1));
        sharedOppInd.setVirtualVol();
        sharedOppInd.description_dropdown();
        sharedOppInd.describeOpenOpportunity(data.get("Description"));
        sharedOppInd.addOpenOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("invalidMail"));
        sharedOppInd.clickOnTermsAndCondition();
        sharedOppInd.clickNext();
        sharedOppInd.validateContactEmail(data.get("invalidMailMsg"));
    }

    @DataProvider(name = "getTestOpenIndData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "UserOpenTeam.xlsx");
    }

    @DataProvider(name = "getTestData")
    public Object[][] getOppTestData() {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideTestData.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}