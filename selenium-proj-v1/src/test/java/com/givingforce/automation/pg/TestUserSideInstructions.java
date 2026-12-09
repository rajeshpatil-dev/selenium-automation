package com.givingforce.automation.pg;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.pg.PgOverview;
import com.givingforce.automation.pages.pg.PgReqList;
import com.givingforce.automation.pages.pg.PgReqNew;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestUserSideInstructions extends BaseTest {
    Logger LOGGER = Logger.getLogger(TestUserSideInstructions.class);

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for creating PG request from user side (to organization) Modified By
     * : Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Create", "PG" }, priority = 1, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Create PG request from user side ")
    @Stories({ "Create PG request from user side " })
    @Description("This test case is used for creating PG request from user side ")
    public void test_CreatePGRequestFromUserSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.openOverviewPage();
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        PgReqNew requestPage = overviewPage.clickDonate();
        requestPage.inactivePayrollInstruction();
        requestPage.whereToDonateMethod(data.get("donationType"), data.get("charityName"));
        requestPage.enterAmount(data.get("Amount"));
        requestPage.enterNote(data.get("InsNote"));
        requestPage.enterInstructionType(data.get("InstructionType"));
        requestPage.AccessablityTesting(driver, "createPGReqFromUserSide", requestPage.getCurrentPageUrl());
        requestPage.executeFileToGetCss(requestPage.getCurrentPageUrl(), "D:\\Appium\\createUsersidePg.json");
        requestPage.clickOnCntButton();
        requestPage.clickOnPreferences(data.get("PreferenceType"));
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-194");
        requestPage.inactivePayrollInstruction();
    }

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for creating PG request from user side (to organization) Modified By
     * : Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Create", "PG" }, priority = 2, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Edit  PG request from user side")
    @Stories({ "Edit PG request from user side" })
    @Description("This test case is used for editing PG request from user side")
    public void test_EditPGRequestFromUserSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.openOverviewPage();
        PgReqNew requestPage = overviewPage.clickDonate();
        requestPage.inactivePayrollInstruction();
        requestPage.whereToDonateMethod(data.get("donationType"), data.get("charityName"));
        requestPage.enterAmount(data.get("Amount"));
        requestPage.enterNote(data.get("InsNote"));
        requestPage.enterInstructionType(data.get("InstructionType"));
        requestPage.clickOnCntButton();
        requestPage.clickOnPreferences(data.get("PreferenceType"));
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        String refNo = requestPage.getAppNumberOnThankyou();
        PgReqList listPage = overviewPage.clickYourInstrction();
        listPage.actionDropDown(data.get("ActionDropDown"), refNo);
        requestPage.enterAmount(data.get("UpdatedAmount"));
        requestPage.enterNote(data.get("UpdatedNote"));
        requestPage.AccessablityTesting(driver, "editPGReqFromUserSide1", requestPage.getCurrentPageUrl());
        requestPage.clickOnNextBtn();
        requestPage.AccessablityTesting(driver, "editPGReqFromUserSide2", requestPage.getCurrentPageUrl());
        requestPage.clickOnContinueBtn();
        requestPage.AccessablityTesting(driver, "editPGReqFromUserSide3", requestPage.getCurrentPageUrl());
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        requestPage.inactivePayrollInstruction();
    }

    @Test(groups = { "Bigco", "Create", "PG" }, priority = 3, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("PG-Create PFH request from user side")
    @Stories({ "PG-Create PFH request from user side" })
    @Description("This test case is used for creating PFH request from user side")
    public void test_CreatePFHRequestFromUserSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.openOverviewPage();
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        overviewPage.clickSignupPennisForHeven();
        PgReqNew pfhPage = new PgReqNew(driver);
        pfhPage.inactivePayrollInstruction();
        pfhPage.clickOnParticipateCheckBox();
        pfhPage.AccessablityTesting(driver, "createPFHReqFromUserSide", pfhPage.getCurrentPageUrl());
        pfhPage.executeFileToGetCss(pfhPage.getCurrentPageUrl(), "D:\\Appium\\createUsersidePfh.json");
        pfhPage.clickOnNextBtn();
        pfhPage.clickOnPreferences("Post");
        pfhPage.clickOnContinueBtn();
        pfhPage.submitYourInstBtn();
        pfhPage.validateOppCreation();
        mail.validateEMailLog(pfhPage.getUserPrefMailID(pfhPage.getLoggedInUserID()) + ":PG-197");
        String refNo = pfhPage.getAppNumberOnThankyou();
        PgReqList listPage = overviewPage.clickYourInstrction();
        listPage.actionDropDown("Cancel", refNo);
        pfhPage.executeFileToGetCss(pfhPage.getCurrentPageUrl(), "D:\\Appium\\cancelUsersidePfh.json");
        pfhPage.clickOnConfirmationChkBx();
        pfhPage.clickOnContinueButton();
        pfhPage.inactivePayrollInstruction();

    }

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for Validating blank fields from user side pg application : Ashwini
     * Ghuge
     */
    @Test(groups = { "Create", "PG", "Validation" }, priority = 4, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Validate Blank fields  In PG request from user side ")
    @Stories({ "Validate Blank fields  In PG request from user side " })
    @Description("This test case is used for validating blank fields in PG request from user side")
    public void test_ValidatePGRequestFromUserSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.openOverviewPage();
        PgReqNew requestPage = overviewPage.clickDonate();
        requestPage.whereToDonateMethod(data.get("donationType"), data.get("charityName"));
        requestPage.enterAmount("-1");
        requestPage.enterNote(data.get("InsNote"));
        requestPage.enterInstructionType(data.get("InstructionType"));
        requestPage.clickOnCntButton();
        requestPage.validateAmountMsg("Enter valid amount you wish to donate");
    }

    @DataProvider(name = "getPGTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getPGTestData() + "PgTestData.xlsx");
    }
}
