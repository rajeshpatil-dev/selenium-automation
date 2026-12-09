package com.givingforce.automation.pg;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.pg.AdminPgInstruction;
import com.givingforce.automation.pages.pg.PgOverview;
import com.givingforce.automation.pages.pg.PgReqList;
import com.givingforce.automation.pages.pg.PgReqNew;
import com.givingforce.automation.pages.pg.PgSchedule;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminSideInstructions extends BaseTest {
    Logger LOGGER = Logger.getLogger(TestAdminSideInstructions.class);

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for creating PG request from admin side Modified By : Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Create", "PG" }, priority = 1, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Try to create PG request on behalf of user from admin side.")
    @Stories({ "Try to create PG request on behalf of user from admin side." })
    @Description("This test case is used for creating  PG request on behalf of user from admin side.")
    public void test_CreatePGRequestFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AdminPgInstruction pgInstructions = overviewPage.clickOnPayrollInstruction();
        PgReqNew requestPage = new PgReqNew(driver);
        requestPage.inactivePayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        pgInstructions.clickOnSubmitPayrollBtn();
        requestPage.whereToDonateMethod("my charity account", data.get("charityName"));
        requestPage.enterAmount("1000");
        requestPage.enterNote("Note");
        requestPage.enterInstructionType("recurring");
        requestPage.executeFileToGetCss(requestPage.getCurrentPageUrl(), "D:\\Appium\\createAdminsidePg.json");
        requestPage.clickOnCntButton();
        requestPage.preferByTel();
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-38");
        requestPage.inactivePayrollInstruction();
    }

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for editing PG request from admin side Modified By : Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Edit", "PG" }, priority = 2, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Try to Edit PG request on behalf of user from admin side.")
    @Stories({ "Try to Edit PG request on behalf of user from admin side." })
    @Description("This test case is used for editing  PG request on behalf of user from admin side.")
    public void test_EditPGRequestFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        PgReqList listPage = new PgReqList(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AdminPgInstruction pgInstructions = overviewPage.clickOnPayrollInstruction();
        PgReqNew requestPage = new PgReqNew(driver);
        requestPage.inactivePayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        pgInstructions.clickOnSubmitPayrollBtn();
        requestPage.whereToDonateMethod("my charity account", data.get("charityName"));
        requestPage.enterAmount("1000");
        requestPage.enterNote("Note");
        requestPage.enterInstructionType("recurring");
        requestPage.clickOnCntButton();
        requestPage.preferByTel();
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-38");
        String refNo = requestPage.getAppNumberOnThankyou();
        overviewPage.clickOnPayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        requestPage.executeFileToGetCss(requestPage.getCurrentPageUrl(), "D:\\Appium\\modifyAdminsidePg.json");
        listPage.actionDropDown("Modify", refNo);
        requestPage.inactivePayrollInstruction();
    }

    @Test(groups = { "Bigco", "Edit", "PG" }, priority = 3, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Try to Cancel PG request on behalf of user from admin side.")
    @Stories({ "Try to Cancel PG request on behalf of user from admin side." })
    @Description("This test case is used for Cancel  PG request on behalf of user from admin side.")
    public void test_CancelPGRequestFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        PgReqList listPage = new PgReqList(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        AdminPgInstruction pgInstructions = overviewPage.clickOnPayrollInstruction();
        PgReqNew requestPage = new PgReqNew(driver);
        requestPage.inactivePayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        pgInstructions.clickOnSubmitPayrollBtn();
        requestPage.whereToDonateMethod("my charity account", data.get("charityName"));
        requestPage.enterAmount("1000");
        requestPage.enterNote("Note");
        requestPage.enterInstructionType("recurring");
        requestPage.clickOnCntButton();
        requestPage.preferByTel();
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-38");
        String refNo = requestPage.getAppNumberOnThankyou();
        overviewPage.clickOnPayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        listPage.actionDropDown("Cancel", refNo);
        requestPage.executeFileToGetCss(requestPage.getCurrentPageUrl(), "D:\\Appium\\cancelAdminsidePg.json");
        requestPage.clickOnConfirmationChkBx();
        requestPage.clickOnContinueButton();
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-40");
        requestPage.inactivePayrollInstruction();
    }

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for creating PFH request from admin side Modified By : Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Edit", "PG" }, priority = 4, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("Try to create PFH request on behalf of user from admin side.")
    @Stories({ "Try to create PFH request on behalf of user from admin side." })
    @Description("This test case is used for creating  PFH request on behalf of user from admin side.")
    public void test_CreatePFHRequestFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminPgInstruction pgInstructions = overviewPage.clickOnPayrollInstruction();
        PgReqNew requestPage = new PgReqNew(driver);
        requestPage.inactivePayrollInstruction();
        MailClient mail = new MailClient();
        mail.executeScriptToDeleteEmailLog();
        PgReqList listPage = new PgReqList(driver);
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        pgInstructions.clickOnPFHInstructions();
        requestPage.clickOnParticipateCheckBox();
        requestPage.clickOnNextBtn();
        requestPage.clickOnPreferences("Post");
        requestPage.clickOnContinueBtn();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-38");
        String refNo = requestPage.getAppNumberOnThankyou();
        overviewPage.clickOnPayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        listPage.actionDropDown("Cancel", refNo);
        requestPage.clickOnConfirmationChkBx();
        requestPage.clickOnContinueButton();
        requestPage.verifyInstructionIsCancelled("Instruction has been canceled successfully.");
        mail.validateEMailLog(requestPage.getUserPrefMailID(requestPage.getLoggedInUserID()) + ":PG-40");
        requestPage.inactivePayrollInstruction();
    }

    /*
     * Modification History : Date of change : 5-Feb-19 Usage : This method is
     * used for creating PFH request from admin side Modified By : Ashwini Ghuge
     */
    @Test(groups = { "Bigco", "Edit", "PG" }, priority = 5, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("PG-Create/Edit payroll department from admin side")
    @Stories({ "PG-Create/Edit payroll department from admin side" })
    @Description("This test case is used for creating  payroll department from admin side")
    public void test_CreatePayRollDepartMent(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        PgSchedule schedulePage = overviewPage.clickOnSchedulePage();
        schedulePage.clickOnDepartmentLink("MyDept");
        schedulePage.clickOnAddScehedule();
        schedulePage.selectscheduleEndDate(schedulePage.getCurrentDate(1));
        schedulePage.executeFileToGetCss(schedulePage.getCurrentPageUrl(),
                "D:\\Appium\\AddPayrollDeptAdminsidePg.json");
        schedulePage.clickOnAddButton();
    }

    @Test(groups = { "Bigco", "PG" }, priority = 6, dataProvider = "getPGTestData")
    @Features("PayRoll Giving")
    @Title("PG dashboard page from admin side")
    @Stories({ "PG dashboard page from admin side" })
    @Description("This test case is used for PG dashboard page from admin side - check for all active instructions being listed there")
    public void pgDashBoardAndListInstructions(@Parameter Map<String, String> data) throws Exception {
        PgOverview overviewPage = new PgOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        AdminPgInstruction pgInstructions = overviewPage.clickOnPayrollInstruction();
        PgReqNew requestPage = new PgReqNew(driver);
        requestPage.inactivePayrollInstruction();
        pgInstructions.SearchEmpOnPagination("dhruvam");
        pgInstructions.clickOnEmployeeLink("dhruvam");
        pgInstructions.clickOnSubmitPayrollBtn();
        requestPage.whereToDonateMethod("my charity account", data.get("charityName"));
        requestPage.enterAmount("1000");
        requestPage.enterNote("Note");
        requestPage.enterInstructionType("recurring");
        requestPage.clickOnCntButton();
        requestPage.preferByTel();
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        overviewPage.clickOnPayrollInstruction();
        pgInstructions.SearchEmpOnPagination("kapila");
        pgInstructions.clickOnEmployeeLink("kapila");
        pgInstructions.clickOnSubmitPayrollBtn();
        requestPage.whereToDonateMethod("organization", data.get("charityName"));
        requestPage.enterAmount("1000");
        requestPage.enterNote("Note");
        requestPage.enterInstructionType("recurring");
        requestPage.clickOnCntButton();
        requestPage.preferByTel();
        requestPage.clickOnContinueBtn();
        requestPage.clickOnConfirmationChkBx();
        requestPage.submitYourInstBtn();
        requestPage.validateOppCreation();
        overviewPage.openOverviewPage();
        requestPage.verifyInstructionList("2");
        requestPage.inactivePayrollInstruction();

    }

    @DataProvider(name = "getPGTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getMFTestData() + "MfApplicationData.xlsx");
    }
}
