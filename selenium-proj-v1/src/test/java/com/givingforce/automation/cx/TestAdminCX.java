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
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestAdminCX extends BaseTest {
    Logger LOGGER = Logger.getLogger(TestAdminCX.class);

    @Test(groups = { "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 1, dataProvider = "getRuleData")
    @Features("CaptureX")
    @Stories({ "Create CX-Program Rule From Admin side" })
    @Title("Create CX-Program Rule From Admin side")
    @Description("This test case is used for creating CX-Program Rule From Admin side")
    public void test_createProgramRule(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create CX program rule from Admin Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        Records record = overviewPage.clickOnRulelink();
        record.clickOnAddRuleBtn();
        String ruleName = record.getUniqueStringData(data.get("RuleName"));
        record.enterRuleName(ruleName);
        record.enterRuleDesc(data.get("RuleDesc"));
        record.selectDataEntryQuestionare(data.get("dataEntryForm"));
        record.selectBatchUploadFile(data.get("BatchUpload"));
        record.clickOnRuleStatus();
        record.clickOnContinueButton(16);
        record.verifySuccessmsg(data.get("verifySuccessMsg"));
    }

    @Test(groups = { "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 2, dataProvider = "getSearchData")
    @Features("CaptureX")
    @Stories({ "Search Cx record From Admin side" })
    @Title("Search Cx record From Admin side")
    @Description("This test case is used for searching Cx record From Admin side")
    public void test_searchRecord(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create Manual CX from Admin Side");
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
        String activityName = dataentry.getUniqueStringData(data.get("Opp_Title"));
        dataentry.setNameTheActivityTextField(activityName);
        dataentry.cxCodingTags();
        dataentry.clickOnContinueButton(15);
        dataentry.clickOnContinueButton(15);
        dataentry.volQuestionair(data.get("Project Number"), data.get("Work Hours"), data.get("Currency"));
        dataentry.clickOnContinueButton(15);
        dataentry.clickOnContinueButton(2);
        dataentry.validateOppCreation();
        overviewPage.signOut();
        new Login(driver).doLogIn("dhruvam", "sadmin");
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        Records record = overviewPage.clickOnRecordslink();
        record.searchCXRecord(activityName, data.get("SearchFilter"), data.get("Status"), data.get("stage"),
                data.get("searchwithin"), data.get("program_rule"));
        record.verifyRecordSearch(activityName);
    }

    @Test(groups = { "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 3, dataProvider = "getSearchData")
    @Features("CaptureX")
    @Stories({ "Verify Count of CX Record From Admin Side" })
    @Title("Verify Count of CX Record From Admin Side")
    @Description("This test case is used for Verifying Count of CX Record From Admin Side")
    public void test_VerifyRecordCount(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        Records recordPage = new Records(driver);
        String c = recordPage.getRecordCount();
        recordPage.clickOnRecordLink();
        recordPage.clickOnContinueButton(14);
        recordPage.ClickOnLastRecordLink();
        recordPage.verifyRecordList(c);
    }

    @Test(groups = { "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 4, dataProvider = "getRuleData")
    @Features("CaptureX")
    @Stories({ "Edit CX-Program Rule From Admin side" })
    @Title("Edit CX-Program Rule From Admin side")
    @Description("This test case is used for editing CX-Program Rule From Admin side")
    public void test_EditProgramRule(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create CX program rule from Admin Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        Records record = overviewPage.clickOnRulelink();
        record.clickOnAddRuleBtn();
        String ruleName = record.getUniqueStringData(data.get("RuleName"));
        record.enterRuleName(ruleName);
        record.enterRuleDesc(data.get("RuleDesc"));
        record.selectDataEntryQuestionare(data.get("dataEntryForm"));
        record.selectBatchUploadFile(data.get("BatchUpload"));
        record.clickOnRuleStatus();
        record.clickOnContinueButton(16);
        record.verifySuccessmsg(data.get("verifySuccessMsg"));
        record.enterRule(ruleName);
        record.enterRuleName(data.get("edit_RuleName"));
        record.enterRuleDesc(data.get("edit_RuleDesc"));
        record.selectDataEntryQuestionare(data.get("cx_mfDataEntryForm"));
        record.selectBatchUploadFile(data.get("batchUploadFile"));
        record.clickOnContinueButton(16);
        record.verifySuccessmsg(data.get("updateRuleMsg"));
    }

    @Test(groups = { "Barclays", "YBS", "BritishGas", "CaptureX" }, priority = 5, dataProvider = "getSearchData")
    @Features("CaptureX")
    @Stories({ "Verify Raw Data Functionality From Admin side" })
    @Title("Verify Raw Data Functionality From Admin side")
    @Description("This test case is used for verify raw data functionality from admin side")
    public void test_VerifyRawDataFunctionality(@Parameter Map<String, String> data) throws Exception {
        LOGGER.info("In Create CX program rule from Admin Side");
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        Records record = overviewPage.clickOnRecordslink();
        record.clickOnContinueButton(14);
        record.clickOnRawDataBtn();
    }

    @DataProvider(name = "getSearchData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getCXTestData() + "UserVOLCX.xlsx");
    }

    @DataProvider(name = "getRuleData")
    public Object[][] getRuleData() {
        return Util.getTestData(BasePage.getCXTestData() + "RuleData.xlsx");
    }
}
