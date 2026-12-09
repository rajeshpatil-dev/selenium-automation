
package com.givingforce.automation.mf;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.mf.AdminLimit;
import com.givingforce.automation.pages.mf.AdminRule;
import com.givingforce.automation.pages.mf.AdminSideMfApp;
import com.givingforce.automation.pages.mf.MfOverview;
import com.givingforce.automation.pages.mf.UserSideMfApp;
import com.givingforce.automation.pages.vol.AdminVolTest;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminMfApp extends BaseTest {
    Logger LOGGER = Logger.getLogger(TestAdminMfApp.class);

    @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 1, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for creating matching application from Admin  side" })
    @Title("Create MF Application From Admin Side")
    @Description("This Test Case is for creating matching application from Admin side")
    public void test_CreateMFApplicationFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        MfOverview page = new MfOverview(driver);
        MailClient mail = new MailClient();
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        AdminSideMfApp adminPage = overviewPage.clickOnCreateNewLink();
        UserSideMfApp applicationPage = new UserSideMfApp(driver);
        adminPage.applyOnBehalfFunction(data.get("user1"));
        applicationPage.enterCharityName(data.get("charityName"));
        applicationPage.enterEventName(data.get("eventName"));
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.executeFileToGetCss(applicationPage.getCurrentPageUrl(),
                "D:\\Appium\\createAdminsidemfApp.json");
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.executeFileToGetCss(applicationPage.getCurrentPageUrl(),
                "D:\\Appium\\createAdminsidemfApp1.json");
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnContinueButton(19);
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueButton(20);
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        mail.validateEMailLog("something@givingforce.com" + ":MF-32");
    }

    /*
     * Modification History : Ticket: AU-257 Date of change : 12 Dec 18 Usage :
     * This method is used for searching and editing program rule from
     * admin-side in MF module Modified By :Himanshu Kulkarni
     */
    @Test(groups = { "Bigco", "MF", "Admin", "Barclays", "ELC", "YBS" }, priority = 1, dataProvider = "getMFRuleData")
    @Features("Matched Fundraising")
    @Stories({ "Create MF Program rule" })
    @Title("Admin side edit MF Program rule")
    @Description("This test case is used for editing Admin side MF Program rule")
    public void test_editMFRule(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.clickOnMFAddProgram();
        AdminVolTest adminpage = new AdminVolTest(driver);
        String ruleName = adminpage.getUniqueStringData(data.get("Rule_Name"));
        adminpage.enterRuleName(ruleName);
        adminpage.enterRuleDesc(data.get("Rule_Description"));
        AdminRule rulespage = new AdminRule(driver);
        rulespage.selectRuleType(data.get("Rule_Type"), data.get("min_Amount"), data.get("max_Amount"),
                data.get("min_Time"), data.get("max_Time"));
        adminpage.clickOnRuleStatus();
        rulespage.clickOnContinueButton(16);
        adminpage.verifySuccessmsg(data.get("Success_Msg"));
        adminpage.searchProgramRule(ruleName);
        adminpage.enterRuleDesc(data.get("Rule_Description"));
        adminpage.verifySuccessmsg(data.get("Update_Success_Msg"));
    }

    @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 2, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for editing matching application from Admin side" })
    @Title("Edit MF Application From Admin Side")
    @Description("This Test Case is for editing matching application from Admin side")
    public void test_EditMFApplication(@Parameter Map<String, String> data) throws Exception {
        MfOverview page = new MfOverview(driver);
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        AdminSideMfApp adminPage = overviewPage.clickOnCreateNewLink();
        UserSideMfApp applicationPage = new UserSideMfApp(driver);
        adminPage.applyOnBehalfFunction(data.get("user1"));
        applicationPage.enterCharityName(data.get("charityName"));
        String EventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(EventName);
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnContinueButton(19);
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueButton(20);
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        adminPage.clickOnApplicationLink();
        adminPage.searchApplication(EventName);
        adminPage.clickOnApplication(EventName);
        applicationPage.executeFileToGetCss(applicationPage.getCurrentPageUrl(),
                "D:\\Appium\\editAdminsidemfApp1.json");
        adminPage.executeDbScriptToApproveCharity(data.get("matchingCron"));
        adminPage.executeCron(data.get("mfCronId"));
        Thread.sleep(1000);
        adminPage.verifyStageNo(data.get("stage2"));
        adminPage.clickOnChangeCharity();
        applicationPage.enterCharityName(data.get("charityName3"));
        adminPage.saveCharityLink();
        adminPage.checkNotyMessage(data.get("charityUpdateMsg"));
        Thread.sleep(300);
        adminPage.clickOnChangeEvent(EventName);
        applicationPage.SelectDate(data.get("eventDate"), applicationPage.getCurrentDate(5));
        adminPage.saveEventLink();
        adminPage.checkNotyMessage(data.get("eventUpdateMsg"));
    }

    @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 3, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for Application Filter matching application from Admin side" })
    @Title(" Application Filter For  MF Application From Admin Side")
    @Description("This Test Case is for Application Filter matching application from Admin side")
    public void test_ApplicationFilterFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName2"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        Thread.sleep(500);
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        String refNo = applicationPage.getApplicationRefNo();
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminSideMfApp adminPage = overviewPage.openApplicationPage();
        adminPage.stagesDropDown(data.get("stageNo"), eventName);
        adminPage.searchWithinFilter(refNo, data.get("searchWith"), data.get("charityName2"), eventName,
                data.get("TeamMember1"));

    }

    @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 4, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for change charity from Admin side" })
    @Title("Change Charity From Admin Side  For MF Application")
    @Description("This Test Case is for Change charity from admin side")

    public void test_ChangeCharityFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminSideMfApp adminPage = overviewPage.openApplicationPage();
        adminPage.clickOnApplicationLink();
        adminPage.searchApplication(eventName);
        adminPage.clickOnApplication(eventName);
        adminPage.clickOnChangeCharity();
        applicationPage.enterCharityName(data.get("charityName3"));
        adminPage.saveCharityLink();
        adminPage.checkNotyMessage(data.get("charityUpdateMsg"));
    }

    // @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 5, dataProvider
    // = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for Application Workflow for mf application Admin side With Money Based Rule" })
    @Title("Application Workflow For Mf Application Admin Side With Money Based Rule")
    @Description("This Test Case is for Application Workflow for mf application Admin side With Money Based Rule")
    public void test_mfApplicationWorkFlow(@Parameter Map<String, String> data) throws Exception {
        MfOverview page = new MfOverview(driver);
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        AdminRule rulePage = overviewPage.openRulePage();
        rulePage.clickOnAddRuleBtn();
        AdminVolTest adminPage = new AdminVolTest(driver);
        String ruleName = adminPage.getUniqueStringData(data.get("ruleName"));
        adminPage.enterRuleName(ruleName);
        adminPage.enterRuleDesc(data.get("ruleDesc"));
        rulePage.clickOnRuleType(data.get("ruleType"));
        rulePage.enterHowMuchAmtMatch(data.get("amountType"), data.get("minAmount"), data.get("maxAmount"));
        adminPage.selectQuestionaire();
        rulePage.clickOnParticipantChkBx(data.get("isparticipantAllowed"));
        adminPage.clickOnRuleStatus();
        adminPage.clickOnContinueButton(16);
        adminPage.verifySuccessmsg(data.get("ruleAddedMsg"));
        AdminLimit limitPage = overviewPage.openAdminSideLimitPage();
        adminPage.clickOnLimitLink();
        adminPage.selectProgramRule(ruleName);
        limitPage.enterLimitForAmtPerEmp(data.get("empSoftLimit"), data.get("empHardLimit"));
        limitPage.clickOnUpdateLimit(data.get("limitUpdateMsg"));
        limitPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.clickOnSelectProgramRule(ruleName);
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        Thread.sleep(500);
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminSideMfApp adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminPage.executeDbScriptToApproveCharity(data.get("matchingCron"));
        adminPage.executeCron(data.get("mfCronId"));
        Thread.sleep(1000);
        adminMFPage.verifyStageNo(data.get("stage2"));
        adminMFPage.enterRaisedAmount(data.get("raisedAmount"));
        adminMFPage.clickOnSaveBtn();
        Thread.sleep(4000);
        adminMFPage.moveMFApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage3"));
        adminMFPage.calMatchAmountBtn();
        adminMFPage.clickOnSaveAmtBtn();
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage4(data.get("stage4Msg"));
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage5(data.get("stage5Msg"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage5"));
        adminMFPage.moveMFApplicationToStage6(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")), Integer.parseInt(data.get("RefNo")), data.get("stage6Msg"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage6"));
        adminMFPage.moveMFApplicationToStage7(data.get("applicationUpdatedMsg"));
        adminMFPage.verifyStageNo(data.get("stage7"));
        adminMFPage.deleteCharityRefNo(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")));
    }

    // @Test(groups = { "Bigco", "MF", "Barclays"}, priority = 6, dataProvider =
    // "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for Provide evidence  and calculate Confirm Amount with JustGiving" })
    @Title("Provide evidence  and calculate Confirm Amount with JustGiving")
    @Description("This Test Case is for Provide evidence  and calculate Confirm Amount with JustGiving")
    public void test_JustGivingUrlWithMoneyBased(@Parameter Map<String, String> data) throws Exception {
        MfOverview page = new MfOverview(driver);
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        AdminRule rulePage = overviewPage.openRulePage();
        rulePage.clickOnAddRuleBtn();
        AdminVolTest adminPage = new AdminVolTest(driver);
        String ruleName = adminPage.getUniqueStringData(data.get("ruleName"));
        adminPage.enterRuleName(ruleName);
        adminPage.enterRuleDesc(data.get("ruleDesc"));
        rulePage.clickOnRuleType(data.get("ruleType"));
        rulePage.enterHowMuchAmtMatch(data.get("amountType"), data.get("minAmount"), data.get("maxAmount"));
        adminPage.selectQuestionaire();
        rulePage.clickOnParticipantChkBx(data.get("isparticipantAllowed"));
        adminPage.clickOnRuleStatus();
        adminPage.clickOnContinueButton(16);
        adminPage.verifySuccessmsg(data.get("ruleAddedMsg"));
        AdminLimit limitPage = overviewPage.openAdminSideLimitPage();
        adminPage.clickOnLimitLink();
        adminPage.selectProgramRule(ruleName);
        limitPage.enterLimitForAmtPerEmp(data.get("empSoftLimit"), data.get("empHardLimit"));
        limitPage.clickOnUpdateLimit(data.get("limitUpdateMsg"));
        limitPage.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        overviewPage.openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(-2));
        applicationPage.mfCodingTags();
        applicationPage.clickOnSelectProgramRule(ruleName);
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminSideMfApp adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminPage.executeDbScriptToApproveCharity(data.get("matchingCron"));
        adminPage.executeCron(data.get("mfCronId"));
        Thread.sleep(1000);
        adminMFPage.enterRaisedAmount(data.get("raisedAmount"));
        adminMFPage.clickOnSaveBtn();
        Thread.sleep(4000);
        adminMFPage.moveMFApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        adminMFPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.returnToEmployee();
        overviewPage.openOverviewPage();
        applicationPage.provideEvidence(eventName, data.get("evidenceTxt"), data.get("evidenceUrl"),
                data.get("evidenceNote"), data.get("evidenceMsg"), data.get("providedEvidenceMsg"));
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminMFPage.clickOnRefreshBtn();
        adminMFPage.clickOnMatchAmountBtn();
        Thread.sleep(3000);
        adminMFPage.clickOnSaveAmtBtn();
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage4(data.get("stage4Msg"));
        Thread.sleep(2000);
        adminMFPage.clickOnRefreshBtn();
        adminMFPage.moveMFApplicationToStage5(data.get("stage5Msg"));
        Thread.sleep(2000);
        adminMFPage.clickOnRefreshBtn();
        Thread.sleep(1000);
        adminMFPage.moveMFApplicationToStage6(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")), Integer.parseInt(data.get("RefNo")), data.get("stage6Msg"));
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage7(data.get("applicationUpdatedMsg"));
        Thread.sleep(2000);
        adminMFPage.deleteCharityRefNo(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")));
    }

    // @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 6, dataProvider
    // = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for test justgiving url with timebased rule" })
    @Title("Provide evidence  with time based rule and justgiving rule")
    @Description("This Test Case is for Provide evidence with time based rule and justgiving url")
    public void test_JustGivingUrlWithTimeBasedRule(@Parameter Map<String, String> data) throws Exception {

        MfOverview page = new MfOverview(driver);
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        AdminRule rulePage = overviewPage.openRulePage();
        rulePage.clickOnAddRuleBtn();
        AdminVolTest adminPage = new AdminVolTest(driver);
        String ruleName = adminPage.getUniqueStringData(data.get("ruleName"));
        adminPage.enterRuleName(ruleName);
        adminPage.enterRuleDesc(data.get("ruleDesc"));
        rulePage.clickOnRuleType("Time");
        rulePage.enterHowMuchAmtMatch(data.get("amountType"), data.get("minAmount"), data.get("maxAmount"));
        adminPage.selectQuestionaire();
        rulePage.clickOnParticipantChkBx(data.get("isparticipantAllowed"));
        adminPage.clickOnRuleStatus();
        adminPage.clickOnContinueButton(16);
        adminPage.verifySuccessmsg(data.get("ruleAddedMsg"));
        AdminLimit limitPage = overviewPage.openAdminSideLimitPage();
        adminPage.clickOnLimitLink();
        adminPage.selectProgramRule(ruleName);
        limitPage.enterLimitForAmtPerEmp(data.get("empSoftLimit"), data.get("empHardLimit"));
        limitPage.clickOnUpdateLimit(data.get("limitUpdateMsg"));
        limitPage.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        overviewPage.openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(-2));
        applicationPage.volCodingTags();
        applicationPage.clickOnSelectProgramRule(ruleName);
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminSideMfApp adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminPage.executeDbScriptToApproveCharity(data.get("matchingCron"));
        adminPage.executeCron(data.get("mfCronId"));
        Thread.sleep(1000);
        adminMFPage.verifyStageNo(data.get("stage2"));
        adminMFPage.enterRaisedAmount(data.get("raisedAmount"));
        adminMFPage.clickOnSaveBtn();
        Thread.sleep(4000);
        adminMFPage.moveMFApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage3"));
        adminMFPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.returnToEmployee();
        overviewPage.openOverviewPage();
        applicationPage.provideEvidence(eventName, data.get("evidenceTxt"), data.get("evidenceUrl"),
                data.get("evidenceNote"), data.get("evidenceMsg"), data.get("providedEvidenceMsg"));
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminMFPage.clickOnRefreshBtn();
        adminMFPage.clickOnMatchAmountBtn();
        Thread.sleep(3000);
        adminMFPage.clickOnSaveAmtBtn();
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage4(data.get("stage4Msg"));
        Thread.sleep(2000);
        adminMFPage.clickOnRefreshBtn();
        adminMFPage.moveMFApplicationToStage5(data.get("stage5Msg"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage5"));
        adminMFPage.clickOnRefreshBtn();

        Thread.sleep(1000);
        adminMFPage.moveMFApplicationToStage6(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")), Integer.parseInt(data.get("RefNo")), data.get("stage6Msg"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage6"));
        adminMFPage.moveMFApplicationToStage7(data.get("applicationUpdatedMsg"));
        Thread.sleep(2000);
        adminMFPage.verifyStageNo(data.get("stage7 "));
        adminMFPage.deleteCharityRefNo(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")));
    }

    @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 6, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for verify mf application count on overview page " })
    @Title("MF Application Dashboard")
    @Description("This Test Case is for verify mf application count on overview page")
    public void test_mfApplicationDashBoard(@Parameter Map<String, String> data) throws Exception {
        MfOverview page = new MfOverview(driver);
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        overviewPage.openAppOverViewPage();
        String appCount = overviewPage.verifyMFAppCount();
        AdminSideMfApp adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnGotoBtn();
        adminMFPage.verifyAppCount(appCount);
    }

    // @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 6, dataProvider
    // = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "Provide Evidence with JustGiving URL For Admin OnBehalf Application" })
    @Title("Provide Evidence with JustGiving URL For Admin OnBehalf Application")
    @Description("This Test Case is for Provide Evidence with JustGiving URL For Admin OnBehalf Application")
    public void test_VerifyJustGivingWithAdminOnBehalf(@Parameter Map<String, String> data) throws Exception {
        MfOverview page = new MfOverview(driver);
        page.switchToAdmin();
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        AdminSideMfApp adminPage = overviewPage.clickOnCreateNewLink();
        UserSideMfApp applicationPage = new UserSideMfApp(driver);
        adminPage.applyOnBehalfFunction(data.get("user1"));
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(data.get("eventName"));
        applicationPage.SelectDate(data.get("adminSideEventDts"), applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminSideMfApp adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminPage.verifyStageNo(data.get("stage1"));
        adminPage.executeDbScriptToApproveCharity(data.get("matchingCron"));
        adminPage.executeCron(data.get("mfCronId"));
        Thread.sleep(1000);
        adminPage.verifyStageNo(data.get("stage2"));
        adminMFPage.enterRaisedAmount(data.get("raisedAmount"));
        adminMFPage.clickOnSaveBtn();
        Thread.sleep(4000);
        adminMFPage.moveMFApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        adminMFPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.returnToEmployee();
        overviewPage.openOverviewPage();
        applicationPage.provideEvidence(eventName, data.get("evidenceTxt"), data.get("evidenceUrl"),
                data.get("evidenceNote"), data.get("evidenceMsg"), data.get("providedEvidenceMsg"));
        applicationPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        adminMFPage = overviewPage.openApplicationPage();
        adminMFPage.clickOnApplicationLink();
        adminMFPage.searchApplication(eventName);
        adminMFPage.clickOnApplication(eventName);
        adminMFPage.clickOnMatchAmountBtn();
        adminMFPage.clickOnSaveAmtBtn();
        Thread.sleep(200);
        adminMFPage.verifyHoursShouldBeDisplayed();
        adminMFPage.moveMFApplicationToStage4(data.get("stage4Msg"));
        Thread.sleep(2000);
        adminMFPage.verifyHoursShouldBeDisplayed();
        adminMFPage.moveMFApplicationToStage5(data.get("stage5Msg"));
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage6(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")), Integer.parseInt(data.get("RefNo")), data.get("stage6Msg"));
        Thread.sleep(2000);
        adminMFPage.moveMFApplicationToStage7(data.get("applicationUpdatedMsg"));
        Thread.sleep(2000);
        adminMFPage.deleteCharityRefNo(Integer.parseInt(adminMFPage.getCharityId()),
                Integer.parseInt(data.get("RefId")));
    }

    @Test(groups = { "Bigco", "MF", "Barclays" }, priority = 6, dataProvider = "getMfAppTestData")
    @Features("Matched Fundraising")
    @Stories({ "This Test Case is for test total no of  fundraiser and participant" })
    @Title("Verify Count of Fundraiser And Participant")
    @Description("This Test Case is for Provide Verify Count of Fundraiser And Participant")
    public void test_verifyCountOfFundraiserAndParticipant(@Parameter Map<String, String> data) throws Exception {
        MfOverview overviewPage = new MfOverview(driver).openOverviewPage();
        UserSideMfApp applicationPage = overviewPage.clickOnApplyForMatchLinkFromUserSide();
        AdminSideMfApp adminPage = new AdminSideMfApp(driver);
        applicationPage.enterCharityName(data.get("charityName"));
        String eventName = applicationPage.getUniqueStringData(data.get("eventName"));
        applicationPage.enterEventName(eventName);
        applicationPage.SelectDate("eventDts", applicationPage.getCurrentDate(1));
        applicationPage.mfCodingTags();
        applicationPage.enterDetails(data.get("eventDetails"));
        applicationPage.clickOnContinue();
        applicationPage.addTeamMember(data.get("TeamMember1"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("isparticipantAllowed"), data.get("isguestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.addTeamMember(data.get("TeamMember3"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("participantAllowed"), data.get("guestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        applicationPage.addTeamMember(data.get("TeamMember4"), data.get("capsSize"), data.get("tshirtSize"),
                data.get("participantAllowed"), data.get("guestAllowed"), data.get("fName"), data.get("lstName"),
                data.get("emailId"));
        adminPage.verifyFundRaiserAndpartiCount();
        String totalTeamMembers = adminPage.getTotalTeamMembers();
        System.out.println(totalTeamMembers);
        applicationPage.clickOnPreferencesChkBox();
        applicationPage.clickOnNextButton();
        applicationPage.checkMfApplicationRiskAss();
        applicationPage.clickOnContinueBtn();
        applicationPage.clickOnConfirmationChkBox();
        applicationPage.doConfirm();
        applicationPage.validateOppCreation();
        applicationPage.signOut();
        new Login(driver).doLogIn(data.get("adminPass"), data.get("adminPass"));
        applicationPage.switchToAdmin();
        overviewPage.openOverviewPage();
        adminPage = overviewPage.openApplicationPage();
        adminPage.clickOnApplicationLink();
        adminPage.searchApplication(eventName);
        adminPage.verifyCountOfTeamMembers(totalTeamMembers);
    }

    @DataProvider(name = "getMfAppTestData")
    public Object[][] getMFTestData() throws IOException {
        return Util.getTestData(BasePage.getMFTestData() + "MfApplicationData.xlsx");
    }

    @DataProvider(name = "getMFRuleData")
    public Object[][] getMFRuleTestData() throws IOException {
        return Util.getTestData(BasePage.getMFTestData() + "MF_Prog_Rule.xlsx");
    }
}
