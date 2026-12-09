package com.givingforce.automation.vg;

import java.io.IOException;
import java.util.Map;

import org.apache.log4j.Logger;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vg.AdminRule;
import com.givingforce.automation.pages.vg.VGAdminApplication;
import com.givingforce.automation.pages.vg.VGOverview;
import com.givingforce.automation.pages.vol.AddOwnOpportunity;
import com.givingforce.automation.pages.vol.AdminVolTest;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.pages.vol.SharedOpportunity;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class AdminSideTestCase extends BaseTest {

    Logger logger = Logger.getLogger(AdminSideTestCase.class);

    /*
     * Modification History : Ticket: AU-259 Date of change : 27 Dec 18 Usage :
     * This method is used for creating rule and adding limits from admin-side
     * in VG module Modified By :Himanshu
     */
    // @Test(groups = { "Bigco", "Barclays", "Admin", "VG" }, priority = 1,
    // dataProvider = "getVGData")
    @Features("Volunteering Grant")
    @Stories({ "Create VG rule and add limits" })
    @Title("Admin side create VG rule and add limits")
    @Description("This test case is used for creating rule and adding limts admin side in VG ")
    public void test_createRuleAddLimits(@Parameter Map<String, String> data) throws Exception {
        VGOverview overviewPage = new VGOverview(driver);
        overviewPage.signOut();
        AdminVolTest admin = new AdminVolTest(driver);
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.switchToAdmin();
        AdminRule adminPage = overviewPage.navigateToNewRule();
        String ruleName = adminPage.getUniqueStringData(data.get("Rule_Name"));
        adminPage.enterRuleName(ruleName);
        adminPage.enterRuleDesc(data.get("Rule_Description"));
        adminPage.requestGrant(data.get("teamSize"), data.get("minGrant"), data.get("maxGrant"));
        adminPage.enterAmount(data.get("fixedAmount"), data.get("maxMatch"));
        adminPage.enterRatio(data.get("variableAmountType"), data.get("variableAmount"), data.get("ratioAmount"),
                data.get("steppedRatioMatch"), data.get("steppedFixedMatch"));
        adminPage.selectPaymentMechanism(data.get("Payment_Mechanism"));
        adminPage.clickOnRuleStatus();
        adminPage.clickOnContinueButton(16);
        adminPage.verifySuccessmsg(data.get("Success_Msg"));
        overviewPage.clickOnVGLimit();
        admin.updateEmployeeMatchingLimits(data.get("Count_Soft_Limit"), data.get("Count_Hard_Limit"),
                data.get("Money_Soft_Limit"), data.get("Money_Hard_Limit"));
        adminPage.chooseProgramRule(ruleName);
        adminPage.softLimitSetting(data.get("Soft_Amount_Value"), data.get("Soft_Apps_Value"),
                data.get("Soft_All_Emp_Value"), data.get("Soft_Frequency_Value"));
        adminPage.hardLimitSetting(data.get("Hard_Amount_Value"), data.get("Hard_Apps_Value"),
                data.get("Hard_All_Emp_Value"), data.get("Hard_Frequency_Value"));
        adminPage.updateSoftGlobalLimits(data.get("Soft_Limit_Value"), data.get("Soft_Limit_Frequency_Value"));
        adminPage.updateHardGlobalLimits(data.get("Hard_Limit_Value"), data.get("Hard_Limit_Frequency_Value"));
        adminPage.submitLimits(data.get("Limits_Success_Msg"));
    }

    @DataProvider(name = "getVGData")
    public Object[][] getVGData() throws IOException {
        return Util.getTestData(BasePage.getVGTestData() + "VgRuleLimitData.xlsx");
    }

    /*
     * Modification History : Date of change : 4-JAN-19 Usage : This method is
     * used for VG Application from admin side in Volunteering Grant module
     * changed function : change description : Added testcase of creating vg
     * application from admin side. Modified By :Rajesh Patil
     */
    @Test(groups = { "Barclays", "Admin", "VG", "ABC" }, priority = 2, dataProvider = "getAdminVGAppData")
    @Features("Volunteering Grant")
    @Stories({ "Create VG Application" })
    @Title("Admin side Create VG Application")
    @Description("This test case is used for Creating VG Application from Admin Side.")
    public void test_admincreatevgapplicaiton(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.enterStartAndEndTimeOpen(data.get("Start_Time"), data.get("End_Time"));
        sharedOpenTeamPage.setVolType(data.get("Vol_Type"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        sharedOpenTeamPage.checkAddOwnTag("Coaching");
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("AdminNote"));
        sharedOpenTeamPage.isTrainingProvoided(data.get("Traning_detail"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("Team_Member_ECI"),
                data.get("Team_Member_Contact"), data.get("Team_Member_Designation"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.clickOnDoNotApplyVG();
        sharedOpenTeamPage.doConfirmOpen();
        Thread.sleep(1000);
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        String volAppNumber = sharedOpenTeamPage.getAppNumberOnThankyou();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("Sadmin_UserName"), data.get("Sadmin_Pwd"));
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.clickOnVolApplication();
        adminTest.searchApp(volAppNumber);
        adminTest.clickVolAppHyper(volAppNumber);
        sharedOpenTeamPage.clickOnSaveButton();
        adminTest.moveAppToStage3Admin();
        VGOverview vgoverviewPage = new VGOverview(driver);
        vgoverviewPage.openVGOverviewPage();
        VGAdminApplication vgAdminApp = vgoverviewPage.clickOnCreateNewVG();
        vgAdminApp.searchApp(volAppNumber);
        vgAdminApp.clickApplyForGrant(volAppNumber);
        vgAdminApp.volGrantPage(data.get("VG_Amount"), data.get("VG_Description"));
        vgAdminApp.getVGApplicationNumber();
    }

    @DataProvider(name = "getAdminVGAppData")
    public Object[][] getAdminVGAppData() throws IOException {
        return Util.getTestData(BasePage.getVGTestData() + "AdminSide_VG_Application.xlsx");
    }

    /*
     * Modification History : Date of change : 10-JAN-19 Usage : This method is
     * used for VG Application from admin side in Volunteering Grant module
     * changed function : change description : Added testcase of creating vg
     * application from admin side. Modified By :Rajesh Patil
     */
    @Test(groups = { "Barclays", "Admin", "VG" }, priority = 3, dataProvider = "getAdminVGAppData")
    @Features("Volunteering Grant")
    @Stories({ "Create VG rule and add limits" })
    @Title("Admin side create & update VG Application")
    @Description("This test case is used for Create & Update VG Application from Admin Side")
    public void test_AdminRecordTeamOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        logger.info("Inside Create Open Team Opportunity Submit and Signup");
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.enterStartAndEndTimeOpen(data.get("Start_Time"), data.get("End_Time"));
        sharedOpenTeamPage.setVolType(data.get("Vol_Type"), data.get("Street_Name"), data.get("Town"),
                data.get("Locality"), data.get("State"), data.get("Postcode"), data.get("Country"));
        // sharedOpenTeamPage.setVirtualVol();
        sharedOpenTeamPage.checkAddOwnTag("Education");
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("AdminNote"));
        sharedOpenTeamPage.isTrainingProvoided(data.get("Traning_detail"));
        sharedOpenTeamPage.clickOnTermsAndCondition();
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.updateECIOfLoggedInUser(data.get("Contact"), data.get("C_Number"),
                data.get("C_Designation"));
        AddOwnOpportunity opp = new AddOwnOpportunity(driver);
        opp.clickAddTeamMemberResIND(data.get("Team_Member"), data.get("Team_Member_ECI"),
                data.get("Team_Member_Contact"), data.get("Team_Member_Designation"));
        sharedOpenTeamPage.selectPreferencesCheckBoxs();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.clickOnDoNotApplyVG();
        sharedOpenTeamPage.doConfirmOpen();
        Thread.sleep(1000);
        sharedOpenTeamPage.validateOppCreation();
        logger.info("Completed with Create Open Team Opportunity Submit and Signup");
        String volAppNumber = sharedOpenTeamPage.getAppNumberOnThankyou();
        overviewPage.signOut();
        new Login(driver).doLogIn(data.get("Sadmin_UserName"), data.get("Sadmin_Pwd"));
        overviewPage.clickOnSwitchAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.clickOnVolApplication();
        adminTest.searchApp(volAppNumber);
        adminTest.clickVolAppHyper(volAppNumber);
        sharedOpenTeamPage.clickOnSaveButton();
        adminTest.moveAppToStage3Admin();
        VGOverview vgoverviewPage = new VGOverview(driver);
        vgoverviewPage.openVGOverviewPage();
        VGAdminApplication vgAdminApp = vgoverviewPage.clickOnCreateNewVG();
        vgAdminApp.searchApp(volAppNumber);
        vgAdminApp.clickApplyForGrant(volAppNumber);
        vgAdminApp.volGrantPage("1", "VG Description");
        vgAdminApp.getVGApplicationNumber();
        vgoverviewPage.clickOnCreateNewVG();
        vgAdminApp.searchApp(volAppNumber);
        vgAdminApp.clickUpdateForGrant(volAppNumber);
        vgAdminApp.volGrantPage(data.get("VG_Amount"), data.get("VG_Description"));
    }

    @Test(dataProvider = "getTestOpenTeamData", priority = 4, groups = { "Barclays", "Admin", "VG" })
    @Title("Create Volunteering Grant with Submit & Sign up Open Team Opportunity & Change Charity from admin side")
    @Features("Volunteering")
    @Stories({
            "Create Volunteering Grant with Submit & Sign up Open Team Opportunity & Change Charity from admin side" })
    public void test_OpenTeamSubmitAndSignupWithVG(@Parameter Map<String, String> data) throws Exception {
        logger.info("Inside Create Open Team Opportunity Submit and Signup with 'Create VG' button.");
        Overview overviewPage = new Overview(driver);
        SharedOpportunity sharedOpenTeamPage = overviewPage.clickOnOpenTeamOpp();
        String oppTileWithTimeStamp = sharedOpenTeamPage.getUniqueStringData(data.get("Opp_Title"));
        sharedOpenTeamPage.oppTitle(oppTileWithTimeStamp);
        sharedOpenTeamPage.enterCharityName(data.get("Charity_Name"));
        sharedOpenTeamPage.selectStartDate(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.enterStartAndEndTimeOpen(data.get("Start_Time"), data.get("End_Time"));
        sharedOpenTeamPage.enterApplyByForOppAdd(sharedOpenTeamPage.getCurrentDate(2));
        sharedOpenTeamPage.setVirtualVol();
        sharedOpenTeamPage.checkAddOwnTag("Education");
        sharedOpenTeamPage.description_dropdown();
        sharedOpenTeamPage.describeOpenOpportunity(data.get("Description"));
        sharedOpenTeamPage.addOpenOppContactDetails(data.get("Contact"), data.get("C_Number"), data.get("C_Mail"));
        sharedOpenTeamPage.volCodingTags();
        sharedOpenTeamPage.addOpenAdminNote(data.get("Admin_Note"));
        sharedOpenTeamPage.isTrainingProvoided("Training Detail");
        sharedOpenTeamPage.clickNext();
        sharedOpenTeamPage.clickSubmitAndSignUp();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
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
        sharedOpenTeamPage.clickOnApplyVG("11", "testvg");
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        Thread.sleep(1000);
        sharedOpenTeamPage.getVGApplicationNumber();
        sharedOpenTeamPage.signOut();
        VGOverview vgoverviewPage = new VGOverview(driver);
        new Login(driver).doLogIn("sadmin", "sadmin");
        vgoverviewPage.switchToAdmin();
        vgoverviewPage.openVGOverviewPage();
        VGAdminApplication vgAdminPage = vgoverviewPage.clickOnVGApplication();
        vgAdminPage.searchForGrantApplication(oppTileWithTimeStamp, "Event", "Active");
        vgAdminPage.openVGApplication();
        vgAdminPage.changeCharity("Human Values Foundation");
        vgAdminPage.checkNotyMessage("Charity updated");
    }

    @DataProvider(name = "getTestOpenTeamData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "UserOpenTeam.xlsx");
    }

    @Test(groups = { "Barclays", "Admin", "VG" }, priority = 1, dataProvider = "getCharityTestData")
    @Features("Volunteering")
    @Stories({ "Create CMT Opportunity From Admin Side, Apply with user & Create VG application from admin side." })
    @Title("Create VG application for CMT application")
    @Description("This test case is used for creating open CMT opportunity from admin side, apply with user & then create VG application from admin side. ")
    public void test_createOpenCMT(@Parameter Map<String, String> data) throws Exception {
        logger.info("In opportunity creation method: CMT opportunity ");
        AdminVolTest adminCMTPage = new AdminVolTest(driver);
        Overview overviewPage = new Overview(driver);
        adminCMTPage.switchToAdmin();
        overviewPage.clickOnVolLink();
        adminCMTPage.clickOnAdminCreateOpp();
        adminCMTPage.clickOnCMT();
        String oppTileWithTimeStamp = adminCMTPage.getUniqueStringData(data.get("Opp_Title"));
        adminCMTPage.oppTitle(oppTileWithTimeStamp);
        adminCMTPage.enterCharityName(data.get("Charity_Name"));
        adminCMTPage.selectStartDate(adminCMTPage.getCurrentDate(2));
        adminCMTPage.enterStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        adminCMTPage.estimatedHours(data.get("Estimated_Hours"), data.get("Estimated_Min"));
        adminCMTPage.setVirtualVol();
        adminCMTPage.enterMaxapplicants("3");
        adminCMTPage.description_dropdown();
        adminCMTPage.describeOpp(data.get("Description"));
        adminCMTPage.contactDetails(data.get("ContactName"), data.get("ContactNumber"), data.get("ContactMail"));
        adminCMTPage.selectOrgLevel();
        adminCMTPage.adminvolCodingTags();
        adminCMTPage.clickNext();
        adminCMTPage.clickSubmitAndFinish();
        adminCMTPage.validateOppCreation();
        logger.info("Successfully created Team opportunity (Save)");
        adminCMTPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        overviewPage.openOverviewPage().clickOnAdminOpp();
        new AdminVolTest(driver);
        overviewPage.openOverviewPage().clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTileWithTimeStamp);
        adminTest.moveOppToStage3Admin();
        adminTest.moveOppToStage4Admin();
        adminTest.signOut();
        new Login(driver).doLogIn("kapila", "sadmin");
        SharedOpportunity sharedOpenTeamPage;
        sharedOpenTeamPage = overviewPage.clickOnSharedSearchOpp();
        sharedOpenTeamPage.openSeachOppWithPagination(oppTileWithTimeStamp);
        sharedOpenTeamPage.clickOnApply();
        sharedOpenTeamPage.selectOpenOppTermsCondition();
        sharedOpenTeamPage.enterOpenEstimatedAndPersonHours(data.get("Estimated_Work_Hrs"),
                data.get("Estimated_Work_Min"), data.get("Personal_Work_Hrs"), data.get("Personal_Work_Min"));
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.clickContinue();
        sharedOpenTeamPage.checkAppRiskAssesmentForm();
        sharedOpenTeamPage.clickonContinueBtn();
        sharedOpenTeamPage.doConfirmOpen();
        String appNumber = sharedOpenTeamPage.getApplicationRefernceNo();
        sharedOpenTeamPage.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        VGOverview vgoverviewPage = new VGOverview(driver);
        vgoverviewPage.switchToAdmin();
        vgoverviewPage.openVGOverviewPage();
        VGAdminApplication vgAdminApp = vgoverviewPage.clickOnCreateNewVG();
        vgAdminApp.searchApp(appNumber);
        vgAdminApp.clickApplyForGrant(appNumber);
        vgAdminApp.volGrantPage("1", "VGDescription");
        sharedOpenTeamPage.signOut();
    }

    @DataProvider(name = "getCharityTestData")
    public Object[][] getTestData1() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "AdminSideOppTestData.xlsx");
    }

}