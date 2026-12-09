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

public class TestPublicCMTOpp extends BaseTest {

    /*
     * Modification History : Date of change : 25-July-18 Usage : This method is
     * used for creating User side public CMT opportunity Modified By : Ashwini
     * Ghuge
     */
    @Test(groups = { "HSBC", "YBS", "ELC", "GUCCI", "Sanity" }, priority = 1, dataProvider = "getTestPublicCmtData")
    @Title("Creating user side CMT opportunity")
    @Features("Volunteering")
    @Stories({ "User side CMT opportunity" })
    @Description("This test case is used for creating User side CMT opportunity submit and signUp")
    public void test_PublicCMTOppSubmitAndSignup(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppTileWithTimeStamp = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTileWithTimeStamp);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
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
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.executeFileToGetCss(sharedPrivatCMT.getCurrentPageUrl(), "D:\\Appium\\createPublicCmtOpp.json");
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.AccessablityTesting(driver, oppTileWithTimeStamp, sharedPrivatCMT.getCurrentPageUrl());
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndSignUp();
        sharedPrivatCMT.enterLineManagerDetails("a@gmail.com");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.enterOpenEstimatedAndPersonHours(data.get("Estimated_Hours"), data.get("Estimated_Min"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedPrivatCMT.executeFileToGetCss(sharedPrivatCMT.getCurrentPageUrl(),
                "D:\\Appium\\createPrivateCmtApp.json");
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.selectPreferencesCheckBoxs();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
    }

    @Test(dataProvider = "getTestPublicCmtData", priority = 2, groups = { "HSBC", "YBS", "ELC", "GUCCI", "Sanity" })
    @Title("Creating user side CMT opportunity")
    @Features("Volunteering")
    @Stories({ "Creating user side CMT opportunity (Submit & Finish)" })
    @Description("This test case is used for creating User side CMT opportunity submit & Finish")
    public void test_PublicCMTOppOppSubmitAndFinish(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        sharedPrivatCMT.oppTitle(data.get("Opp_Title"));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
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
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.AccessablityTesting(driver, "submitAndFinish", sharedPrivatCMT.getCurrentPageUrl());
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
    }

    @Test(dataProvider = "getTestPublicCmtData", priority = 3, groups = { "HSBC", "YBS", "ELC", "GUCCI", "Sanity" })
    @Title("Edit user side CMT opportunity")
    @Features("Volunteering")
    @Stories({ "Edit user side CMT opportunity" })
    @Description("This test case is used for Editing User side CMT opportunity submit & Finish")
    public void test_EditPublicCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppwithTimeStamp = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppwithTimeStamp);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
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
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.clickOnSearchOppLink();
        sharedPrivatCMT.openSeachOppWithPagination(oppwithTimeStamp);
        sharedPrivatCMT.clickOnEditOppBtn();
        sharedPrivatCMT.oppTitle("test");
        sharedPrivatCMT.enterCharityName("Mudlarks Community Garden");
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.AccessablityTesting(driver, oppwithTimeStamp, sharedPrivatCMT.getCurrentPageUrl());
        Thread.sleep(2000);
        sharedPrivatCMT.verifyOppOnConfirmationPage(oppwithTimeStamp, data.get("Charity_Name"), data.get("Start_Time"),
                data.get("End_Time"));
        sharedPrivatCMT.clickOnUpdateBtn();
        sharedPrivatCMT.validateOppCreation();
    }

    @Test(dataProvider = "getTestPublicCmtData", priority = 4, groups = { "HSBC", "YBS", "GUCCI", "Sanity" })
    @Title("Publish and apply to Open CMT")
    @Features("Volunteering")
    @Stories({ "Publish and apply to user side CMT opportunity" })
    @Description("This test case is used for Publish and apply to user side CMT opportunity")
    public void test_ApplyToPublicCMT(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppTitleWithTimeStamp = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitleWithTimeStamp);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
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
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.AccessablityTesting(driver, oppTitleWithTimeStamp, sharedPrivatCMT.getCurrentPageUrl());
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        AdminVolTest adminTest = new AdminVolTest(driver);
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("anchup", "sadmin");
        overviewPage.clickVolLink();
        sharedPrivatCMT.searchOpportunity();
        sharedPrivatCMT.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedPrivatCMT.executeFileToGetCss(sharedPrivatCMT.getCurrentPageUrl(),
                "D:\\Appium\\searchAndApplyPublicCmtApp.json");
        sharedPrivatCMT.clickOnApply();
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.enterOpenEstimatedAndPersonHours(data.get("Estimated_Hours"), data.get("Estimated_Min"),
                data.get("EstimatedPHours"), data.get("EstimatedPMin"));
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.selectPreferencesCheckBoxs();
        sharedPrivatCMT.clickContinue();
        Thread.sleep(1000);
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
    }

    @Test(dataProvider = "getTestPublicCmtData", priority = 5, groups = { "Validation" })
    @Title("Validate all blank fields for Public CMT opportunity")
    @Features("Volunteering")
    @Description("Creating an Public CMT Opportunity and Validate all blank fields for Public CMT opportunity")
    @Stories({ "Creating an Public CMT Opportunity and Validate all blank fields for Public CMT opportunity" })
    public void test_ValidateBlankFieldCMTOpp(@Parameter Map<String, String> data) throws InterruptedException {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateOppTitle("Please provide a title for the volunteering opportunity");
        sharedPrivatCMT.validateCharityName("Please enter an organisation");
        sharedPrivatCMT.validateStartDate("Please enter the opportunity start date");
        sharedPrivatCMT.validateStartAndEndTime("Please enter end time");
        sharedPrivatCMT.validateDescription("Please enter the description");
        sharedPrivatCMT.validateContactDetails("Please enter a contact name", "Please enter a contact phone number",
                "Please enter email");
    }

    // @Test(dataProvider = "getValidationTestData", priority = 6, groups = {
    // "Validation" })
    @Title("Validating Start Date fields for Public CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start Date fields for Public CMT Opportunity" })
    @Description("This test case is used for Validating Start Date fields for Public CMT Opportunity")
    public void test_ValidateStartDateCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        sharedPrivatCMT.oppTitle(data.get("Opp_Title"));
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateStartDate("Please enter start date in correct format");
        System.out.println("Validation of start date  fields for open Team opp successfully");
    }

    @Test(dataProvider = "getValidationTestData", priority = 7, groups = { "Validation" })
    @Title("Validating Start Time fields for Public CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start time And End time fields for Public CMT Opportunity" })
    @Description("This test case is used for Validating Start time And End time fields for Public CMT Opportunity")
    public void test_ValidateStartAndEndTimePrivateCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppTitleWithTimestamp = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitleWithTimestamp);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
        sharedPrivatCMT.enterStartAndEndTimeOpen(data.get("startTime"), data.get("endTime"));
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.validateStartAndEndTime(data.get("invalidEndDate"));
    }

    @Test(dataProvider = "getValidationTestData", priority = 8, groups = { "Validation" })
    @Title("Validating Contact Email for PublicCMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Contact Email fields for PublicCMT Opportunity" })
    @Description("This test case is used for Validating Contact Email for PublicCMT Opportunity")
    public void test_ValidateContactEmailPrivateCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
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

    @Test(dataProvider = "getValidationTestData", priority = 9, groups = { "Validation" })
    @Title("Validating Team Member Size Field for Public CMT Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Team Member Size fields for Public CMT Opportunity" })
    @Description("This test case is used for Validating Team Member Size for Public CMT Opportunity")
    public void test_ValidateTeamSizeOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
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

    @Test(groups = { "GUCCI" }, priority = 10, dataProvider = "getTestPublicCmtData")
    @Title("Creating User Side CMT Opportunity Submit And Finish")
    @Features("Volunteering")
    @Stories({ "User side CMT opportunity Submit And Finish" })
    @Description("This test case is used for creating User side CMT opportunity Submit And Finish")
    public void test_CreatePublicCMTOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn("rajeshp", "sadmin");
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String query1 = sharedPrivatCMT.getQueryToInactiveOppStatus();
        sharedPrivatCMT.executeUpdateScript(query1);
        String oppTitle1 = sharedPrivatCMT.getUniqueStringData("Opportunity1");
        sharedPrivatCMT.oppTitle(oppTitle1);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        sharedPrivatCMT.selectStartDate(sharedPrivatCMT.getCurrentDate(1));
        sharedPrivatCMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedPrivatCMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Thread.sleep(1000);
        sharedPrivatCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedPrivatCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedPrivatCMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpportunity("desc");
        sharedPrivatCMT.enterMaxapplicants("2");
        sharedPrivatCMT.contactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        overviewPage.clickOnPublicCMT();
        String oppTitle2 = sharedPrivatCMT.getUniqueStringData("Opportunity1");
        sharedPrivatCMT.oppTitle(oppTitle2);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        Thread.sleep(2000);
        sharedPrivatCMT.selectStartDate(sharedPrivatCMT.getCurrentDate(1));
        sharedPrivatCMT.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedPrivatCMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Thread.sleep(1000);
        sharedPrivatCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedPrivatCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedPrivatCMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedPrivatCMT.description_dropdown();
        Thread.sleep(1000);
        sharedPrivatCMT.describeOpportunity("desc");
        sharedPrivatCMT.enterMaxapplicants("2");
        sharedPrivatCMT.contactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        overviewPage.clickVolLink();
        sharedPrivatCMT.clickOnSearchOppLink();
        sharedPrivatCMT.openSeachOppWithPagination(oppTitle1);
        sharedPrivatCMT.clickOnApply();
        sharedPrivatCMT.selectOpenOppTermsCondition();
        sharedPrivatCMT.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"), data.get("Estimated_Work_Min"),
                data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"), data.get("C_Designation"));
        sharedPrivatCMT.selectPreferencesCheckBoxs();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
        overviewPage.clickVolLink();
        sharedPrivatCMT.clickOnSearchOppLink();
        sharedPrivatCMT.openSeachOppWithPagination(oppTitle2);
        sharedPrivatCMT.clickOnApply();
        System.out.print(query1);
        sharedPrivatCMT.executeUpdateScript(query1);
    }

    @Test(groups = { "HSBC" }, priority = 11, dataProvider = "getTestPublicCmtData")
    @Title("Create User Side CMT Opportunity for Late Attendees When Opportunity in in 6th stage")
    @Features("Volunteering")
    @Stories({ "Create User Side CMT Opportunity for Late Attendees When Opportunity in in 6th stage" })
    @Description("This test case is used for Creating User Side CMT Opportunity for Late Attendees When Opportunity in in 6th stage")
    public void test_CreatePublicCMTWithLateAttendees(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppTitle = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitle);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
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
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitle);
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(-1));
        Thread.sleep(1000);
        sharedPrivatCMT.selectApplyByDate(sharedPrivatCMT.getCurrentDate(-1));
        Thread.sleep(1000);
        adminTest.clickOnSaveButton();
        Thread.sleep(2000);
        adminTest.moveOppToStage3Admin();
        Thread.sleep(1000);
        adminTest.moveOppToStage4Admin();
        Thread.sleep(2000);
        adminTest.clickOnSaveButton();
        String url = sharedPrivatCMT.getOpportunityLink();
        adminTest.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        driver.get(url);
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
    }

    @Test(groups = { "HSBC" }, priority = 12, dataProvider = "getTestPublicCmtData")
    @Title("Create User Side CMT Opportunity for Late Attendees When Opportunity is Cancelled")
    @Features("Volunteering")
    @Stories({ "Create User Side CMT Opportunity for Late Attendees When Opportunity is Cancelled" })
    @Description("This test case is used for Creating  User Side CMT Opportunity for Late Attendees When Opportunity is Cancelled")
    public void test_CreatePublicCMTWithLateAttendeesUsingCancelledOpp(@Parameter Map<String, String> data)
            throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppTitle = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitle);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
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
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitle);
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(-1));
        Thread.sleep(1000);
        sharedPrivatCMT.selectApplyByDate(sharedPrivatCMT.getCurrentDate(-1));
        Thread.sleep(1000);
        adminTest.clickOnSaveButton();
        Thread.sleep(2000);
        adminTest.moveOppToStage3Admin();
        Thread.sleep(1000);
        adminTest.moveOppToStage4Admin();
        Thread.sleep(2000);
        adminTest.clickOnSaveButton();
        sharedPrivatCMT.cancelOpportunity();
        Thread.sleep(1000);
        String url = sharedPrivatCMT.getOpportunityLink();
        adminTest.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        driver.get(url);
        sharedPrivatCMT.verifyErrorsPresentOnPage("Opportunity no longer exists.");
    }

    @Test(groups = { "HSBC" }, priority = 12, dataProvider = "getTestPublicCmtData")
    @Title("Create User Side CMT Opportunity for Late Attendees When Opportunity is Full")
    @Features("Volunteering")
    @Stories({ "Create User Side CMT Opportunity for Late Attendees When Opportunity is Full" })
    @Description("This test case is used for Creating  User Side CMT Opportunity for Late Attendees When Opportunity is Full")
    public void test_CreatePublicCMTWithLateAttendeesWhenOppFull(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedPrivatCMT = overviewPage.clickOnPublicCMT();
        String oppTitle = sharedPrivatCMT.getUniqueStringData(data.get("Opp_Title"));
        sharedPrivatCMT.oppTitle(oppTitle);
        sharedPrivatCMT.enterCharityName(data.get("Charity_Name"));
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(1));
        sharedPrivatCMT.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedPrivatCMT.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedPrivatCMT.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedPrivatCMT.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedPrivatCMT.description_dropdown();
        sharedPrivatCMT.describeOpenOpportunity(data.get("Description"));
        sharedPrivatCMT.entermaxApplicntForOppAdd("3");
        sharedPrivatCMT.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedPrivatCMT.volCodingTags();
        sharedPrivatCMT.isTrainingProvoided("Training Detail");
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickNext();
        Thread.sleep(2000);
        sharedPrivatCMT.clickSubmitAndFinish();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitle);
        sharedPrivatCMT.enterStartDts(sharedPrivatCMT.getCurrentDate(-1));
        Thread.sleep(1000);
        sharedPrivatCMT.selectApplyByDate(sharedPrivatCMT.getCurrentDate(-1));
        Thread.sleep(1000);
        adminTest.clickOnSaveButton();
        Thread.sleep(2000);
        adminTest.moveOppToStage3Admin();
        Thread.sleep(1000);
        adminTest.moveOppToStage4Admin();
        Thread.sleep(2000);
        adminTest.clickOnSaveButton();
        Thread.sleep(1000);
        String url = sharedPrivatCMT.getOpportunityLink();
        adminTest.signOut();
        new Login(driver).doLogIn("truptig", "sadmin");
        driver.get(url);
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("maheshm", "sadmin");
        driver.get(url);
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("rajeshp", "sadmin");
        driver.get(url);
        sharedPrivatCMT.clickOnTermsAndCondition();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.clickContinue();
        sharedPrivatCMT.checkAppRiskAssesmentForm();
        sharedPrivatCMT.clickonContinueBtn();
        sharedPrivatCMT.doConfirmOpen();
        sharedPrivatCMT.validateOppCreation();
        sharedPrivatCMT.signOut();
        new Login(driver).doLogIn("mayureshg", "sadmin");
        driver.get(url);
        sharedPrivatCMT.verifyErrorsPresentOnPage("This opportunity is full.");
    }

    @DataProvider(name = "getTestPublicCmtData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "OpenIndividual.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}
