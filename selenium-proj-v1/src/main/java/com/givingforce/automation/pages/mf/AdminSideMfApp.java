package com.givingforce.automation.pages.mf;

import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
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
import com.givingforce.automation.util.DBConnection;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminSideMfApp extends BasePage {
    Logger LOGGER = Logger.getLogger(AdminSideMfApp.class);

    /* Constructor */
    public AdminSideMfApp(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//input[@id='search']")
    WebElement searchtxt;

    @Step("Enter User In Search Text")
    private void enterSearchTxt(String user) {
        LOGGER.info("User" + user);
        searchtxt.clear();
        searchtxt.sendKeys(user);
    }

    @FindBy(xpath = "//input[@value='Go']")
    WebElement clickonGotoBtn;

    @Step("Click On Goto Button")
    public void clickOnGotoBtn() {
        LOGGER.info("Inside Click On Go To Button");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        Assert.assertTrue(clickonGotoBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(clickonGotoBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickonGotoBtn.sendKeys("");
            clickonGotoBtn.click();
        } else {
            clickonGotoBtn.click();
        }
    }

    @FindBy(xpath = "//a[contains(text(),'Apply')]")
    WebElement applyonBehalfLink;

    @Step("Click On Apply On Behalf Link")
    private void clickOnApplyOnBehalfLink() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(applyonBehalfLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            applyonBehalfLink.sendKeys("");
            applyonBehalfLink.click();
        } else {
            applyonBehalfLink.click();
        }
    }

    @Step("Apply On Behalf Function")
    public void applyOnBehalfFunction(String user) {
        enterSearchTxt(user);
        clickOnGotoBtn();
        clickOnApplyOnBehalfLink();
    }

    @FindBy(xpath = "//a[@href='/adminmf/app']")
    WebElement applicationLink;

    @Step("Click On Application Link")
    public void clickOnApplicationLink() {
        LOGGER.info("Inside Click On Application Link method");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(applicationLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            applicationLink.sendKeys("");
            applicationLink.click();
        } else {
            applicationLink.click();
        }
    }

    @Step("Search Application Based On Event Name")
    public void searchApplication(String eventName) {
        LOGGER.info("Event name" + eventName);
        enterSearchTxt(eventName);
        clickOnGotoBtn();
    }

    @Step("Click On Application")
    public void clickOnApplication(String eventName) {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Event name" + eventName);
        Assert.assertTrue(applicationLink.isDisplayed());
        WebElement applicationLink = driver
                .findElement(By.xpath("//td[contains(text(),'" + eventName + "')]/../td[3]/a"));
        wait.until(ExpectedConditions.elementToBeClickable(applicationLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            applicationLink.sendKeys("");
            applicationLink.click();
        } else {
            applicationLink.click();
        }
    }

    @FindBy(xpath = "//a[@id='linkCharityChange']")
    WebElement changeCharityLink;
    @FindBy(xpath = "//input[@id='txtEventName']")
    WebElement evntName;

    @Step("Enter Event Name")
    private void enterEvntName(String eventName) {
        LOGGER.info("Event Name" + eventName);
        evntName.clear();
        evntName.sendKeys(eventName);
    }

    @Override
    @Step("Click On Change Charity Link")
    public void clickOnChangeCharity() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(changeCharityLink));
        changeCharityLink.click();
    }

    @FindBy(xpath = "//a[@id='linkCharitySave']")
    WebElement saveCharityLink;

    @Override
    @Step("Click On Save Charity Link")
    public void saveCharityLink() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        Assert.assertTrue(saveCharityLink.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(saveCharityLink));
        try {
            saveCharityLink.click();
            Thread.sleep(4000);
        } catch (InterruptedException e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("saveCharityLink()");
        }
    }

    @FindBy(xpath = "//a[@id='linkEventSave']")
    WebElement saveEventLink;
    @FindBy(xpath = "//a[@id='linkEventChange']")
    WebElement changeEventLink;

    @Step("Click On Change Charity Link")
    public void clickOnChangeEvent(String eventName) {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(changeEventLink));
        changeEventLink.click();
        this.enterEvntName(eventName);
    }

    @Step("Click On Save Charity Link")
    public void saveEventLink() {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(saveEventLink));
        saveEventLink.click();
    }

    @Step("Validate Reference No is Displayed Or Not")
    private void validateReferenceNo(String refNo) {
        Assert.assertTrue(driver.findElement(By.xpath("//a[contains(text(),'" + refNo + "')]")).isDisplayed());
    }

    @Step("Validate Charity  Name")
    private void validateCharityName(String eventName, String charityName) {
        String cName = driver.findElement(By.xpath("//*[contains(text(),'" + eventName + "')]/../td[7]")).getText();
        LOGGER.info("Charity Name" + charityName);
        LOGGER.info("Event Name" + eventName);
        Assert.assertTrue(charityName.equalsIgnoreCase(cName));
    }

    @Step("Validate Event  Name")
    private void validateEventName(String eventName) {
        LOGGER.info("Event Name" + eventName);
        Assert.assertTrue(driver.findElement(By.xpath("//*[contains(text(),'Testing')]")).isDisplayed());
    }

    @FindBy(xpath = "//select[@id='within']")
    WebElement withinDropdn;

    @Step("Search Application Based on filter Action")
    public void searchWithinFilter(String referenceNo, String action, String charityName, String eventName,
            String teamMember) {
        LOGGER.info("Search text" + referenceNo);
        LOGGER.info("Action" + action);
        LOGGER.info("Charity Name" + charityName);
        LOGGER.info("Event Name" + eventName);
        LOGGER.info("Team Member Name is" + teamMember);
        enterSearchTxt(referenceNo);
        Select withinDropDn = new Select(withinDropdn);
        try {
            switch (action) {
            case "Reference":
                LOGGER.info("Inside Reference Action");
                enterSearchTxt(referenceNo);
                withinDropDn.selectByVisibleText(action);
                this.clickOnGotoBtn();
                this.validateReferenceNo(referenceNo);
                break;
            case "Applied date":
                LOGGER.info("Inside Applied date Action");
                withinDropDn.selectByVisibleText(action);
                try {
                    this.SelectDate("fromDts", this.getCurrentDate(1));
                    this.SelectDate("toDts", this.getCurrentDate(1));
                    this.clickOnGotoBtn();
                } catch (Exception e) {
                    LOGGER.error("Exception is" + e.getMessage());
                    this.takeScreenshot("searchWithinFilter()");
                }
                break;
            case "Event date":
                LOGGER.info("Inside Event date Action");
                withinDropDn.selectByVisibleText(action);
                try {
                    this.SelectDate("fromDts", this.getCurrentDate(1));
                    this.SelectDate("toDts", this.getCurrentDate(1));
                    this.clickOnGotoBtn();
                } catch (Exception e) {
                    LOGGER.error("Exception is" + e.getMessage());
                    this.takeScreenshot("searchWithinFilter()");
                }
                break;
            case "Charity":
                LOGGER.info("Inside Charity Action");
                enterSearchTxt(charityName);
                withinDropDn.selectByVisibleText(action);
                this.clickOnGotoBtn();
                validateCharityName(eventName, charityName);
                break;
            case "Event":
                LOGGER.info("Inside Event Action");
                enterSearchTxt(eventName);
                withinDropDn.selectByVisibleText(action);
                this.clickOnGotoBtn();
                validateEventName(eventName);
                break;
            case "Status":
                LOGGER.info("Inside Status Action");
                withinDropDn.selectByVisibleText(action);
                this.clickOnGotoBtn();
                break;
            case "Team member":
                LOGGER.info("Inside Team member Action");
                enterSearchTxt(teamMember);
                withinDropDn.selectByVisibleText(action);
                this.clickOnGotoBtn();
                break;
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("searchWithinFilter");
        }
    }

    @FindBy(xpath = "//*[@name='stages']")
    WebElement stageDropDn;

    @Step("Stage DropDown")
    public void stagesDropDown(String action, String eventName) {
        Select se = new Select(stageDropDn);
        try {
            switch (action) {
            case "1":
                /* charity Approval (1st) Stage */
                LOGGER.info("Inside Charity approval action");
                LOGGER.info("Event Name" + eventName);
                enterSearchTxt(eventName);
                se.selectByValue("1");
                this.clickOnGotoBtn();
                Assert.assertTrue(
                        driver.findElement(By.xpath("//td[contains(text(),'" + eventName + "')]")).isDisplayed());
                break;
            case "2":
                /* Allow to proceed (2nd) Stage */
                LOGGER.info("Inside Allow to proceed action");
                enterSearchTxt(eventName);
                se.selectByValue("2");
                this.clickOnGotoBtn();
                break;
            case "3":
                /* Confirm evidence 3rd(Stage) */
                LOGGER.info("Inside Confirm evidence action");
                enterSearchTxt(eventName);
                se.selectByValue("3");
                this.clickOnGotoBtn();
                break;
            case "4":
                /* Authorise payment 4th Stage */
                LOGGER.info("Inside Authorise payment action");
                enterSearchTxt(eventName);
                se.selectByValue("4");
                this.clickOnGotoBtn();
                break;
            case "5":
                /* Make payment 5th Stage */
                LOGGER.info("Inside Make payment action");
                enterSearchTxt(eventName);
                se.selectByValue("5");
                this.clickOnGotoBtn();
                break;
            case "6":
                /* Reconcile payment 6th Stage */
                LOGGER.info("Inside Reconcile payment action");
                enterSearchTxt(eventName);
                se.selectByValue("6");
                this.clickOnGotoBtn();
                break;
            case "7":
                /* Paid 7th Stage */
                LOGGER.info("Inside Paid action");
                enterSearchTxt(eventName);
                se.selectByValue("7");
                this.clickOnGotoBtn();
                break;
            case "8":
                /* Cancelled Action */
                LOGGER.info("Inside Cancelled action");
                enterSearchTxt(eventName);
                se.selectByValue("8");
                this.clickOnGotoBtn();
                break;
            case "9":
                /* UnCancelled Action */
                LOGGER.info("Inside UnCancelled action");
                enterSearchTxt(eventName);
                se.selectByValue("9");
                this.clickOnGotoBtn();
                break;
            }
        } catch (Exception e) {
            this.takeScreenshot("stagesDropDown");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(xpath = "//*[@name='progRule']")
    WebElement prgDropDn;

    @Step("Program Rule DropDown")
    public void programRuleDropDn(String action, String ruleName) {
        LOGGER.info("Action " + action);
        LOGGER.info("Rule Name" + ruleName);
        Select se = new Select(stageDropDn);
        try {
            switch (action) {
            case "TimeBased":
                LOGGER.info("Inside Time Based Rule Action");
                LOGGER.info(ruleName);
                se.selectByVisibleText(ruleName);
                break;
            case "MoneyBased":
                LOGGER.info("Inside Money Based Rule Action");
                LOGGER.info(ruleName);
                se.selectByVisibleText(ruleName);
                break;
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("programRuleDropDn");
        }
    }

    @FindBy(xpath = "//*[@id='txtAmountRaised']")
    WebElement enterRaisedAmt;

    /*
     * This function is used to enter raised amount in 2nd stage of application
     */
    @Step("Enter Raised Amount")
    public void enterRaisedAmount(String amount) {
        LOGGER.info("Enter Raised Amount" + amount);
        enterRaisedAmt.clear();
        enterRaisedAmt.sendKeys(amount);
    }

    @FindBy(xpath = "//*[@id='btnUpdate']")
    WebElement clickOnSaveBtn;

    /* This function is used to save edited application's text fields */
    @Step("Click On Save Button")
    public void clickOnSaveBtn() {
        LOGGER.info("Inside Click On Save Button Method");
        Assert.assertTrue(clickOnSaveBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnSaveBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnSaveBtn.sendKeys("");
            clickOnSaveBtn.click();
        } else {
            clickOnSaveBtn.click();
        }
    }

    @FindBy(xpath = "//*[@value='Allow']")
    WebElement clickOnAllowBtn;

    /* This function is used to allow application to next stage */
    @Step("Click On Allow Button")
    public void clickOnAllowBtn() {
        LOGGER.info("Inside Click On Allow Button");
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        Assert.assertTrue(clickOnAllowBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(clickOnAllowBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnAllowBtn.sendKeys("");
            clickOnAllowBtn.click();
        } else {
            clickOnAllowBtn.click();
        }
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@class='noty_text']")));
    }

    @FindBy(xpath = "//*[contains(@id,'mf_subject')]")
    WebElement enterMailSubj;
    @FindBy(xpath = "//*[contains(@id,'mf_message')]")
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

    @FindBy(xpath = "//*[contains(@id,'mf_message')]/../../div[2]//label[2]/input")
    WebElement clickOndntSndMail;

    @Step("Click On Do Not Send Mail Radio Button")
    private void clickdontSndMailBtn() {
        LOGGER.info("Inside Click On Do not Send Mail Button");
        Assert.assertTrue(clickOndntSndMail.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(clickOndntSndMail));
        clickOndntSndMail.click();
    }

    @FindBy(xpath = "//*[contains(@id,'btnMfContinue')]")
    WebElement btnCnt;

    @Step("Click On Email Continue Button")
    private void clickOnEmailCnt() {
        Assert.assertTrue(btnCnt.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(btnCnt));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            btnCnt.sendKeys("");
            btnCnt.click();
        } else {
            btnCnt.click();
        }
    }

    @FindBy(xpath = "//*[@id='txtMatchAmount']/../span[2]/button")
    WebElement calMatchAmtBtn;

    @Step("Click On Calculate Match Amount Button")
    public void calMatchAmountBtn() {
        LOGGER.info("Inside Calculate match Amount Button method");
        Assert.assertTrue(calMatchAmtBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(calMatchAmtBtn));
        calMatchAmtBtn.click();
    }

    @FindBy(xpath = "//*[@id='mfSaveAmounts']")
    WebElement saveAmtBtn;

    /* This function is used to save calculated match amount in stage 3 */
    @Step("Click On Save Amount Button")
    public void clickOnSaveAmtBtn() {
        LOGGER.info("Inside Click On Save Amount Button");
        Assert.assertTrue(saveAmtBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(saveAmtBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            saveAmtBtn.sendKeys("");
            saveAmtBtn.click();
        } else {
            saveAmtBtn.click();
        }
    }

    @FindBy(xpath = "//*[@id='btnAllowStage_3']")
    WebElement clickOnReceiveBtn;

    /* This function is used to Allow Application in stage 3 */
    @Step("Click On Receive Button")
    private void clickOnReceiveBtn() {
        LOGGER.info("Inside Click On Receive Amount Button");
        Assert.assertTrue(clickOnReceiveBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@class='noty_message']")));
        wait.until(ExpectedConditions.elementToBeClickable(clickOnReceiveBtn));
        clickOnReceiveBtn.click();
    }

    /*
     * This Function is used to move mf application stage from 2nd stage to 3rd
     * stage
     */
    @Step("Move MF Application to Stage 3")
    public void moveMFApplicationToStage3(String sub, String txt) {
        LOGGER.info("Inside Move MF Application From Stage 2 to 3");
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
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("moveApplicationToStage3()");
        }
    }

    /*
     * This Function is used to move mf application stage from 3rd stage to 4th
     * stage
     */
    @Step("Move MF Application to Stage 4")
    public void moveMFApplicationToStage4(String notyMsg) throws InterruptedException {
        LOGGER.info("Inside Move MF Application From Stage 3 to 4");
        Thread.sleep(2000);
        clickOnReceiveBtn();
        verifyNotyMsgOnStage(notyMsg);
    }

    @Step("Verify Noty Message On Stages")
    private void verifyNotyMsgOnStage(String notyMsg) {
        LOGGER.info("Noty Message" + notyMsg);
        this.checkNotyMessage(notyMsg);
    }

    @FindBy(xpath = "//*[@id='btnAllowStage_4']")
    WebElement clickOnAuthorizeBtn;

    /* This function is used to move application to stage 5 */
    @Step("Click On Authorise Payment Button")
    private void clickOnAuthoriseBtn() {
        LOGGER.info("Inside click on authorise button method ");
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        Assert.assertTrue(clickOnAuthorizeBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(clickOnAuthorizeBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnAuthorizeBtn.sendKeys("");
            clickOnAuthorizeBtn.click();
        } else {
            clickOnAuthorizeBtn.click();
        }
    }

    /*
     * This Function is used to move mf application stage from 4th stage to 5th
     * stage with check payment warning
     */
    @Step("Move Application to Stage 5")
    public void moveMFApplicationToStage5(String notyMsg) {
        try {
            if (!isStageSkipped().equalsIgnoreCase("5")) {
                WebDriverWait wait = new WebDriverWait(driver, 2000);
                LOGGER.info("Noty Message" + notyMsg);
                LOGGER.info("Inside Move Application from  4th stage to 5th stage method ");
                clickOnAuthoriseBtn();
                Thread.sleep(500);
                this.checkNotyMessage(notyMsg);
                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@class='noty_message']")));
            } else {
                LOGGER.info("Stage 5th is skipped");
            }
        } catch (Exception e) {
            this.takeScreenshot("moveMFApplicationToStage5");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(xpath = "//*[@class='fieldset alert']")
    WebElement paymentWarning;

    /* This function is used to verify payment warning in stage 5 */
    @Step("Verify Payment Warning is Displayed Or Not")
    private void verifyPaymentWarning() {
        WebDriverWait wait = new WebDriverWait(driver, 300);
        wait.until(ExpectedConditions.visibilityOf(paymentWarning));
        Assert.assertTrue(driver.findElement(By.xpath("//*[@class='fieldset alert']")).isDisplayed());
    }

    @FindBy(xpath = "//*[@value='Pay']")
    WebElement clickOnPayBtn;

    /* This function is used to move application to stage 7 */
    @Step("Click On Pay Button")
    private void clickOnPayButton() {
        LOGGER.info("Inside Click On Pay Button");
        Assert.assertTrue(clickOnPayBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnPayBtn));
        clickOnPayBtn.click();
    }

    /*
     * This Function is used to move mf application stage from 5th stage to 6th
     * stage with Update payment reference no
     *
     * @parameters charityID,DataSourceId,Reference NO Verify Noty Message
     */
    @Step("Move Application From Stage 5 to Stage 6")
    public void moveMFApplicationToStage6(int charityId, int datasourceId, int refNo, String notyMsg) {
        try {
            if (!isStageSkipped().equalsIgnoreCase("6")) {
                WebDriverWait wait = new WebDriverWait(driver, 1000);
                LOGGER.info("Inside Move MF Application From Stage 5 to 6");
                LOGGER.info("Charity Id" + charityId);
                LOGGER.info("Datasource Id" + charityId);
                LOGGER.info("Payment Reference No" + charityId);
                LOGGER.info("Noty Message" + notyMsg);
                DBConnection db = new DBConnection();
                db.executeDbScriptToUpdateCharityRef(charityId, datasourceId, refNo);
                Thread.sleep(2000);
                driver.navigate().refresh();
                this.clickOnPayButton();
                this.checkNotyMessage(notyMsg);
                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@class='noty_message']")));
            } else {
                LOGGER.info("Stage no 6th is skipped based on global setting");
            }
        } catch (Exception e) {
            LOGGER.error("Exception is " + e.getMessage());
        }
    }

    /*
     * This Function is used to move mf application stage from 6th stage to 7th
     * Verify Noty Message
     */
    @Step("Move MF Application From Stage 6 to Stage 7")
    public void moveMFApplicationToStage7(String notyMsg) {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        LOGGER.info("Inside Move MF Application From Stage 6 to 7");
        clickOnAllowBtn();
        this.checkNotyMessage(notyMsg);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@class='noty_message']")));
    }

    /*
     * This Function is used to delete charity reference no from
     * charity_ref_table
     *
     * @parameter int charityId,int datasourceId
     */
    public void deleteCharityRefNo(int charityId, int datasourceId) {
        DBConnection db = new DBConnection();
        LOGGER.info("Charity Id" + charityId);
        LOGGER.info("Datasource Id" + charityId);
        try {
            db.executeScriptsToDeleteCharityRef(charityId, datasourceId);
            Thread.sleep(1000);
            driver.navigate().refresh();
        } catch (InterruptedException e) {
            this.takeScreenshot("deleteCharityRefNo");
            LOGGER.error("Exception is " + e.getMessage());
        }

    }

    @FindBy(xpath = "//*[contains(@class,'left-box-big-pagination-footer')]//a[4]")
    WebElement lastRecordLink;

    /*
     * This function is used to Click Last Record Link in Application pagination
     * link
     */
    @Step("Click On Last Record In Pagination")
    private void clickOnLastRecordLink() {
        LOGGER.info("Inside Click On Last Record Link method");
        WebDriverWait wait = new WebDriverWait(driver, 300);
        SoftAssert soft_assert = new SoftAssert();
        wait.until(ExpectedConditions.elementToBeClickable(lastRecordLink));
        soft_assert.assertTrue(lastRecordLink.isDisplayed());
        soft_assert.assertAll();
        lastRecordLink.click();
    }

    /*
     * This function is used to verify Application count on Application Page
     *
     */
    @Step("Verify Application Count On MF Application Page")
    public void verifyAppCount(String applicationCount) {
        this.clickOnLastRecordLink();
        LOGGER.info("Application Count" + applicationCount);
        Assert.assertTrue(applicationCount.equalsIgnoreCase(
                driver.findElement(By.xpath("//*[@class='left-box-big-pagination']//div[2]/strong")).getText()));
    }

    @FindBy(xpath = "//*[@id='calConfirmAmt']")
    WebElement clickOnRefreshBtn;
    @FindBy(xpath = "//*[@id='txtMatchAmount']/following-sibling::span//button[@id='calMatchAmt']")
    WebElement clickOnMatchAmtBtn;

    /*
     * Refresh Button should be displayed only in case of just giving url and
     * money based rule
     */
    @Step("Click On Refresh Button")
    public void clickOnRefreshBtn() {
        LOGGER.info("Inside Click On Refresh Button");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        Assert.assertTrue(clickOnRefreshBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(clickOnRefreshBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnRefreshBtn.sendKeys("");
            clickOnRefreshBtn.click();
        } else {
            clickOnRefreshBtn.click();
        }
    }

    @FindBy(xpath = "//*[@id='amount_local-2']")
    WebElement amountLocal1;
    @FindBy(xpath = "//*[@id='amount_local-3']")
    WebElement amountLocal2;

    @Step("Click On Match Amount Button")
    public void clickOnMatchAmountBtn() {
        LOGGER.info("Inside Click On Match Amount Button");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        Assert.assertTrue(clickOnMatchAmtBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(clickOnMatchAmtBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnMatchAmtBtn.sendKeys("");
            clickOnMatchAmtBtn.click();
        } else {
            clickOnMatchAmtBtn.click();
        }
        if (isElementExists(By.xpath("//*[@id='amount_local-2']"))
                && amountLocal1.getAttribute("value").equalsIgnoreCase("")) {
            amountLocal1.clear();
            amountLocal1.sendKeys("0");
        }
        if (isElementExists(By.xpath("//*[@id='amount_local-3']"))
                && amountLocal2.getAttribute("value").equalsIgnoreCase("")) {
            amountLocal2.clear();
            amountLocal2.sendKeys("0");
        }

    }

    @FindBy(xpath = "//*[@id='btnRequest']/following-sibling::input")
    WebElement updateEvidenceBtn;

    @Step("Click On Update Evidence Button")
    public void clickOnUpdateEvidence() {
        LOGGER.info("Inside Click On Update Evidence Button");
        WebDriverWait wait = new WebDriverWait(driver, 300);
        Assert.assertTrue(updateEvidenceBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(updateEvidenceBtn));
        updateEvidenceBtn.click();
    }

    /*
     * This method is used to move application based on skip stages global
     * setting of mf Currently this setting is available only for ybs
     */
    @Step("Move Application Based On matching skipped stages global setting")
    public String isStageSkipped() {
        String matchingSkippedStages = GlobalSettings.getInstance().getSetting("matching_skipped_stages");
        LOGGER.info("Skip Stages" + matchingSkippedStages);
        String stages[] = matchingSkippedStages.split(",");
        String skipStagesFlag = "1";
        for (String i : stages) {
            if (i.equalsIgnoreCase("5")) {
                LOGGER.info("Inside Skip Stage=5");
                skipStagesFlag = "5";
                Assert.assertTrue(skipStagesFlag.equalsIgnoreCase("5"));
                LOGGER.info(skipStagesFlag);
            }
            if (i.equalsIgnoreCase("6")) {
                LOGGER.info("Inside Skip Stage=6");
                skipStagesFlag = "6";
                Assert.assertTrue(skipStagesFlag.equalsIgnoreCase("6"));
                LOGGER.info(skipStagesFlag);
            }
        }
        return skipStagesFlag;
    }

    /*
     * This function is for verify that confirmed hours section should be
     * displayed based on time based program rule.
     */
    @Step("Verify That Confirmed Hours section should be displayed")
    public void verifyHoursShouldBeDisplayed() {
        LOGGER.info("Inside Verify Total Confirmed Hour section displayed or not ");
        String expectedTxt = driver.findElement(By.xpath("//*[@class='proof-tool']//div//*[@for='txtConfirmAmount']"))
                .getText();
        LOGGER.info("Expected Text" + expectedTxt);
        Assert.assertTrue(expectedTxt.contains("confirmed hours"));
    }

    @FindBy(xpath = "//*[@id='colleagueCount']")
    WebElement collCount;
    @FindBy(xpath = "//*[@id='participantCount']")
    WebElement partCount;

    @Step("Get Total Fundariser Count")
    private String getFundariserCount() {
        List<WebElement> list = driver.findElements(By.xpath("//*[contains(@class,'memTypeBarC')] "));
        LOGGER.info("Total Fundariser" + list.size());
        String fSize = Integer.toString(list.size());
        return fSize;
    }

    @Step("Get Total Participant Count")
    private String getParticipantCount() {
        List<WebElement> list = driver.findElements(By.xpath("//*[contains(@class,'memTypeBarP')]"));
        LOGGER.info("Total Participants" + list.size());
        String pSize = Integer.toString(list.size());
        return pSize;
    }

    @FindBy(xpath = "//tbody[@role='alert']/tr")
    WebElement totalTeamMembers;

    @Step("Verify Total Team Members in Team")
    public String getTotalTeamMembers() {
        List<WebElement> list = driver.findElements(By.xpath("//tbody[@role='alert']/tr"));
        return Integer.toString(list.size());
    }

    @Step("Verify total no of paricipant and fundraiser")
    public void verifyFundRaiserAndpartiCount() {
        LOGGER.info("Inside Verify total no of participant and fundraiser method");
        Assert.assertTrue(collCount.getText().equalsIgnoreCase(this.getFundariserCount()));
        if (isElementExists(By.xpath("//*[@id='participantCount']"))
                && isElementExists(By.xpath("//*[contains(@class,'memTypeBarP')]"))) {
            LOGGER.info("Inside Total Participant Count" + partCount.getText());
            Assert.assertTrue(partCount.getText().equalsIgnoreCase(this.getParticipantCount()));
        }
    }

    @Step("Get Total Team Members Count")
    public String getMembersCount() {
        String txt = driver.findElement(By.xpath("//td[3]/a/following-sibling::span")).getText();
        String arr[] = txt.split(" ");
        LOGGER.info(arr[0].toString());
        return arr[0].toString();
    }

    public void verifyCountOfTeamMembers(String extectedTeamCount) {
        LOGGER.info("Expected Team Count" + extectedTeamCount);
        LOGGER.info("Actual Team Member Count" + this.getMembersCount());
        Assert.assertTrue(extectedTeamCount.equalsIgnoreCase(getMembersCount()));
    }
}
