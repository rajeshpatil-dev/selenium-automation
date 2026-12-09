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
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.util.TestConfig;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestReservedIndividual extends BaseTest {

    /*
     * Modification History : Date of change : 27-July-18 Usage : This method is
     * used for Creating Reserved Ind Opportunity in volunteering module changed
     * function : change Description : Added updated global setting and form
     * field Modified By : ANIKET JAIN
     */
    Logger LOGGER = Logger.getLogger(TestReservedIndividual.class);

    @Test(dataProvider = "getTestReservedIndData", priority = 1, groups = { "Barclays", "YBS", "Bigco", "Sanity" })
    @Title("Create Reserved Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Create Reserved Individual Opportunity" })
    @Description("In this test case we Creating reserved Individual Opportunity")
    public void test_addResIndOpp(@Parameter Map<String, String> data) throws InterruptedException, Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity ResInd = overviewPage.clickOnReservedIndOpp();
        ResInd.enterLineManagerDetails("a@gmail.com");
        ResInd.clickOnTermsAndCondition();
        ResInd.enterCharityName(data.get("Charity_Name"));
        ResInd.clickOnProgramRuleRadioBtn();
        ResInd.oppTitle(data.get("Opp_Title"));
        ResInd.selectStartDate(ResInd.getCurrentDate(1));
        ResInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        ResInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        ResInd.enterVolStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        ResInd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        ResInd.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        ResInd.enterVolResPhysicalReq(data.get("Physical_req"));
        ResInd.selectVolSharedDescription(data.get("Description"));
        ResInd.selectSkillsTraining();
        ResInd.volCodingTags();
        ResInd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        ResInd.AccessablityTesting(driver, "createReserveIndividual", ResInd.getCurrentPageUrl());
        ResInd.executeFileToGetCss(ResInd.getCurrentPageUrl(), "D:\\Appium\\createReserveInd.json");
        ResInd.clickOnContinueButton(9);
        ResInd.selectAdditionalTermsCondition();
        ResInd.clickOnContinueButton(9);
        ResInd.checkAppRiskAssesmentForm();
        ResInd.clickOnContinueButton(9);
        ResInd.clickOnCntButton();
        ResInd.doConfirm();
        ResInd.validateOppCreation();
    }
    /*
     * Modification History : Date of change : 25-AUG-18 Usage : This method is
     * used for Editing Reserved Ind Opportunity in volunteering module changed
     * function : change Description : Added updated global setting and form
     * field Modified By : Ashwini Ghuge
     */

    // @Test(dataProvider = "getTestReservedIndData", priority = 2, groups = {
    // "Barclays", "YBS", "Bigco", "Sanity1" })
    @Title("Edit Reserved Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Editing Reserved Individual Opportunity" })
    @Description("In This test case is used to edit charity name,and estimated hours")
    public void test_EditResIndOpp(@Parameter Map<String, String> data) throws InterruptedException, Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity EditResInd = overviewPage.clickOnReservedIndOpp();
        EditResInd.enterLineManagerDetails("a@gmail.com");
        EditResInd.clickOnTermsAndCondition();
        EditResInd.enterCharityName(data.get("Charity_Name"));
        EditResInd.clickOnProgramRuleRadioBtn();
        String oppTitle = EditResInd.getUniqueStringData(data.get("Opp_Title"));
        EditResInd.oppTitle(oppTitle);
        EditResInd.selectStartDate(EditResInd.getCurrentDate(2));
        EditResInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        EditResInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        EditResInd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        EditResInd.enterVolStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        EditResInd.setVirtualVol();
        EditResInd.enterVolResPhysicalReq(data.get("Physical_req"));
        EditResInd.selectVolSharedDescription(data.get("Description"));
        EditResInd.selectSkillsTraining();
        EditResInd.volCodingTags();
        EditResInd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        EditResInd.clickOnContinueButton(9);
        EditResInd.selectAdditionalTermsCondition();
        EditResInd.clickOnContinueButton(9);
        EditResInd.checkAppRiskAssesmentForm();
        EditResInd.clickOnContinueButton(9);
        EditResInd.clickOnCntButton();
        EditResInd.doConfirm();
        EditResInd.validateOppCreation();
        EditResInd.signOut();
        new Login(driver).doLogIn(TestConfig.getProperty("username"), TestConfig.getProperty("password"));
        overviewPage.openOverviewPage();
        overviewPage.clickOnYourVolunteering();
        EditResInd.openYourOppWithPagination(oppTitle);
        EditResInd.enterCharityName(data.get("EditCharityName"));
        EditResInd.estimatedHour(data.get("Edit_Hours"), data.get("Edit_Minutes"));
        EditResInd.AccessablityTesting(driver, "editReserveIndividualOpp", EditResInd.getCurrentPageUrl());
        EditResInd.clickOnContinueButton(9);
        EditResInd.clickOnContinueButton(9);
        EditResInd.clickOnContinueButton(9);
        EditResInd.clickOnCntButton();
        EditResInd.doConfirm();
        EditResInd.validateOppCreation();
    }

    @Test(dataProvider = "getTestReservedIndData", priority = 9, groups = { "ELC", "InLineMF", "Sanity" })
    @Title("Create Reserved Individual Opportunity with Inline MF")
    @Features("Volunteering")
    @Stories({ "Create Reserved Individual Opportunity with Inline MF" })
    @Description("In this test case we Creating reserved Individual Opportunity with Inline MF")
    public void test_addResIndOppWithInlineMF(@Parameter Map<String, String> data)
            throws InterruptedException, Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity ResInd = overviewPage.clickOnReservedIndOpp();
        ResInd.enterLineManagerDetails("a@gmail.com");
        ResInd.clickOnTermsAndCondition();
        ResInd.enterCharityName(data.get("Charity_Name"));
        ResInd.clickOnProgramRuleRadioBtn();
        ResInd.oppTitle(data.get("Opp_Title"));
        ResInd.selectStartDate(ResInd.getCurrentDate(-3));
        ResInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        ResInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        ResInd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        ResInd.enterVolStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        ResInd.setVirtualVol();
        ResInd.enterVolResPhysicalReq(data.get("Physical_req"));
        ResInd.selectVolSharedDescription(data.get("Description"));
        ResInd.selectSkillsTraining();
        ResInd.volCodingTags();
        ResInd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        ResInd.clickOnContinueButton(9);
        ResInd.selectAdditionalTermsCondition();
        ResInd.clickOnContinueButton(9);
        ResInd.checkAppRiskAssesmentForm();
        ResInd.clickOnContinueButton(9);
        ResInd.clickOnCntButton();
        ResInd.doConfirm();
        ResInd.validateOppCreation();
        ResInd.clickApplyForMatch();
        ResInd.enterRequestForMatch("2", "http://ReservedInd.co.in");
    }

    @Title("Validate Blank fields for Reserved Team Opportunity")
    @Features("Volunteering")
    @Stories({ "Validate Blank fields for Reserved Individual Opportunity" })
    @Test(priority = 7, groups = { "Validation" }, dataProvider = "getTestReservedIndData")
    @Description("This test case is used for  Validating Blank fields for Reserved Individual Opportunity ")
    public void test_ValidateBlankFields(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedIndOpp();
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

    @Title("Validate Date field for Reserved Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validate Date field for Reserved Individual Opportunity" })
    // @Test(priority = 8, groups = { "Validation" }, dataProvider =
    // "getValidationTestData")
    @Description("This test case is used for  Validating Date field for Reserved Individual Opportunity ")
    public void test_ValidateDateField(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedIndOpp();
        Resteamadd.selectTermsCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.checkInvalidDate(data.get("ValidateStartDate1"), "start_dts");
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.validateStartDate("Please enter start date in correct format");
    }

    @Title("Validate start and end time field for Reserved Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validate start and end time field for Reserved Individual Opportunity" })
    @Test(priority = 8, groups = { "Validation" }, dataProvider = "getValidationTestData")
    @Description("This test case is used for  Validating start and end time field for Reserved Individual Opportunity ")
    public void test_ValidateStartAndEndTimeField(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity Resteamadd = overviewPage.clickOnReservedIndOpp();
        Resteamadd.selectTermsCondition();
        Resteamadd.enterCharityName(data.get("Charity_Name"));
        Resteamadd.oppTitle(data.get("Opp_Title"));
        Resteamadd.selectStartDate(Resteamadd.getCurrentDate(2));
        Resteamadd.enterVolStartEndTime(data.get("startTime"), data.get("endTime"));
        Resteamadd.clickOnContinueButton(9);
        Resteamadd.validateEndTime(data.get("invalidEndDate"));
    }

    @Test(dataProvider = "getTestReservedIndData", priority = 2, groups = { "Sanity", "HSBC" })
    @Title("'Anyone can see & apply this opportunity' with Reserved Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "'Anyone can see & apply this opportunity' with Reserved Individual Opportunity" })
    @Description("This test case is used to create Vol Application with 'Anyone can see & apply this opportunity', in Reserver Individual & Check apply Now button not displayed & it dispalyed in edit admin side. ")
    public void ares_ind_with_anyone_can_apply_link(@Parameter Map<String, String> data)
            throws InterruptedException, Exception {
        Overview overviewPage = new Overview(driver);
        AddOwnOpportunity ResInd = overviewPage.clickOnReservedIndOpp();
        ResInd.enterLineManagerDetails("a@gmail.com");
        ResInd.clickOnTermsAndCondition();
        ResInd.enterCharityName(data.get("Charity_Name"));
        ResInd.clickOnProgramRuleRadioBtn();
        String oppTitle = ResInd.getUniqueStringData(data.get("Opp_Title"));
        ResInd.oppTitle(oppTitle);
        ResInd.selectStartDate(ResInd.getCurrentDate(2));
        ResInd.isOppMoreThanOneDay(data.get("isOppMoreThanOneDay"));
        ResInd.specifyTimeOfday(data.get("isspecifyTimeOfday"), data.get("TimeOfday"));
        ResInd.estimatedHour(data.get("Hours"), data.get("Minutes"));
        ResInd.enterVolStartEndTime(data.get("Start_Time"), data.get("End_Time"));
        ResInd.setVirtualVol();
        ResInd.enterVolResPhysicalReq(data.get("Physical_req"));
        ResInd.selectVolSharedDescription(data.get("Description"));
        ResInd.selectSkillsTraining();
        ResInd.volCodingTags();
        ResInd.selectVolSharedContact(data.get("C_Name"), data.get("C_Number"), data.get("C_Mail"));
        ResInd.checkAnyoneCanSeeApply();
        ResInd.clickOnContinueButton(9);
        ResInd.selectAdditionalTermsCondition();
        ResInd.clickOnContinueButton(9);
        ResInd.checkAppRiskAssesmentForm();
        ResInd.clickOnContinueButton(9);
        ResInd.clickOnCntButton();
        ResInd.doConfirm();
        ResInd.validateOppCreation();
        ResInd.openApplication();
        String url = ResInd.getOppLink(oppTitle);
        ResInd.signOut();
        new Login(driver).doLogIn("kapila", TestConfig.getProperty("password"));
        ResInd.navigatetoURL(url);
        ResInd.verifyApplyNowBtnNotDispalyed();
        ResInd.signOut();
        new Login(driver).doLogIn("sadmin", "sadmin");
        ResInd.switchToAdmin();
        overviewPage.clickOnAdminOpp();
        AdminVolTest adminTest = new AdminVolTest(driver);
        adminTest.openSeachOppWithPagination(oppTitle);
        adminTest.verifyIsAccessPrivateOppLinkExists();
    }

    @DataProvider(name = "getTestReservedIndData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "Reserveindividual.xlsx");
    }

    @DataProvider(name = "getValidationTestData")
    public Object[][] getValidationData() {
        return Util.getTestData(BasePage.getVolTestData() + "ValidationData.xlsx");
    }
}