package com.givingforce.automation.cd;

import java.io.IOException;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.cd.AdminCdApplication;
import com.givingforce.automation.pages.cd.AdminCdCreateNew;
import com.givingforce.automation.pages.cd.CdApplyRecord;
import com.givingforce.automation.pages.cd.CdOverview;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.mf.AdminSideMfApp;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminSideCDApplication extends BaseTest {
    /*
     * Modification History : Date of change : 29-Jan-19 Usage : This method is
     * used for creating CD Application From Admin side Modified By : Ashwini
     * Ghuge
     */
    @Test(groups = { "Bigco", "Create", "CD", "Barclays" }, priority = 1, dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("Create CD donation from admin side on behalf of user ")
    @Stories({ "Create CD donation from admin side on behalf of user" })
    @Description("This test case is used for creating CD donation from admin side on behalf of user")
    public void test_CDApplyForDonationFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage = overviewPage.openCDOverviewPage();
        AdminCdCreateNew createNewPage = overviewPage.clickOnCreateNewLink();
        createNewPage.SearchEmpOnPagination("anchup", "Staff number");
        createNewPage.clickOnApplyOnBehalfLink();
        CdApplyRecord recordPage = new CdApplyRecord(driver);
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.executeFileToGetCss(recordPage.getCurrentPageUrl(), "D:\\Appium\\createAdminsideCDApp.json");
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
    }

    /*
     * Modification History : Date of change : 29-Jan-19 Usage : This method is
     * used for editing CD Application From Admin side Modified By : Ashwini
     * Ghuge
     */
    @Test(groups = { "Bigco", "Create", "CD", "Barclays" }, priority = 2, dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Edit CD donation from admin side")
    @Stories({ "CD-Edit CD donation from admin side" })
    @Description("This test case is used for Editing CD donation from admin side")
    public void test_CDEditApplicationFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage = overviewPage.openCDOverviewPage();
        AdminCdCreateNew createNewPage = overviewPage.clickOnCreateNewLink();
        createNewPage.SearchEmpOnPagination("anchup", "Staff number");
        createNewPage.clickOnApplyOnBehalfLink();
        CdApplyRecord recordPage = new CdApplyRecord(driver);
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
        String refNo = recordPage.getApplicationRefernceNo();
        recordPage.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        recordPage.switchToAdmin();
        overviewPage.openCDOverviewPage();
        AdminCdApplication applicationPage = overviewPage.clickOnApplicationLink();
        applicationPage.searchApplication(refNo, data.get("applicationStage"));
        applicationPage.clickOnApplicationLink(refNo);
        applicationPage.verifyStageNo(data.get("stage1"));
        applicationPage.clickOnChangeCharity();
        applicationPage.enterCharityName(data.get("charityname2"));
        applicationPage.saveCharityLink();
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterDetails(data.get("Details"));
        recordPage.executeFileToGetCss(recordPage.getCurrentPageUrl(), "D:\\Appium\\editAdminsideCDApp.json");
        applicationPage.clickOnSubmitBtn();
        Thread.sleep(2000);
        applicationPage.verifyStageNo(data.get("stage1"));
    }

    /*
     * Modification History : Date of change : 29-Jan-19 Usage : This method is
     * used for editing CD Application From Admin side Modified By : Ashwini
     * Ghuge
     */
    // @Test(groups = { "Bigco", "Create", "CD", "Barclays" }, priority = 3,
    // dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Application Movement From Admin Side")
    @Stories({ "CD-Application Movement From Admin Side" })
    @Description("This test case is used for Application Movement From Admin Side")
    public void test_CDApplicationMovement(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage = overviewPage.openCDOverviewPage();
        AdminSideMfApp adminMFPage = new AdminSideMfApp(driver);
        AdminCdCreateNew createNewPage = overviewPage.clickOnCreateNewLink();
        createNewPage.SearchEmpOnPagination("anchup", "Staff number");
        createNewPage.clickOnApplyOnBehalfLink();
        CdApplyRecord recordPage = new CdApplyRecord(driver);
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
        String refNo = recordPage.getApplicationRefernceNo();
        recordPage.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        recordPage.switchToAdmin();
        overviewPage.openCDOverviewPage();
        AdminCdApplication applicationPage = overviewPage.clickOnApplicationLink();
        applicationPage.searchApplication(refNo, data.get("applicationStage"));
        applicationPage.clickOnApplicationLink(refNo);
        applicationPage.verifyStageNo(data.get("stage1"));
        applicationPage.changeCharityFlag(data.get("charityFlag"), data.get("charityname2"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterDetails(data.get("Details"));
        applicationPage.clickOnSubmitBtn();
        Thread.sleep(2000);
        applicationPage.verifyStageNo(data.get("stage1"));
        applicationPage.executeDbScriptToApproveCharity(data.get("cdFlag"));
        applicationPage.executeCron(data.get("cdCronId"));
        Thread.sleep(1000);
        applicationPage.verifyStageNo(data.get("stage2"));
        adminMFPage.moveMFApplicationToStage3(data.get("subject"), data.get("messageText"));
        applicationPage.verifyStageNo(data.get("stage3"));
        applicationPage.clickOnAllowBtn();
        applicationPage.verifyStageNo(data.get("stage4"));
        applicationPage.clickOnAllowBtn();
        applicationPage.verifyStageNo(data.get("stage5"));
        applicationPage.moveCdApplicationTo6thStage(applicationPage.getCurrentDate(1), "1", "12345");
        applicationPage.verifyStageNo(data.get("stage6"));
    }

    /*
     * Modification History : Date of change : 29-Jan-19 Usage : This method is
     * used for editing CD Application From Admin side Modified By : Ashwini
     * Ghuge
     */
    // @Test(groups = { "Bigco", "Create", "CD", "Barclays" }, priority = 3,
    // dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("Cancel CD-Application  From Admin Side")
    @Stories({ "Cancel CD-Application  From Admin Side" })
    @Description("This test case is used for Cancel CD-Application From Admin Side")
    public void test_CancelCDApplicationFromAdminSide(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.openCDOverviewPage();
        CdApplyRecord recordPage = overviewPage.openApplyToCD();
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
        String refNo = recordPage.getApplicationRefernceNo();
        recordPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        recordPage.switchToAdmin();
        overviewPage.openCDOverviewPage();
        AdminCdApplication applicationPage = overviewPage.clickOnApplicationLink();
        applicationPage.searchApplication(refNo, data.get("applicationStage"));
        applicationPage.clickOnApplicationLink(refNo);
        applicationPage.verifyStageNo(data.get("stage1"));
        applicationPage.executeDbScriptToApproveCharity(data.get("cdFlag"));
        applicationPage.executeCron(data.get("cdCronId"));
        Thread.sleep(1000);
        applicationPage.verifyStageNo(data.get("stage2"));
    }

    // @Test(groups = { "Bigco", "Create", "CD", "Barclays" }, priority = 3,
    // dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Try To Make Payment From Admin Side")
    @Stories({ "CD-Try To Make Payment From Admin Side" })
    @Description("This test case is used for CD-Try To Make Payment From Admin Side")
    public void test_CDTryTomakePayment(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage = overviewPage.openCDOverviewPage();
        AdminSideMfApp adminMFPage = new AdminSideMfApp(driver);
        AdminCdCreateNew createNewPage = overviewPage.clickOnCreateNewLink();
        createNewPage.SearchEmpOnPagination("anchup", "Staff number");
        createNewPage.clickOnApplyOnBehalfLink();
        CdApplyRecord recordPage = new CdApplyRecord(driver);
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterPayment(data.get("PaymentMethod"), data.get("Amount"));
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.clickOnContinueBtn();
        recordPage.validateOppCreation();
        String refNo = recordPage.getApplicationRefernceNo();
        recordPage.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        recordPage.switchToAdmin();
        overviewPage.openCDOverviewPage();
        AdminCdApplication applicationPage = overviewPage.clickOnApplicationLink();
        applicationPage.searchApplication(refNo, data.get("applicationStage"));
        applicationPage.clickOnApplicationLink(refNo);
        applicationPage.verifyStageNo(data.get("stage1"));
        applicationPage.changeCharityFlag(data.get("charityFlag"), data.get("charityname2"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.selectPaymentDate(recordPage.getCurrentDate(1));
        recordPage.enterDetails(data.get("Details"));
        applicationPage.clickOnSubmitBtn();
        Thread.sleep(2000);
        applicationPage.verifyStageNo(data.get("stage1"));
        applicationPage.executeDbScriptToApproveCharity(data.get("cdFlag"));
        applicationPage.executeCron(data.get("cdCronId"));
        Thread.sleep(1000);
        applicationPage.verifyStageNo(data.get("stage2"));
        adminMFPage.moveMFApplicationToStage3(data.get("subject"), data.get("messageText"));
        applicationPage.verifyStageNo(data.get("stage3"));
        applicationPage.clickOnAllowBtn();
        applicationPage.verifyStageNo(data.get("stage4"));
        applicationPage.clickOnAllowBtn();
        applicationPage.verifyStageNo(data.get("stage5"));
        applicationPage.moveCdApplicationTo6thStage(applicationPage.getCurrentDate(1), "1", "12345");
    }

    @Test(groups = { "Validation", "Create", "CD" }, priority = 4, dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Validate Blank Fields in cd application from Admin side ")
    @Stories({ "CD-Validate Blank Fields in cd application from Admin side" })
    @Description("This test case is used for Validating blank fields in cd application from Admin side")
    public void test_validateBlankFields(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage = overviewPage.openCDOverviewPage();
        AdminCdCreateNew createNewPage = overviewPage.clickOnCreateNewLink();
        createNewPage.SearchEmpOnPagination("anchup", "Staff number");
        createNewPage.clickOnApplyOnBehalfLink();
        CdApplyRecord recordPage = new CdApplyRecord(driver);
        recordPage.clickOnContinueBtn();
        recordPage.validateCharityName("Please choose an organisation you wish to support");
        recordPage.validateDescription("Please provide a description  Background of the Beneficiary");
        recordPage.validateExpectedPaymentDate("Please enter expected payment date");
    }

    @Test(groups = { "Validation", "Create", "CD" }, priority = 5, dataProvider = "getAdminSideTestData")
    @Features("Corporate Donation")
    @Title("CD-Validate Expected Payment date in cd application from Admin side ")
    @Stories({ "CD-Validate Expected Payment date in cd application from Admin side" })
    @Description("This test case is used for Validating Expected Payment date in cd application from Admin side")
    public void test_validateExpectedPaymentDate(@Parameter Map<String, String> data) throws Exception {
        CdOverview overviewPage = new CdOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage = overviewPage.openCDOverviewPage();
        AdminCdCreateNew createNewPage = overviewPage.clickOnCreateNewLink();
        createNewPage.SearchEmpOnPagination("anchup", "Staff number");
        createNewPage.clickOnApplyOnBehalfLink();
        CdApplyRecord recordPage = new CdApplyRecord(driver);
        recordPage.selectFormDetails(data.get("selectForwhomYouApply"), data.get("TeamMember"));
        recordPage.enterCharityName(data.get("charityName"));
        recordPage.enterDescription(data.get("Description"));
        recordPage.checkInvalidDate("aaaaaaaa", "expected_payment_date");
        recordPage.enterDetails(data.get("Details"));
        recordPage.clickOnContinueBtn();
    }

    @DataProvider(name = "getAdminSideTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getCDTestDate() + "UserSideCDData.xlsx");
    }
}
