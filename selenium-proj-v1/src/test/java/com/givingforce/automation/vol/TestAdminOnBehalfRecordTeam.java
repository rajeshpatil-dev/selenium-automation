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
import com.givingforce.automation.pages.vol.ContentRecordOpportunity;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminOnBehalfRecordTeam extends BaseTest {

    /*
     * Modification History: Date of change:25-June-18 Usage: This method is
     * used for creating admin onbehalf Record Team Opportunity in volunteering
     * module Modified By:Ashwini Ghuge
     */
    @Test(dataProvider = "getTestRecordedIndData", priority = 1, groups = { "Bigco", "Sanity" })
    @Title("Admin Onbehalf Record Team")
    @Features("Volunteering")
    @Stories({ "Admin Onbehalf Record Team" })
    @Description("This test case is used for Admin Onbehalf Record Team")
    public void test_AdminRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Logger logger = Logger.getLogger(TestAdminOnBehalfRecordTeam.class);
        logger.info("In opportunity creation method: Record type of Team Opportunity");
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination(data.get("User"), data.get("Type"));
        adminPage.clickLogVolLink();
        adminPage.clickOnTeamRecord();
        adminPage.enterCharityName(data.get("Charity_Name"));
        adminPage.selectActualStartDate(adminPage.getCurrentDate(-2));
        adminPage.selectActualEndDate(adminPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitle = adminPage.getUniqueStringData(data.get("Opp_Title"));
        adminPage.oppTitle(oppTitle);
        adminPage.describeOpportunity(data.get("Description"));
        adminPage.setVirtualVol();
        adminPage.volCodingTags();
        adminPage.executeFileToGetCss(adminPage.getCurrentPageUrl(), "D:\\Appium\\createrecordTeamFromAdmin.json");
        adminPage.clickOnCntBtn();
        adminPage.addTeamMembers(data.get("Team_Member"));
        adminPage.termsAndCont();
        adminPage.clickOnContinue();
        adminPage.checkAppRiskAssesmentForm();
        adminPage.clickOnContinueButton(8);
        adminPage.setFeedbackHourForTeam();
        adminPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storySummary"), data.get("storyDesc"));
        recordPage.photoWallForfeedBackPage("D:\\1.png");
        adminPage.clickOnCntBtn();
        adminPage.doConfirm();
        adminPage.validateOppCreation();
    }

    @Test(dataProvider = "getTestRecordedIndData", priority = 2, groups = { "Bigco", "Sanity" })
    @Title("Admin Onbehalf Record Team Edit Feedback")
    @Features("Volunteering")
    @Stories({ "Admin Onbehalf Record Team Edit Feedback" })
    @Description("This test case is used for creating Record Team opp from Admin Onbehalf and Edit Feedback from user side")
    public void test_FeedbackRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Logger logger = Logger.getLogger(TestAdminOnBehalfRecordTeam.class);
        logger.info("In Edit feedback opporutnity test case");
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination(data.get("User"), data.get("Type"));
        adminPage.clickLogVolLink();
        adminPage.clickOnTeamRecord();
        adminPage.enterCharityName(data.get("Charity_Name"));
        adminPage.selectActualStartDate(adminPage.getCurrentDate(-3));
        adminPage.selectActualEndDate(adminPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitle = adminPage.getUniqueStringData(data.get("Opp_Title"));
        adminPage.oppTitle(oppTitle);
        adminPage.describeOpportunity(data.get("Description"));
        adminPage.setVirtualVol();
        adminPage.volCodingTags();
        adminPage.clickOnCntBtn();
        adminPage.addTeamMembers(data.get("Team_Member"));
        adminPage.termsAndCont();
        adminPage.clickOnContinue();
        adminPage.checkAppRiskAssesmentForm();
        adminPage.clickOnContinueButton(8);
        adminPage.setFeedbackHourForTeam();
        adminPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storySummary"), data.get("storyDesc"));
        recordPage.photoWallForfeedBackPage("D:\\1.png");
        adminPage.executeFileToGetCss(adminPage.getCurrentPageUrl(), "D:\\Appium\\feedbackrecordTeamFromAdmin.json");
        adminPage.clickOnCntBtn();
        adminPage.doConfirm();
        adminPage.validateOppCreation();
        adminPage.signOut();
        new Login(driver).doLogIn(data.get("User"), data.get("adminPass"));
        ContentRecordOpportunity recordTeamPage = new ContentRecordOpportunity(driver);
        recordTeamPage.clickOnVol();
        recordTeamPage.clickOnYourVol();
        adminPage.clickOnApplicationLink(oppTitle);
        recordTeamPage.selectActualStartDate(recordTeamPage.getCurrentDate(-2));
        recordTeamPage.selectActualEndDates(recordTeamPage.getCurrentDate(-1));
        recordTeamPage.setTeamFeedback();
        adminPage.feedBackWorkHours("1");
        recordPage.storyWallOnRecordFeedBackPage(data.get("storyTitle"), data.get("storySummary"), "desc");
        recordPage.photoWallForRecordPage("D:\\1.png");
        Thread.sleep(1000);
        adminPage.clickOnCntBtn();
        recordTeamPage.clickOnConfirm();
        recordTeamPage.validateOppCreation();
        logger.info("Completed with Edit feedback opporutnity test case");
    }

    @Test(dataProvider = "getTestRecordedTeamValidationData", priority = 3, groups = { "Record", "Validation" })
    @Title("Validating blank fields for Opportunity details tab in Record Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validation for Record Team Opportunity" })
    public void test_ValidateBlankFieldsRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        System.out.println("In validating blank fields method: Record type of Team Opportunity");
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination("anchup", "Staff number");
        adminPage.clickLogVolLink();
        adminPage.clickOnTeamRecord();
        adminPage.clickOnCntBtn();
        Thread.sleep(5000);
        recordPage.validateRecordPageCharityName(data.get("Charity_Assert_Msg"));
        recordPage.validateRecordPageActualDate(data.get("ActualDate_Assert_Msg"));
        recordPage.validateRecordPageOppTitle(data.get("OppTitle_Assert_Msg"));
        recordPage.validateRecordPageOppLocation(data.get("OppLocation_Assert_Msg"));
        recordPage.validateRecordPageCodingTheme(data.get("OppTheme_Assert_Msg"));
        recordPage.validateRecordPageCodingProgramme(data.get("OppProgramme_Assert_Msg"));
        System.out.println("Validation on mandatory blank fields in Record type of Team Opportunity Successful");
    }

    @Test(dataProvider = "getTestRecordedTeamValidationData", priority = 4, groups = { "Record", "Validation" })
    @Title("Validating Record Team Opportunity without adding team member")
    @Features("Volunteering")
    @Stories({ "Validation for Record Team Opportunity" })
    public void test_ValidateWithoutAddingTeamMemberRecordedTeamOpp(@Parameter Map<String, String> data)
            throws Exception {
        AdminVolTest adminPage = new AdminVolTest(driver);
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        Overview overviewPage = new Overview(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination("anchup", "Staff number");
        adminPage.clickLogVolLink();
        adminPage.clickOnTeamRecord();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-2));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        adminPage.describeOpportunity("description");
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        adminPage.clickOnCntBtn();
        adminPage.clickOnCntBtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.validateErrorOnPage(data.get("NoTeamMember_Assert_Msg"));
    }

    @Test(dataProvider = "getTestRecordedTeamValidationData", priority = 5, groups = { "Record", "Validation" })
    @Title("Validating Record Team Opportunity with blank Log Hours")
    @Features("Volunteering")
    @Stories({ "Validation for Record Team Opportunity" })
    public void test_ValidateWithBlankFeedbackRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination("anchup", "Staff number");
        adminPage.clickLogVolLink();
        adminPage.clickOnTeamRecord();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        adminPage.describeOpportunity("description");
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        adminPage.clickOnCntBtn();
        recordPage.clickRecordAddTeamMember(data.get("Team_Member"));
        adminPage.clickOnCntBtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickOnContinueButton(2);
        recordPage.clickOnContinueButton(3);
        recordPage.validateErrorOnPage(data.get("NoLogHourForTeam_Assert_Msg"));
    }

    @DataProvider(name = "getTestRecordedTeamValidationData")
    public Object[][] getValidationTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "Recorded_Team_Validation.xlsx");
    }

    @DataProvider(name = "getTestRecordedIndData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideRecordTestData.xlsx");
    }
}
