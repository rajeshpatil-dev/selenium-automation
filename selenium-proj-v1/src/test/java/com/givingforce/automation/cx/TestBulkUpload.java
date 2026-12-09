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
import com.givingforce.automation.pages.cx.UploadData;
import com.givingforce.automation.util.Util;

import ru.yandex.qatools.allure.annotations.Description;
import ru.yandex.qatools.allure.annotations.Features;
import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Stories;
import ru.yandex.qatools.allure.annotations.Title;

public class TestBulkUpload extends BaseTest {
    /*
     * Modification History : Date of change : 25-Sept-18 Usage : This method is
     * used for Test Bulk upload description : Added group names Modified By :
     * Rajesh Patil
     */
    Logger LOGGER = Logger.getLogger(TestBulkUpload.class);

    @Test(groups = { "Barclays", "CaptureX" }, priority = 1, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This Test Case is for Bulk Upload with Cx-vol-record" })
    @Title("Create Bulk Upload with Cx-vol-record")
    @Description("This Test Case is for Bulk Upload with Cx-vol-record")
    public void test_bulkUploadCxRecord(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("File_Name2"), "VOL Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name2"));
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        uploadPage.verifyCountOfRecords(fileName);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.resolveErrorsAndWarningsForVol(data.get("charityName"), data.get("OrgLevel"),
                data.get("activityName"), data.get("workHour"), data.get("pHour"), data.get("amount"),
                data.get("projectNo"));
        uploadPage.clickOnBatchesLink();
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnSubmitBatchBtn(fileName, data.get("BatchAction"), data.get("BatchStatus"));
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 2, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This Test Case is For Delete  & Undelete Uploaded Batch For Vol Record" })
    @Title("Delete & Undelete Uploaded Batch")
    @Description("This Test Case is For Delete  & Undelete Uploaded Batch")

    public void test_deleteUnDeleteBatchFile(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("File_Name3"), "VOL Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name3"));
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        uploadPage.clickOnBatchesLink();
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnCheckBox(fileName);
        uploadPage.clickOnSelectDropDown(data.get("DeleteDropDown"), data.get("batchStatus"));
        uploadPage.verifyBatchIsDeletedOrNot(fileName);
        Thread.sleep(1500);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.verifyRecordIsDisplayedOrNot("No records were found");
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 3, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This test case is to edit And update cx temp records for vol record" })
    @Title("Edit And Update CX Temp Records for vol record")
    @Description("This test case is to edit And update cx temp records for vol record")
    public void test_editAndUpdateCxTempRecords(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("File_Name4"), "VOL Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name4"));
        LOGGER.info(fileName);
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnTempRecordLink();
        DataEntry dataentry = new DataEntry(driver);
        dataentry.setBusinessArea(data.get("org_level"));
        dataentry.selectMyself();
        dataentry.selectActivityStartDate(dataentry.getCurrentDate(2));
        Thread.sleep(500);
        dataentry.selectActivityEndDate(dataentry.getCurrentDate(3));
        Thread.sleep(500);
        dataentry.clickOnContinueButton(17);
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 4, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This test case is to skip errors and warnings from batch file for vol record " })
    @Title("Skip Errors And Warnings From CX Batch File For Vol Record")
    @Description("This test case is to skip errors and warnings from batch file for vol record ")
    public void test_SkipErrorsAndWarningsFromBatch(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("File_Name5"), "VOL Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name5"));
        LOGGER.info(fileName);
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.skipRecords(data.get("skipRecordAction"), data.get("skipRecordsMsg"), data.get("skipRecordMsg1"),
                fileName);
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 5, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This test case is to display records based on error warning filter for vol record" })
    @Title("Display Record Based On Error Warning Filter for vol record")
    @Description("This test case is to display records based on error warning filter for vol record")
    public void test_ErrorWarningFilter(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("File_Name6"), "VOL Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name6"));
        LOGGER.info(fileName);
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.skipRecords(data.get("skipRecordAction"), data.get("skipRecordsMsg"), data.get("skipRecordMsg1"),
                fileName);
        uploadPage.errorFilterDropDown(data.get("skipAction"), data.get("skipRecordMsg1"));
        uploadPage.errorFilterDropDown(data.get("errorAction"), data.get("skipRecordMsg1"));
        uploadPage.errorFilterDropDown(data.get("warningAction"), data.get("skipRecordMsg1"));
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 6, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This test case is resolve Errors And Warnings From Batch And Navigate to Next Record for vol record." })
    @Title("Resolve Errors And Warnings From Batch And Navigate to Next Record for vol record")
    @Description("This test case is resolve Errors And Warnings From Batch And Navigate to Next Record for vol record.")
    public void test_NavigateToNextBatchFile(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("File_Name8"), "VOL Cx Rule");
        Thread.sleep(1000);
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name8"));
        LOGGER.info(fileName);
        uploadPage.clickOnUploadFileButton(fileName);
        uploadPage.clickOnBatchesLink();
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnErrorAndWarningLink(fileName);
        uploadPage.clickOnErrorWarningRecord(data.get("charityName"), data.get("OrgLevel"), data.get("activityName"),
                data.get("workHour"), data.get("pHour"), data.get("amount"), data.get("projectNo"));
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 8, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This Test Case is for Bulk Upload with Cx-vol-record and Application Movement From Stage 0 to 5" })
    @Title("Create Bulk Upload with Cx-vol-record  and Application Movement From Stage 0 to 5")
    @Description("This Test Case is for Bulk Upload with Cx-vol-record  and Application Movement From Stage 0 to 5  ")
    public void test_ApplicationMovementForBulkUpload(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        /* Bulk upload file is uploading */
        uploadPage.uploadFile(data.get("File_Name10"), "VOL Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("File_Name10"));
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        /* Bulk upload file is uploaded */
        uploadPage.verifyCountOfRecords(fileName);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        /* Resolving error and warnings from records */
        uploadPage.resolveErrorsAndWarningsForVol(data.get("charityName"), data.get("OrgLevel"),
                data.get("activityName"), data.get("workHour"), data.get("pHour"), data.get("amount"),
                data.get("projectNo"));
        uploadPage.clickOnBatchesLink();
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
        /* Submiting batch file */
        uploadPage.clickOnSubmitBatchBtn(fileName, data.get("BatchAction"), data.get("BatchStatus"));
        uploadPage.clickOnBatchLink(fileName);
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
        String recordName = uploadPage.getCurrentRecordName();
        uploadPage.clickOnFirstRecordLink();
        recordPage.executeDbScriptToApproveCharity(data.get("cx_cronFlag"));
        /* Executing cx cron to approve charity */
        recordPage.executeCron(data.get("cx_cronId"));
        Thread.sleep(1000);
        recordPage.signOut();
        new Login(driver).doLogIn(data.get("approverName"), "sadmin");
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(recordName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnBatchLink(recordName);
        /* Moving cx application from 2nd stage to 3rd stage */
        recordPage.moveCXApplicationToStage3(data.get("msgSubject"), data.get("msgText"));
        recordPage.checkNotyMessage(data.get("reviewStage"));
        Thread.sleep(1000);
        /* Moving cx application from 3rd stage to 4th stage */
        recordPage.moveCXApplicationToStage4(data.get("authoriseStage"));
        recordPage.signOut();
        new Login(driver).doLogIn(data.get("authoriserName"), "sadmin");
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        recordPage = overviewPage.clickOnRecordslink();
        uploadPage.enterSearchtxt(recordName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnBatchLink(recordName);
        /* Moving cx application from 4th stage to 5th stage */
        recordPage.moveCXApplicationToStage5(data.get("completedStage"));
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 9, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This Test Case is for Bulk Upload of Cx-MF-record" })
    @Title("Create Bulk Upload with Cx-MF-record")
    @Description("This Test Case is for Bulk Upload with Cx-MF-record")
    public void test_resolveErrorAndWarningsWithMFRecords(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile(data.get("Mf_File1"), "MF Cx Rule");
        String fileName = uploadPage.getUploadedFileName(data.get("Mf_File1"));
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        uploadPage.verifyCountOfRecords(fileName);
        Records recordPage = new Records(driver);
        recordPage.clickOnRecordLink();
        uploadPage.enterSearchtxt(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.resolveErrorsAndwarningsForMf(data.get("charityName"), "1", "GBP", "20", "20", "Test");
        uploadPage.clickOnBatchesLink();
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
    }

    @Test(groups = { "Barclays", "CaptureX" }, priority = 10, dataProvider = "getUploadTestData")
    @Features("CaptureX")
    @Stories({ "This Test Case is for Bulk Upload of Cx-PG-record" })
    @Title("Create Bulk Upload with Cx-PG-record")
    @Description("This Test Case is for Bulk Upload with Cx-PG-record")
    public void test_resolveErrorAndWarningsWithPGRecords(@Parameter Map<String, String> data) throws Exception {
        CxOverview overviewPage = new CxOverview(driver);
        overviewPage.switchToAdmin();
        overviewPage.openOverviewPage();
        UploadData uploadPage = new UploadData(driver);
        uploadPage.clickOnBatchesLink();
        uploadPage.uploadFile("D:\\1.xls", "PG Cx Rule");
        String fileName = uploadPage.getUploadedFileName("D:\\1.xls");
        Thread.sleep(1000);
        uploadPage.clickOnUploadFileButton(fileName);
        uploadPage.verifyCountOfRecords(fileName);
        uploadPage.clickOnBatchesLink();
        uploadPage.enterBatchFileName(fileName);
        uploadPage.clickOnContinueButton(14);
        uploadPage.clickOnEditRecordLink(fileName);
        uploadPage.resolveErrorsAndWarningsForPG(data.get("charityName"), "Barclays-UK", "PGTestCase", "11");
    }

    @DataProvider(name = "getUploadTestData")
    public Object[][] getUploadTestData() throws IOException {
        return Util.getTestData(BasePage.getCXTestData() + "BulkUpload.xlsx");
    }

    @DataProvider(name = "getCXVolTestData")
    public Object[][] getTestData() throws IOException {
        return Util.getTestData(BasePage.getCXTestData() + "UserVOLCX.xlsx");
    }
}
