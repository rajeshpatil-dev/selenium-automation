package com.givingforce.automation.vol;

import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.AddOwnOpportunity;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestReservedTeam extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestReservedTeam.class);

    /*
     * Modification History : Date of change : 14-JUL-18 Usage : This method is
     * used for Creating Reserved Team Opportunity in volunteering module
     * changed function : change description : Added testcase of accept and
     * withdraw Modified By :Ashwini Ghuge
     */

    @Test(dataProvider = "getTestReservedTeamData", priority = 1, groups = { "Regression", "Barclays", "Bigco", "YBS" })
    @Title("Accept invitation Reserved opportunity")
    @Features("Volunteering")
    @Stories({ "Send Accept Invitation of Reserved Team opportunity" })
    @Description("This test case is used for sending invitation  to Team member for Accept Invitation")
    public void TestResTeamAcceptInvitation(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage1 = new Overview(driver);
        AddOwnOpportunity ResTeamAccept = overviewPage1.clickOnReservedTeamOpp();
        ResTeamAccept.enterLineManagerDetails(data.get("lineManagerEmail"));
        ResTeamAccept.clickOnTermsAndCondition();
        ResTeamAccept.enterCharityName(data.get("Charity_Name"));
        ResTeamAccept.clickOnProgramRuleRadioBtn();
        String oppTitle = ResTeamAccept.getUniqueStringData(data.get("Opp_Title"));
        ResTeamAccept.oppTitle(oppTitle);
        ResTeamAccept.selectStartDate(ResTeamAccept.getCurrentDate(1));
        Thread.sleep(500);
        ResTeamAccept.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        ResTeamAccept.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        ResTeamAccept.estimatedHour(data.get("Hours"), data.get("Minutes"));
        ResTeamAccept.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        ResTeamAccept.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        ResTeamAccept.enterVolResPhysicalReq(data.get("Physical_req"));
        ResTeamAccept.selectVolSharedDescription(data.get("Description"));
        ResTeamAccept.selectSkillsTraining();
        ResTeamAccept.volCodingTags();
        ResTeamAccept.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        ResTeamAccept.executeFileToGetCss(ResTeamAccept.getCurrentPageUrl(), "D:\\Appium\\createReserveTeam.json");
        ResTeamAccept.clickOnContinueBtn();
        ResTeamAccept.clickOnAddTeamMember(data.get("TeamMember"));
        ResTeamAccept.selectAdditionalTermsCondition();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.checkAppRiskAssesmentForm();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.clickOnCntButton();
        ResTeamAccept.doConfirm();
        ResTeamAccept.validateOppCreation();
        ResTeamAccept.signOut();
        new Login(driver).doLogIn(data.get("Second_User"), data.get("Second_password"));
        overviewPage1.clickVolLink();
        overviewPage1.clickOnYourVol();
        ResTeamAccept.openSeachOppWithPagination(oppTitle);
        ResTeamAccept.accept_invitation(oppTitle, data.get("Invitation"), data.get("EmergencyContactName"),
                data.get("EmergencyContactNumber"), data.get("EmergencyContactRelationshiptext"));
    }

    @Test(dataProvider = "getTestReservedTeamData", priority = 2, groups = { "Barclays", "Bigco", "YBS", "Sanity" })
    @Title("Edit Resevered Team Opportunity ")
    @Features("Volunteering")
    @Stories({ "Edit Reserved TeamOpportunity" })
    @Description("This test case is used for Edit Reserved team ")
    public void Edit_Reserved_Team(Map<String, String> data) throws Exception {
        Overview overviewPage1 = new Overview(driver);
        AddOwnOpportunity ResTeamAccept = overviewPage1.clickOnReservedTeamOpp();
        ResTeamAccept.enterLineManagerDetails(data.get("lineManagerEmail"));
        ResTeamAccept.clickOnTermsAndCondition();
        ResTeamAccept.enterCharityName(data.get("Charity_Name"));
        ResTeamAccept.clickOnProgramRuleRadioBtn();
        String oppTitle = ResTeamAccept.getUniqueStringData(data.get("Opp_Title"));
        ResTeamAccept.oppTitle(oppTitle);
        ResTeamAccept.selectStartDate(ResTeamAccept.getCurrentDate(1));
        Thread.sleep(500);
        ResTeamAccept.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        ResTeamAccept.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        ResTeamAccept.estimatedHour(data.get("Hours"), data.get("Minutes"));
        ResTeamAccept.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        ResTeamAccept.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        ResTeamAccept.enterVolResPhysicalReq(data.get("Physical_req"));
        ResTeamAccept.selectVolSharedDescription(data.get("Description"));
        ResTeamAccept.selectSkillsTraining();
        ResTeamAccept.volCodingTags();
        ResTeamAccept.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        ResTeamAccept.clickOnContinueBtn();
        ResTeamAccept.clickOnAddTeamMember(data.get("TeamMember"));
        ResTeamAccept.selectAdditionalTermsCondition();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.checkAppRiskAssesmentForm();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.clickOnCntButton();
        ResTeamAccept.doConfirm();
        ResTeamAccept.validateOppCreation();
        overviewPage1.clickOnYourVol();
        ResTeamAccept.openSeachOppWithPagination(oppTitle);
        ResTeamAccept.clickOnNextBtn();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.doConfirm();
        ResTeamAccept.validateOppCreation();
    }

    @Title(" Create  Reserved Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Create  Reserved Team Opportunity" })
    @Description("This test case is used to Create  Reserved Team Opportunity ")
    @Test(dataProvider = "getTestReservedTeamData", priority = 3, groups = { "Sanity", "Barclays", "Bigco", "YBS" })
    public void add_team_member_res_team(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage1 = new Overview(driver);
        AddOwnOpportunity ResTeamAccept = overviewPage1.clickOnReservedTeamOpp();
        ResTeamAccept.enterLineManagerDetails(data.get("lineManagerEmail"));
        ResTeamAccept.clickOnTermsAndCondition();
        ResTeamAccept.enterCharityName(data.get("Charity_Name"));
        ResTeamAccept.clickOnProgramRuleRadioBtn();
        String oppTitle = ResTeamAccept.getUniqueStringData(data.get("Opp_Title"));
        ResTeamAccept.oppTitle(oppTitle);
        ResTeamAccept.selectStartDate(ResTeamAccept.getCurrentDate(1));
        Thread.sleep(500);
        ResTeamAccept.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        ResTeamAccept.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        ResTeamAccept.estimatedHour(data.get("Hours"), data.get("Minutes"));
        ResTeamAccept.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        ResTeamAccept.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        ResTeamAccept.enterVolResPhysicalReq(data.get("Physical_req"));
        ResTeamAccept.selectVolSharedDescription(data.get("Description"));
        ResTeamAccept.selectSkillsTraining();
        ResTeamAccept.volCodingTags();
        ResTeamAccept.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        ResTeamAccept.clickOnContinueBtn();
        ResTeamAccept.clickOnAddTeamMember(data.get("TeamMember"));
        ResTeamAccept.selectAdditionalTermsCondition();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.checkAppRiskAssesmentForm();
        ResTeamAccept.clickOnContinueButton();
        ResTeamAccept.clickOnCntButton();
        ResTeamAccept.doConfirm();
        ResTeamAccept.validateOppCreation();
    }

    /*
     * Prerequisite: VG is enabled and a VG rule active is required
     */
    @Title("Create VG Application with Reserved Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Create VG Application with Reserved Team Opportunity" })
    @Description("This test case is used to create VG Application with add team member in reserver team ")
    @Test(dataProvider = "getTestReservedTeamData", priority = 4, groups = { "Sanity", "Barclays", "VG" })
    public void test_addTeamMemberResTeamWithVG(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.enterLineManagerDetails(data.get("lineManagerEmail"));
        Resteamadd.clickOnTermsAndCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.clickOnProgramRuleRadioBtn();
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Thread.sleep(500);
        Resteamadd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        Resteamadd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Resteamadd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        Resteamadd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        Resteamadd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        Resteamadd.enterVolResPhysicalReq(data.get("Physical_req"));
        Resteamadd.selectVolSharedDescription(data.get("Description"));
        Resteamadd.volCodingTags();
        Resteamadd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        String contactEmailId = data.get("C_Mail");
        Resteamadd.clickOnContinueButton();
        Resteamadd.clickOnAddTeamMember(data.get("TeamMember"));
        Resteamadd.selectAdditionalTermsCondition();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.checkAppRiskAssesmentForm();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.clickOnApplyVG("11", "1222");
        Resteamadd.clickOnCntButton();
        Resteamadd.doConfirm();
        String teamMemberMailId = data.get("TeamMemberMailId");
        Resteamadd.validateOppCreation();
        mail.validateEMailLog(Resteamadd.getUserPrefMailID(Resteamadd.getLoggedInUserID()) + ":VOL-12,"
                + teamMemberMailId + ":VOL-149," + Resteamadd.getUserPrefMailID(Resteamadd.getLoggedInUserID())
                + ":VOL-121," + Resteamadd.getuserLineMangerMailID(Resteamadd.getLoggedInUserID()) + ":VOL-13,"
                + Resteamadd.getUserPrefMailID(Resteamadd.getLoggedInUserID()) + ":VOL-53," + teamMemberMailId
                + ":VOL-53," + Resteamadd.getuserLineMangerMailID(Resteamadd.getLoggedInUserID()) + ":VOL-123,"
                + contactEmailId + ":VOL-14");
    }

    @Title("Create Vol Application with Reserved Team Opportunity by clicking 'Do Not VG' button")
    @Features("Volunteering")
    @Stories({ "Create Vol Application with Reserved Team Opportunity by clicking 'Do Not VG' button" })
    @Description("This test case is used to create Vol Application with 'Do Not apply for VG' button, in reserver team ")
    @Test(dataProvider = "getTestReservedTeamData", priority = 6, groups = { "Sanity", "Barclays", "VG" })
    public void add_team_member_res_team_with_Do_Not_VG(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.enterLineManagerDetails(data.get("lineManagerEmail"));
        Resteamadd.clickOnTermsAndCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.clickOnProgramRuleRadioBtn();
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Thread.sleep(500);
        Resteamadd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        Resteamadd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Resteamadd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        Resteamadd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        Resteamadd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        Resteamadd.enterVolResPhysicalReq(data.get("Physical_req"));
        Resteamadd.selectVolSharedDescription(data.get("Description"));
        Resteamadd.volCodingTags();
        Resteamadd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        Resteamadd.clickOnContinueButton();
        Resteamadd.clickOnAddTeamMember(data.get("TeamMember"));
        Resteamadd.selectAdditionalTermsCondition();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.checkAppRiskAssesmentForm();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.clickOnCntButton();
        Resteamadd.doConfirm();
        Resteamadd.validateOppCreation();
    }

    @Title("Create VG Application with Reserved Team Opportunity by 'Your Volunteer'.")
    @Features("Volunteering")
    @Stories({ "Create VG Application with Reserved Team Opportunity by 'Your Volunteer" })
    @Description("This test case is used to create VG Application with 'Your Volunteer', in reserver team ")
    @Test(dataProvider = "getTestReservedTeamData", priority = 7, groups = { "Sanity", "Barclays", "VG" })
    public void add_vg_application_yourVolunteer_resTeam(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.enterLineManagerDetails(data.get("lineManagerEmail"));
        Resteamadd.clickOnTermsAndCondition();
        String title = Resteamadd.getUniqueStringData(data.get("Opp_Title"));
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.clickOnProgramRuleRadioBtn();
        Resteamadd.oppTitle(title);
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Thread.sleep(500);
        Resteamadd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        Resteamadd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Resteamadd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        Resteamadd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        Resteamadd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        Resteamadd.enterVolResPhysicalReq(data.get("Physical_req"));
        Resteamadd.selectVolSharedDescription(data.get("Description"));
        Resteamadd.volCodingTags();
        Resteamadd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        String contactEmailId = data.get("C_Mail");
        Resteamadd.clickOnContinueButton();
        Resteamadd.clickOnAddTeamMember(data.get("TeamMember"));
        Resteamadd.selectAdditionalTermsCondition();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.checkAppRiskAssesmentForm();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.clickOnApplyVG(data.get("grantAmt"), data.get("grantDetails"));
        Resteamadd.doConfirm();
        Resteamadd.validateOppCreation();
        String teamMemberMailId = data.get("TeamMemberMailId");
        mail.validateEMailLog(Resteamadd.getUserPrefMailID(Resteamadd.getLoggedInUserID()) + ":VOL-12,"
                + teamMemberMailId + ":VOL-149," + Resteamadd.getUserPrefMailID(Resteamadd.getLoggedInUserID())
                + ":VOL-121," + Resteamadd.getuserLineMangerMailID(Resteamadd.getLoggedInUserID()) + ":VOL-13,"
                + Resteamadd.getUserPrefMailID(Resteamadd.getLoggedInUserID()) + ":VOL-53," + teamMemberMailId
                + ":VOL-53," + Resteamadd.getuserLineMangerMailID(Resteamadd.getLoggedInUserID()) + ":VOL-123,"
                + contactEmailId + ":VOL-14");
    }

    @Title("Validate Date field for Reserved Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validate Date field for Reserved Team Opportunity" })
    // @Test(dataProvider = "getValidationTestData", priority = 9, groups = {
    // "Validation" })
    @Description("This test case is used for  Validating Date field for Reserved Team Opportunity ")
    public void test_ValidateDateField(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.enterLineManagerDetails("a@gmail.com");
        Resteamadd.selectTermsCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.validateStartDate("Please enter start date in correct format");
    }

    @Title("Validate start and end time field for Reserved Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validate start and end time field for Reserved Team Opportunity" })
    @Test(dataProvider = "getValidationTestData", priority = 10, groups = { "Validation" })
    @Description("This test case is used for  Validating start and end time field for Reserved Team Opportunity ")
    public void test_ValidateStartAndEndTimeField(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.clickOnTermsAndCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Resteamadd.enterVolStartEndTime(data.get("startTime"), data.get("endTime"));
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.validateEndTime(data.get("invalidEndDate"));

    }

    @Title("Update VG Application with Reserved Team Opportunity by 'Your Volunteer'.")
    @Features("Volunteering")
    @Stories({ "Update VG Application with Reserved Team Opportunity by 'Your Volunteer" })
    @Description("This test case is used to Update VG Application in reserver team by 'Your Volunteer'. ")
    @Test(dataProvider = "getTestReservedTeamData", priority = 8, groups = { "Sanity", "Barclays", "VG" })
    public void update_VG_applicaition_with_res_team_Yourvol(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.enterLineManagerDetails("a@gmail.com");
        Resteamadd.clickOnTermsAndCondition();
        String title = Resteamadd.getUniqueStringData(data.get("Opp_Title"));
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.oppTitle(title);
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Thread.sleep(500);
        Resteamadd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        Resteamadd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Resteamadd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        Resteamadd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        Resteamadd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        Resteamadd.enterVolResPhysicalReq(data.get("Physical_req"));
        Resteamadd.selectVolSharedDescription(data.get("Description"));
        Resteamadd.volCodingTags();
        Resteamadd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        Resteamadd.clickOnContinueButton();
        Resteamadd.clickOnAddTeamMember(data.get("TeamMember"));
        Resteamadd.selectAdditionalTermsCondition();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.checkAppRiskAssesmentForm();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.clickOnApplyVG(data.get("grantAmt"), data.get("grantDetails"));
        Resteamadd.doConfirm();
        Resteamadd.validateOppCreation();
        Resteamadd.getVGApplicationNumber();
    }

    @Title("Validate Blank fields for Reserved Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validate Blank fields for Reserved Team Opportunity" })
    @Test(priority = 11, groups = { "Validation" })
    @Description("This test case is used for  Validating Blank fields for Reserved Team Opportunity ")
    public void test_ValidateBlankFields(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.validateCharityName("Please enter an organisation");
        Resteamadd.validateOppTitle("Please provide a title for the volunteering opportunity");
        Resteamadd.validateStartDate("Please enter the opportunity start date");
        Resteamadd.validateStartTime("Please enter start time");
        Resteamadd.validateEndTime("Please enter end time");
        Resteamadd.validateDesc("Please enter the description");
        Resteamadd.validateContactName("Please enter a contact name");
        Resteamadd.validateContactTel("Please enter a contact phone number");
    }

    @Title("Create Vol Application with Reserved Team Opportunity by clicking 'Anyone can see & apply this opportunity'")
    @Features("Volunteering")
    @Stories({
            "Create Vol Application with Reserved Team Opportunity by clicking 'Anyone can see & apply this opportunity'" })
    @Description("This test case is used to create Vol Application with 'Anyone can see & apply this opportunity', in reserver team ")
    @Test(dataProvider = "getTestReservedTeamData", priority = 6, groups = { "Sanity", "HSBC" })
    public void add_team_member_res_team_with_anyone_can_apply_link(@Parameter Map<String, String> data)
            throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedTeamOpp();
        Resteamadd.enterLineManagerDetails(data.get("lineManagerEmail"));
        Resteamadd.clickOnTermsAndCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Resteamadd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        Resteamadd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        Resteamadd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        Resteamadd.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        Resteamadd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        Resteamadd.enterVolResPhysicalReq(data.get("Physical_req"));
        Resteamadd.selectVolSharedDescription(data.get("Description"));
        Resteamadd.volCodingTags();
        Resteamadd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        Resteamadd.checkAnyoneCanSeeApply();
        Resteamadd.clickOnContinueButton();
        Resteamadd.selectAdditionalTermsCondition();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.checkAppRiskAssesmentForm();
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.clickOnDoNotApplyVG();
        Resteamadd.doConfirm();
        Resteamadd.validateOppCreation();
        Resteamadd.openApplication();
        String url = Resteamadd.getOppLink(data.get("Opp_Title"));
        Resteamadd.signOut();
        new Login(driver).doLogIn(data.get("Second_User"), data.get("Second_password"));
        Resteamadd.navigatetoURL(url);
        Resteamadd.clickApplyNowBtn();
        Resteamadd.clickJoinTeamBtn();
        Resteamadd.validateOppCreation();
    }

    @DataProvider(name = "getTestReservedTeamData")
    public Object[][] getTestData() {
        return Util.getTestData(BasePage.getVolTestData() + "ReservedTeam.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}
