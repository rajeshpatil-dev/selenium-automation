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

public class TestAdminOnBehalfRecordInd extends BaseTest {

    /*
     * Modification History : Date of change : 25-June-18 Usage : This method is
     * used for creating record Ind opportunity from admin on behalf Modified By
     * : Ashwini Ghuge
     */
    Logger logger = Logger.getLogger(TestAdminOnBehalfRecordInd.class);

    @Test(groups = { "Bigco", "Sanity", "GUCCI" }, priority = 1, dataProvider = "getTestRecordedIndData")
    @Features("Volunteering")
    @Title("Admin Onbehalf Record Individual")
    @Stories({ "Admin Onbehalf Record Individual" })
    @Description("This test case is used for creating Admin side record individual opportunity")
    public void test_createadminRecordIND(@Parameter Map<String, String> data) throws Exception {
        logger.info("In opportunity creation method: Admin OnBehalf record Individual");
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination(data.get("User"), data.get("Type"));
        adminPage.clickLogVolLink();
        adminPage.clickOnIndRecord();
        adminPage.enterCharityName(data.get("Charity_Name"));
        adminPage.selectActualStartDate(adminPage.getCurrentDate(-3));
        adminPage.selectActualEndDate(adminPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitle = adminPage.getUniqueStringData(data.get("Opp_Title"));
        adminPage.oppTitle(oppTitle);
        adminPage.describeOpportunity(data.get("Description"));
        adminPage.setVirtualVol();
        adminPage.volCodingTags();
        recordPage.clickRecContinue();
        adminPage.termsAndCont();
        adminPage.executeFileToGetCss(adminPage.getCurrentPageUrl(), "D:\\Appium\\createRecordFromAdmin.json");
        adminPage.clickOnContinue();
        adminPage.checkAppRiskAssesmentForm();
        adminPage.clickOnContinueButton(8);
        adminPage.setFeedbackHours();
        adminPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storySummary"), data.get("storyDesc"));
        recordPage.photoWallForRecordPage("D:\\1.png");
        adminPage.clickOnrecordCnt();
        adminPage.doConfirm();
        adminPage.validateOppCreation();
    }

    @Test(groups = { "Bigco", "Sanity", "GUCCI" }, priority = 2, dataProvider = "getTestRecordedIndData")
    @Features("Volunteering")
    @Title("Admin Onbehalf Record Individual Update FeedBack")
    @Stories({ "Admin Onbehalf Record Individual Update FeedBack" })
    @Description("This test case is used for creating Admin side record individual opportunity and update feedback")
    public void test_UpdateadminRecordIND(@Parameter Map<String, String> data) throws Exception {
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination(data.get("User"), data.get("Type"));
        adminPage.clickLogVolLink();
        adminPage.clickOnIndRecord();
        adminPage.enterCharityName(data.get("Charity_Name"));
        adminPage.selectActualStartDate(adminPage.getCurrentDate(-3));
        adminPage.selectActualEndDate(adminPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitle = adminPage.getUniqueStringData(data.get("Opp_Title"));
        adminPage.oppTitle(oppTitle);
        adminPage.describeOpportunity(data.get("Description"));
        adminPage.setVirtualVol();
        adminPage.volCodingTags();
        recordPage.clickRecContinue();
        adminPage.termsAndCont();
        adminPage.clickOnContinue();
        adminPage.checkAppRiskAssesmentForm();
        adminPage.clickOnContinueButton(8);
        adminPage.setFeedbackHours();
        adminPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storySummary"), data.get("storyDesc"));
        recordPage.photoWallForRecordPage("D:\\1.png");
        adminPage.clickOnrecordCnt();
        adminPage.doConfirm();
        adminPage.validateOppCreation();
        adminPage.signOut();
        new Login(driver).doLogIn(data.get("User"), data.get("adminPass"));
        adminPage.clickOnVol();
        adminPage.clickOnYourVol();
        adminPage.clickOnApplicationLink(oppTitle);
        adminPage.selectActualstartDate(adminPage.getCurrentDate(-2));
        adminPage.selectActualEndDate(adminPage.getCurrentDate(-1));
        recordPage.setFeedback(data.get("Estimated_Work_Hrs"), data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Hrs"), data.get("Estimated_Work_Hrs"));
        adminPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.storyWallOnRecordFeedBackPage(data.get("storyTitle"), data.get("storySummary"), "desc");
        recordPage.photoWallForfeedBackPage("D:\\1.png");
        adminPage.executeFileToGetCss(adminPage.getCurrentPageUrl(), "D:\\Appium\\feedbackFromAdmin.json");
        recordPage.clickRecContinue();
        adminPage.clickOnContinueButton(13);
        adminPage.validateOppCreation();
    }

    @Test(groups = { "Validation" }, priority = 3, dataProvider = "getTestRecordedIndData")
    @Features("Volunteering")
    @Title("Validating all blank fields for Admin on Behalf Record Individual Opportunity")
    @Stories({ "Validating all blank fields for Admin on Behalf Record Individual Opportunity" })
    @Description("This test case is used for Validating all blank fields for Admin on Behalf Record Individual Opportunity")
    public void test_ValidateAdminRecordInd(@Parameter Map<String, String> data) throws Exception {
        Logger logger = Logger.getLogger(TestAdminOnBehalfRecordInd.class);
        logger.info("In opportunity Validation of blank fields method");
        AdminVolTest adminPage = new AdminVolTest(driver);
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        Overview overviewPage = new Overview(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination("anchup", "Staff number");
        adminPage.clickLogVolLink();
        adminPage.clickOnIndRecord();
        recordPage.clickRecContinue();
        recordPage.validateRecordPageCharityName("Please enter an organisation");
        recordPage.validateRecordPageActualDate("Please tell us the date you actually started on");
        recordPage.validateRecordPageOppTitle("Please provide a title for the volunteering opportunity");
        recordPage.validateRecordPageOppLocation("Please enter the opportunity type");
        recordPage.validateRecordPageCodingTheme("Please select a minimum of 1  option(s)");
        recordPage.validateRecordPageCodingProgramme("Please select a minimum of 1  option(s)");
        logger.info("Validation on mandatory blank fields in Record type of Individual Opportunity Successful");
    }

    @Test(dataProvider = "getTestRecordedIndData", priority = 4, groups = { "Record", "Validation" })
    @Title("Validating blank feedback fields for Admin on Behalf Record Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating blank feedback fields for Admin on Behalf Record Individual Opportunity" })
    public void test_ValidateWithBlankFeedbackRecordedIndOpp(@Parameter Map<String, String> data) throws Exception {
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        Logger logger = Logger.getLogger(TestAdminOnBehalfRecordInd.class);
        logger.info("In opportunity Validation of blank fields method");
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination("anchup", "Staff number");
        adminPage.clickLogVolLink();
        adminPage.clickOnIndRecord();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        adminPage.clickOnProgramRuleRadioBtn();
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.selectSkillsTraining();
        adminPage.volCodingTags();
        recordPage.clickRecContinue();
        recordPage.clickRecContinue();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickRecLogHoursContinue();
        recordPage.checkNotyMessage("Please provide hours or minutes, or select 'Did not attend'");
    }

    @DataProvider(name = "getTestRecordedIndData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideRecordTestData.xlsx");
    }
}
