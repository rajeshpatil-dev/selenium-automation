package com.givingforce.automation.vol;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.AddOwnOpportunity;
import com.givingforce.automation.pages.vol.AdminVolTest;
import com.givingforce.automation.pages.vol.ContentRecordOpportunity;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.pages.vol.SharedOpportunity;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestOpenTeam extends BaseTest {

    /*
     * Modification History : Date of change : 31-Jul-18 Usage : This method is
     * used for Creating Open Team Opportunity in volunteering module changed
     * function : change description : Created test case with new approach
     * Modified By :Ashwini Ghuge
     */
    Logger logger = Logger.getLogger(TestOpenTeam.class);

    /*
     * Modification History : Date of change : 31-Jul-18 Usage : This method is
     * used for Creating Open Team Opportunity in volunteering module changed
     * function : change description : Created test case with new approach
     * Modified By :Ashwini Ghuge
     */

    @Test(dataProvider = "getTestOpenTeamData", priority = 1, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Create with Submit & Finish Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Create with Submit & Finish Open Team Opportunity " })
    public void test_OpenTeamSubAndFinishOpp(@Parameter Map<String, String> data) throws Exception {
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.oppTitle(data.get("Opp_Title"));
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.AccessablityTesting(driver, "openIndividualTeamsubmitAndFinish",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.executeFileToGetCss(sharedOpenTeamPage.getCurrentPageUrl(),
                "D:\\Appium\\createWithSubmiAndFinishOpenTeam.json");
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
    }

    /*
     * Modification History : Date of change : Usage : This test case is used
     * for Create with Submit & Sign up Open Team Opportunity in volunteering
     * module changed function : Modified By :
     */

    @Test(dataProvider = "getTestOpenTeamData", priority = 2, groups = { "Bigco", "HSBC", "YBS", "ELC" })
    @Title("Create with Submit & Sign up Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Create with Submit & Sign up Open Team Opportunity" })
    public void test_OpenTeamSubmitAndSignup(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.oppTitle(data.get("Opp_Title"));
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.AccessablityTesting(driver, "openIndividualTeamsubmitAndSignUp",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickOnProgramRuleBtn();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.clickOnApplyVG("100", "111");
        sharedOpenTeamPage.AccessablityTesting(driver, "openIndividualTeamsubmitAndSignUp1",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
    }

    /*
     * Modification History : Date of change : Usage : This test case is used
     * for edit Open Team Opportunity with Opp title,Charity Name,Start time,End
     * Time in volunteering module changed function : Modified By :
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 3, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Edit Open Team Opportunity with Opp title,Charity Name,Start time,End Time")
    @Features("Volunteering")
    @Stories({ "Edit Open Team Opportunity" })
    @Description("This test case is used for edit Open Team Opportunity with Opp title,Charity Name,Start time,End Time")
    public void test_EditOpenTeam(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitle = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitle);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.executeFileToGetCss(sharedOpenTeamPage.getCurrentPageUrl(),
                "D:\\Appium\\editOpenTeamOpp.json");
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.clickOnSearchOppLink();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitle);
        sharedOpenTeamPage.clickOnEditOppBtn();
        sharedOpenTeamPage.oppTitle("test");
        sharedOpenTeamPage.enterCharityName("Mudlarks Community Garden");
        sharedOpenTeamPage.AccessablityTesting(driver, "editopenIndividualTeam",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickOnUpdateBtn();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");

    }

    /*
     * Modification History : Date of change : Usage : This test case is used
     * for Search And Apply to Open Team Opportunity in volunteering module
     * changed function : Modified By :
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 4, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Search And Apply to Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Search And Apply to Open Team Opportunity" })
    @Description("This test case is used for Search And Apply to Open Team Opportunity")
    public void test_SearchOpenTeam(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String opptitle = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(opptitle);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.clickOnSearchOppLink();
        sharedOpenTeamPage.openSeachOppWithPagination(opptitle);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.AccessablityTesting(driver, "searchopenIndividualTeam",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.executeFileToGetCss(sharedOpenTeamPage.getCurrentPageUrl(),
                "D:\\Appium\\searchAndApplyOpenTeamOpp.json");
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
    }

    /*
     * Date of change : 24-Aug-18 Usage : This method is used for Creating Open
     * Team Opportunity and applying hashtags to it from Admin-side in
     * volunteering module Modification History : Changed function : Modified By
     * :Ashwini Ghuge
     */
    @Test(dataProvider = "getOpenTeamTestData", priority = 8, groups = { "Bigco", "Regression" })
    @Title("Create an Open Team Opportunity from Employee-side and apply hashtags to it from Admin-side")
    @Features("Volunteering")
    @Description("Creating an Open Team Opportunity from Employee-side and applying hashtags to it from Admin-side")
    @Stories({ "Create an Open Team Opportunity from Employee-side and apply hashtags to it from Admin-side" })
    public void test_ApplyHashtagOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Apply hashtags to Open Team Opportunity");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Created Open Team Opportunity: " + oppTileWithTimeStamp);
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.openOverviewPage().clickOnAdminOpp();
        AdminVolTest adminVolPage = new AdminVolTest(driver);
        adminVolPage.searchOppAdmin(oppTileWithTimeStamp);
        adminVolPage.selectActionFromDropdown(oppTileWithTimeStamp, data.get("Hashtag_Action"));
        adminVolPage.adminApplyHashtag(oppTileWithTimeStamp, data.get("Hashtag"), data.get("Hashtag_Noty_Message"));
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 5, groups = { "HSBC", "YBS", "ELC" })
    @Title("Create Open Team Opportunity with Join team")
    @Features("Volunteering")
    @Stories({ "Creating Open Team Opportunity And Join team" })
    @Description("This test case is used to Creating Open Team Opportunity And Join team")
    public void test_joinOpenTeamOpp(Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        MailClient mail = new MailClient();
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        mail.executeScriptToDeleteEmailLog();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        sharedOpenTeamPage.signOut();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("sadmin", "sadmin");
        AddOwnOpportunity adminPage = overviewPage.clickOnSwitchAdmin();
        adminPage = overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterTeamLimit(data.get("Team_Size"));
        sharedOpenTeamPage.enterMinAndMaxTeamSize("1", "3");
        sharedOpenTeamPage.clickOnSaveButton();
        adminTest.moveOppToStage3Admin();
        // adminTest.checkActivityHistory("2 to 3");
        adminTest.moveOppToStage4Admin();// dhruva: VOL-120
        // adminTest.checkActivityHistory("Waiting TO Start");
        System.out.println("UserMailID : " + UserMailID);
        mail.validateEMailLog(UserMailID + ":VOL-120");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.clickOnSwitchEmp();
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours("1", "2", "3", "4");
        sharedOpenTeamPage.clickContinue();
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND("Krishna Kumar", "Krishna", "1234", "aaaa");
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.doConfirmOpen();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getUserMailID("Krishna Kumar") + ":VOL-127,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        mail.executeScriptToDeleteEmailLog();
        overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickJoinTeamBtn();
        sharedOpenTeamPage.clickJoinBtn();
        sharedOpenTeamPage.validateOppCreation();
        new Login(driver).doLogIn("maheshm", "sadmin");
        mail.executeScriptToDeleteEmailLog();
        overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
    }

    /*
     * Modification History : Date of change : 6-Aug-18 Usage : This method is
     * used for withdrawing an Open team Opportunity in volunteering module
     * changed function : change description : Modified By : Himanshu Kulkarni
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 6, groups = { "Bigco", "HSBC", "YBS", "ELC", "Regression" })
    @Title("Withdraw from Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Creating and withdrawing from an Open Team Opportunity" })
    @Description("Creating an Open Team Opportunity and withdrawing from the team by a team member")
    public void test_WithdrawOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Creating and withdrawing from Open Team Opportunity by a team member");
        Overview overviewPage = new Overview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        AddOwnOpportunity adminPage = overviewPage.clickOnSwitchAdmin();
        adminPage = overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        adminTest.moveOppToStage3Admin();
        Thread.sleep(1000);
        adminTest.moveOppToStage4Admin();
        Thread.sleep(1000);
        mail.validateEMailLog(UserMailID + ":VOL-120");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("dhruvam", data.get("Admin-Pass"));
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        opp.clickAddTeamMemberResIND(data.get("TeamMember1"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getUserMailID(data.get("TeamMember1")) + ":VOL-127,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn(data.get("TeamMember1UserName"), data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.withdrawnFromThisTeam();
        mail.validateEMailLog(
                UserMailID + ":VOL-138," + sharedOpenTeamPage.getUserMailID(data.get("Contact")) + ":VOL-135");
    }

    @Test(dataProvider = "getOpenTeamTestData", priority = 10, groups = { "Bigco", "regression" })
    @Title("Create an Open Team Opportunity from Employee-side and make it duplicate from Admin-side")
    @Features("Volunteering")
    @Description("Creating an Open Team Opportunity from Employee-side and make it duplicate from Admin-side")
    @Stories({ "Create an Open Team Opportunity from Employee-side and make it duplicate from Admin-side" })
    private void test_DuplicateOpp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Apply hashtags to Open Team Opportunity");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.openOverviewPage().clickOnAdminOpp();
        AdminVolTest adminVolPage = new AdminVolTest(driver);
        adminVolPage.searchOppAdmin(oppTileWithTimeStamp);
        adminVolPage.selectActionFromDropdown(oppTileWithTimeStamp, "Duplicate");
    }

    @Test(dataProvider = "getOpenTeamTestData", priority = 12, groups = { "Bigco", "Regression" })
    @Title("Cancel Open Team Application From Admin side")
    @Features("Volunteering")
    @Stories({ "Cancel Open Team Application From Admin side" })
    public void test_cancelOpenTeamApp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        AdminVolTest adminPage = overviewPage.clickOnApplicationSearch();
        adminPage.searchAppWithGivenAction(oppTitleWithTimeStamp, "Opportunity", adminPage.getCurrentDate(1),
                adminPage.getCurrentDate(2));
        adminPage.adminCancelApp(oppTitleWithTimeStamp,
                "Application(s) canceled successfully. Selected: 1, Canceled: 1, Uncanceled: 0");
    }

    /*
     *
     *
     * /* Modification History : Ticket: AU-84 Date of change : 25 Sept 2018
     * Usage : This test case is for setting and un-setting the application as
     * favorite changed function : Modified By : Ashwini Ghuge
     */
    @Test(dataProvider = "getOpenTeamTestData", priority = 15, groups = { "Bigco", "Regression" })
    @Title("Admin-side Set or Unset an application as Favorite")
    @Features("Volunteering")
    @Description("Admin-side Set or Unset an application as Favorite")
    @Stories({ "Admin-side Set or Unset an application as Favorite" })
    public void test_AdminSetUnsetFavoriteApp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Set/Unset favorite");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        sharedOpenTeamPage.switchToAdmin();
        AdminVolTest adminPage = overviewPage.clickOnApplicationSearch();
        adminPage.adminSearchApp(oppTileWithTimeStamp);
        adminPage.adminSetUnsetFavorite(oppTileWithTimeStamp, data.get("Favorite_Action_Set"));
        overviewPage.clickOnApplicationSearch();
        adminPage.adminSearchApp(oppTileWithTimeStamp);
        adminPage.adminSetUnsetFavorite(oppTileWithTimeStamp, data.get("Favorite_Action_Unset"));
    }

    /*
     * Modification History : Date of change : 8-Aug-18 Usage : This method is
     * used for adding co-caption and remove cocaption changed function : change
     * description : Modified By : Ashwini Ghuge
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 9, groups = { "HSBC", "Regression", "Bigco" })
    @Title("Co-Caption Functionality for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Co-Caption Functionality for Open Team Opportunity" })
    @Description("Creating an Open Team Opportunity and add team members and make team member as co-caption")
    public void test_CocaptionOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(5));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        AddOwnOpportunity adminPage = new AddOwnOpportunity(driver);
        adminPage = overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterMinAndMaxTeamSize(data.get("MinTeamSize"), data.get("MaxTeamSize"));
        sharedOpenTeamPage.clickOnSaveButton();
        adminTest.moveOppToStage3Admin();
        Thread.sleep(1000);
        adminTest.moveOppToStage4Admin();
        Thread.sleep(1000);
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("LoggedInUserName"), data.get("Admin-Pass"));
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        opp.clickAddTeamMemberResIND(data.get("TeamMember2"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        opp.clickAddTeamMemberResIND(data.get("TeamMember3"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("TeamMember2UserName"), data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.acceptInviteAndJoinTeam();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("TeamMember3UserName"), data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.acceptInviteAndJoinTeam();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("LoggedInUserName"), data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        sharedOpenTeamPage.enableCoCaption(data.get("TeamMember3UserName"));

    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 11, groups = { "BritishGas", "YBS", "Regression" })
    @Title("Open Team With Multiple Team Functionality for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Open Team With Multiple Team Functionality for Open Team Opportunity" })
    @Description("Creating an Open Team Opportunity and add team members and team member can join existing team or can make his own team")
    public void test_OpenTeamWithMultipleTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        AddOwnOpportunity adminPage = new AddOwnOpportunity(driver);
        adminPage = overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterTeamLimit(data.get("Team_Size"));
        sharedOpenTeamPage.enterMinAndMaxTeamSize(data.get("MinTeamSize"), data.get("MaxTeamSize"));
        sharedOpenTeamPage.clickOnSaveButton();
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("dhruvam", data.get("Admin-Pass"));
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        opp.clickOnAddTeamMember(data.get("TeamMember1"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("maheshm", data.get("Admin-Pass"));
        overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickJoinTeamBtn();
        sharedOpenTeamPage.clickJoinBtn();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("rajeshp", data.get("Admin-Pass"));
        overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.createOwnTeam();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        opp.clickOnAddTeamMember("Prashant Dabhole");
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        sharedOpenTeamPage.signOut();
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 13, groups = { "Bigco", "Regression" })
    @Title("Create an Open Team Opportunity from Employee-side and Message All from Admin-side")
    @Features("Volunteering")
    @Description("Creating an Open Team Opportunity from Employee-side and Message All from Admin-side")
    @Stories({ "Create an Open Team Opportunity from Employee-side and Message All from Admin-side" })
    private void test_MessageAllOpp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Apply hashtags to Open Team Opportunity");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Created Open Team Opportunity: " + oppTileWithTimeStamp);
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.openOverviewPage().clickOnAdminOpp();
        AdminVolTest adminVolPage = new AdminVolTest(driver);
        adminVolPage.searchOppAdmin(oppTileWithTimeStamp);
        adminVolPage.selectActionFromDropdown(oppTileWithTimeStamp, data.get("MessageAllAction"));
        adminVolPage.MessageAllAction("Message sent successfully");
    }

    /*
     * Modification History : Date of change : 24-Sept-18 Ticket: AU-150 Usage :
     * This method is used for Creating Open Team Opportunity and searching it
     * from admin side using search-within filter in volunteering module Created
     * By :Himanshu Kulkarni
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 15, groups = { "Bigco", "Regression" })
    @Title("Create an Open Team Opportunity Employee-side and then search Admin-side using the search-within filters")
    @Features("Volunteering")
    @Description("Create an Open Team Opportunity Employee-side and then search Admin-side using the search-within filters")
    @Stories("Create an Open Team Opportunity Employee-side and then search Admin-side using the search-within filters")
    public void test_AdminSearchWithinOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(0));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Created Open Team Opportunity: " + oppTileWithTimeStamp);
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.openOverviewPage().clickOnAdminOpp();
        AdminVolTest adminVolPage = new AdminVolTest(driver);
        overviewPage.openOverviewPage().clickOnAdminOpp();
        adminVolPage.searchOppWithGivenAction(oppTileWithTimeStamp, data.get("Search_Within_Opp_Title"),
                adminVolPage.getCurrentDate(0), adminVolPage.getCurrentDate(0));
        adminVolPage.openSearchedOpp(oppTileWithTimeStamp, true);
    }

    /*
     * Modification History : Ticket: AU-122 Date of change : 28 Sept 2018 Usage
     * : This test case is for setting and un-setting the application as
     * favorite changed function : Modified By : Ashwini Ghuge
     */
    @Test(dataProvider = "getOpenTeamTestData", priority = 17, groups = { "Bigco", "Regression" })
    @Title("Admin-side verify the starred applications")
    @Features("Volunteering")
    @Description("Admin-side verify the starred applications")
    @Stories({ "Admin-side verify the starred applications" })
    public void test_VerifyFavoriteApp(@Parameter Map<String, String> data) throws Exception {
        logger.info("In verify the starred applications method");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        sharedOpenTeamPage.switchToAdmin();
        AdminVolTest adminPage = overviewPage.clickOnApplicationSearch();
        adminPage.adminSearchApp(oppTileWithTimeStamp);
        adminPage.adminSetUnsetFavorite(oppTileWithTimeStamp, data.get("Favorite_Action_Set"));
        overviewPage.clickOnApplicationSearch();
        adminPage.clickOnStarredAplication();
        adminPage.verifyStarredApplications(oppTileWithTimeStamp);
    }

    /*
     * Modification History : Date of change : 21-Aug-18 Usage : This method is
     * used for Creating Open Team Opportunity and adding flag in volunteering
     * module changed function : Modified By :Himanshu Kulkarni
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 16, groups = { "Bigco", "Regression" })
    @Title("Create an Open Team Opportunity Employee-side and then add a flag from Admin-side")
    @Features("Volunteering")
    @Description("Create an Open Team Opportunity Employee-side and then add a flag from Admin-side")
    @Stories({ "Create an Open Team Opportunity Employee-side and then add a flag from Admin-side" })
    public void test_AddFlagOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Adding flag to Open Team Opportunity");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Created Open Team Opportunity: " + oppTileWithTimeStamp);
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.openOverviewPage().clickOnAdminOpp();
        AdminVolTest adminVolPage = new AdminVolTest(driver);
        adminVolPage.adminAddFlag(oppTileWithTimeStamp, data.get("Flag"));
    }

    /*
     * Modification History : Ticket: AU-32 Date of change : 17-Aug-18 Usage :
     * This method is used for creating open team opportunity and moving it to
     * next stages and verifying the active stage in volunteering module.
     * changed function : change description : Modified By : Himanshu Kulkarni
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 18, groups = { "Bigco", "Regression" })
    @Title("Create Open Team Opportunity and check Opportunity workflow movement")
    @Features("Volunteering")
    @Description("Creating Open Team Opportunity moving and verifying it to Stage 6")
    @Stories({ "Creating Open Team Opportunity and moving and verifying it to Stage 6" })
    public void test_WorkflowOpp(Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(0));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with submit & finish Open Opportunity");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        adminTest.moveOppToStage5Admin();
        adminTest.moveOppToStage6Admin();
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 19, groups = { "Barclays", "Sanity", "VG" })
    @Title("Create Volunteering Grant with Submit & Sign up Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Create Volunteering Grant with Submit & Sign up Open Team Opportunity" })
    public void test_OpenTeamSubmitAndSignupWithVG(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.oppTitle(data.get("Opp_Title"));
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.AccessablityTesting(driver, "openIndividualTeamsubmitAndSignUp",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickOnProgramRuleBtn();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.clickOnApplyVG("100", "111");
        sharedOpenTeamPage.AccessablityTesting(driver, "openIndividualTeamsubmitAndSignUp1",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getUserMailID(data.get("Team_Member")) + ":VOL-127,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
    }
    /*
     * Modification History : Date of change : Usage : This test case is used
     * for Create with Submit & Sign up Open Team Opportunity in volunteering
     * module changed function : Modified By :
     */

    @Test(dataProvider = "getTestOpenTeamData", priority = 20, groups = { "YBS", "InLineMF", "Sanity" })
    @Title("Create InLine MF with Submit & Sign up Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Create InLine MF with Submit & Sign up Open Team Opportunity" })
    public void test_InLineMFWithOpenTeamSubmitAndSignup(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        Thread.sleep(1000);
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        sharedOpenTeamPage.clickApplyForMatch();
        sharedOpenTeamPage.enterRequestForMatch("1", "http://OpenTeam.co.in");
    }

    /*
     * Modification History : Ticket: AU-223 Date of change : 2nd Nov 2018 Usage
     * : This test case is used for verifying the team members added in Open
     * Team Opportunity in volunteering module Modified By : Ashwini Ghuge
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 21, groups = { "Bigco", "Regression" })
    @Title("Verify the team members added in Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Verify the team members added in Open Team Opportunity" })
    @Description("Verify the team members added in Open Team Opportunity")

    public void test_OpenTeamVerifyTeamMembers(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside verifying the team members added in Open Team Opportunity method");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("TeamMember1"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.clickOnApplicationSearch();
        sharedOpenTeamPage.searchApp(oppTitleWithTimeStamp);
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openApplication(oppTitleWithTimeStamp);
        sharedOpenTeamPage.approveInvitedMember();
        overviewPage.clickOnAdminOpp();
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn(data.get("TeamMember1UserName"), data.get("Admin-Pass"));
        overviewPage.clickOnSharedSearchOpp();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.verifyTeamMemberList(data.get("IsAnonymous"));
    }

    /*
     * Modification History : Date of change : 3-Jan-19 Usage : This method is
     * used for Creating VG Application while editing Vol application from user
     * changed function : change description : Modified By : Rajesh Patil
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 22, groups = { "Barclays" })
    @Title("Creating VG Application while editing Vol application from user")
    @Features("Volunteering")
    @Stories({ "Creating VG application from an Open Team Opportunity" })
    @Description("Creating VG Application while editing Volunteer application from user")
    public void test_VGWithEditApplication(@Parameter Map<String, String> data) throws Exception {
        logger.info("Creating VG Application while editing Vol application from user");
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AdminVolTest adminPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        String contactEmailId = data.get("C_Mail");
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("dhruvam", data.get("Admin-Pass"));
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickOnProgramRuleBtn();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND("Kapil Aundhkar", data.get("ECI_Contact_Name"), "kapil.aundhkar@givingforce.com",
                data.get("ECI_Contact_rel"));
        String teamMemberMailId = "kapil.aundhkar@givingforce.com";
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.clickOnApplyVG(data.get("grantAmount"), data.get("grantDetails"));
        sharedOpenTeamPage.AccessablityTesting(driver, "createVgApplicationFromUserSide2",
                sharedOpenTeamPage.getCurrentPageUrl());
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        mail.validateEMailLog("givingforce.test@gmail.com:VOL-119,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + teamMemberMailId + ":VOL-127," + contactEmailId + ":VOL-14,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-121,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-123,");
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 22, groups = { "Barclays", "VG", "Sanity"})
    @Title("Submit & Sign up Open Team Opportunity and Create Volunteering Application with Click on 'Do Not Create VG' button.")
    @Features("Volunteering")
    @Stories("Submit & Sign up Open Team Opportunity and Create Volunteering Application with Click on 'Do Not Create VG' button")
    public void test_OpenTeamSubmitAndSignupWithDoNotVG(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup with 'Do Not Create VG' button.");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickOnContinueButton(9);
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        sharedOpenTeamPage.clickOnAddTeamMember(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickOnContinueButton(9);
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickOnContinueButton(9);
        sharedOpenTeamPage.clickOnDoNotApplyVG();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
    }

    /*
     * Modification History : Ticket: AU-223 Date of change : 2nd Nov 2018 Usage
     * : This test case is used for verifying the anonymous team member added in
     * Open Team Opportunity in volunteering module Modified By : Himanshu
     * Kulkarni
     */
    @Test(dataProvider = "getTestOpenTeamData", priority = 24, groups = { "Bigco", "Regression" })
    @Title("Verify the anonymous team members added in Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Verify the anonymous team member added in Open Team Opportunity" })
    @Description("Verify the anonymous team member added in Open Team Opportunity")
    public void test_OpenTeamVerifyAnonymousMembers(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside verifying the team members added in Open Team Opportunity method");
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithNewTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithNewTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        sharedOpenTeamPage.enterLineManagerDetails("a@gmail.com");
     mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("ECI_Contact_Name"),
                data.get("ECI_Contact_Email"), data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.setAnonymous(data.get("is_anonymous"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        sharedOpenTeamPage.signOut();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getUserMailID(data.get("Team_Member")) + ":VOL-127,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.clickOnApplicationSearch();
        sharedOpenTeamPage.searchApp(oppTileWithNewTimeStamp);
        sharedOpenTeamPage.approveInvitedMember();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTileWithNewTimeStamp);
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        sharedOpenTeamPage.signOut();
        mail.validateEMailLog(UserMailID + ":VOL-120");
        new Login(driver).doLogIn(data.get("TeamMember1UserName"), data.get("Admin-Pass"));
        overviewPage.clickOnSharedSearchOpp();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTileWithNewTimeStamp);
        sharedOpenTeamPage.verifyTeamMemberList(data.get("Is_Anonymous_Y"));
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 23, groups = { "YBS", "Regression" })
    @Title("Join WaitList Functionality For Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Join WaitList Functionality For Open Team Opportunity" })
    @Description("This test case is for Join WaitList Functionality For Open Team Opportunity")
    public void test_joinWaitListOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
    	MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        AddOwnOpportunity adminPage = new AddOwnOpportunity(driver);
        AdminVolTest adminTest = new AdminVolTest(driver);
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.enterMaxTeamSize("3");
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        sharedOpenTeamPage.signOut();
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterTeamLimit(data.get("Team_Size"));
        sharedOpenTeamPage.enterMinAndMaxTeamSize("1", "3");
        sharedOpenTeamPage.clickOnSaveButton();
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        Thread.sleep(2000);
        sharedOpenTeamPage.signOut();
        mail.validateEMailLog(UserMailID + ":VOL-120");
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND("Mahesh More", data.get("ECI_Contact_Name"), data.get("ECI_Contact_Email"),
                data.get("ECI_Contact_rel"));
        opp.clickAddTeamMemberResIND("Rajesh Patil", data.get("ECI_Contact_Name"), data.get("ECI_Contact_Email"),
                data.get("ECI_Contact_rel"));
        opp.clickAddTeamMemberResIND("Prashant Dabhole", data.get("ECI_Contact_Name"), data.get("ECI_Contact_Email"),
                data.get("ECI_Contact_rel"));
        opp.clickAddTeamMemberResIND("Krishna Kumar", data.get("ECI_Contact_Name"), data.get("ECI_Contact_Email"),
                data.get("ECI_Contact_rel"));
        opp.clickAddTeamMemberResIND("Kapil Aundhkar", data.get("ECI_Contact_Name"), data.get("ECI_Contact_Email"),
                data.get("ECI_Contact_rel"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getUserMailID("Mahesh More") + ":VOL-127,"
                + sharedOpenTeamPage.getUserMailID("Prashant Dabhole") + ":VOL-127,"
                + sharedOpenTeamPage.getUserMailID("Krishna Kumar") + ":VOL-127,"
                + sharedOpenTeamPage.getUserMailID("Kapil Aundhkar") + ":VOL-127,"
                + sharedOpenTeamPage.getUserMailID("Rajesh Patil") + ":VOL-127,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn(data.get("TeamMember1UserName"), data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.acceptInviteAndJoinTeam();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-46,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                +  UserMailID+ ":VOL-130,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-132");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("maheshm", data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.acceptInviteAndJoinTeam();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-46,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                +  UserMailID+ ":VOL-130,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-132");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("rajeshp", data.get("Admin-Pass"));
        overviewPage.clickVolLink();
        sharedOpenTeamPage.clickOnYourVol();
        adminTest.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.acceptInviteAndJoinTeam();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-46,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                +  UserMailID+ ":VOL-130,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-132");
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 26, groups = { "Bigco", "Sanity" })
    @Title("Creating Test case for admin search and apply for opportunity")
    @Features("Volunteering")
    @Stories({ "Creating Test case for admin search and apply for opportunity" })
    @Description("Creating  testing case for search opp form admin side apply on behalf and apply for that opportunity")
    public void test_addSearchAndApplyOpp(@Parameter Map<String, String> data) throws Exception {
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.enterStartDts(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.checkAddOwnTag("Education");
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn(data.get("Admin-User"), data.get("Admin-Pass"));
        AdminVolTest adminPage = new AdminVolTest(driver);
        adminPage.switchToAdmin();
        overviewPage.clickOnAdminOpp();
        adminPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        sharedOpenTeamPage.enterTeamLimit(data.get("Team_Size"));
        sharedOpenTeamPage.enterMinAndMaxTeamSize(data.get("MinTeamSize"), data.get("MaxTeamSize"));
        sharedOpenTeamPage.clickOnSaveButton();
        adminPage.moveOppToStage3Admin();
        adminPage.moveOppToStage4Admin();
        Thread.sleep(2000);
        mail.validateEMailLog(UserMailID + ":VOL-120");
        adminPage.clickOnAdminVolLink();
        mail.executeScriptToDeleteEmailLog();
        adminPage.clickOnAdminApplyOnBehalfOpp();
        adminPage.SearchEmpOnPagination(data.get("LoggedInUserName"), "Staff number");
        adminPage.clickApplyOnLink();
        adminPage.searchOpp(data.get("Opp_Title"), "Opportunity title");
        adminPage.clickOnGoButton();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTitleWithTimeStamp);
        adminPage.clickOnApplyButton();
        adminPage.clickOnTermsAndCondition();
        adminPage.clickonContinueBtn();
        adminPage.clickOnTermsAndCondition();
        adminPage.clickonContinueBtn();
        adminPage.checkAppRiskAssesmentForm();
        adminPage.clickOnContinueButton(6);
        adminPage.clickOnConfirm();
        adminPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(UserMailID + ":VOL-12," + UserMailID + ":VOL-53,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14"));
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 4, groups = { "Bigco", "HSBC", "YBS", "ELC", "Sanity" })
    @Title("Opportunity Move Back For  Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Opportunity Move Back For  Open Team Opportunity" })
    @Description("This test case is used for opportunity move back for  open team opportunity")
    public void test_OpportunityMoveBack(@Parameter Map<String, String> data) throws Exception {
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String opptitle = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(opptitle);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(opptitle);
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        mail.validateEMailLog(UserMailID + ":VOL-120");
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(-2));
        Thread.sleep(2000);
        sharedOpenTeamPage.clearApplyByDate();
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.verifyWarningMsg("Opportunity will be moved to stage 6");
        Thread.sleep(2000);
        sharedOpenTeamPage.clickOnSaveButton();
        Thread.sleep(2000);
        sharedOpenTeamPage.verifyStageNo("6");
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.clearApplyByDate();
        sharedOpenTeamPage.clickOnSaveButton();
        Thread.sleep(2000);
        sharedOpenTeamPage.verifyStageNo("4");
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(0));
        sharedOpenTeamPage.clearApplyByDate();
        sharedOpenTeamPage.clickOnSaveButton();
        Thread.sleep(2000);
        sharedOpenTeamPage.verifyStageNo("5");
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 4, groups = { "HSBC", "Sanity" })
    @Title("Application Move Back For  Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Application Move Back For  Open Team Opportunity" })
    @Description("This test case is used for application move back for  open team opportunity")
    public void test_ApplicationMoveBack(@Parameter Map<String, String> data) throws Exception {
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String opptitle = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(opptitle);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(15));
        sharedOpenTeamPage.checkEndDateCheckBox();
        sharedOpenTeamPage.selectEndDates(sharedOpenTeamPage.getCurrentDate(20));
        sharedOpenTeamPage.checkCanChooseCheckBox();
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(opptitle);
        adminTest.moveOppToStage3Admin();
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(-5));
        Thread.sleep(2000);
        sharedOpenTeamPage.checkEndDateCheckBox();
        sharedOpenTeamPage.selectEndDates(sharedOpenTeamPage.getCurrentDate(10));
        sharedOpenTeamPage.clearApplyByDate();
        Thread.sleep(2000);
        sharedOpenTeamPage.clickOnSaveButton();
        Thread.sleep(2000);
        adminTest.moveOppToStage4Admin();
        mail.validateEMailLog(UserMailID + ":VOL-120");
        adminTest.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        sharedOpenTeamPage.clickVolLink();
        sharedOpenTeamPage.clickOnSearchOppLink();
        sharedOpenTeamPage.openSeachOppWithPagination(opptitle);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        sharedOpenTeamPage.selectAdditionalTermsCondition();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen(); // 48 to 49
        sharedOpenTeamPage.validateOppCreation();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-120,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                +  sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID())+":VOL-53,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
        adminTest.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        adminTest.switchToAdmin();
        overviewPage.clickOnApplicationSearch();
        sharedOpenTeamPage.enterSearchTxt(opptitle);
        sharedOpenTeamPage.clickOnGotoBtn();
        adminTest.clickOnApplication(opptitle);
        sharedOpenTeamPage.estimatedHours("1", "2");
        sharedOpenTeamPage.estimatedPersonalHours("2", "1");
        // sharedOpenTeamPage.enterStartDate("22 May 2019");
        sharedOpenTeamPage.enterStartDate(sharedOpenTeamPage.getCurrentDate(-3));
        Thread.sleep(2000);
        sharedOpenTeamPage.enterEndDate(sharedOpenTeamPage.getCurrentDate(-2));
        // sharedOpenTeamPage.enterEndDate("2 Jul 2019");
        sharedOpenTeamPage.clickOnSaveButton();
        sharedOpenTeamPage.enterStartDate(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.enterEndDate(sharedOpenTeamPage.getCurrentDate(2));
        mail.executeScriptToDeleteEmailLog();
        sharedOpenTeamPage.clickOnSaveButton();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID())+":VOL-53,");
        sharedOpenTeamPage.signOut();

    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 28, groups = { "HSBC", "Sanity" })
    @Title(" Admins to have the ability to edit their own Opportunities")
    @Features("Volunteering")
    @Stories({ " Admins to have the ability to edit their own Opportunities" })
    @Description("This test case is  Admins to have the ability to edit their own applications")
    public void test_OpenTeamEditApplication(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        Overview overviewPage = new Overview(driver);
        AdminVolTest adminPage = new AdminVolTest(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitle = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitle);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.clickOnAdminVolLink();
        overviewPage.clickOnAdminOpp();
        adminPage.openSeachOppWithPagination(oppTitle);
        adminPage.editApplicationBasedOnRole(data.get("Objective"), data.get("Estimated_Hours"),
                data.get("Estimated_Min"));
        sharedOpenTeamPage.oppTitle("Test");
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.clickOnSaveButton();
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 30, groups = { "Validation" })
    @Title("Validate all blank fields for open team opportunity")
    @Features("Volunteering")
    @Description("Creating an Open Team Opportunity and Validate all blank fields for open team opportunity")
    @Stories({ "Creating an Open Team Opportunity and Validate all blank fields for open team opportunity" })
    public void test_ValidateBlankFieldTeamOpp(@Parameter Map<String, String> data) throws InterruptedException {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.validateOppTitle("Please provide a title for the volunteering opportunity");
        sharedOpenTeamPage.validateCharityName("Please enter an organisation");
        sharedOpenTeamPage.validateStartDate("Please enter the opportunity start date");
        sharedOpenTeamPage.validateStartAndEndTime("Please enter end time");
        sharedOpenTeamPage.validateDescription("Please enter the description");
        sharedOpenTeamPage.validateContactDetails("Please enter a contact name", "Please enter a contact phone number",
                "Please enter email");
    }

    // @Test(dataProvider = "getValidationTestData", priority = 14, groups = {
    // "Validation" })
    @Title("Validating Start Date fields for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start Date fields for Open Team Opportunity" })
    @Description("This test case is used for Validating Start Date fields for Open Team Opportunity")
    public void test_ValidateStartDateOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.oppTitle(data.get("Opp_Title"));
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.validateStartDate("Please enter start date in correct format");
        System.out.println("Validation of start date  fields for open Team opp successfully");
    }

    @Test(dataProvider = "getValidationTestData", priority = 15, groups = { "Validation" })
    @Title("Validating Start Date fields for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Start time And End time fields for Open Team Opportunity" })
    @Description("This test case is used for Validating Start time And End time fields for Open Team Opportunity")
    public void test_ValidateStartAndEndTimeOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimestamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimestamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.enterStartDts(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.enterStartAndEndTimeOpen(data.get("startTime"), data.get("endTime"));
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.validateStartAndEndTime(data.get("invalidEndDate"));
    }

    @Test(dataProvider = "getValidationTestData", priority = 16, groups = { "Validation" })
    @Title("Validating Contact Email for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Contact Email fields for Open Team Opportunity" })
    @Description("This test case is used for Validating Contact Email for Open Team Opportunity")
    public void test_ValidateContactEmailOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTitleWithTimestamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTitleWithTimestamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.enterStartDts(sharedOpenTeamPage.getCurrentDate(1));
        sharedOpenTeamPage.setVirtualVol();
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("invalidMail"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.validateContactEmail(data.get("invalidMailMsg"));
    }

    @Test(dataProvider = "getValidationTestData", priority = 17, groups = { "Validation" })
    @Title("Validating Team Member Size Field for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Team Member Size fields for Open Team Opportunity" })
    @Description("This test case is used for Validating Team Member Size for Open Team Opportunity")
    public void test_ValidateTeamSizeOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.enterStartAndEndTimeOpen(data.get("Start_Time"), data.get("End_Time"));
        sharedOpenTeamPage.enterApplyByForOppAdd(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.setVirtualVol();
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.enterTeamSize(data.get("teamCount"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("ContactName"), data.get("ContactNumber"),
                data.get("ContactMail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided(data.get("trainingDetails"));
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.validateMaxTeamSizeField(data.get("teamMemberWarning"));
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 4, groups = { "HSBC", "Sanity", "VG111", "ABC" })
    @Title("Provide Feedback On 5th stage for  Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Provide Feedback On 5th stage for  Open Team Opportunity" })
    @Description("This test case is used for Provide Feedback On 5th stage for  Open Team Opportunity")
    public void test_provideFeedback(@Parameter Map<String, String> data) throws Exception {
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        ContentRecordOpportunity recordTeamPage = new ContentRecordOpportunity(driver);
        String opptitle = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(opptitle);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        sharedOpenTeamPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"), data.get("TimeOfday"));
        sharedOpenTeamPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        sharedOpenTeamPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndFinish();
        sharedOpenTeamPage.validateOppCreation();
        String UserMailID = sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID());
        mail.validateEMailLog(sharedOpenTeamPage.getOppAdminMail() + ":VOL-119");
        sharedOpenTeamPage.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("sadmin", "sadmin");
        sharedOpenTeamPage.switchToAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(opptitle);
        adminTest.moveOppToStage3Admin();
        Thread.sleep(1000);
        sharedOpenTeamPage.clearApplyByDate();
        sharedOpenTeamPage.clickOnSaveButton();
        Thread.sleep(1000);
        adminTest.moveOppToStage4Admin();
        // mail.validateEMailLog(UserMailID+":VOL-120");
        adminTest.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        sharedOpenTeamPage.clickVolLink();
        sharedOpenTeamPage.clickOnSearchOppLink();
        sharedOpenTeamPage.openSeachOppWithPagination(opptitle);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        sharedOpenTeamPage.selectAdditionalTermsCondition();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        sharedOpenTeamPage.validateOppCreation();
        String refNo = sharedOpenTeamPage.getApplicationRefNo();
        mail.validateEMailLog(sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-12,"
                + sharedOpenTeamPage.getUserPrefMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-53,"
                + sharedOpenTeamPage.getuserLineMangerMailID(sharedOpenTeamPage.getLoggedInUserID()) + ":VOL-13,"
                + data.get("Contact") + ":VOL-14");
        adminTest.signOut();
        mail.executeScriptToDeleteEmailLog();
        new Login(driver).doLogIn("sadmin", "sadmin");
        adminTest.switchToAdmin();
        overviewPage.clickOnApplicationSearch();
        sharedOpenTeamPage.enterSearchTxt(opptitle);
        sharedOpenTeamPage.clickOnGotoBtn();
        adminTest.clickOnApplication(opptitle);
        sharedOpenTeamPage.estimatedHours("1", "2");
        sharedOpenTeamPage.estimatedPersonalHours("2", "1");
        sharedOpenTeamPage.clickOnSaveButton();
        sharedOpenTeamPage.updateVolApplicationStage(refNo);
        Thread.sleep(1000);
        driver.navigate().refresh();
        Thread.sleep(1000);
        recordTeamPage.setTeamFeedback();
        sharedOpenTeamPage.clickOnSaveButton();
        mail.validateEMailLog(UserMailID + ":VOL-15," + sharedOpenTeamPage.getuserLineMangerMailID(UserMailID)
                + ":VOL-16," + sharedOpenTeamPage.getMerchandiseMailID() + ":VOL-141");
    }

    // @Test(dataProvider = "getValidationTestData", priority = 17, groups = {
    // "Validation" })
    @Title("Validating Estimated work hours and personal hours for Open Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Estimated work hours and personal hours for Open Team Opportunity" })
    @Description("This test case is used for Validating Estimated work hours and personal hours for Open Team Opportunity")
    public void test_ValidateEstimatedWorkHoursOpenTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.enterStartAndEndTimeOpen(data.get("Start_Time"), data.get("End_Time"));
        sharedOpenTeamPage.enterApplyByForOppAdd(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.setVirtualVol();
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.validateMaxTeamSizeField("Team size can not be less than 1");
    }

    @DataProvider(name = "getTestOpenTeamData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "UserOpenTeam.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }

    @DataProvider(name = "getOpenTeamTestData")
    public Object[][] getOppTestData1() {
        return Util.getTestData(BasePage.getVolTestData() + "openTestData.xlsx");
    }

}
