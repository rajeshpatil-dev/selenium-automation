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

public class TestUserMFCX extends BaseTest {

    Logger LOGGER = Logger.getLogger(TestUserMFCX.class);

    @Test(groups = { "Bigco", "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 1, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Create MF CX Record from User Side" })
    @Title("Create MF CX Record from User Side")
    @Description("This test case is used for creating  MF CX Record from User Side")
    public void test_createMFCXRecord(@Parameter Map<String, String> data) throws Exception {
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
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.AccessablityTesting(driver, "createCXMFManualRecordFromUserSide", dataentry.getCurrentPageUrl());
        dataentry.clickOnContinueButton();
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(700);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        mail.validateEMailLog("dhruva.mulay@givingforce.com" + ":CX-227");
    }

    @Test(groups = { "Bigco", "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 2, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Create MF CX Record with suggest charity from User Side" })
    @Title("Create MF CX Record  with suggest charity from User Side")
    @Description("This test case is used for creating  MF CX Record   with suggest charity from User Side")
    public void test_createMFCXRecordwithSuggestCharity(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName("charity");
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
    }

    @Test(groups = { "Bigco", "Barclays", "BritishGas", "CaptureX", "YBS" }, priority = 3, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Create Admin on Behalf MF CX Record from User Side" })
    @Title("Create Admin on Behalf MF CX Record from User Side")
    @Description("This test case is used for creating Admin on Behalf   MF CX Record from User Side")
    public void test_createMFCXRecordAdminOnBehalf(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea("Bigco-UK");
        dataentry.selectSomeoneelse(data.get("another_user"));
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.AccessablityTesting(driver, "createCXMFManualRecordFromUserOnBehalf", dataentry.getCurrentPageUrl());
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        mail.validateEMailLog("dhruva.mulay@givingforce.com" + ":CX-227");
    }

    /*
     * Modification History : Date of change :11-Oct-18 Usage : This method is
     * used for Edit cx record opportunity for MF Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Barclays", "BritishGas", "CaptureX", "YBS" }, priority = 4, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Edit MF CX Record from User Side" })
    @Title("Edit MF CX Record from User Side")
    @Description("This test case is used for Edit  MF CX Record from User Side")
    public void test_editMFCXRecord(@Parameter Map<String, String> data) throws Exception {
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
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitle);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        dataentry.clickOnEditRecordLink();
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(2));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(3));
        String newOppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(newOppTitle);
        dataentry.clickOnContinueButton();
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        mail.validateEMailLog("dhruva.mulay@givingforce.com" + ":CX-227");
    }

    /*
     * Modification History : Date of change :10-Oct-18 Usage : This method is
     * used for cancle-Uncancel cx application from user side Modified By
     * :Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Barclays", "BritishGas", "CaptureX", "YBS" }, priority = 5, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Cancle-Uncancel MF CX Application From Admin Side" })
    @Title("Cancle-Uncancel MF  CX Application From Admin Side")
    @Description("This test case is used for Cancle-Uncancel MF CX Application From Admin Side")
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
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitle = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitle);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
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
        recordPage.cancelAppMail(data.get("cancelMailMsg"), data.get("uncancelMsg"));
        mail.validateEMailLog("kapil.aundhkar@givingforce.com" + ":CX-260.1");
    }

    /*
     * Modification History : Date of change :12-Oct-18 Usage : This method is
     * used for Validation of cx application from user side Modified By :Ashwini
     * Ghuge
     */
    @Test(groups = { "Validation", "CaptureX" }, priority = 6, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Validation of  CX-MF Application From User Side" })
    @Title("Validation of  CX-MF Application From User Side")
    @Description("This test case is used for Validating of  CX -MF Application From User Side")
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
     * used for Validation of Activity dates in Cx-MF Record Application
     * Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Validation", "CaptureX" }, priority = 7, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Validation of  Activity dates in Cx-MF Record Application" })
    @Title("Validation of  Activity dates in Cx-MF Record Application")
    @Description("This test case is used for Validation of  Activity dates in Cx-MF Record Application")
    public void test_ValidateActivityDatesCXApp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.checkInvalidDate(data.get("invalidStartDate"), data.get("startdate"));
        dataentry.checkInvalidDate(data.get("invalidEndDate"), data.get("enddate"));
        dataentry.clickOnContinueButton();
        dataentry.validateActivityStartDate("Please enter activity start date in valid format");
        dataentry.validateActivityEndDate("Please enter activity end date in valid format");
    }

    /*
     * Modification History : Date of change :12-Oct-18 Usage : This method is
     * used for Validation of MF questionair in Cx-MF Record Application
     * Modified By :Ashwini Ghuge
     */
    @Test(groups = { "Validation", "CaptureX" }, priority = 8, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Validation of  Vol questionair in Cx-MF Record Application" })
    @Title("Validation of Vol questionair in Cx-MF Record Application")
    @Description("This test case is used for Validation of  Vol questionair in Cx-MF Record Application")
    public void test_ValidateVolQuestionairCXApp(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        dataentry.clickOnContinueButton();
        dataentry.clickOnContinueButton();
        dataentry.validateErrorOnPage("Question: 'Project Number' is mandatory");
    }

    @Test(groups = { "Bigco", "Barclays", "CaptureX", "YBS", "BritishGas" }, priority = 9, dataProvider = "getMFCXData")
    @Features("CaptureX")
    @Stories({ "Create MF CX Record  from Admin Side" })
    @Title("Create Mf CX Record  from Admin Side")
    @Description("This test case is used for Create MF CX Record  from Admin Side")
    public void test_createCxRecordFromAdmin(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        dataentry.setNameTheActivityTextField(data.get("Opp_Title"));
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
    }

    /*
     * Modification History : Ticket: AU-242 Date of change :26-Dec-18 Usage :
     * This test case is for moving cx application from 1st stage to 5th stage
     * module Modified By :Ashwini Ghuge
     */
    @Test(dataProvider = "getMFCXData", priority = 10, groups = { "Barclays", "YBS", "Bigco", "CaptureX" })
    @Features("CaptureX")
    @Stories({ "CX record application movement with MF Rule " })
    @Title("CX record application movement with MF Rule ")
    @Description("This test case is for moving the cx record application with mf rule to the last stage")
    public void test_CXApplicationMovementWithMfRule(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from User Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("UserName"), data.get("password"));
        overviewPage.openOverviewPage();
        DataEntry dataentry = overviewPage.clickOnDataEntrylink();
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.setChooseProgrammesDropDownListField(data.get("mf_program_rule"));
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(1));
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(2));
        dataentry.enterCharityName(data.get("Charity_Name"));
        String oppTitleWithTimeStamp = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(oppTitleWithTimeStamp);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton();
        dataentry.mfQuestionair(data.get("Project Number"), data.get("RequestedAmt"), data.get("MatchedAmt"),
                data.get("Currency"));
        dataentry.clickOnContinueButton();
        Thread.sleep(1000);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        overviewPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        dataentry.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = overviewPage.clickOnRecordslink();
        recordPage.searchRecord(oppTitleWithTimeStamp);
        recordPage.executeDbScriptToApproveCharity(data.get("cx_cronFlag"));
        recordPage.executeCron(data.get("cx_cronId"));
        Thread.sleep(1000);
        recordPage.moveCXApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        recordPage.checkNotyMessage(data.get("reviewStage"));
        overviewPage.signOut();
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

    @DataProvider(name = "getMFCXData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getCXTestData() + "UserVOLCX.xlsx");
    }
}
