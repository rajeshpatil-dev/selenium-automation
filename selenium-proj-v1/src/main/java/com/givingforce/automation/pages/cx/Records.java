package com.givingforce.automation.pages.cx;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class Records extends BasePage {
    Logger LOGGER = Logger.getLogger(Records.class);

    public Records(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@id='search']")
    WebElement searchtxtField;

    public void searchRecord(String recordName) throws Exception {
        LOGGER.info("Record Name" + recordName);
        WebDriverWait wait = new WebDriverWait(driver, 5);
        searchtxtField.clear();
        searchtxtField.sendKeys(recordName);
        clickOnContinueButton(14);
        WebElement element = driver.findElement(
                By.xpath("//td[contains(text(),'" + recordName + "')]/../td[1]/following-sibling::td[4]/a"));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @FindBy(xpath = "//a[contains(text(),'Records')]")
    WebElement recordLink;

    @Step("Clicking on Record Link")
    public void clickOnRecordLink() {
        LOGGER.info("Inside click on Record link");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(recordLink));
        recordLink.click();
    }

    @FindBy(xpath = "//*[@class='submit button']/input[@value='Cancel']")
    WebElement cancelBtn;

    @Step("Clicking on Cancel Button")
    private void cancelApplicationBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.visibilityOf(cancelBtn));
        Assert.assertTrue(cancelBtn.isEnabled());
        wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
        cancelBtn.click();
    }

    @Step("Verify Application is canceled or not")
    private void verifyAppCancel(String cancelmsg) {
        LOGGER.info("Cancel message" + cancelmsg);
        checkNotyMessage(cancelmsg);
    }

    @Step("Verify Application is Uncancel or not")
    private void verifyUncancelApp(String uncancelMsg) {
        LOGGER.info("UnCancel message" + uncancelMsg);
        checkNotyMessage(uncancelMsg);
    }

    @FindBy(xpath = "//*[@id='cancelEmailTemplates_1']")
    WebElement locateReason;

    @FindBy(xpath = "//*[@id='rdoSend_1' and @value='dontsend']")
    WebElement donotSendCheckBox;

    @FindBy(xpath = "//*[@id='rdoSend_1' and @value='send']")
    WebElement sendMailChkBox;

    @FindBy(xpath = "//*[@id='btnContinue_1' and @value='CANCEL']")
    WebElement clickOnCancel;

    @FindBy(xpath = "//input[@id='btnUnCancel_1']")
    WebElement uncancelBtn;
    @FindBy(xpath = "//*[contains(@id,'cn_subject_2')]")
    WebElement subject;
    @FindBy(xpath = "//*[contains(@id,'cn_messageText_2')]")
    WebElement messageText;

    @Step("Cancel Application Mail")
    public void cancelAppMail(String cancelMsg, String uncancelMsg) throws Exception {
        cancelApplicationBtn();
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        Thread.sleep(4000);
        Thread.sleep(3000);
        if (isElementPresent(By.xpath("//*[@id='cancelEmailTemplates_1']/option[2]"))) {
            Select select = new Select(locateReason);
            select.selectByIndex(1);
        } else {
            subject.sendKeys("subject");
            messageText.sendKeys("messageText");
        }
        Thread.sleep(3000);
        sendMailChkBox.click();
        wait.until(ExpectedConditions.elementToBeClickable(clickOnCancel));
        clickOnCancel.click();
        LOGGER.info("Cancel Application  Message" + cancelMsg);
        verifyAppCancel(cancelMsg);
    }

    @FindBy(xpath = "//select[@id='queryEmailTemplateOptions']")
    WebElement queryEmailtemplate;

    @FindBy(xpath = "//select[@id='queryEmailTemplateOptions']/option[2]")
    WebElement sendAppQueryMail;

    @FindBy(xpath = "//input[@id='btnSendEmail']")
    WebElement sendMailBtn;
    @FindBy(xpath = "//input[@id='btnQueryStage_2']")
    WebElement queryDataTemplate;
    @FindBy(xpath = "//*[@id='qd_subject']")
    WebElement queryDataSubject;
    @FindBy(xpath = "//*[@id='qd_messageText']")
    WebElement msgText;

    @Step("Query Data Functionality")
    public void queryData() throws InterruptedException {
        queryDataTemplate.click();
        WebDriverWait wait = new WebDriverWait(driver, 20);
        if (isElementExists(By.xpath("//select[@id='queryEmailTemplateOptions']"))) {
            wait.until(ExpectedConditions.visibilityOf(queryEmailtemplate));
            queryEmailtemplate.click();
            Thread.sleep(3000);
            wait.until(ExpectedConditions.elementToBeClickable(sendAppQueryMail));
            sendAppQueryMail.click();
            Thread.sleep(3000);
        } else {
            queryDataSubject.sendKeys("subject");
            msgText.sendKeys("text");
        }
        sendMailBtn.click();
    }

    @FindBy(xpath = "//a[@href='/usercx/app/list/status/A/error/1']")
    WebElement fixRecordLink;

    @Step("Clicking on FixRecordLink")
    public void clickOnFixRecordLink() {
        fixRecordLink.click();
    }

    @Step("Clicking on Fix link")
    public void clickOnFixLink(String refNo) {
        LOGGER.info("Reference No" + refNo);
        WebElement element = driver
                .findElement(By.xpath("//a[contains(text(),'" + refNo + "')]/../following-sibling::td//a"));
        element.click();
    }

    @Step("Get Referrence no of CX record")
    public String getRefNo() {
        String refNo = driver.findElement(By.xpath("//h2[@id='application_head']")).getText();
        LOGGER.info("Reference No" + refNo);
        return refNo;
    }

    @Step("Clicking on Add New Rule Button")
    public void clickOnAddRuleBtn() {
        WebElement element = driver.findElement(By.xpath("//input[@name='add_rule']"));
        element.click();
    }

    @FindBy(xpath = "//input[@name='name']")
    WebElement ruleName;

    @Step("Enter Program rule Name")
    public void enterRuleName(String name) {
        LOGGER.info("Prgram rule name" + name);
        ruleName.clear();
        ruleName.sendKeys(name);
    }

    @FindBy(xpath = "//textarea[@name='description']")
    WebElement ruleDesc;

    @Step("Enter rule Description")
    public void enterRuleDesc(String desc) {
        LOGGER.info("Prgram rule name" + desc);
        ruleDesc.clear();
        ruleDesc.sendKeys(desc);
    }

    @FindBy(xpath = "//select[@name='data_entry_question_set_id']")
    WebElement dataEntryQuest;

    @Step("Select Data entry questionare form")
    public void selectDataEntryQuestionare(String dataEntryName) {
        LOGGER.info("Data Entry form for" + dataEntryName);
        Select s = new Select(dataEntryQuest);
        s.selectByVisibleText(dataEntryName);
    }

    @FindBy(xpath = "//div[@id='bulk_upload_mapping_id_chzn']")
    WebElement batchUploaddropDn;

    @Step("Select field mapping for batch upload files")
    public void selectBatchUploadFile(String module) {
        LOGGER.info("Module for batch upload file" + module);
        WebDriverWait wait = new WebDriverWait(driver, 5);
        batchUploaddropDn.click();
        WebElement element = driver.findElement(By.xpath("//li[contains(text(),'" + module + "')]"));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @FindBy(xpath = "//input[@id='status']")
    WebElement statuscheckBox;

    @Step("Select rule status")
    public void clickOnRuleStatus() throws InterruptedException {
        Actions action = new Actions(driver);
        action.moveToElement(statuscheckBox).build().perform();
        Thread.sleep(1000);
        statuscheckBox.click();
    }

    @Step("Verify Success message on page")
    public void verifySuccessmsg(String msg) {
        String actualMsg = driver.findElement(By.xpath("//div[contains(@class,'alert')]")).getText();
        LOGGER.info("Actual message is" + actualMsg);
        Assert.assertTrue(actualMsg.equals(msg));
    }

    @Step("Search Cx Records based on status of record")
    private void statusdropdown(String Status) {
        LOGGER.info("Status" + Status);
        WebElement element = driver.findElement(By.xpath("//select[@id='status']"));
        Select select = new Select(element);
        select.selectByVisibleText(Status);
    }

    @FindBy(xpath = "//select[@id='stages']")
    WebElement stageDropDown;

    @Step("Search Cx Records based on Stage No")
    private void searchWithStages(String stageNo) {
        LOGGER.info("Stage No" + stageNo);
        Select selectByStage = new Select(stageDropDown);
        selectByStage.selectByVisibleText(stageNo);
    }

    @FindBy(xpath = "//select[@id='within']")
    WebElement searchWithinDropdown;

    @Step("Search Cx Records based on Dropdown value")
    private void searchWithDropdown(String s) {
        LOGGER.info("Search With" + s);
        Select select = new Select(searchWithinDropdown);
        select.selectByVisibleText(s);
    }

    @FindBy(xpath = "//select[@id='rules']")
    WebElement ruleElement;

    @Step("Search Cx Records based on Program rule")
    private void searchWithProgramRule(String programRule) {
        LOGGER.info("Program Rule" + programRule);
        Select select = new Select(ruleElement);
        select.selectByVisibleText(programRule);
    }

    @FindBy(xpath = "//input[@id='search']")
    WebElement searchTxt;

    @Step("Search Cx Records based on search criteria")
    public void searchCXRecord(String recordName, String criteria, String Status, String stageNo, String s,
            String programRule) {
        LOGGER.info("Program Rule" + programRule);
        LOGGER.info("criteria" + criteria);
        LOGGER.info("stageNo" + stageNo);
        LOGGER.info("searchWithin" + s);
        LOGGER.info("Status" + Status);
        LOGGER.info("Cx record name" + recordName);
        try {
            switch (criteria) {
            case "Stage No":
                searchTxt.clear();
                LOGGER.info("Inside Stage No Case");
                searchTxt.sendKeys(recordName);
                this.searchWithStages(stageNo);
                this.clickOnContinueButton(14);
                break;
            case "Program Rule":
                LOGGER.info("Inside Program rule Case");
                searchTxt.clear();
                searchTxt.sendKeys(recordName);
                Thread.sleep(500);
                this.searchWithProgramRule(programRule);
                this.clickOnContinueButton(14);
                break;
            case "SearchWithinDropDown":
                LOGGER.info("Inside SearchWithinDropDown  Case");
                searchTxt.clear();
                searchTxt.sendKeys(recordName);
                this.searchWithDropdown(s);
                this.clickOnContinueButton(14);
                break;
            case "Status":
                LOGGER.info("Inside status of Application  Case");
                searchTxt.clear();
                searchTxt.sendKeys(recordName);
                this.statusdropdown(Status);
                this.clickOnContinueButton(14);
                break;
            default:
                LOGGER.info("Inside default  Case");
                this.clickOnContinueButton(14);
                break;
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("searchCXRecord");
        }
    }

    @Step("Verifying record is present or not")
    public void verifyRecordSearch(String recordName) {
        String actualtxt = driver.findElement(By.xpath("//td[contains(text(),'" + recordName + "')]")).getText();
        LOGGER.info("Actual Record title" + actualtxt);
        LOGGER.info("Record name" + recordName);
        Assert.assertEquals(recordName.equalsIgnoreCase(actualtxt), true);
    }

    @Step("Getting total no of records on overview page")
    public String getRecordCount() {
        String text = driver.findElement(By.xpath("//div[@class='dashboard']//h4")).getText();
        String count = text.substring(0, 3).trim();
        LOGGER.info("Record text" + count);
        return count;
    }

    @FindBy(xpath = "//div[@class='show']/a[6]")
    WebElement clickOnRecordLink;

    @Step("Clicking on Last Record Pagination Link")
    public void ClickOnLastRecordLink() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.visibilityOf(clickOnRecordLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", clickOnRecordLink);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnRecordLink));
        new Actions(driver).moveToElement(clickOnRecordLink).click();
        Thread.sleep(1000);
    }

    @Step("Verify No Of Records in page Using Pagination")
    public void verifyRecordList(String count) {
        String totalElements = driver.findElement(By.xpath("//div[@class='col-md-5']/strong")).getText();
        LOGGER.info("Total Elements On Page" + totalElements);
        Assert.assertEquals(totalElements, count);
    }

    @FindBy(xpath = "//img[@class = 'replace-2x' and @title = 'Export to Excel']")
    WebElement exportToExcelBtn;

    /*
     * This method is for exporting the cx records to excel
     */
    @Step("Exporting CX record to Excel")
    public void exportToExcel() throws AWTException, InterruptedException {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 20);
            wait.until(ExpectedConditions.elementToBeClickable(exportToExcelBtn));
            exportToExcelBtn.click();
            LOGGER.info("Clicked on export to excel button");
            Robot rb = new Robot();
            rb.keyPress(KeyEvent.VK_ENTER);
            rb.keyRelease(KeyEvent.VK_ENTER);
            LOGGER.info("Pressed on OK/Save btn of dialog box");
            Thread.sleep(3000);
        } catch (Exception e) {
            LOGGER.info(e.getMessage());
            this.takeScreenshot("Export to Excel");
        }
    }

    @FindBy(xpath = "//img[@class = 'replace-2x' and @title = 'Export to CSV']")
    WebElement exportToCsvBtn;

    /*
     * This method is for exporting the cx records to csv
     */
    @Step("Exporting CX record to CSV")
    public void exportToCsv() throws AWTException, InterruptedException {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 20);
            wait.until(ExpectedConditions.elementToBeClickable(exportToCsvBtn));
            exportToCsvBtn.click();
            LOGGER.info("Clicked on export to csv button");
            Robot rb = new Robot();
            rb.keyPress(KeyEvent.VK_ENTER);
            rb.keyRelease(KeyEvent.VK_ENTER);
            LOGGER.info("Pressed on OK/Save btn of dialog box");
            Thread.sleep(3000);
        } catch (Exception e) {
            LOGGER.info(e.getMessage());
            this.takeScreenshot("Export to CSV");
        }
    }

    @FindBy(xpath = "//input[@id='searchRule']")
    WebElement searchRuletxt;

    @Step("Enter Rule Name")
    public void enterRule(String ruleName) {
        LOGGER.info("Rule Name" + ruleName);
        try {
            searchRuletxt.sendKeys(ruleName);
            this.clickOnContinueButton(14);
            driver.findElement(By.xpath("//a[contains(text(),'" + ruleName + "')]")).click();
        } catch (Exception e) {
            this.takeScreenshot("enterRule() method");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(xpath = "//*[@value='Allow']")
    WebElement clickOnAllowBtn;

    /* This function is used to allow application to next stage */
    @Step("Click On Allow Button")
    private void clickOnAllowBtn() {
        LOGGER.info("Inside Click On Allow Button");
        WebDriverWait wait = new WebDriverWait(driver, 500);
        Assert.assertTrue(clickOnAllowBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(clickOnAllowBtn));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", clickOnAllowBtn);
        clickOnAllowBtn.click();
    }

    @FindBy(xpath = "//*[contains(@id,'ap_subject')]")
    WebElement enterMailSubj;
    @FindBy(xpath = "//*[contains(@id,'ap_messageText')]")
    WebElement enterMailTxt;

    @Step("Enter Email Subject")
    private void enterSubject(String subject) {
        LOGGER.info("Email Subject" + subject);
        enterMailSubj.clear();
        enterMailSubj.sendKeys(subject);
    }

    @Step("Enter Email Text")
    private void enterMailTxt(String txt) {
        LOGGER.info("Email Text" + txt);
        enterMailTxt.clear();
        enterMailTxt.sendKeys(txt);
    }

    @FindBy(xpath = "//h3[contains(text(),'Approve Application')]/..//div//input[@value='dontsend']")
    WebElement clickOndntSndMail;

    @Step("Click On Do Not Send Mail Radio Button")
    private void clickdontSndMailBtn() {
        LOGGER.info("Inside Click On Do not Send Mail Button");
        Assert.assertTrue(clickOndntSndMail.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(clickOndntSndMail));
        clickOndntSndMail.click();
    }

    @FindBy(xpath = "//*[contains(@id,'btnApContinue')]")
    WebElement btnCnt;

    @Step("Click On Email Continue Button")
    private void clickOnEmailCnt() {
        Assert.assertTrue(btnCnt.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(btnCnt));
        btnCnt.click();
    }

    /*
     * This Function is used to move cx application stage from 2nd stage to 3rd
     * stage
     */
    @Step("Move CX Application to Stage 3")
    public void moveCXApplicationToStage3(String sub, String txt) {
        LOGGER.info("Inside Move CX Application From Stage 2 to 3");
        LOGGER.info("Message Subject" + sub);
        LOGGER.info("Message Body" + txt);
        try {
            Thread.sleep(1000);
            clickOnAllowBtn();
            Thread.sleep(1000);
            enterSubject(sub);
            enterMailTxt(txt);
            Thread.sleep(1000);
            clickdontSndMailBtn();
            Thread.sleep(1000);
            clickOnEmailCnt();
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("moveApplicationToStage3()");
        }
    }

    @FindBy(xpath = "//*[@id='btnAllowStage_3']")
    WebElement clickOnReceiveBtn;

    /* This function is used to Receive Application in stage 3 */
    @Step("Click On Receive Button")
    private void clickOnReceiveBtn() {
        LOGGER.info("Inside Click On Receive Amount Button");
        Assert.assertTrue(clickOnReceiveBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnReceiveBtn));
        clickOnReceiveBtn.click();
    }

    /*
     * This Function is used to move cx application stage from 3rd stage to 4th
     * stage
     */
    @Step("Move CX Application to Stage 4")
    public void moveCXApplicationToStage4(String notymsg) {
        try {
            LOGGER.info("Noty Message" + notymsg);
            this.clickOnReceiveBtn();
            this.checkNotyMessage(notymsg);
            Thread.sleep(1000);
        } catch (Exception e) {
            this.takeScreenshot("moveCXApplicationToStage4");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(xpath = "//*[contains(@id,'btnAllowStage')]")
    WebElement authoriseBtn;

    /* This function is used to Receive Application in stage 4 */
    private void clickOnAuthoriseBtn() {
        Assert.assertTrue(authoriseBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 300);
        wait.until(ExpectedConditions.elementToBeClickable(authoriseBtn));
        authoriseBtn.click();
    }

    /*
     * This Function is used to move cx application stage from 4th stage to 5th
     * stage
     */
    @Step("Move CX Application to Stage 5")
    public void moveCXApplicationToStage5(String notymsg) {
        try {
            LOGGER.info("Noty Message" + notymsg);
            this.clickOnAuthoriseBtn();
            this.checkNotyMessage(notymsg);
            Thread.sleep(300);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("moveCXApplicationToStage5");
        }
    }

    @FindBy(xpath = "//*[@id='GoFlexmonster']")
    WebElement clickOnViewRawDataBtn;

    @Step("Click On Raw Data Button")
    public void clickOnRawDataBtn() {
        LOGGER.info("Inside Click On View Raw Data Button");
        WebDriverWait wait = new WebDriverWait(driver, 300);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnViewRawDataBtn));
        clickOnViewRawDataBtn.click();
    }
}
