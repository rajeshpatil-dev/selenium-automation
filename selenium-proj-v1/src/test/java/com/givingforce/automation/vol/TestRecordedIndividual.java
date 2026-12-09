package com.givingforce.automation.vol;

import java.io.IOException;
import java.text.ParseException;
import java.util.Map;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.givingforce.automation.BaseTest;
import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.common.Login;
import com.givingforce.automation.pages.vol.ContentRecordOpportunity;
import com.givingforce.automation.pages.vol.Overview;
import com.givingforce.automation.pages.vol.SharedOpportunity;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestRecordedIndividual extends BaseTest {
    /*
     * Modification History : Date of change : 25-June-18 Usage : This method is
     * used for Validating blank fields Record Ind Opportunity in volunteering
     * module changed function : change description : Changes done for new
     * framework Modified By : Rajesh Patil
     */

    @Test(dataProvider = "getTestRecordedIndData", priority = 1, groups = { "Bigco", "BritishGas", "Barclays", "HSBC" })
    @Title("Create Record Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Create Record Individual Opportunity" })
    public void test_CreateRecordedIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnIndLink1();
        recordPage.enterLineManagerDetails("a@gmail.com");
        recordPage.clickOnTermsAndCondition();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        recordPage.clickOnProgramRuleRadioBtn();
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setWorkAddress(data.get("Location"), data.get("Street_Name"), data.get("Town"), data.get("Locality"),
                data.get("State"), data.get("Postcode"), data.get("Country"));
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.enterApplicationObjective(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        recordPage.AccessablityTesting(driver, "createRecordIndividual", recordPage.getCurrentPageUrl());
        recordPage.executeFileToGetCss(recordPage.getCurrentPageUrl(), "D:\\Appium\\createrecordIndOpp.json");
        recordPage.recordContinuebtn();
        recordPage.recordContinuebtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickOnContinueButton(2);
        recordPage.setFeedback(data.get("workHours"), data.get("workMin"), data.get("SkilledHour"),
                data.get("SkilledMin"));
        recordPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.feelFeedbackExperience();
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storyDesc"), data.get("storyContent"));
        recordPage.photoWallForRecordPage(data.get("photoLink"));
        recordPage.executeFileToGetCss(recordPage.getCurrentPageUrl(),
                "D:\\Appium\\createrecordIndOppProvideFeedBack.json");
        recordPage.clickRecLogHoursContinue();
        recordPage.doConfirm();
        recordPage.validateOppCreation();
    }

    @Test(dataProvider = "getTestRecordedIndData", priority = 2, groups = { "Bigco", "BritishGas", "Barclays" })
    @Title("Edit Record Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Edit Record Individual Opportunity" })
    @Description("This test case is used for editing feedback")
    public void test_RecordEditIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnIndLink1();
        SharedOpportunity openPage = new SharedOpportunity(driver);
        recordPage.enterLineManagerDetails("a@gmail.com");
        recordPage.clickOnTermsAndCondition();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        recordPage.clickOnProgramRuleRadioBtn();
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.enterApplicationObjective(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        recordPage.recordContinuebtn();
        recordPage.recordContinuebtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickOnContinueButton(2);
        recordPage.setFeedback(data.get("workHours"), data.get("workMin"), data.get("SkilledHour"),
                data.get("SkilledMin"));
        recordPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.AccessablityTesting(driver, "feedbackRecordIndividual1", recordPage.getCurrentPageUrl());
        recordPage.feelFeedbackExperience();
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storyDesc"), data.get("storyContent"));
        recordPage.photoWallForRecordPage(data.get("photoLink"));
        recordPage.clickRecLogHoursContinue();
        recordPage.AccessablityTesting(driver, "feedbackRecordIndividual2", recordPage.getCurrentPageUrl());
        recordPage.doConfirm();
        recordPage.validateOppCreation();
        recordPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        recordPage.clickOnVol();
        recordPage.clickOnYourVol();
        openPage.openSeachOppWithPagination(oppTitlewithTimestamp);
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-2));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        recordPage.setFeedback(data.get("workHours"), data.get("workMin"), data.get("SkilledHour"),
                data.get("SkilledMin"));
        recordPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storyDesc"), data.get("storyContent"));
        recordPage.photoWallForRecordPage(data.get("photoLink"));
        recordPage.clickRecContinue();
        recordPage.clickOnConfirm();
        recordPage.validateOppCreation();
    }

    @Test(priority = 3, groups = { "Record", "Validation" }, dataProvider = "getTestRecordedIndData")
    @Title("Validating all blank fields for Record Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating blank fields for Record Individual Opportunity" })
    public void test_ValidateBlankFieldsRecordedIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnIndLink1();
        Thread.sleep(3000);
        recordPage.recordContinuebtn();
        Thread.sleep(5000);
        recordPage.validateRecordPageCharityName("Please enter an organisation");
        recordPage.validateRecordPageActualDate("Please tell us the date you actually started on");
        recordPage.validateRecordPageOppTitle("Please provide a title for the volunteering opportunity");
        recordPage.validateRecordPageOppLocation("Please enter the opportunity type");
        recordPage.validateRecordPageCodingTheme("Please select a minimum of 1  option(s)");
        recordPage.validateRecordPageCodingProgramme("Please select a minimum of 1  option(s)");
    }

    @Test(dataProvider = "getTestRecordedIndData", priority = 4, groups = { "Record", "Validation" })
    @Title("Validating blank feedback fields for Record Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating blank feedback fields for Record Individual Opportunity" })
    public void test_ValidateWithBlankFeedbackRecordedIndOpp(@Parameter Map<String, String> data)
            throws ParseException, InterruptedException {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnIndLink1();
        recordPage.clickOnTermsAndCondition();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.enterApplicationObjective(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        recordPage.recordContinuebtn();
        recordPage.recordContinuebtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickRecLogHoursContinue();
        recordPage.checkNotyMessage("Please provide hours or minutes, or select 'Did not attend'");
    }

    /*
     * Modification History : Date of change : 25-June-18 Usage : This method is
     * used for Validating blank fields Record Ind Opportunity in volunteering
     * module changed function : change description : Changes done for new
     * framework Modified By : Rajesh Patil
     */

    /*
     * Prerequisite: A Time based MF rule with ratio required
     */

    @Test(dataProvider = "getTestRecordedIndData", priority = 5, groups = { "ELC", "InLineMF", "Sanity" })
    @Title("Create Record Individual Opportunity with Inline MF")
    @Features("Volunteering")
    @Stories({ "Create Record Individual Opportunity with Inline MF" })
    public void test_CreateInLineMFRecordedIndOpp(@Parameter Map<String, String> data) throws Exception {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnIndLink1();
        recordPage.enterLineManagerDetails("a@gmail.com");
        recordPage.clickOnTermsAndCondition();
        recordPage.enterCharityName(data.get("Charity_Name"));
        recordPage.selectActualStartDate(recordPage.getCurrentDate(-3));
        recordPage.selectActualEndDates(recordPage.getCurrentDate(-1));
        recordPage.clickOnProgramRuleRadioBtn();
        String oppTitlewithTimestamp = recordPage.getUniqueStringData(data.get("Opp_Title"));
        recordPage.oppTitle(oppTitlewithTimestamp);
        recordPage.setVirtualVol();
        recordPage.setUserVolRecordDescription(data.get("Description"));
        recordPage.enterApplicationObjective(data.get("Description"));
        recordPage.selectSkillsTraining();
        recordPage.volCodingTags();
        recordPage.recordContinuebtn();
        recordPage.recordContinuebtn();
        recordPage.checkAppRiskAssesmentForm();
        recordPage.clickOnContinueButton(2);
        recordPage.setFeedback(data.get("workHours"), data.get("workMin"), data.get("SkilledHour"),
                data.get("SkilledMin"));
        recordPage.feedBackWorkHours(data.get("feedBackHours"));
        recordPage.feelFeedbackExperience();
        recordPage.storyWallOnRecordPage(data.get("storyTitle"), data.get("storyDesc"), data.get("storyContent"));
        recordPage.photoWallForRecordPage(data.get("photoLink"));
        recordPage.clickRecLogHoursContinue();
        recordPage.doConfirm();
        recordPage.validateOppCreation();
        recordPage.clickApplyForMatch();
        recordPage.requestForMatch();
    }

    @Test(priority = 3, groups = { "Record" }, dataProvider = "getTestRecordedIndData")
    @Title("Validating Line Manager Email Address for Record Individual Opportunity")
    @Features("Volunteering")
    @Stories({ "Validating Line Manager Email Address for Record Individual Opportunity" })
    public void test_ValidateLineManagerEmailRecordedIndOpp(@Parameter Map<String, String> data)
            throws ParseException, InterruptedException {
        Overview overviewPage = new Overview(driver);
        ContentRecordOpportunity recordPage = overviewPage.clickOnIndLink1();
        recordPage.validateRecordPageLineManagerEmail(" ", "Please enter your line managers email.");
        recordPage.validateRecordPageLineManagerEmail("dassa", "Please enter your line managers email.");
    }

    @DataProvider(name = "getTestRecordedIndData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getVolTestData() + "RecordTestData.xlsx");
    }
}