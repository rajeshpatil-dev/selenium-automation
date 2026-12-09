package com.givingforce.automation.cx;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.cx.CxOverview;
import com.givingforce.automation.pages.cx.DataEntry;
import com.givingforce.automation.pages.cx.Records;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestUserVolCX extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestUserVolCX.class);

    /*
     * Modification History : Date of change : 9-Oct-18 Usage : This method is
     * used for Creating cx record for Volunteering Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Barclays", "BritishGas", "CaptureX" }, priority = 1, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Create Vol CX Record from User Side" })
    @Title("Create Vol CX Record from User Side")
    @Description("This test case is used for creating  Vol CX Record from User Side")
    public void test_createVolCXRecord(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.AccessablityTesting(driver, "createCXManualRecordFromUserSide", dataentry.getCurrentPageUrl());
        dataentry.executeFileToGetCss(dataentry.getCurrentPageUrl(), "D:\\Appium\\createUsersidecxRecord.json");
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        mail.validateEMailLog("dhruva.mulay@givingforce.com" + ":CX-227");
    }

    /*
     * Modification History : Date of change :9-Oct-18 Usage : This method is
     * used for Creating cx record with Apply on Behalf opportunity for
     * Volunteering Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Barclays", "YBS", "BritishGas" }, priority = 3, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Create Vol CX Record with Apply on behalf opp from User Side" })
    @Title("Create Vol CX Record with  Apply on behalf  opp from User Side")
    @Description("This test case is used for creating  Vol CX Record with Apply on behalf opp from User Side")
    public void test_createVolCXRecordApplyOnBehalf(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectSomeoneelse(data.get("another_user"));
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.AccessablityTesting(driver, "createCXManualRecordFromUserOnBehalf", dataentry.getCurrentPageUrl());
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        mail.validateEMailLog("dhruva.mulay@givingforce.com" + ":CX-227");
    }

    /*
     * Modification History : Date of change :10-Oct-18 Usage : This method is
     * used for Edit cx record opportunity for Volunteering Modified By :Ashwini
     * Ghuge
     */
    @Test(groups = { "Bigco", "Barclays", "YBS", "BritishGas",
            "CaptureX" }, priority = 4, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Edit Vol CX Record from User Side" })
    @Title("Edit Vol CX Record from User Side")
    @Description("This test case is used for Edit  Vol CX Record from User Side")
    public void test_editVolCXRecord(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea("Bigco-UK");
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitle);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(500);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        dataentry.clickOnEditRecordLink();
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(2));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(3));
        String newOppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(newOppTitle);
        dataentry.AccessablityTesting(driver, "editCXManualRecordFromUser1", dataentry.getCurrentPageUrl());
        dataentry.executeFileToGetCss(dataentry.getCurrentPageUrl(), "D:\\Appium\\editUsersidecxRecord.json");
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.AccessablityTesting(driver, "editCXManualRecordFromUser2", dataentry.getCurrentPageUrl());
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        mail.validateEMailLog("dhruva.mulay@givingforce.com" + ":CX-227");
    }

    /*
     * Modification History : Date of change :10-Oct-18 Usage : This method is
     * used for cancle-uncancel cx application from user side Modified By
     * :Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Barclays", "YBS", "CaptureX" }, priority = 5, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Cancle-Uncancel CX Application From Admin Side" })
    @Title("Cancle-Uncancel CX Application From Admin Side")
    @Description("This test case is used for Cancle-Uncancel CX Application From Admin Side")
    public void test_CancleCXAppFromAdmin(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitle);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        dataentry.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchRecord(oppTitle);
        recordPage.cancelAppMail(data.get("cancelMailMsg"), data.get("uncancelMsg"));
        dataentry.executeFileToGetCss(dataentry.getCurrentPageUrl(), "D:\\Appium\\cancelUsersidecxRecord.json");
        mail.validateEMailLog("kapil.aundhkar@givingforce.com" + ":CX-260.1");
    }

    /*
     * Modification History : Date of change :12-Oct-18 Usage : This method is
     * used for Validation of cx application from user side Modified By :Ashwini
     * Ghuge
     */
    @Test(groups = { "Validation", "CaptureX" }, priority = 6, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Validation of  CX Application From User Side" })
    @Title("Validation of  CX Application From User Side")
    @Description("This test case is used for Validating of  CX Application From User Side")
    public void test_ValidateCXApp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.clickOnContinueButton();
        dataentry.validateActivityName(data.get("activityNameValidation"));
        dataentry.validateCharityName(data.get("charityNameValidation"));
        dataentry.validateActivityStartDate(data.get("startdateValidation"));
        dataentry.validateActivityEndDate(data.get("enddateValidation"));
        dataentry.validateRecordPageCodingTheme(data.get("codingtagValidation"));
    }

    /*
     * Modification History : Date of change :12-Oct-18 Usage : This method is
     * used for Validation of Activity dates in Cx-Vol Record Application
     * Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Validation", "CaptureX" }, priority = 7, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Validation of  Activity dates in Cx-Vol Record Application" })
    @Title("Validation of  Activity dates in Cx-Vol Record Application")
    @Description("This test case is used for Validation of  Activity dates in Cx-Vol Record Application")
    public void test_ValidateActivityDatesCXApp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea("Bigco-UK");
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.checkInvalidDate(data.get("invalidStartDate"), data.get("startdate"));
        dataentry.checkInvalidDate(data.get("invalidEndDate"), data.get("enddate"));
        dataentry.clickOnContinueButton();
        dataentry.validateActivityStartDate("Please enter activity start date in valid format");
        dataentry.validateActivityEndDate("Please enter activity end date in valid format");
    }

    /*
     * Modification History : Date of change :12-Oct-18 Usage : This method is
     * used for Validation of vol questionair in Cx-Vol Record Application
     * Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Validation", "CaptureX" }, priority = 8, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Validation of  Vol questionair in Cx-Vol Record Application" })
    @Title("Validation of Vol questionair in Cx-Vol Record Application")
    @Description("This test case is used for Validation of  Vol questionair in Cx-Vol Record Application")
    public void test_ValidateVolQuestionairCXApp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea("Bigco-UK");
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.clickOnContinueButton();
        dataentry.validateErrorOnPage("Question: 'Project Number' is mandatory");
    }

    @Test(groups = { "Bigco", "CaptureX" }, priority = 9, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Cx query data Record from Admin  Side" })
    @Title("Cx query  data Record from Admin Side")
    @Description("This test case is used for cx query  data Record from Admin Side")
    public void test_createCxQueryData(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitle);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        dataentry.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchRecord(oppTitle);
        recordPage.executeDbScriptToApproveCharity(data.get("cx_cronFlag"));
        recordPage.executeCron(data.get("cx_cronId"));
        Thread.sleep(1000);
        String refNo = recordPage.getRefNo();
        recordPage.queryData();
        mail.validateEMailLog("kapil.aundhkar@givingforce.com" + ":CX-262.1");
        recordPage.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        overviewPage.openOverviewPage();
        recordPage.clickOnFixRecordLink();
        recordPage.clickOnFixLink(refNo);
        dataentry.executeFileToGetCss(dataentry.getCurrentPageUrl(), "D:\\Appium\\queryDataUsersidecxRecord.json");
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();

    }

    @Test(groups = { "Bigco", "Barclays", "YBS", "CaptureX" }, priority = 10, dataProvider = "getCXVolTestData")
    @Features("CaptureX")
    @Stories({ "Create Vol CX Record with Apply on behalf opp from Admin Side" })
    @Title("Create Vol CX Record with Apply on behalf opp from Admin Side")
    @Description("This test case is used forCreate Vol CX Record with Apply on behalf opp from Admin Side")
    public void test_createCxRecordFromAdmin(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectSomeoneelse(data.get("anotherUser"));
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
    }

    /*
     * Modification History : Ticket: AU-191 Date of change :26-Oct-18 Usage :
     * This test case is for setting or unsetting as favourite to the record
     * applicationin CX module Modified By :Himanshu Kulkarni
     */
    @Test(dataProvider = "getCXVolTestData", priority = 11, groups = { "Bigco", "CaptureX" })
    @Features("CaptureX")
    @Stories({ "Vol CX record set/unset favorite " })
    @Title("Vol CX record set/unset favorite ")
    @Description("This test case is for adding a flag to the record applicationin CX module")
    public void test_volCXRecordSetUnsetFavourite(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In CX record application setting unsetting as favorite method");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTileWithTimeStamp = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTileWithTimeStamp);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchApp(oppTileWithTimeStamp);
        dataentry.adminSetUnsetFavorite(oppTileWithTimeStamp, "set");
        overviewPage.clickOnRecordslink();
        recordPage.searchApp(oppTileWithTimeStamp);
        dataentry.adminSetUnsetFavorite(oppTileWithTimeStamp, "unset");
        dataentry.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
    }

    /*
     * Modification History : Ticket: AU-242 Date of change :26-Dec-18 Usage :
     * This test case is for moving record application to the last stage in CX
     * module Modified By :Ashwini Ghuge
     */
    @Test(dataProvider = "getCXVolTestData", priority = 12, groups = { "Barclays", "YBS", "Bigco", "CaptureX" })
    @Features("CaptureX")
    @Stories({ "Vol CX record application movement " })
    @Title("Vol CX record application movement ")
    @Description("This test case is for moving the record application to the last stage")
    public void test_volCXRecordAppMovement(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In CX record application movement method");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitleWithTimeStamp = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitleWithTimeStamp);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchRecord(oppTitleWithTimeStamp);
        recordPage.executeDbScriptToApproveCharity(data.get("cx_cronFlag"));
        recordPage.executeCron(data.get("cx_cronId"));
        Thread.sleep(1000);
        recordPage.moveCXApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        recordPage.checkNotyMessage(data.get("reviewStage"));
        recordPage.signOut();
        new Login(driver).doLogIn(data.get("approverName"), "sadmin");
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchRecord(oppTitleWithTimeStamp);
        recordPage.moveCXApplicationToStage4(data.get("authoriseStage"));
        recordPage.signOut();
        new Login(driver).doLogIn(data.get("authoriserName"), "sadmin");
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchRecord(oppTitleWithTimeStamp);
        recordPage.moveCXApplicationToStage5(data.get("completedStage"));
    }

    /*
     * Modification History : Ticket: AU-192 Date of change :29-Oct-18 Usage :
     * This test case is for exporting the record applicationin to Excel and CSV
     * in CX module Modified By :Himanshu Kulkarni
     */
    @Test(dataProvider = "getCXVolTestData", priority = 13, groups = { "Bigco", "CaptureX" })
    @Features("CaptureX")
    @Stories({ "Vol CX record export to excel and csv" })
    @Title("Vol CX record export to excel and csv")
    @Description("This test case is for exporting the record applicationin to Excel and CSV in CX module")
    public void test_volCXRecordExportExcelCsv(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In CX record application exporting the record applicationin to Excel and CSV method");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTileWithTimeStamp = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTileWithTimeStamp);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchApp(oppTileWithTimeStamp);
        recordPage.exportToExcel();
        recordPage.exportToCsv();
        dataentry.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
    }

    /*
     * Modification History : Ticket: AU-190 Date of change :25-Oct-18 Usage :
     * This test case is for adding a flag to the record applicationin CX module
     * Modified By :Himanshu Kulkarni
     */
    @Test(dataProvider = "getCXVolTestData", priority = 14, groups = { "Bigco", "CaptureX" })
    @Features("CaptureX")
    @Stories({ "Vol CX   add flag" })
    @Title("Vol CX record add flag")
    @Description("This test case is for adding a flag to the record applicationin CX module")
    public void test_volCXRecordAddFlag(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In CX record application adding flag method");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTileWithTimeStamp = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTileWithTimeStamp);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.selectCostAndContribution("Charitable", "100", "Equipment (e.g. Used company laptops)",
                "Other leverage");
        dataentry.clickOnContinueButton();
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("adminUser"), data.get("adminPass"));
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        dataentry.executeFileToGetCss(dataentry.getCurrentPageUrl(), "D:\\Appium\\addFlagAdminsidecxRecord.json");
        recordPage.adminAddFlag(oppTileWithTimeStamp, data.get("Flag"));
    }

    @DataProvider(name = "getCXVolTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getCXTestData() + "UserVOLCX.xlsx");
    }
}
