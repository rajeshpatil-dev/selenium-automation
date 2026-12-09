package com.givingforce.automation.pages.cx;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.IOException;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.ExcelReader;

import ru.yandex.qatools.allure.annotations.Step;

public class UploadData extends BasePage {
    Logger LOGGER = Logger.getLogger(UploadData.class);

    public UploadData(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[@href='/admincx/batch']")
    WebElement batchLink;

    @Step("Clicking on Batch Link")
    public void clickOnBatchesLink() {
        batchLink.click();
    }

    @FindBy(xpath = "//input[@name='Upload']")
    WebElement uploadButton;

    @FindBy(xpath = "//div[@id='uploadlabeldiv']//following-sibling::form/div/div[@id='programmeId_chzn']")
    WebElement chooseProgramRuledropDown;

    @FindBy(xpath = "//span[@id='filespan']")
    WebElement browseBtn;

    @FindBy(xpath = "//input[@name='btnSubmit']")
    WebElement uploadFileBtn;

    @Step("Upload file")
    public void uploadFile(String fileName, String programRule) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        LOGGER.info("File Name for bulk upload is" + fileName);
        LOGGER.info("program rule  is" + programRule);
        wait.until(ExpectedConditions.elementToBeClickable(uploadButton));
        Assert.assertTrue(uploadButton.isDisplayed());
        uploadButton.click();
        chooseProgramRuledropDown.click();
        WebElement element = driver
                .findElement(By.xpath("//ul[@class='chzn-results']/li[contains(text(),'" + programRule + "')]"));
        element.click();
        wait.until(ExpectedConditions.elementToBeClickable(browseBtn));
        browseBtn.click();
        StringSelection stringSelection = new StringSelection(fileName);
        Clipboard clipboard = Toolkit.getDefaultToolkit().getSystemClipboard();
        clipboard.setContents(stringSelection, null);
        Robot robot;
        try {
            robot = new Robot();
            robot.delay(250);
            LOGGER.info("Ctrl key has been pressed down");
            robot.keyPress(KeyEvent.VK_CONTROL);
            LOGGER.info("Ctrl + V key has been pressed down");
            robot.keyPress(KeyEvent.VK_V);
            robot.delay(500);
            LOGGER.info("Enter key has been pressed down");
            robot.keyPress(KeyEvent.VK_ENTER);
            LOGGER.info("Enter key has been released");
            robot.keyRelease(KeyEvent.VK_ENTER);
        } catch (AWTException e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("uploadFile");
        }
    }

    @FindBy(xpath = "//a[@class='btn btn-primary btn-block']")
    WebElement clickOnManageErrorLink;

    @Step("Get Uploaded File Name")
    public String getUploadedFileName(String FileName) {
        String fileName = FileName.substring(FileName.lastIndexOf("\\") + 1);
        LOGGER.info("Uploaded File Name" + fileName);
        return fileName;
    }

    @FindBy(xpath = "//input[@name='btnSubmit']/../label/span[@id='filespan']")
    WebElement buttontxt;

    @Step("Clicking On Upload File Button")
    public void clickOnUploadFileButton(String FileName) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info("FileName is " + FileName);
        LOGGER.info("Inside Upload File Button Function");
        soft_assert.assertEquals(FileName.equalsIgnoreCase(buttontxt.getText()), true);
        uploadFileBtn.click();
    }

    @FindBy(xpath = "//div[@class='left-box-big-pagination left-box-big-pagination-footer']/div/a[5]")
    WebElement clickOnrecordLink;

    /*
     * This function is used for verifying count of records on page and compare
     * count of records in Excel File.
     */
    @Step("Verify record count with excel sheet records")
    public void verifyCountOfRecords(String fileName) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        LOGGER.info("Excel File Name" + fileName);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnManageErrorLink));
        clickOnManageErrorLink.click();
        wait.until(ExpectedConditions.elementToBeClickable(clickOnrecordLink));
        clickOnrecordLink.click();
        boolean flag = false;
        ExcelReader excelReader;
        try {
            excelReader = new ExcelReader(fileName);
            int totalRecordsinExcelFile = excelReader.getRowCount("Sheet1") - 1;
            List<WebElement> records = driver.findElements(By.xpath("//tbody//tr"));
            LOGGER.info("Total records in Excel File" + totalRecordsinExcelFile);
            LOGGER.info("Total records" + records.size());
            flag = totalRecordsinExcelFile == records.size();
            System.out.println("Excel Sheet count" + totalRecordsinExcelFile);
            System.out.println("record size" + records.size());
            LOGGER.info("Flag" + " " + flag);
            Assert.assertEquals(flag, true);
        } catch (IOException e) {
            LOGGER.error("Exception is" + e.getMessage());
            Assert.assertEquals(flag, false);
            LOGGER.info("Flag" + flag);
            this.takeScreenshot("verifyRecords");
        }
    }

    @FindBy(xpath = "//input[@id='search']")
    WebElement seachtxt;

    @Step("Enter Batch File Name")
    public void enterBatchFileName(String FileName) {
        LOGGER.info("File Name" + FileName);
        seachtxt.clear();
        seachtxt.sendKeys(FileName);
    }

    @Step("Clicking On File CheckBox")
    public void clickOnCheckBox(String FileName) {
        LOGGER.info("File Name" + FileName);
        driver.findElement(By.xpath("//a[contains(text(),'" + FileName + "')]/../..//input[@type='checkbox']")).click();
    }

    @FindBy(xpath = "//select[@id='actions']")
    WebElement selectDropdn;

    @FindBy(xpath = "//input[@id='inputButtonGO']")
    WebElement goButton;

    @Step("Select Delete or Undelete Value From DropDown")
    public void clickOnSelectDropDown(String action, String notyMessage) {
        try {
            LOGGER.info("Inside Select dropdown method.");
            Select select = new Select(selectDropdn);
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info(action);
            Thread.sleep(100);
            select.selectByVisibleText(action);
            wait.until(ExpectedConditions.elementToBeClickable(goButton));
            goButton.click();
            LOGGER.info("Noty Message is" + notyMessage);
            checkNotyMessage(notyMessage);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnSelectDropDown");
        }
    }

    @Step("Verify Record Is Deleted Or Not")
    public void verifyBatchIsDeletedOrNot(String fileName) {
        LOGGER.info("File Name" + fileName);
        Assert.assertTrue(
                driver.findElement(By.xpath(" //a[contains(text(),'" + fileName + "')]/../following-sibling::td[3]"))
                        .isDisplayed());
    }

    @FindBy(xpath = "//input[@value='myself']")
    WebElement myselfLink;

    @Step("Click On MySelf Link")
    private void clickOnMySelfLink() {
        SoftAssert softAssert = new SoftAssert();
        LOGGER.info("Inside Clicking on MyselfLink");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(myselfLink));
        softAssert.assertTrue(myselfLink.isDisplayed());
        softAssert.assertAll();
        myselfLink.click();
    }

    @FindBy(xpath = "//a[@id='bussAreaIdLinkChange']")
    WebElement businessAreaLink;

    @Step("Click On Change Business Area Link")
    private void changeBusinessAreaLink() {
        if (isElementExists(By.xpath("//a[@id='bussAreaIdLinkChange']"))) {
            LOGGER.info("Inside change business area method" + businessAreaLink.getText());
            WebDriverWait wait = new WebDriverWait(driver, 50);
            wait.until(ExpectedConditions.elementToBeClickable(businessAreaLink));
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript("arguments[0].click();", businessAreaLink);
        }
    }

    @FindBy(id = "business_area")
    private WebElement whichPartOfBusinessDoesThis;

    @Step("Change Business Area")
    public void changeBusinessArea(String orgLevel) {
        LOGGER.info("Org level" + orgLevel);
        LOGGER.info("Inside change Business Area function");
        WebDriverWait wait = new WebDriverWait(driver, 30);
        wait.until(ExpectedConditions.visibilityOf(whichPartOfBusinessDoesThis));
        new Select(whichPartOfBusinessDoesThis).selectByVisibleText(orgLevel);
    }

    @FindBy(xpath = "//div[@class='breadcrumb']//a[contains(text(),'Records')]")
    WebElement recordLink;

    @Step("Click On Record Link")
    private void clickOnRecordLink() {
        if (isElementExists(By.xpath("//div[@class='breadcrumb']//a[contains(text(),'Records')]"))) {
            LOGGER.info("Inside Clicking On Record Link Method:");
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            SoftAssert soft_assert = new SoftAssert();
            wait.until(ExpectedConditions.elementToBeClickable(recordLink));
            soft_assert.assertTrue(recordLink.isDisplayed());
            recordLink.click();
            soft_assert.assertAll();
        } else {
            LOGGER.info("Click On Record Link method is not available ");
        }
    }

    @FindBy(xpath = "//input[@id='btnSubmit']")
    WebElement submitButton;

    @Step("Click On Submit Button")
    private void clickOnSubmitBtn() {
        LOGGER.info("Inside Clicking On Submit Button Method:");
        SoftAssert soft_assert = new SoftAssert();
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView();", submitButton);
            wait.until(ExpectedConditions.elementToBeClickable(submitButton));
            soft_assert.assertTrue(submitButton.isDisplayed());
            submitButton.click();
            soft_assert.assertAll();
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnSubmitBtn");
        }
    }

    @Step("List Of Errors And Warnings")
    private List<WebElement> listOfErrorsAndWarnings() {
        LOGGER.info("Inside listOfErrorsAndWarnings method");
        List<WebElement> errorList = driver.findElements(
                By.xpath("//*[contains(@class,'label label-danger')] | //*[contains(@class,'label label-warning')]"));
        LOGGER.info("Size of error list" + errorList.size());
        return errorList;
    }

    @Step("Errors And Warnings List For Vol Program Rule")
    private LinkedHashMap<Integer, String> errorsAndWarningsListForVol() {
        LOGGER.info("Inside errorsAndWarningsList method");
        LinkedHashMap<Integer, String> errorsWarningsListForVol = new LinkedHashMap<Integer, String>();
        errorsWarningsListForVol.put(1, "Missing or invalid Charity Id");
        errorsWarningsListForVol.put(2, "\'Skills-based activity?' is mandatory");
        errorsWarningsListForVol.put(3, "\'Personal Hours' must be hour");
        errorsWarningsListForVol.put(4, "Activity name missing");
        errorsWarningsListForVol.put(5, "\'Work Hours' must be hour");
        errorsWarningsListForVol.put(6, "\'Volunteering grant amount' must be amount");
        errorsWarningsListForVol.put(7, "Start date cannot be greater than end date");
        errorsWarningsListForVol.put(8, "BRID not found");
        errorsWarningsListForVol.put(9, "Mandatory field is missing");
        errorsWarningsListForVol.put(10, "\'Work Hours' must be greater than 0");
        errorsWarningsListForVol.put(11, "Possible duplicate event");
        return errorsWarningsListForVol;
    }

    @Step("Errors And Warnings List For MF  Program Rule")
    private LinkedHashMap<Integer, String> errorsAndWarningsListForMF() {
        LOGGER.info("Inside errorsAndWarningsList method");
        LinkedHashMap<Integer, String> errorsWarningsListForMF = new LinkedHashMap<Integer, String>();
        errorsWarningsListForMF.put(1, "Missing or invalid Charity Id");
        errorsWarningsListForMF.put(2, "Mandatory field is missing");
        errorsWarningsListForMF.put(3, "\'Amount Raised' must be greater than 0");
        errorsWarningsListForMF.put(4, "\'Amount Matched' must be greater than 0");
        errorsWarningsListForMF.put(5, "Start date cannot be greater than end date");
        errorsWarningsListForMF.put(6, "Invalid start date");
        errorsWarningsListForMF.put(7, "Invalid end date");
        errorsWarningsListForMF.put(8, "Activity name missing");
        errorsWarningsListForMF.put(9, "Possible duplicate event");
        errorsWarningsListForMF.put(10, "Matched amount can't be greater than raised amount");
        return errorsWarningsListForMF;
    }

    @Step("Resolve Error And Warnings From Record Page For MF Program Rule")
    public void resolveErrorsAndwarningsForMf(String charityName, String projectNo, String currency,
            String raisedAmount, String matchAmount, String activityName) throws InterruptedException {
        LinkedHashMap<Integer, String> errors = this.errorsAndWarningsListForMF();
        WebDriverWait wait = new WebDriverWait(driver, 500);
        List<WebElement> errorList = this.listOfErrorsAndWarnings();
        LOGGER.info("Error list size is" + errorList.size());
        for (int i = 0; i < errors.size(); i++) {
            if (isElementExists(By.xpath(
                    "//*[contains(@class,'label label-danger wrap-text')]/../../td[5]/a | //*[contains(@class,'label label-warning wrap-text')]/../../td[5]/a"))) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                LOGGER.info("Error and warning text" + errorAndWarningLink.getText());
                js.executeScript("arguments[0].scrollIntoView();", errorAndWarningLink);
                wait.until(ExpectedConditions.elementToBeClickable(errorAndWarningLink));
                errorAndWarningLink.click();
                for (Map.Entry entry : errors.entrySet()) {
                    Integer key = (Integer) entry.getKey();
                    LOGGER.info("Key is" + key);
                    switch (key) {
                    case 1:
                        LOGGER.info("Inside Missing or invalid Charity Id case");
                        LOGGER.info("Charity Name is" + charityName);
                        this.resolveInvalidCharityIdError(charityName);
                        break;
                    case 2:
                        LOGGER.info("Inside Mandatory field is missing");
                        LOGGER.info("Project No" + projectNo);
                        LOGGER.info("Currency" + currency);
                        LOGGER.info("Raised Amount" + raisedAmount);
                        LOGGER.info("Match Amount" + matchAmount);
                        this.resolveMissingFieldError(projectNo, currency, raisedAmount, matchAmount);
                        break;
                    case 3:
                        LOGGER.info("Inside Amount Raised' must be greater than 0");
                        this.resolveRaisedAmountError(raisedAmount);
                        break;
                    case 4:
                        LOGGER.info("Inside Amount Matched' must be greater than 0");
                        this.resolveMatchAmountError(matchAmount);
                        break;
                    case 5:
                        LOGGER.info("Inside Start date cannot be greater than end date");
                        this.resolveInvalidStartDateError();
                        this.resolveInvalidEndDateError();
                        break;
                    case 6:
                        LOGGER.info("Inside Invalid start date");
                        this.resolveInvalidStartDateError();
                        this.resolveInvalidEndDateError();
                        break;
                    case 7:
                        LOGGER.info("Inside Invalid end date");
                        this.resolveInvalidStartDateError();
                        this.resolveInvalidEndDateError();
                        break;
                    case 8:
                        LOGGER.info("Inside Activity name missing");
                        LOGGER.info("Activity Name" + activityName);
                        this.resolveActivityError(activityName);
                        break;
                    case 9:
                        LOGGER.info("Inside Possible duplicate event");
                        this.resolveDateErrorAndWarning();
                        break;
                    case 10:
                        LOGGER.info("Inside Matched amount can't be greater than raised amount");
                        this.resolveRaisedAmountError(raisedAmount);
                        this.resolveMatchAmountError(matchAmount);
                        break;
                    }
                }
                Thread.sleep(1000);
                this.clickOnSubmitBtn();
                this.clickOnRecordLink();
            }
        }
    }

    @FindBy(xpath = "//*[contains(@class,'label label-danger wrap-text')]/../../td[5]/a | //*[contains(@class,'label label-warning wrap-text')]/../../td[5]/a")
    WebElement errorAndWarningLink;

    @Step("Resolve Error And Warnings From Record Page For Vol Program Rule")
    public void resolveErrorsAndWarningsForVol(String charityName, String orgLevel, String activityName,
            String workHours, String pHours, String amt, String projectNo) throws Exception {
        LinkedHashMap<Integer, String> errors = this.errorsAndWarningsListForVol();
        WebDriverWait wait = new WebDriverWait(driver, 500);
        List<WebElement> errorList = this.listOfErrorsAndWarnings();
        LOGGER.info("Error list size is" + errorList.size());
        for (int i = 0; i < errorList.size(); i++) {
            if (isElementExists(By.xpath(
                    "//*[contains(@class,'label label-danger wrap-text')]/../../td[5]/a | //*[contains(@class,'label label-warning wrap-text')]/../../td[5]/a"))) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                LOGGER.info("Error and warning text" + errorAndWarningLink.getText());
                js.executeScript("arguments[0].scrollIntoView();", errorAndWarningLink);
                wait.until(ExpectedConditions.elementToBeClickable(errorAndWarningLink));
                errorAndWarningLink.click();
                for (Map.Entry entry : errors.entrySet()) {
                    Integer key = (Integer) entry.getKey();
                    LOGGER.info("Key is" + key);
                    switch (key) {
                    case 1:
                        LOGGER.info("Inside BRID not found case");
                        this.resolveBridNotFoundError(orgLevel);
                        break;
                    case 2:
                        LOGGER.info("Inside Missing or invalid Charity Id case");
                        this.resolveInvalidCharityIdError(charityName);
                        break;
                    case 3:
                        LOGGER.info("Inside Personal Hours' must be hour case");
                        this.resolvePersonalHoursError(pHours);
                        break;
                    case 4:
                        LOGGER.info("Inside Activity name missing case");
                        this.resolveActivityError(activityName);
                        break;
                    case 5:
                        LOGGER.info("Inside Work Hours' must be hour case");
                        this.resolveWorkHourError(workHours);
                        break;
                    case 6:
                        LOGGER.info("Inside Volunteering grant amount' must be amount case");
                        this.resolveVolGrantAmountError(amt);
                        break;
                    case 7:
                        LOGGER.info("Inside Start date cannot be greater than end date case");
                        this.resolveDateErrorAndWarning();
                        break;
                    case 8:
                        LOGGER.info("Inside 'Skills-based activity? is mandatory case");
                        this.resolveSkillBasedError();
                        break;
                    case 9:
                        LOGGER.info("Inside Mandatory field is missing case");
                        this.resolveMissingProjectNoError(projectNo);
                        break;
                    case 10:
                        LOGGER.info("\'Work Hours' must be greater than 0");
                        this.resolveWorkHourError(workHours);
                        break;
                    case 12:
                        LOGGER.info("Hours higher than normal (15 hrs)");
                        this.resolveWorkHourError(workHours);
                        break;
                    default:
                        LOGGER.info("Inside default Case");
                        break;
                    }
                }
                Thread.sleep(1000);
                this.clickOnSubmitBtn();
                this.clickOnRecordLink();
            }
        }

    }

    @Step("Errors And Warnings List For PG  Program Rule")
    private LinkedHashMap<Integer, String> errorsAndWarningsListForPG() {
        LOGGER.info("Inside errorsAndWarningsList method");
        LinkedHashMap<Integer, String> errorsWarningsListForPG = new LinkedHashMap<Integer, String>();
        errorsWarningsListForPG.put(1, "Possible duplicate event");
        errorsWarningsListForPG.put(2, "Missing or invalid Charity Id");
        errorsWarningsListForPG.put(3, "\'Donation Amount' must be greater than 0");
        errorsWarningsListForPG.put(4, "Start date cannot be greater than end date");
        errorsWarningsListForPG.put(5, "Invalid start date");
        errorsWarningsListForPG.put(6, "Invalid end date");
        errorsWarningsListForPG.put(7, "Activity name missing");
        errorsWarningsListForPG.put(8, "BRID not found");
        return errorsWarningsListForPG;
    }

    @FindBy(css = "input#q_id-1303")
    WebElement donationAmtTxt;

    @Step("Enter Donation Amount")
    private void enterDonationAmount(String amount) {
        LOGGER.info("Enter Donation Amount" + amount);
        donationAmtTxt.clear();
        donationAmtTxt.sendKeys(amount);
    }

    @Step("Resolve Error And Warnings From Record Page For PG  Program Rule")
    public void resolveErrorsAndWarningsForPG(String charityName, String orgLevel, String activityName, String amount)
            throws Exception {
        LinkedHashMap<Integer, String> errors = this.errorsAndWarningsListForPG();
        WebDriverWait wait = new WebDriverWait(driver, 500);
        List<WebElement> errorList = this.listOfErrorsAndWarnings();
        LOGGER.info("Error list size is" + errorList.size());
        for (int i = 0; i < errorList.size(); i++) {
            if (isElementExists(By.xpath(
                    "//*[contains(@class,'label label-danger wrap-text')]/../../td[5]/a | //*[contains(@class,'label label-warning wrap-text')]/../../td[5]/a"))) {
                JavascriptExecutor js = (JavascriptExecutor) driver;
                LOGGER.info("Error and warning text" + errorAndWarningLink.getText());
                js.executeScript("arguments[0].scrollIntoView();", errorAndWarningLink);
                wait.until(ExpectedConditions.elementToBeClickable(errorAndWarningLink));
                errorAndWarningLink.click();
                for (Map.Entry entry : errors.entrySet()) {
                    Integer key = (Integer) entry.getKey();
                    LOGGER.info("Key is" + key);
                    switch (key) {
                    case 1:
                        LOGGER.info("Inside Missing or invalid Charity Id case");
                        this.resolveInvalidCharityIdError(charityName);
                        break;
                    case 2:
                        LOGGER.info("Inside Possible duplicate event case");
                        this.resolveDateErrorAndWarning();
                        break;
                    case 3:
                        LOGGER.info("Inside \'Donation Amount' must be greater than 0 case");
                        this.enterDonationAmount(amount);
                        break;
                    case 4:
                        LOGGER.info("Inside Start date cannot be greater than end date case");
                        this.resolveInvalidStartDateError();
                        this.resolveInvalidEndDateError();
                        break;
                    case 5:
                        LOGGER.info("Inside Invalid start date case");
                        this.resolveInvalidStartDateError();
                        this.resolveInvalidEndDateError();
                        break;
                    case 6:
                        LOGGER.info("Inside Invalid end date case");
                        this.resolveInvalidStartDateError();
                        this.resolveInvalidEndDateError();
                        break;
                    case 7:
                        LOGGER.info("Inside Activity name missing case");
                        LOGGER.info("Activity Name" + activityName);
                        this.resolveActivityError(activityName);
                        break;
                    case 8:
                        LOGGER.info("Inside BRID not found case");
                        this.resolveBridNotFoundError(orgLevel);
                        break;
                    default:
                        LOGGER.info("Inside default Case");
                        break;
                    }
                }
                Thread.sleep(1000);
                this.clickOnSubmitBtn();
                this.clickOnRecordLink();
            }
        }
    }

    @FindBy(xpath = "*//*[contains(@class,'form-submit')]/input[2]")
    WebElement saveAndNextbtn;

    @Step("Clicking On Save And Next Button")
    private void clickOnSaveAndNextBtn() {
        try {
            if (isElementExists(By.xpath("*//*[contains(@class,'form-submit')]/input[2]"))
                    && isElementPresent(By.xpath("*//*[contains(@class,'form-submit')]/input[2]"))) {
                LOGGER.info("Inside clickOnSaveAndNextBtn method");
                WebDriverWait wait = new WebDriverWait(driver, 20);
                wait.until(ExpectedConditions.elementToBeClickable(saveAndNextbtn));
                Assert.assertTrue(saveAndNextbtn.isDisplayed());
                saveAndNextbtn.click();
                this.checkForClashPopUp();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnSaveAndNextBtn");
        }

    }

    @FindBy(xpath = "//input[@value='SAVE AND RETURN TO BATCH']")
    WebElement returnToBatchBtn;

    @Step("Clicking on save and return to batch button")
    private void clickOnSaveAndReturnToBatchBtn() {
        try {
            if (isElementExists(By.xpath("//*[@value='SAVE AND RETURN TO BATCH']"))) {
                SoftAssert soft_assert = new SoftAssert();
                WebDriverWait wait = new WebDriverWait(driver, 30);
                wait.until(ExpectedConditions.elementToBeClickable(returnToBatchBtn));
                soft_assert.assertTrue(returnToBatchBtn.isDisplayed());
                returnToBatchBtn.click();
                this.checkForClashPopUp();
                soft_assert.assertAll();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnSaveAndReturnToBatchBtn");
        }
    }

    @Step("Click On Errors And Warnings Records")
    public void clickOnErrorWarningRecord(String charityName, String orgLevel, String ActivityName, String workHours,
            String pHours, String amt, String projectNo) {
        Map<Integer, String> errors = this.errorsAndWarningsListForVol();
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 500);
        List<WebElement> records = driver.findElements(By.xpath("//tbody//tr"));
        if (isElementExists(By.xpath(
                "//*[contains(@class,'label label-danger wrap-text')]/../../td[5]/a | //*[contains(@class,'label label-warning wrap-text')]/../../td[5]/a"))) {
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView();", errorAndWarningLink);
            wait.until(ExpectedConditions.elementToBeClickable(errorAndWarningLink));
            soft_assert.assertTrue(errorAndWarningLink.isDisplayed());
            errorAndWarningLink.click();
            soft_assert.assertAll();
        }
        LOGGER.info("Record Size" + records.size());
        for (int i = 0; i < records.size(); i++) {
            for (Map.Entry entry : errors.entrySet()) {
                {
                    if (isElementExists(By.xpath("*//*[contains(text(),'" + entry.getValue() + "')]"))) {
                        LOGGER.info("Charity Name" + charityName);
                        this.resolveInvalidCharityIdError(charityName);
                        LOGGER.info("Activity Name" + charityName);
                        this.resolveActivityError(ActivityName);
                        this.resolveSkillBasedError();
                        LOGGER.info("Personal Hours" + pHours);
                        this.resolvePersonalHoursError(pHours);
                        LOGGER.info("Work Hours" + pHours);
                        this.resolveWorkHourError(workHours);
                        LOGGER.info("Amount" + amt);
                        this.resolveVolGrantAmountError(amt);
                        this.resolveDateErrorAndWarning();
                        LOGGER.info("Org Level" + orgLevel);
                        this.resolveBridNotFoundError(orgLevel);
                        LOGGER.info("Project No" + projectNo);
                        this.resolveMissingProjectNoError(projectNo);
                        this.clickOnSaveAndNextBtn();
                    }
                }
            }
            this.clickOnSaveAndReturnToBatchBtn();
        }
    }

    @Step("Resolve Invalid Or Missing Charity Id Error")
    private void resolveInvalidCharityIdError(String charityName) {
        try {
            LOGGER.info("Charity Name " + charityName);
            SoftAssert soft_assert = new SoftAssert();
            if (isElementExists(By.xpath(
                    "*//*[@for='charity_name' and contains(text(),'Charity')]/../div[contains(text(),'Missing or invalid Charity Id ')]"))) {
                LOGGER.info("Inside Missing or Invalid Charity Method");
                WebDriverWait wait = new WebDriverWait(driver, 1000);
                WebElement changecharityLink = driver
                        .findElement(By.xpath("//div[contains(text(),'Missing or invalid Charity Id ')]/../a"));
                wait.until(ExpectedConditions.elementToBeClickable(changecharityLink));
                soft_assert.assertTrue(changecharityLink.isDisplayed());
                changecharityLink.click();
                LOGGER.info("Change charity link text" + changecharityLink.getText());
                this.enterCharityName(charityName);
                WebElement saveCharityLink = driver.findElement(By
                        .xpath("//div[contains(text(),'Missing or invalid Charity Id ')]/../a[@id='linkCharitySave']"));
                wait.until(ExpectedConditions.elementToBeClickable(saveCharityLink));
                LOGGER.info("Save charity link text" + saveCharityLink.getText());
                soft_assert.assertTrue(saveCharityLink.isDisplayed());
                saveCharityLink.click();
                Thread.sleep(1000);
                soft_assert.assertAll();
            }
        } catch (Exception e) {
            this.takeScreenshot("resolveInvalidCharityIdError");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @Step("Resolve BRID Not Found Error")
    private void resolveBridNotFoundError(String orgLevel) {
        try {
            if (isElementExists(By.xpath("*//div[contains(@class,'error-message')]"))) {
                LOGGER.info(orgLevel);
                clickOnMySelfLink();
                changeBusinessAreaLink();
                changeBusinessArea(orgLevel);
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("resolveBridNotFoundError");
        }
    }

    @FindBy(xpath = "*//*[@name='activity_name']")
    WebElement activityName;

    @Step("Resolve Activity Name Missing Error")
    private void resolveActivityError(String name) {
        try {
            if (isElementExists(By.xpath("*//*[@name='activity_name']/following-sibling::div"))) {
                LOGGER.info("ActivityName" + name);
                activityName.sendKeys(name);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("resolveActivityError");
        }
    }

    @FindBy(xpath = "//input[@id='activity_start_date']")
    WebElement activityStartDatetxt;

    @FindBy(xpath = "//input[@id='activity_end_date']")
    WebElement activityEndDatetxt;

    @FindBy(xpath = "//input[@id='q_id-1207']")
    WebElement workHourtxt;

    @Step("Resolve Work Hour Errors")
    private void resolveWorkHourError(String workHours) {
        LOGGER.info("Work Hours" + workHours);
        try {
            if (isElementExists(By.xpath("//input[@id='q_id-1207']/../../following-sibling::div"))) {
                workHourtxt.clear();
                workHourtxt.sendKeys(workHours);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("resolveErrorForworkHour");
        }
    }

    @FindBy(xpath = "//input[@id='q_id-1208']")
    WebElement pHourtxt;

    @Step("Resolve Personal Hour Errors")
    private void resolvePersonalHoursError(String personalHours) {
        try {
            if (isElementExists(By.xpath("//input[@id='q_id-1208']/../../following-sibling::div"))) {
                LOGGER.info("Personal Hours" + personalHours);
                pHourtxt.clear();
                pHourtxt.sendKeys(personalHours);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("resolvePersonalHoursError");
        }
    }

    @FindBy(xpath = "//*[@id='q-container-1205']//label[1]/input")
    WebElement skillBasedRadioBtn;

    @Step("Resolve Skill Based Errors")
    private void resolveSkillBasedError() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 20);
            if (isElementExists(By.xpath("//*[@id='q-container-1205']//label[1]/input//../../../following::div[1]"))) {
                LOGGER.info(skillBasedRadioBtn.getText());
                wait.until(ExpectedConditions.elementToBeClickable(skillBasedRadioBtn));
                JavascriptExecutor executor = (JavascriptExecutor) driver;
                executor.executeScript("arguments[0].click();", skillBasedRadioBtn);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("resolveSkillBasedError");
        }
    }

    @FindBy(xpath = "//input[@id='q_id-1206']")
    WebElement grantAmt;

    @Step("Resolve Vol Garnt Amount  Errors")
    private void resolveVolGrantAmountError(String amt) {
        try {
            if (isElementExists(By.xpath("//input[@id='q_id-1206']/../../following-sibling::div"))) {
                LOGGER.info("Vol grant amount is" + amt);
                grantAmt.clear();
                grantAmt.sendKeys(amt);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("resolveVolGrantAmountError");
        }
    }

    @FindBy(xpath = "//*[@id='q_id-1204']")
    WebElement projectNotxt;

    @Step("Resolve Missing Project No Errors")
    private void resolveMissingProjectNoError(String projectNo) {
        try {
            if (isElementExists(By.xpath("//input[@id='q_id-1204']/../../following-sibling::div"))) {
                LOGGER.info("project no is" + projectNo);
                projectNotxt.clear();
                projectNotxt.sendKeys(projectNo);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("resolveMissingProjectNoError");
        }
    }

    @Step("Resolve Work Hour Errors or Warnings ")
    private void resolveWorkHourErrror(String workHours) {
        LOGGER.info("Work Hour" + workHours);
        workHourtxt.clear();
        workHourtxt.sendKeys(workHours);
    }

    @FindBy(xpath = "//*[@id='q_id-1101']")
    WebElement projectNumber;

    @Step("Resolve Missing Project No Error")
    private void resolveMissingMfProj(String projectNo) {
        if (isElementExists(By.xpath("//input[@id='q_id-1101']/../../following-sibling::div"))) {
            LOGGER.info("project no is" + projectNo);
            projectNumber.clear();
            projectNumber.sendKeys(projectNo);
        }
    }

    @FindBy(xpath = "//*[@name='q_id-1102']")
    WebElement currencyDropDn;

    @Step("Resolve Missing Currency Error")
    private void resolveMissingCurrencyError(String currency) {
        if (isElementExists(By.xpath("//*[@name='q_id-1102']/../../following-sibling::div"))) {
            LOGGER.info("Currency Name is" + currency);
            Select currencyDropDown = new Select(currencyDropDn);
            currencyDropDown.selectByVisibleText(currency);
        }
    }

    @Step("Resolve Missing Field Errors")
    private void resolveMissingFieldError(String projectNo, String currency, String raisedAmount, String matchAmount) {
        LOGGER.info("Project No is" + projectNo);
        LOGGER.info("Project No is" + currency);
        LOGGER.info("Raised Amount" + raisedAmount);
        LOGGER.info("Match Amount" + matchAmount);
        this.resolveMissingMfProj(projectNo);
        this.resolveMissingCurrencyError(currency);
        this.resolveRaisedAmountError(raisedAmount);
        this.resolveMatchAmountError(matchAmount);
    }

    int value = 40;

    @Step("ResolveDuplicate Event Date Error")
    private void resolveDuplicateEventDateError() {
        if (driver.findElement(By.xpath("//input[@id='activity_start_date']/../following-sibling::div"))
                .isDisplayed()) {
            try {
                LOGGER.info("value" + value);
                DataEntry dataEntryPage = new DataEntry(driver);
                activityStartDatetxt.clear();
                dataEntryPage.selectActivityStartDate(dataEntryPage.getCurrentDate(value));
                Thread.sleep(1000);
                activityEndDatetxt.clear();
                dataEntryPage.selectActivityEndDate(dataEntryPage.getCurrentDate(value));
                value++;
                LOGGER.info("value" + value);
            } catch (Exception e) {
                this.takeScreenshot("resolveDuplicateEventDateError");
                LOGGER.error("Exception is" + e.getMessage());
            }
        }
    }

    @Step("Resolve Invalid Start Date Error")
    private void resolveInvalidStartDateError() {
        if (isElementExists(By.xpath("//input[@id='activity_start_date']/../following-sibling::div")) && driver
                .findElement(By.xpath("//input[@id='activity_start_date']/../following-sibling::div")).isDisplayed()) {
            DataEntry dataEntryPage = new DataEntry(driver);
            activityStartDatetxt.clear();
            try {
                LOGGER.info("value" + value);
                dataEntryPage.selectActivityStartDate(dataEntryPage.getCurrentDate(value));
                Thread.sleep(1000);
                activityEndDatetxt.clear();
                dataEntryPage.selectActivityEndDate(dataEntryPage.getCurrentDate(value));
                value++;
                LOGGER.info("value" + value);
            } catch (Exception e) {
                this.takeScreenshot("resolveInvalidStartDateError");
                LOGGER.error("Exception is" + e.getMessage());
            }
        }
    }

    @Step("Resolve Invalid End Date Error")
    private void resolveInvalidEndDateError() {
        if (isElementExists(By.xpath("//input[@id='activity_end_date']/../following-sibling::div")) && driver
                .findElement(By.xpath("//input[@id='activity_end_date']/../following-sibling::div")).isDisplayed()) {
            DataEntry dataEntryPage = new DataEntry(driver);
            try {
                LOGGER.info("value" + value);
                Thread.sleep(1000);
                dataEntryPage.selectActivityStartDate(dataEntryPage.getCurrentDate(value));
                Thread.sleep(1000);
                activityEndDatetxt.clear();
                dataEntryPage.selectActivityEndDate(dataEntryPage.getCurrentDate(value));
                value++;
                LOGGER.info("value" + value);
            } catch (Exception e) {
                this.takeScreenshot("resolveInvalidStartDateError");
                LOGGER.error("Exception is" + e.getMessage());
            }
        }
    }

    @Step("Resolve Possible Duplicate Event value")
    private void resolveDateErrorAndWarning() {
        LOGGER.info("value" + value);
        DataEntry dataEntryPage = new DataEntry(driver);
        try {
            if (isElementExists(By.xpath("//span//a[contains(text(),'Possible duplicate event')]"))) {
                activityStartDatetxt.clear();
                dataEntryPage.selectActivityStartDate(dataEntryPage.getCurrentDate(value));
                Thread.sleep(1000);
                activityEndDatetxt.clear();
                dataEntryPage.selectActivityEndDate(dataEntryPage.getCurrentDate(value));
                value++;
                LOGGER.info("value" + value);
            }
            if (driver.findElement(By.xpath("//input[@id='activity_start_date']/../following-sibling::div"))
                    .isDisplayed()) {
                LOGGER.info("value" + value);
                activityStartDatetxt.clear();
                dataEntryPage.selectActivityStartDate(dataEntryPage.getCurrentDate(value));
                Thread.sleep(1000);
                activityEndDatetxt.clear();
                dataEntryPage.selectActivityEndDate(dataEntryPage.getCurrentDate(value));
                value++;
                LOGGER.info("value" + value);
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("resolvePossibleDuplicateEventWarning");
        }
    }

    @FindBy(xpath = "//input[@id='search']")
    WebElement searchtxt;

    @Step("Enter text in search text box")
    public void enterSearchtxt(String text) {
        LOGGER.info("Search text is" + text);
        searchtxt.clear();
        searchtxt.sendKeys(text);
    }

    @Step("Click On temp Record Link")
    private void clickOnTempRecord(String FileName) {
        LOGGER.info("Inside Click On Temp Record Method ");
        LOGGER.info("File name is" + FileName);
        WebDriverWait wait = new WebDriverWait(driver, 5);
        WebElement checkBoxLink = driver
                .findElement(By.xpath("//tr[1]//*[contains(text(),'" + FileName + "')]/../td//input[1]"));
        wait.until(ExpectedConditions.elementToBeClickable(checkBoxLink));
        checkBoxLink.click();
    }

    @FindBy(xpath = "//select[@id='actions']")
    WebElement actionDropDown;

    @Step("Select value from record dropdown")
    private void recordDropDown(String action, String fileName) {
        LOGGER.info("Action" + action);
        Select select = new Select(actionDropDown);
        switch (action) {
        case "Change programme rule":
            LOGGER.info("Inside Change programme rule case");
            this.clickOnTempRecord(fileName);
            select.selectByVisibleText(action);
            break;
        case "Accept warning(s)":
            LOGGER.info("Inside Accept warning(s) case");
            this.clickOnTempRecord(fileName);
            LOGGER.info(action);
            select.selectByVisibleText(action);
            break;
        case "Skip record(s)":
            LOGGER.info("Inside Skip record(s) case");
            this.clickOnTempRecord(fileName);
            select.selectByVisibleText(action);
            break;
        case "Include skipped record(s)":
            LOGGER.info("Inside Include skipped record(s) case");
            this.clickOnTempRecord(fileName);
            select.selectByVisibleText(action);
            break;
        case "Approve record(s)":
            LOGGER.info("Inside Approve record(s) case");
            this.clickOnTempRecord(fileName);
            select.selectByVisibleText(action);
            break;
        case "Authorise record(s)":
            LOGGER.info("Inside Authorise record(s) case");
            this.clickOnTempRecord(fileName);
            select.selectByVisibleText(action);
            break;
        case "Allow to proceed record(s)":
            LOGGER.info("Inside Allow to proceed record(s) case");
            this.clickOnTempRecord(fileName);
            select.selectByVisibleText(action);
            break;
        case "default":
            LOGGER.info("Inside default case");
            Assert.fail("Action for dropdown is not avaiable");
            break;
        }
    }

    @FindBy(xpath = "//select[@id='errors']")
    WebElement errorFilterDropdown;

    @Step("Select Errors And Warnings Filter")
    public void errorFilterDropDown(String action, String recordStatus) throws Exception {
        LOGGER.info("Action" + action);
        LOGGER.info("Skip Message" + recordStatus);
        Select select = new Select(errorFilterDropdown);
        String recordId = this.getTempRecordFromList();
        switch (action) {
        case "All":
            LOGGER.info("Inside All case");
            select.selectByIndex(1);
            this.clickOnContinueButton(14);
            break;
        case "Has errors":
            LOGGER.info("Inside Has errors case");
            select.selectByVisibleText(action);
            this.clickOnContinueButton(14);
            Assert.assertTrue(driver.findElement(By.xpath("//tr[contains(@class,'error')]")).isDisplayed());
            break;
        case "Has warnings":
            LOGGER.info("Inside Has warnings case");
            select.selectByVisibleText(action);
            this.clickOnContinueButton(14);
            Assert.assertTrue(driver.findElement(By.xpath("//tr[contains(@class,'warning')]")).isDisplayed());
            break;
        case "Has skipped":
            LOGGER.info("Inside Has skipped case");
            select.selectByVisibleText(action);
            this.clickOnContinueButton(14);
            break;
        case "Has errors or warnings":
            LOGGER.info("Inside Has skipped case");
            select.selectByVisibleText(action);
            this.clickOnContinueButton(14);
            this.verifySkippedRecord(recordId, recordStatus);
            break;
        case "No errors or warnings":
            LOGGER.info("Inside No errors or warnings case");
            select.selectByVisibleText(action);
            break;
        case "default":
            LOGGER.info("Inside default case");
            break;
        }
    }

    @Step("Verify Record is Skiped Or Not")
    private void verifySkippedRecord(String skipRecord, String skipMsg) {
        LOGGER.info("Skip Record" + skipRecord);
        LOGGER.info("Skip Message" + skipMsg);
        Assert.assertTrue(skipMsg.equalsIgnoreCase(
                driver.findElement(By.xpath("//a[contains(text(),'" + skipRecord + "')]/../../td[2]")).getText()));
    }

    @FindBy(xpath = "//tbody/tr[1]/td[5]/a")
    WebElement firstRecordLink;

    @Step("Click On Temp Record")
    public void clickOnTempRecordLink() {
        SoftAssert softAssert = new SoftAssert();
        LOGGER.info("Inside Click on Temp Record Link Method");
        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.elementToBeClickable(firstRecordLink));
        softAssert.assertTrue(firstRecordLink.isDisplayed());
        firstRecordLink.click();
        softAssert.assertAll();
    }

    @Step("Verify Temp Record is Updated or Not ")
    public void verifyRecordUpdated(String msg) {
        String message = driver.findElement(By.xpath("//div[@id='msg_1']//span")).getText();
        LOGGER.info("Application updated msg=" + message);
        LOGGER.info(msg);
        Assert.assertTrue(msg.equalsIgnoreCase(message));
    }

    @Step("Verify Record is Skipped or not")
    private void verifyRecordskipedOrNot(String skipRecordNotyMsg, String skipRecordTxt) {
        LOGGER.info("Skip Record Noty Msg" + skipRecordNotyMsg);
        LOGGER.info(skipRecordTxt);
        this.checkNotyMessage(skipRecordNotyMsg);
        String skipTxt = driver.findElement(By.xpath("//tbody//tr[1]//td[2]")).getText();
        LOGGER.info(skipTxt);
        Assert.assertTrue(skipRecordTxt.equalsIgnoreCase(skipTxt));
    }

    @Step("Skip record from batchList")
    public void skipRecords(String action, String skipRecordNotyMsg, String skipRecordTxt, String fileName) {
        LOGGER.info("Dropdown Action is" + action);
        LOGGER.info("Noty Messgage is" + skipRecordNotyMsg);
        LOGGER.info("Skip Record text is" + skipRecordTxt);
        LOGGER.info("FileName is" + fileName);
        try {
            recordDropDown(action, fileName);
            this.clickOnContinueButton(18);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            Assert.fail("Exception Ocuured");
            this.takeScreenshot("SkipAndAcceptWarnings");
        }
    }

    @Step("Include skipped record")
    public void includeSkippedRecord(String action, String includeRecordMsgs, String fileName, String recordStatus) {
        LOGGER.info("Dropdown Action is" + action);
        LOGGER.info("Include record noty message is" + includeRecordMsgs);
        LOGGER.info("FileName is" + fileName);
        try {
            Thread.sleep(1000);
            recordDropDown(action, fileName);
            this.clickOnContinueButton(18);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("includeSkippedRecord()");
        }
    }

    @Step("Accept warnings of record")
    public void acceptWarnings(String action, String notyMsg, String fileName) {
        LOGGER.info("Dropdown Action is" + action);
        LOGGER.info("Noty Message is" + notyMsg);
        LOGGER.info("File Name is" + fileName);
        try {
            recordDropDown(action, fileName);
            this.clickOnContinueButton(18);
            this.checkNotyMessage(notyMsg);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            Assert.fail("Exception Ocuured");
            this.takeScreenshot("acceptWarnings()");
        }
    }

    @Step("Get Temp Record From Record List Page")
    private String getTempRecordFromList() {
        String recordId = driver.findElement(By.xpath("//tbody//tr[1]//td[5]/a")).getText();
        LOGGER.info("Temp record id" + recordId);
        return recordId;
    }

    @Step("Click On Errors And Warnings Link")
    public void clickOnErrorAndWarningLink(String fileName) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info("File Name is" + fileName);
        WebElement link = driver
                .findElement(By.xpath("//a[contains(text(),'" + fileName + "')]/../following-sibling::td[3]/div[2]/a"));
        wait.until(ExpectedConditions.elementToBeClickable(link));
        LOGGER.info("Link Status" + link.isDisplayed());
        soft_assert.assertTrue(link.isDisplayed());
        soft_assert.assertAll();
        link.click();
    }

    @Step("Click On Edit Record Link")
    public void clickOnEditRecordLink(String fileName) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info("File Name is" + fileName);
        WebElement link = driver
                .findElement(By.xpath("//a[contains(text(),'" + fileName + "')]/../following-sibling::td[4]/a"));
        wait.until(ExpectedConditions.elementToBeClickable(link));
        LOGGER.info("Link Status" + link.isDisplayed());
        soft_assert.assertTrue(link.isDisplayed());
        soft_assert.assertAll();
        link.click();
    }

    @Step("Verifying Weather Warnings Or Errors are Resolved Or Not ")
    private void verifyErrorOrWarningResolved() {
        Map<Integer, String> errors = this.errorsAndWarningsListForVol();
        SoftAssert soft_assert = new SoftAssert();
        for (Map.Entry entry : errors.entrySet()) {
            if (isElementExists(By.xpath("//*[contains(text(),'" + entry.getValue() + "')]"))) {
                LOGGER.info("Inside verifyErrorOrWarningResolved");
                LOGGER.info("Error" + entry.getValue());
                soft_assert.assertTrue(driver
                        .findElement(By.xpath("//* [contains(text(),'" + entry.getValue()
                                + "')]/parent::*[contains(@class,'label label-danger-overridden')] | //*[contains(text(),'"
                                + entry.getValue()
                                + "')]/parent::*[contains(@class,'label label-warning-overridden')]"))
                        .isDisplayed());
                soft_assert.assertAll();
            }
        }
    }

    @Step("Clicking On Submit Batch File Button")
    public void clickOnSubmitBatchBtn(String fileName, String notyMsg, String expectedMsg) throws InterruptedException {
        LOGGER.info("File name is " + fileName);
        LOGGER.info("Expected Message is" + expectedMsg);
        LOGGER.info("Noty Message is" + notyMsg);
        driver.findElement(By.xpath("//a[contains(text(),'" + fileName + "')]/../following-sibling::td[4]/a")).click();
        this.checkNotyMessage(notyMsg);
        Thread.sleep(2000);
        WebElement element = driver
                .findElement(By.xpath("//a[contains(text(),'" + fileName + "')]/../following-sibling::td[3]"));
        WebDriverWait wait = new WebDriverWait(driver, 30);
        wait.until(ExpectedConditions.visibilityOf(element));
        String actualMsg = element.getText();
        LOGGER.info("Actual Message is" + actualMsg);
    }

    @Step("Verify Record is displayed or not")
    public void verifyRecordIsDisplayedOrNot(String expectedTxt) {
        LOGGER.info("Inside Verify Record Message Method");
        String actualTxt = driver.findElement(By.xpath("*//*[contains(@class,'alert-warning')]/span")).getText();
        LOGGER.info("Expected Message" + expectedTxt);
        LOGGER.info("Actual Message" + actualTxt);
    }

    @FindBy(xpath = "//input[@name='q_id-1101']")
    WebElement projectNo;

    @Step("Resolve Missing project no error")
    private void resolveProjectNoMissingError(String projNo) {
        if (isElementExists(By.xpath("//input[@name='q_id-1101']/../../following-sibling::div//li"))) {
            LOGGER.info("Project No is" + projNo);
            projectNo.clear();
            projectNo.sendKeys(projNo);
        }
    }

    @FindBy(xpath = "//select[@name='q_id-1102']")
    WebElement currencyDropDown;

    @Step("Resolve Currency Error")
    private void resolveCurrencyError(String currency) {
        if (isElementExists(By.xpath("//select[@name='q_id-1102']/../../following-sibling::div//li"))) {
            LOGGER.info("Currency is" + currency);
            Select currencyDropdown = new Select(currencyDropDown);
            currencyDropdown.selectByVisibleText(currency);
        }
    }

    @FindBy(xpath = "//input[@name='q_id-1103']")
    WebElement raisedAmt;

    @Step("Resolve Raised Amount Error")
    private void resolveRaisedAmountError(String raisedAmount) {
        if (isElementExists(By.xpath("//input[@name='q_id-1103']/../../following-sibling::div//li"))) {
            LOGGER.info("Raised Amount" + raisedAmount);
            raisedAmt.clear();
            raisedAmt.sendKeys(raisedAmount);
        }
    }

    @FindBy(xpath = "//input[@name='q_id-1104']")
    WebElement matchAmt;

    private void resolveMatchAmountError(String matchAmount) {
        if (isElementExists(By.xpath("//input[@name='q_id-1104']/../../following-sibling::div//li"))) {
            LOGGER.info("Match Amount" + matchAmount);
            matchAmt.clear();
            matchAmt.sendKeys(matchAmount);
        }
    }

    @Step("Click On Batch Link")
    public void clickOnBatchLink(String fileName) {
        LOGGER.info("Inside Click On Batch Link");
        WebDriverWait wait = new WebDriverWait(driver, 100);
        LOGGER.info("File Name" + fileName);
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'" + fileName + "')]"));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    /*
     * This function is used to get first record from batch list
     */
    @Step("Get Current Record")
    private WebElement getCurrentRecord() {
        LOGGER.info("Inside get current record from list of records");
        List<WebElement> list = this.getListOfRecords();
        WebElement record = list.get(0);
        LOGGER.info("Record Name = " + record.getText());
        return record;
    }

    /*
     * This function is used to get list of records from batch list
     */
    @Step("Get List Of Records")
    private List<WebElement> getListOfRecords() {
        LOGGER.info("Inside get list of elements");
        List<WebElement> list = driver.findElements(By.xpath("//tbody//tr//td[5]/a"));
        return list;
    }

    /*
     * This function is used to get record name from first record from batch
     * list
     */
    @Step("Get Current Record Name")
    public String getCurrentRecordName() {
        String recordName = getCurrentRecord().getText();
        return recordName;
    }

    /*
     * This function is used to click on first record from submitted batch
     * records
     */
    @Step("Click On First Record Link")
    public void clickOnFirstRecordLink() {
        LOGGER.info("Inside Click On First Record Link");
        WebElement record = this.getCurrentRecord();
        WebDriverWait wait = new WebDriverWait(driver, 100);
        wait.until(ExpectedConditions.elementToBeClickable(record));
        record.click();
    }
}
