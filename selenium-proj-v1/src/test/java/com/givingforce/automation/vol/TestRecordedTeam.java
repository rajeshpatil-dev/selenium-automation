package com.givingforce.automation.vol;

import java.io.IOException;
import java.text.ParseException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.ContentRecordOpportunity;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.pages.vol.SharedOpportunity;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestRecordedTeam extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestRecordedTeam.class);

    /*
     * Modification History : Date of change : 14-Feb-18 Usage : This method is
     * used for Creating Record Team Opportunity in volunteering module changed
     * function : change description : Added group names Modified By : Himanshu
     * Kulkarni
     */
    @Test(dataProvider = "getTestRecordedTeamData", priority = 1, groups = { "Bigco", "BritishGas", "Barclays",
            "HSBC" })
    @Title("Creating Record Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Creating Record Team Opportunity" })
    public void test_RecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordTeamPage = overviewPage.clickOnTeamLink();
        recordTeamPage.enterLineManagerDetails("a@gmail.com");
        recordTeamPage.clickOnTermsAndCondition();
        recordTeamPage.enterUserVolRecordCharity(data.get("Charity_Name"));
        recordTeamPage.enterUserVolRecordoppTitle(data.get("Opp_Title"));
        recordTeamPage.selectActualStartDate(recordTeamPage.getCurrentDate(-3));
        recordTeamPage.selectActualEndDates(recordTeamPage.getCurrentDate(-1));
        recordTeamPage.clickOnProgramRuleRadioBtn();
        recordTeamPage.setUserVolRecordDescription(data.get("Description"));
        recordTeamPage.enterApplicationObjective(data.get("Description"));
        recordTeamPage.setVirtualVol();
        recordTeamPage.selectUserVolRecordSkillsTraining();
        recordTeamPage.volCodingTags();
        recordTeamPage.enterUserVolRecordContactDetails("Kapil", "35647468", "Kapil@gmail.com");
        recordTeamPage.AccessablityTesting(driver, "createRecordTeamOpp", recordTeamPage.getCurrentPageUrl());
        recordTeamPage.executeFileToGetCss(recordTeamPage.getCurrentPageUrl(), "D:\\Appium\\createrecordTeamOpp.json");
        recordTeamPage.recordContinuebtn();
        recordTeamPage.clickRecordAddTeamMember(data.get("Team_Member"));
        recordTeamPage.recordContinuebtn();
        recordTeamPage.checkAppRiskAssesmentForm();
        recordTeamPage.setTeamFeedback();
        recordTeamPage.feedBackWorkHours("1");
        recordTeamPage.storyWallOnRecordPage("title", "story", "desc");
        recordTeamPage.photoWallForRecordPage("D:\\1.png");
        recordTeamPage.enterYourStory("Story");
        recordTeamPage.executeFileToGetCss(recordTeamPage.getCurrentPageUrl(),
                "D:\\Appium\\providefeedbackecordTeamOpp.json");
        recordTeamPage.clickRecordContinue3Page();
        recordTeamPage.AccessablityTesting(driver, "createRecordTeamOppFeedback", recordTeamPage.getCurrentPageUrl());
        recordTeamPage.doConfirm();
        recordTeamPage.validateOppCreation();
    }

    @Test(dataProvider = "getTestRecordedTeamData", priority = 2, groups = { "Bigco", "BritishGas", "Barclays" })
    @Title("Edit Record Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Edit Record Team Opportunity" })
    public void test_RecordEditTeamOpp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In opportunity creation method: Record type of Team Opportunity");
        SharedOpportunity openPage = new SharedOpportunity(driver);
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordTeamPage = overviewPage.clickOnTeamLink();
        recordTeamPage.enterLineManagerDetails("a@gmail.com");
        recordTeamPage.clickOnTermsAndCondition();
        recordTeamPage.enterUserVolRecordCharity(data.get("Charity_Name"));
        String oppTitlewithTimestamp = recordTeamPage.getUniqueStringData(data.get("Opp_Title"));
        recordTeamPage.enterUserVolRecordoppTitle(oppTitlewithTimestamp);
        recordTeamPage.selectActualStartDate(recordTeamPage.getCurrentDate(-3));
        recordTeamPage.selectActualEndDates(recordTeamPage.getCurrentDate(-1));
        recordTeamPage.clickOnProgramRuleRadioBtn();
        recordTeamPage.setUserVolRecordDescription(data.get("Description"));
        recordTeamPage.enterApplicationObjective(data.get("Description"));
        recordTeamPage.setVirtualVol();
        recordTeamPage.selectUserVolRecordSkillsTraining();
        recordTeamPage.volCodingTags();
        recordTeamPage.enterUserVolRecordContactDetails("Kapil", "35647468", "Kapil@gmail.com");
        recordTeamPage.AccessablityTesting(driver, "createRecordTeamOpp", recordTeamPage.getCurrentPageUrl());
        recordTeamPage.recordContinuebtn();
        recordTeamPage.clickRecordAddTeamMember(data.get("Team_Member"));
        recordTeamPage.recordContinuebtn();
        recordTeamPage.checkAppRiskAssesmentForm();
        recordTeamPage.setTeamFeedback();
        recordTeamPage.feedBackWorkHours("1");
        recordTeamPage.storyWallOnRecordPage("title", "story", "desc");
        recordTeamPage.photoWallForRecordPage("D:\\1.png");
        recordTeamPage.enterYourStory("Story");
        recordTeamPage.clickRecordContinue3Page();
        recordTeamPage.AccessablityTesting(driver, "createRecordTeamOppFeedback", recordTeamPage.getCurrentPageUrl());
        recordTeamPage.doConfirm();
        recordTeamPage.validateOppCreation();
        recordTeamPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        recordTeamPage.clickOnVol();
        recordTeamPage.clickOnYourVol();
        openPage.openSeachOppWithPagination(oppTitlewithTimestamp);
        recordTeamPage.selectActualStartDate(recordTeamPage.getCurrentDate(-2));
        recordTeamPage.selectActualEndDates(recordTeamPage.getCurrentDate(-1));
        recordTeamPage.setTeamFeedback();
        recordTeamPage.feedBackWorkHours("1");
        recordTeamPage.storyWallOnRecordFeedBackPage("title", "story", "desc");
        recordTeamPage.photoWallForfeedBackPage("D:\\1.png");
        recordTeamPage.recordContinuebtn();
        recordTeamPage.clickOnConfirm();
        recordTeamPage.validateOppCreation();
    }

    @Test(dataProvider = "getTestRecordedTeamValidationData", priority = 3, groups = { "Record", "Validation" })
    @Title("Validating blank fields for Opportunity details tab in Record Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validation for Record Team Opportunity" })
    public void test_ValidateBlankFieldsRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        System.out.println("In validating blank fields method: Record type of Team Opportunity");
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnTeamLink();
        Thread.sleep(3000);
        recordPage.recordContinuebtn();
        Thread.sleep(5000);
        recordPage.validateRecordPageCharityName(data.get("Charity_Assert_Msg"));
        recordPage.validateRecordPageActualDate(data.get("ActualDate_Assert_Msg"));
        recordPage.validateRecordPageOppTitle(data.get("OppTitle_Assert_Msg"));
        recordPage.validateRecordPageOppLocation(data.get("OppLocation_Assert_Msg"));
        recordPage.validateRecordPageCodingTheme(data.get("OppTheme_Assert_Msg"));
        recordPage.validateRecordPageCodingProgramme(data.get("OppProgramme_Assert_Msg"));
        System.out.println("Validation on mandatory blank fields in Record type of Individual Opportunity Successful");
    }

    @Test(dataProvider = "getTestRecordedTeamValidationData", priority = 4, groups = { "Record", "Validation" })
    @Title("Validating Record Team Opportunity without adding team member")
    @Features("Volunteering")
    @Stories({ "Validation for Record Team Opportunity" })
    public void test_ValidateWithoutAddingTeamMemberRecordedTeamOpp(@Parameter Map<String, String> data)
            throws ParseException, InterruptedException {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnTeamLink();
        recordPage.enterLineManagerDetails("a@gmail.com");
        recordPage.clickOnTermsAndCondition();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.enterApplicationObjective(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        recordPage.recordContinuebtn();
        recordPage.recordContinuebtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.validateErrorOnPage(data.get("NoTeamMember_Assert_Msg"));
    }

    @Test(dataProvider = "getTestRecordedTeamValidationData", priority = 5, groups = { "Record", "Validation" })
    @Title("Validating Record Team Opportunity with blank Log Hours")
    @Features("Volunteering")
    @Stories({ "Validation for Record Team Opportunity" })
    public void test_ValidateWithBlankFeedbackRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnTeamLink();
        recordPage.enterLineManagerDetails("a@gmail.com");
        recordPage.clickOnTermsAndCondition();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.enterApplicationObjective(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        recordPage.recordContinuebtn();
        recordPage.clickRecordAddTeamMember(data.get("Team_Member"));
        recordPage.clickRecContinue();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickOnContinueButton(2);
        Thread.sleep(500);
        recordPage.clickOnContinueButton(3);
        recordPage.validateErrorOnPage(data.get("NoLogHourForTeam_Assert_Msg"));
    }

    /*
     * Modification History : Date of change : 14-Feb-18 Usage : This method is
     * for Creating Record Team Opportunity in volunteering module changed for
     * Inline MF. function : Inline MF : Added group names Modified By : Rajesh
     * Patil
     */

    /*
     * Prerequisite: A Time based MF rule with ratio required
     */

    @Test(dataProvider = "getTestRecordedTeamData", priority = 5, groups = { "YBS", "InLineMF", "Sanity" })
    @Title("Creating Record Team Opportunity with Inline MF")
    @Features("Volunteering")
    @Stories({ "Creating Record Team Opportunity with Inline MF" })
    public void test_InLineMFRecordedTeamOpp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In opportunity creation method: Record type of Team Opportunity");
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordTeamPage = overviewPage.clickOnTeamLink();
        recordTeamPage.enterLineManagerDetails("a@gmail.com");
        recordTeamPage.clickOnTermsAndCondition();
        recordTeamPage.enterUserVolRecordCharity(data.get("Charity_Name"));
        recordTeamPage.enterUserVolRecordoppTitle(data.get("Opp_Title"));
        recordTeamPage.selectActualStartDate(recordTeamPage.getCurrentDate(-3));
        recordTeamPage.selectActualEndDates(recordTeamPage.getCurrentDate(-1));
        recordTeamPage.clickOnProgramRuleRadioBtn();
        recordTeamPage.setUserVolRecordDescription(data.get("Description"));
        recordTeamPage.enterApplicationObjective(data.get("Description"));
        recordTeamPage.setVirtualVol();
        recordTeamPage.selectUserVolRecordSkillsTraining();
        recordTeamPage.volCodingTags();
        recordTeamPage.enterUserVolRecordContactDetails("Kapil", "35647468", "Kapil@gmail.com");
        recordTeamPage.recordContinuebtn();
        LOGGER.info("Team Member is " + data.get("Team_Member"));
        recordTeamPage.clickRecordAddTeamMember(data.get("Team_Member"));
        recordTeamPage.recordContinuebtn();
        recordTeamPage.checkAppRiskAssesmentForm();
        recordTeamPage.clickOnContinueButton(2);
        recordTeamPage.setTeamFeedback();
        recordTeamPage.feedBackWorkHours("1");
        recordTeamPage.enterYourStory("Story");
        recordTeamPage.clickRecordContinue3Page();
        recordTeamPage.doConfirm();
        recordTeamPage.validateOppCreation();
        recordTeamPage.clickApplyForMatch();
        recordTeamPage.requestForMatch();
    }

    // @Test(priority = 3, groups = { "Record", "Validation" }, dataProvider =
    // "getTestRecordedTeamData")
    @Title("Validating Line Manager Email Address for Record Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Line Manager Email Address Record Team Opportunity" })
    public void test_ValidateLineManagerEmailRecordedTeamOpp(@Parameter Map<String, String> data)
            throws ParseException, InterruptedException {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnTeamLink();
        recordPage.validateRecordPageLineManagerEmail(" ", "Please enter your line managers email.");
        recordPage.validateRecordPageLineManagerEmail("dassa", "Please enter your line managers email.");
    }

    @DataProvider(name = "getTestRecordedTeamData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "Recorded_Team.xlsx");
    }

    @DataProvider(name = "getTestRecordedTeamValidationData")
    public Object[][] getValidationTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "Recorded_Team_Validation.xlsx");
    }

}