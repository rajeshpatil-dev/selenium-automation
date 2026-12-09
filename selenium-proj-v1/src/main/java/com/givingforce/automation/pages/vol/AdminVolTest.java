package com.givingforce.automation.pages.vol;

import java.sql.Timestamp;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Arrays;
import java.util.Date;
import java.util.List;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.FormFieldSettings;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminVolTest extends BasePage {

    Logger LOGGER = Logger.getLogger(AdminVolTest.class);

    public AdminVolTest(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SoftAssert soft_assert = new SoftAssert();

    @FindBy(xpath = "//a[text()='Volunteering'] | //a[contains(text(),'Volunteer')]")
    WebElement volLink;

    @Step("click on volunteering link")
    public void clickOnVol() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(volLink));
        volLink.sendKeys("");
        volLink.click();
    }

    @FindBy(xpath = "//a[text()='Create opportunity'] | //a[contains(text(),'Create Opportunity')]")
    WebElement createLink;

    @Step("Create Opportunity From Admin Side")
    public void clickOnAdminCreateOpp() {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        LOGGER.info("Inside Click On Create Opportunity From Admin Side");
        wait.until(ExpectedConditions.visibilityOf(createLink));
        Assert.assertTrue(createLink.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(createLink));
        createLink.click();
    }

    @FindBy(xpath = "//a[text()='Create new']")
    WebElement createNew;

    public void clickOnAdminApplyOnBehalfOpp() throws InterruptedException {
        LOGGER.info("Inside Click on admin onbehalf link");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(createNew));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            createNew.sendKeys("");
            createNew.click();
        } else {
            createNew.click();
        }
        Thread.sleep(1000);
    }

    @FindBy(xpath = "//*[@id='searchForm']/div[4]/div/input")
    WebElement goTo;

    @Step("Click on Go button")
    public void goToClick() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(goTo));
        goTo.sendKeys("");
        goTo.click();
    }

    @FindBy(xpath = "*//a[@href='/adminvol/opp/add/type/C']")
    WebElement createCMTOppLink;

    @Step("Click on Admin CMT Link")
    public void clickOnCMT() {
        LOGGER.info("click on create opportunity from admin side");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(createCMTOppLink));
        createCMTOppLink.click();
    }

    @FindBy(css = "span#opp_title")
    WebElement opp_title;

    @FindBy(xpath = ".//a[text()='Your volunteering']")
    WebElement yourVolLink;

    @FindBy(xpath = "//*[@id='search']")
    WebElement search_text;

    public void searchEmp(String empName) {
        search_text.clear();
        search_text.sendKeys(empName);
    }

    @FindBy(xpath = "//*[@id='search_by']")
    WebElement searchBox;

    public void selectEmployeeUsingFilter(String filter) {
        Select searchFilter = new Select(searchBox);
        searchFilter.selectByVisibleText(filter);
    }

    @Step("Searching on Employee filter")
    public void SearchEmpOnPagination(String name, String filter) throws InterruptedException {
        searchEmp(name);
        selectEmployeeUsingFilter(filter);
        goToClick();
    }

    @FindBy(xpath = "//tbody/tr/td[5]/a[@class='action_link']")
    WebElement logVolLink;

    @Step("clicking on Log Volunterring link")
    public void clickLogVolLink() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(logVolLink));
        logVolLink.click();
    }

    @FindBy(xpath = "//a[contains(text(),'Apply on behalf')]")
    WebElement applyOnLink;

    @Step("clicking on Apply on Behalf Link")
    public void clickApplyOnLink() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(applyOnLink));
        applyOnLink.sendKeys("");
        applyOnLink.click();
        Thread.sleep(1000);
    }

    @FindBy(xpath = "//*[contains(@href,'/adminvol/opp/record/type/I')]")
    WebElement recordIndLink;

    @Step("click on choose this link")
    public void clickOnIndRecord() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.visibilityOf(recordIndLink));
        Assert.assertTrue(recordIndLink.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(recordIndLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            recordIndLink.sendKeys("");
            recordIndLink.click();
        } else {
            recordIndLink.click();
        }

    }

    @FindBy(xpath = "//*[contains(@href,'/adminvol/opp/record/type/T')]")
    WebElement recordTeamLink;

    @Step("click on record team link")
    public void clickOnTeamRecord() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.visibilityOf(recordTeamLink));
        Assert.assertTrue(recordTeamLink.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(recordTeamLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            recordTeamLink.sendKeys("");
            recordTeamLink.click();
        } else {
            recordTeamLink.click();
        }
    }

    @FindBy(css = "div.form-submit >input +input+input")
    WebElement continueButton;

    public void clickOnContinue() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        try {
            wait.until(ExpectedConditions.elementToBeClickable(continueButton));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                continueButton.sendKeys("");
                continueButton.click();
            } else {
                continueButton.click();
            }
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("clickOnContinue  :" + e);
        }
    }

    @FindBy(xpath = "*//div//textarea[@name='story_desc']")
    WebElement yourStoryTxtArea;

    @Step("Entering text on your story field")
    public void enterYourStory(String story) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("story_desc", "USER_VOL_RECORD");
            if (stat.equals("A")) {
                if (isElementExists(By.xpath("*//div//textarea[@name='story_desc']"))) {
                    yourStoryTxtArea.sendKeys(story);
                    LOGGER.info("Entering story description");
                    Assert.assertEquals(true, yourStoryTxtArea.isDisplayed());
                }
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("Form Filed Setting for Your Story is not active");
            }
        } catch (Exception e) {
            LOGGER.error("In enter yor story method:\n" + e);
            this.takeScreenshot("enterYourStory");
        }
    }

    @FindBy(xpath = "//*[@id='searchOpp']")

    WebElement searchBoxLink;

    public void searchWithCharityName(String charityName) {
        searchBoxLink.clear();
        searchBoxLink.sendKeys(charityName);
    }

    @FindBy(xpath = "//*[@id='selWithin']")
    WebElement searchWithin;

    public void searchWithOppTitle(String title) {
        Select searchFilter = new Select(searchWithin);
        searchFilter.selectByVisibleText(title);
    }

    public void searchOpp(String charityName, String oppTitle) {
        searchWithCharityName(charityName);
        searchWithOppTitle(oppTitle);
    }

    @FindBy(xpath = "//*[@id='Go1']")
    WebElement clickOnGo;

    public void clickOnGoButton() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(clickOnGo));
        clickOnGo.sendKeys("");
        clickOnGo.click();
        Thread.sleep(1000);
    }

    @FindBy(xpath = "//div[1]/*/*/a[@title='Next']")
    WebElement nextbutton;

    @FindBy(xpath = "*//div[@class='spots-free btn-group']/input[1]")
    WebElement applyButton;

    @Step("click on apply button")
    public void clickOnApplyButton() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(applyButton));
        applyButton.sendKeys("");
        applyButton.click();
        Thread.sleep(1000);
    }

    public void describeOpp(String desc) {
        this.describeOpportunity(desc);
    }

    public void selectActualstartDate(String date) {
        String stat = FormFieldSettings.getInstance().getSetting("actual_start_dts", "USER_VOL_RECORD");
        if (stat.equals("A")) {
            selectActualStartDates(date);
        } else if (stat != "A" || stat == null) {
            LOGGER.info("Form Filed Setting for start date is not active");
        }
    }

    public void selectActualEndDate(String date) {
        ContentRecordOpportunity recordPage = new ContentRecordOpportunity(driver);
        recordPage.selectActualEndDates(date);
    }

    public void termsAndCont() {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("preferences", "USER_VOL_RECORD");
            LOGGER.info(" Inside selectAdditionalTermsCondition");
            List<WebElement> prefrence_List = driver
                    .findElements(By.xpath("//input[@name='preferences[]' and @type='checkbox' ]"));
            if (stat.equals("A")) {
                for (WebElement webElement : prefrence_List) {
                    if (!webElement.isSelected()) {
                        webElement.click();
                    }
                }
                if (isElementExists(By.xpath("//label[@class='radio-inline']/input[@type='radio']"))) {
                    driver.findElement(By.xpath("//label[@class='radio-inline']/input[@type='radio']")).click();
                }
            } else if (stat == null || stat != "A") {
                LOGGER.info("Form Filed Setting for Description is not active");
            }
        } catch (Exception e) {
            LOGGER.error("selectAdditionalTermsCondition Exception" + e);
            this.takeScreenshot("termsAndCont");
        }
    }

    public void addOppContactDetails(String name, String contact_tel, String contact_email) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("contact_name", "USER_VOL_RECORD");
            if (stat.equals("A")) {
                this.enterContactName(name);
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("status is" + stat);
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
        }
        try {
            String stat = FormFieldSettings.getInstance().getSetting("contact_tel", "USER_VOL_RECORD");
            if (stat.equals("A")) {
                this.enterContactPhone(contact_tel);
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("contact_telephone is not active");
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
        }
        try {
            String stat = FormFieldSettings.getInstance().getSetting("contact_email", "USER_VOL_RECORD");
            if (stat.equals("A")) {
                this.enterContactEmail(contact_email);
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("contact_email is not active");
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @Step("Select Actual Start date")
    public void selectActualStartDates(String date) {
        try {
            WebElement cal = driver.findElement(By.cssSelector("#actual_start_dts"));
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Date in calendar is " + date);
            Thread.sleep(1000);
            wait.until(ExpectedConditions.elementToBeClickable(cal));
            cal.click();
            wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
            driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th")).click();
            cal.click();
            selectCalDate(date);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    public void setFeedbackHours() throws Exception {
        ContentRecordOpportunity record = new ContentRecordOpportunity(driver);
        record.setFeedback("1", "2", "3", "4");
    }

    public void setFeedbackHourForTeam() {
        ContentRecordOpportunity record = new ContentRecordOpportunity(driver);
        record.setTeamFeedback();
    }

    @FindBy(css = "input#btnPublish_3")
    WebElement locatePublish;

    @FindBy(css = "span.noty_text")
    WebElement notyText;

    @Step("Moving the opportunity to Stage 4")
    public void moveOppToStage4Admin() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 3000);
            wait.until(ExpectedConditions.elementToBeClickable(locatePublish));
            locatePublish.sendKeys("");
            locatePublish.click();
            Thread.sleep(1000);
        } catch (Exception e) {
            takeScreenshot("moveOppToStage4Admin");
            LOGGER.error("moveOppToStage4Admin : " + e.getMessage());
        }
        soft_assert.assertAll();
    }

    @FindBy(css = "input#btnAllowStage_2")
    WebElement locateAllow;
    @FindBy(css = "select#approveEmailTemplates_2")
    WebElement locateReason;
    @FindBy(css = "select#approveEmailTemplates_2 >option:nth-child(2)")
    WebElement locateEmailOption;
    @FindBy(xpath = "//*[@id='approveAppDiv_2']//input[@value='dontsend']")
    WebElement locateDonotSendEmailOption;
    @FindBy(css = "input#btnOpContinue_2")
    WebElement locateContinue;
    @FindBy(css = "input#btnPublish_3")
    WebElement publishBtn;

    @Step("Moving the opportunity to Stage 3")
    public void moveOppToStage3Admin() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 4000);
        wait.until(ExpectedConditions.elementToBeClickable(locateAllow));
        locateAllow.click();
        Thread.sleep(7000);
        wait.until(ExpectedConditions.elementToBeClickable(locateReason));
        locateReason.click();
        locateReason.click();
        wait.until(ExpectedConditions.visibilityOf(locateEmailOption));
        wait.until(ExpectedConditions.elementToBeClickable(locateEmailOption));
        Thread.sleep(1000);
        locateEmailOption.click();
        Thread.sleep(1000);
        wait.until(ExpectedConditions.elementToBeClickable(locateDonotSendEmailOption));
        locateDonotSendEmailOption.sendKeys("");
        locateDonotSendEmailOption.click();
        Thread.sleep(7000);
        wait.until(ExpectedConditions.elementToBeClickable(locateContinue));
        locateContinue.sendKeys("");
        locateContinue.click();
        Thread.sleep(7000);
        wait.until(ExpectedConditions.visibilityOf(publishBtn));

    }

    @Step("Clicking opportunity")
    public boolean openRecord(String opportunityName) throws InterruptedException {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        LOGGER.info(opportunityName);
        if (driver.findElements(By.linkText(opportunityName)).size() > 0) {
            LOGGER.info("Opening record");
            WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
            soft_assert.assertTrue(record.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(record));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                record.sendKeys("");
                record.click();
            } else {
                record.click();
            }
            LOGGER.info("Clicked on vol-app-id");
            soft_assert.assertAll();
            return true;
        } else {
            LOGGER.info("Opening record 2");
            WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
            wait.until(ExpectedConditions.elementToBeClickable(record));
            soft_assert.assertTrue(record.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(record));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                record.sendKeys("");
                record.click();
            } else {
                record.click();
            }
            LOGGER.info("Clicked on vol-app-id");
            soft_assert.assertAll();
            return true;
        }
    }

    @FindBy(css = "input#searchOpp")
    WebElement searchTxt;
    @FindBy(css = "input[name='Go']")
    WebElement clickOnGotoBtn;

    public void SeachOppWithPagination(String opportunityName) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(opportunityName);
        if (isElementExists(By.cssSelector("input#searchOpp"))) {
            searchTxt.sendKeys(opportunityName);
        }
        if (isElementExists(By.cssSelector("input[name='Go']"))) {
            wait.until(ExpectedConditions.elementToBeClickable(clickOnGotoBtn));
            clickOnGotoBtn.click();
        }
        boolean flag = textExistsOnPage(opportunityName);
        LOGGER.info(flag);
        if (flag == false && isElementVisible(By.xpath("//div[1]/*/*/a[@title='Next']"))) {
            do {
                soft_assert.assertTrue(nextbutton.isDisplayed());
                nextbutton.click();
                flag = textExistsOnPage(opportunityName);
            } while (flag == false);
            openRecord(opportunityName);
        } else {
            LOGGER.info("Opportunity on same page");
            openRecord(opportunityName);
            LOGGER.info("Found");
        }
    }

    @FindBy(css = "input#btn_continue")
    WebElement recordContinueBtn;

    public void clickOnrecordCnt() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(recordContinueBtn));
        Assert.assertTrue(recordContinueBtn.isDisplayed());
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            recordContinueBtn.sendKeys("");
            recordContinueBtn.click();
        } else {
            recordContinueBtn.click();
        }

    }

    @FindBy(css = "#btnApplyFlag")
    WebElement applyFlag;

    @Override
    @Step("Add Flag")
    public void adminAddFlag(String opportunityName, String flag) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        try {
            searchOppAdmin(opportunityName);
            WebElement flagPopup = driver
                    .findElement(By.xpath("//a[contains(text(),'" + opportunityName + "')]/../../../td[1]/a"));
            wait.until(ExpectedConditions.visibilityOf(flagPopup));
            wait.until(ExpectedConditions.elementToBeClickable(flagPopup));
            flagPopup.click();
            LOGGER.info("Clicked on flag circle");
            Thread.sleep(3000);
            WebElement selectFlag = driver
                    .findElement(By.xpath("//*[@id='oppFlagPopup']/ul[2]/li/A/span[text()='" + flag + "']"));
            wait.until(ExpectedConditions.visibilityOf(selectFlag));
            wait.until(ExpectedConditions.elementToBeClickable(selectFlag));
            selectFlag.click();
            LOGGER.info("Clicked on flag");
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf(applyFlag));
            wait.until(ExpectedConditions.elementToBeClickable(applyFlag));
            applyFlag.click();
            LOGGER.info("Clicked on Save btn on popup");
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf((locateSearch)));
            wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
            locateSearch.click();
            locateSearch.clear();
            LOGGER.info("Clicked on search box");
            Thread.sleep(3000);
            locateSearch.sendKeys(opportunityName);
            LOGGER.info("Typed opp name ");
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf((locateGo)));
            wait.until(ExpectedConditions.elementToBeClickable(locateGo));
            locateGo.click();
            LOGGER.info("Clicked on Search Go btn");
            Thread.sleep(3000);
            String actualFlag = flagPopup.getText();
            soft_assert.assertEquals(actualFlag, flag);
            LOGGER.info("Verified opp has flag");
        } catch (Exception e) {
            takeScreenshot("AddFlag");
            LOGGER.error("AddFlag : " + e.getMessage());
        }
        soft_assert.assertAll();
    }

    @Step("Validate Charity Name Field")
    public void validateAdminPageCharityName(String charityName) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(charityName);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='charity_name']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(charityName), true);
        soft_assert.assertAll();

    }

    @Step("Validate Actual start date Field")
    public void validateAdminPageStartDate(String startDts) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(startDts);
        if (isFieldMandatory("start_dts", "ADMIN_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='start_dts']"));
            soft_assert.assertEquals(error.equalsIgnoreCase(startDts), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Opportunity Title Field")
    public void validateAdminPageOppTitle(String string) {
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='title']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
        soft_assert.assertAll();
    }

    @Step("Validate start time Field")
    public void validateAdminPageStartTime(String startTime) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(startTime);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='start_time']"));
        LOGGER.info("Error message" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(startTime), true);
        soft_assert.assertAll();
    }

    @Step("Validate  End time Field")
    public void validateAdminPageEndTime(String endTime) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(endTime);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='end_time']"));
        LOGGER.info("Error message" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(endTime), true);
        soft_assert.assertAll();
    }

    @Step("Validate Opportunity description Field")
    public void validateAdminPageOppDesc(String description) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(description);
        if (isFieldMandatory("description", "ADMIN_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//*[@id='description']"));
            LOGGER.info("Error message" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(description), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Opportunity description Field")
    public void validateAdminPageOppContactMail(String mail) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(mail);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='contact_email']"));
        LOGGER.info("Error message" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(mail), true);
        soft_assert.assertAll();
    }

    @Step("Validate Opportunity description Field")
    public void validateAdminPageOrgLevel(String orgLevelErrorMsg) {
        LOGGER.info(orgLevelErrorMsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//div[@id='example_wrapper']"));
        LOGGER.info("Error message" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(orgLevelErrorMsg), true);
        soft_assert.assertAll();
    }

    @Step("Validate Opportunity description Field")
    public void validateApplyByDate(String applyByErrorMsg) {
        LOGGER.info(applyByErrorMsg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='apply_by_dts']"));
        LOGGER.info("Error message" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(applyByErrorMsg), true);
        soft_assert.assertAll();
    }

    @FindBy(css = "input#searchOpp")
    WebElement locateSearch1;

    @FindBy(xpath = "//*[@id='virtual']/div[2]/table/tbody/tr[1]/td[2]/h3/a")
    WebElement locateOpp;

    @FindBy(css = "input#Go1")
    WebElement locateGo1;

    @Step("Opening the opportunity")
    public void openOppAdmin(String oppTitle) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 4000);
        wait.until(ExpectedConditions.elementToBeClickable(locateSearch1));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            locateSearch1.click();
            locateSearch1.sendKeys(oppTitle);
        } else {
            locateSearch1.click();
            locateSearch1.sendKeys(oppTitle);
        }
        wait.until(ExpectedConditions.elementToBeClickable(locateGo1));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            locateGo1.sendKeys("");
            locateGo1.click();
        } else {
            locateGo1.click();
        }
        WebElement oppTitleLink = driver.findElement(By.xpath("//*[contains(text(),'" + oppTitle + "')]"));
        wait.until(ExpectedConditions.visibilityOf(oppTitleLink));
        wait.until(ExpectedConditions.elementToBeClickable(oppTitleLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            oppTitleLink.sendKeys("");
            oppTitleLink.click();
        } else {
            oppTitleLink.click();
        }

    }

    @FindBy(css = "#virtualActionsGo")
    WebElement goAction;

    @FindBy(css = "#virtualActions")
    WebElement chooseAction;

    /*
     * Usage: This method is for entering the opp name and then searching it
     * Created Date: 23 Aug 2018 Modified Date: Modified By: Himanshu Kulkarni
     */
    @Step("Search opportunity from Admin")
    public void searchOppAdmin(String opportunityName) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        try {
            wait.until(ExpectedConditions.visibilityOf((locateSearch)));
            wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
            locateSearch.clear();
            locateSearch.click();
            LOGGER.info("Clicked on search box");
            Thread.sleep(3000);
            locateSearch.sendKeys(opportunityName);
            LOGGER.info("Typed opp name ");
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf((locateGo)));
            wait.until(ExpectedConditions.elementToBeClickable(locateGo));
            locateGo.click();
            LOGGER.info("Clicked on Search Go btn");
            Thread.sleep(3000);
            soft_assert.assertTrue(locateOpp.isDisplayed());
        } catch (Exception e) {
            this.takeScreenshot("Search");
            LOGGER.error("clickOnNext Exception  :" + e);
        }
        soft_assert.assertAll();
    }

    /*
     * Usage: This function is for selecting the check box against the
     * opportunity and then clicking on the appropriate action from the drop
     * down Created Date: 23 Aug 2018 Modified Date: Modified By: Himanshu
     * Kulkarni
     */
    @FindBy(css = "css=span.noty_text")
    WebElement notymsg;

    @Step("Perform Action")
    public void selectActionFromDropdown(String opportunityName, String actionName) {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        try {
            WebElement radioBtn = driver
                    .findElement(By.xpath("//a[contains(text(),'" + opportunityName + "')]/../../../td/div[1]/input"));
            wait.until(ExpectedConditions.elementToBeClickable(radioBtn));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                if (!radioBtn.isSelected()) {
                    radioBtn.sendKeys("");
                    radioBtn.click();
                }
            } else {
                radioBtn.click();
            }
            Thread.sleep(500);
            LOGGER.info("Clicked on checkbox");
            wait.until(ExpectedConditions.elementToBeClickable(chooseAction));
            Thread.sleep(500);
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                chooseAction.sendKeys("");
                chooseAction.click();
            } else {
                chooseAction.click();
            }
            Thread.sleep(500);
            LOGGER.info("Clicked on dropdown");
            switch (actionName) {
            case "Add code":
                WebElement clickCode = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='add-bulk-code']"));
                wait.until(ExpectedConditions.visibilityOf(clickCode));
                wait.until(ExpectedConditions.elementToBeClickable(clickCode));
                soft_assert.assertTrue(clickCode.isDisplayed());
                clickCode.click();
                LOGGER.info("Clicked on Code");
                break;
            case "Apply Hashtag":
                WebElement clickHashtag = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='get-categories']"));
                wait.until(ExpectedConditions.visibilityOf(clickHashtag));
                wait.until(ExpectedConditions.elementToBeClickable(clickHashtag));
                soft_assert.assertTrue(clickHashtag.isDisplayed());
                Thread.sleep(500);
                clickHashtag.click();
                Thread.sleep(500);
                LOGGER.info("Clicked on Hashtag");
                break;
            case "Edit":
                WebElement clickEdit = driver.findElement(By.xpath("//*[@id='virtualActions']//option[@value='edit']"));
                wait.until(ExpectedConditions.visibilityOf(clickEdit));
                wait.until(ExpectedConditions.elementToBeClickable(clickEdit));
                soft_assert.assertTrue(clickEdit.isDisplayed());
                clickEdit.click();
                LOGGER.info("Clicked on Edit");
                break;
            case "Close opportunity":
                WebElement clickClose = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='close']"));
                wait.until(ExpectedConditions.visibilityOf(clickClose));
                wait.until(ExpectedConditions.elementToBeClickable(clickClose));
                soft_assert.assertTrue(clickClose.isDisplayed());
                clickClose.click();
                LOGGER.info("Clicked on Close");
                break;
            case "Message all":
                WebElement clickMessage = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='message']"));
                wait.until(ExpectedConditions.visibilityOf(clickMessage));
                wait.until(ExpectedConditions.elementToBeClickable(clickMessage));
                soft_assert.assertTrue(clickMessage.isDisplayed());
                Thread.sleep(500);
                clickMessage.click();
                Thread.sleep(500);
                LOGGER.info("Clicked on Message all");
                break;
            case "Duplicate":
                WebElement clickDuplicate = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='duplicate']"));
                wait.until(ExpectedConditions.elementToBeClickable(clickDuplicate));
                Thread.sleep(500);
                clickDuplicate.click();
                Thread.sleep(500);
                LOGGER.info("Clicked on Duplicate");
                break;
            case "Cancel opportunity":
                WebElement clickCancel = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='cancel']"));
                wait.until(ExpectedConditions.visibilityOf(clickCancel));
                wait.until(ExpectedConditions.elementToBeClickable(clickCancel));
                soft_assert.assertTrue(clickCancel.isDisplayed());
                Thread.sleep(500);
                clickCancel.click();
                Thread.sleep(500);
                LOGGER.info("Clicked on Cancel");
                break;
            case "Approve opportunity":
                WebElement clickApprove = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='publish']"));
                wait.until(ExpectedConditions.visibilityOf(clickApprove));
                wait.until(ExpectedConditions.elementToBeClickable(clickApprove));
                soft_assert.assertTrue(clickApprove.isDisplayed());
                clickApprove.click();
                LOGGER.info("Clicked on Approve");
                break;
            case "Unapprove opportunity":
                WebElement clickUnapprove = driver
                        .findElement(By.xpath("//*[@id='virtualActions']//option[@value='unpublish']"));
                wait.until(ExpectedConditions.visibilityOf(clickUnapprove));
                wait.until(ExpectedConditions.elementToBeClickable(clickUnapprove));
                soft_assert.assertTrue(clickUnapprove.isDisplayed());
                clickUnapprove.click();
                LOGGER.info("Clicked on Unapprove");
                break;
            }
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf(goAction));
            wait.until(ExpectedConditions.elementToBeClickable(goAction));
            goAction.click();
            LOGGER.info("Clicked on Actions Go btn");
        } catch (Exception e) {
            this.takeScreenshot("SelectActions");
            LOGGER.error("SelectAction Exception  :" + e);
        }
    }

    @FindBy(css = "#btnAddHashTag")
    WebElement applyHashtagBtn;

    /*
     * Usage: This function is used for applying the hash tag provided from the
     * test data Created Date: 23 Aug 2018 Modified Date: Modified By: Himanshu
     * Kulkarni
     */
    @Step("Apply Hashtags")
    public void adminApplyHashtag(String opportunityName, String hashtag, String notyMessageText)
            throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        try {
            Thread.sleep(3000);
            WebElement applyHashtags = driver.findElement(By.xpath("//input[@value='" + hashtag + "']"));
            wait.until(ExpectedConditions.visibilityOf(applyHashtags));
            wait.until(ExpectedConditions.elementToBeClickable(applyHashtags));
            applyHashtags.click();
            LOGGER.info("Clicked on a hashtag checkbox");
            wait.until(ExpectedConditions.visibilityOf(applyHashtagBtn));
            wait.until(ExpectedConditions.elementToBeClickable(applyHashtagBtn));
            applyHashtagBtn.click();
            LOGGER.info("Clicked on Apply btn");
            Thread.sleep(3000);
            searchOppAdmin(opportunityName);
            Thread.sleep(3000);
            checkNotyMessage(notyMessageText);
            Thread.sleep(3000);
            WebElement addedHashtags = driver.findElement(
                    By.xpath("//a[contains(text(),'" + opportunityName + "')]/../../table/tbody/tr[1]/td[2]/a"));
            wait.until(ExpectedConditions.visibilityOf(addedHashtags));
            soft_assert.assertTrue(addedHashtags.isDisplayed());
            LOGGER.info("Verified opp has hashtags ");
        } catch (Exception e) {
            this.takeScreenshot("applyHashtags");
            LOGGER.error("Apply Hashtags Exception  :" + e);
        }
        soft_assert.assertAll();
    }

    @FindBy(xpath = "(//a[contains(@href, '/adminvol/application')])[3]")
    @CacheLookup
    WebElement adminApplicationTab;

    @Step("Navitage to Admin Side Application Tab")
    public void clickOnVolApplication() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(adminApplicationTab));
        adminApplicationTab.click();
        wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//div/div/div/h2"))));
        Assert.assertEquals(driver.findElement(By.xpath("//div/div/div/h2")).getText(), "Volunteering applications");
    }

    @Step("Read Lattest Activity Log")
    public String getTextFromLatestActivityLog() {
        String activity = null;
        try {
            String currnetTimeStamp = new SimpleDateFormat("dd/MM/yy HH:mm:ss")
                    .format(new Timestamp(System.currentTimeMillis()));
            LOGGER.info("Current time stamp is" + currnetTimeStamp);
            String previous = driver.findElement(By.xpath("//*[@id='activity']/div[1]/div[1]")).getText();
            String activityDate = previous.substring(3).trim();
            LOGGER.info("Activity Date is " + activityDate);
            String splitter1[] = activityDate.split(" ");
            String date = splitter1[0];
            String time = splitter1[1];
            String splitter4[] = time.split(":");
            String hour = splitter4[0];
            String min = splitter4[1];
            String sec = splitter4[2];
            String splitter2[] = currnetTimeStamp.split(" ");
            String currentDate = splitter2[0];
            String currentTime = splitter2[1];
            String splitter3[] = currentTime.split(":");
            String currenthour = splitter3[0]; // get month from user input
            String currentmin = splitter3[1]; // get day from user input
            String currentsec = splitter3[2];
            LOGGER.info("Your Splitted Date is " + date);
            LOGGER.info("Your Splitted Time is " + time);
            SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
            Date todayDate = sdf.parse(currentDate);
            Date anotherDate = sdf.parse(date);

            int hourDiff = Integer.parseInt(hour) - Integer.parseInt(currenthour);
            int minDiff = Integer.parseInt(min) - Integer.parseInt(currentmin);
            int secDiff = Integer.parseInt(sec) - Integer.parseInt(currentsec);

            LOGGER.info(" Hours: " + hourDiff);
            LOGGER.info(" Minutes: " + minDiff);
            LOGGER.info(" Seconds: " + secDiff);

            if (compareDates(todayDate, anotherDate) == 0) {
                if (hourDiff == 0 && minDiff < 1) {
                    activity = driver.findElement(By.xpath("//*[@id='activity']/div[1]/div[2]")).getText();
                    LOGGER.info("Activity History in 1 min is : " + activity);
                }
            }
        } catch (Exception e) {
            this.takeScreenshot("getTextFromLatestActivityLog()");
            LOGGER.error("Exception fund in getTextFromLatestActivityLog() " + e);
        }
        return activity;
    }

    private int compareDates(Date date1, Date date2) {
        // CompareTo() Method
        int dateDifference = date1.compareTo(date2);
        LOGGER.info("Date diff : " + dateDifference); // 1
        if (dateDifference > 0) {
            LOGGER.info(date1 + " > " + date2); // prints
        } else if (dateDifference < 0) {
            LOGGER.info(date1 + " < " + date2); // does not print
        } else {
            LOGGER.info(date1 + " = " + date2); // does not print
        }
        boolean isDateBefore = date1.before(date2);
        if (isDateBefore) {
            LOGGER.info(date1 + " lies before " + date2); // false
        } else {
            LOGGER.info(date1 + " lies after " + date2); // true
        }

        // after() Method
        boolean isDateAfter = date1.after(date2);

        if (isDateAfter) {
            LOGGER.info(date2 + " lies before " + date1); // true
        } else {
            LOGGER.info(date2 + " lies after " + date1); // false
        }
        return dateDifference;
    }

    @FindBy(id = "linkCharityChange")
    WebElement changeCharityLink;

    @FindBy(id = "charity_name")
    WebElement charitySerchTxtBox;

    @FindBy(id = "btn_autocomplete")
    WebElement searchBtton;

    @FindBy(id = "linkCharitySave")
    WebElement saveButton;

    @Step("Change the charity from Volunteering Application")
    public void changeVolApplicationCharity(String string) {
        try {
            LOGGER.info("In changeVolApplicationCharity()");
            String GlobalSetting_vol_app_stage = GlobalSettings.getInstance()
                    .getSetting("vol_employee_can_edit_app_less_than_stage");
            System.out.println("Gloabl Settting value is " + Integer.parseInt(GlobalSetting_vol_app_stage));
            System.out.println("Active stage is " + Integer.parseInt(getAppActiveStage()));
            if (Integer.parseInt(GlobalSetting_vol_app_stage) > Integer.parseInt(getAppActiveStage())) {
                WebDriverWait wait = new WebDriverWait(driver, 5);
                changeCharityLink.click();
                LOGGER.info("Clicked on Change charity link button");
                wait.until(ExpectedConditions.visibilityOf(charitySerchTxtBox));
                charitySerchTxtBox.sendKeys(string);
                LOGGER.info("Entered charity " + string + " in charity search");
                searchBtton.click();
                LOGGER.info("clicked on search button");
                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='getCharity']")));
                if (driver.findElements(By.xpath("//*[@id='getCharity']//*[contains(@id,'info')]")).size() != 0) {
                    LOGGER.info("Found Charity Lists");
                    List<WebElement> charities = driver
                            .findElements(By.xpath("//*[@id='getCharity']//*[contains(@id,'info')]"));
                    for (WebElement d : charities) {
                        {
                            LOGGER.info("Check if entred charity is exists in Charity Lists");
                            if (d.getText().contains(string)) {
                                LOGGER.info("Found entred charity is exists in Charity Lists " + d.getText());
                                String str = d.getText();
                                String substr = "GF charity id:";
                                String after = str.substring(str.indexOf(substr) + substr.length());
                                LOGGER.info("Substring from charity name is " + after);
                                String splitter[] = after.split(" ");
                                LOGGER.info("Substring from charity name after spliting blank value is " + splitter[1]);
                                String splitter1[] = splitter[1].split("\n");
                                LOGGER.info("Charity ID is " + splitter1[0]);
                                String locator = splitter1[0] + "_info";
                                LOGGER.info("Locator for Chairty selection is " + locator);
                                WebElement webElement = driver.findElement(By.xpath("//div[@id='" + locator + "']//b"));
                                JavascriptExecutor executor = (JavascriptExecutor) driver;
                                executor.executeScript("arguments[0].click();", webElement);
                                LOGGER.info("Selected given charity with charityID");
                                wait.until(ExpectedConditions.visibilityOf(
                                        driver.findElement(By.xpath("//*[@id='showPreviousCharitySearch']"))));
                                saveButton.click();
                                LOGGER.info("Clicked on Save button for chairty selection");
                                wait.until(ExpectedConditions
                                        .visibilityOf(driver.findElement(By.cssSelector("css=span.noty_text"))));
                                Assert.assertEquals(driver.findElement(By.cssSelector("css=span.noty_text")).getText(),
                                        "Charity updated");
                            }
                        }
                    }
                } else {
                    LOGGER.info("Entered Charity name is not found in List");
                }
            }
        } catch (Exception e) {
            LOGGER.error("Exception Found in the charity change " + e);
            this.takeScreenshot("Charity_Save_for_Application");
        }
    }

    @FindBy(css = "#mailHistory_head > a")
    WebElement emailHistoryLink;

    public List<Object> readMailFromApplicationHistory() throws Exception {
        String preview_message = null;
        String preview_subject = null;
        String preview_name = null;
        String preview_toemail = null;
        String preview_status = null;
        String preview_sentdts = null;
        try {

            WebDriverWait wait = new WebDriverWait(driver, 500);
            String test = driver.findElement(By.xpath("//*[@id='mailHistory']")).getCssValue("display");
            LOGGER.info("Email  History Flag dispaly is " + test);
            if (test.equalsIgnoreCase("none")) {
                WebElement mailtag = driver.findElement(By.cssSelector("#mailHistory_head > a"));
                wait.until(ExpectedConditions.elementToBeClickable(mailtag));
                // mailtag.click();
                JavascriptExecutor executor = (JavascriptExecutor) driver;
                executor.executeScript("arguments[0].click();", mailtag);
                LOGGER.info("Clicked on Email History");
            }
            String winHandleBefore = driver.getWindowHandle();
            String currnetTimeStamp = new SimpleDateFormat("dd/MM/yy HH:mm:ss")
                    .format(new Timestamp(System.currentTimeMillis()));
            List<WebElement> mailActivity = driver
                    .findElements(By.cssSelector("#mailHistory > div.right-menu-body-item > div.date"));
            for (WebElement d : mailActivity) {
                // System.out.println(d.toString());
                // System.out.println(d.findElement(By.xpath("..//a[contains(text(),'(See
                // more)')]")));

                // d.findElement(By.cssSelector("/../")).click();
                String previous = d.getText();
                String activityDate = previous.substring(3).trim();
                LOGGER.info("Activity Date is " + activityDate);
                String splitter1[] = activityDate.split(" ");
                String date = splitter1[0];
                String time = splitter1[1];
                String splitter4[] = time.split(":");
                String hour = splitter4[0];
                String min = splitter4[1];
                String sec = splitter4[2];
                String splitter2[] = currnetTimeStamp.split(" ");
                String currentDate = splitter2[0];
                String currentTime = splitter2[1];
                String splitter3[] = currentTime.split(":");
                String currenthour = splitter3[0]; // get month from user input
                String currentmin = splitter3[1]; // get day from user input
                String currentsec = splitter3[2];
                LOGGER.info("Your Splitted Date is " + date);
                LOGGER.info("Your Splitted Time is " + time);
                SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
                Date todayDate = sdf.parse(currentDate);
                Date anotherDate = sdf.parse(date);
                int hourDiff = Integer.parseInt(hour) - Integer.parseInt(currenthour);
                int minDiff = Integer.parseInt(min) - Integer.parseInt(currentmin);
                int secDiff = Integer.parseInt(sec) - Integer.parseInt(currentsec);

                LOGGER.info(" Hours: " + hourDiff);
                LOGGER.info(" Minutes: " + minDiff);
                LOGGER.info(" Seconds: " + secDiff);

                if (compareDates(todayDate, anotherDate) == 0) {
                    if (hourDiff == 0 && minDiff < 1) {
                        // driver.findElement(By.xpath("//*[@id='mailHistory']/div[1]/div[2]/a")).click();
                        LOGGER.info("Activity History in 1 min is : ");
                        wait.until(ExpectedConditions
                                .elementToBeClickable(d.findElement(By.xpath("..//a[contains(text(),'(See more)')]"))));
                        d.findElement(By.xpath("..//a[contains(text(),'(See more)')]")).click();
                        driver.getWindowHandles();

                        if (driver.findElements(By.id("preview-to_email")).size() != 0) {
                            System.out.println(driver.findElement(By.id("preview-message")).getText());

                            preview_message = driver.findElement(By.id("preview-message")).getText();
                            preview_subject = driver.findElement(By.id("preview-subject")).getText();
                            preview_name = driver.findElement(By.id("preview-name")).getText();
                            preview_toemail = driver.findElement(By.id("preview-to_email")).getText();
                            preview_status = driver.findElement(By.id("preview-status")).getText();
                            preview_sentdts = driver.findElement(By.id("preview-sent_dts")).getText();
                            driver.findElement(By.xpath("//button[@type='button'])[12]")).click();
                        }
                        driver.switchTo().window(winHandleBefore);
                    }
                }
            }
        } catch (NumberFormatException e) {
            e.printStackTrace();
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return Arrays.asList(preview_subject, preview_toemail, preview_message, preview_name, preview_status,
                preview_sentdts);

    }

    @FindBy(xpath = "//*[@id='textSearch']/div/input")
    WebElement locateSearch;

    @FindBy(xpath = "//*[@id='Go1']")
    WebElement locateGo;

    @FindBy(xpath = "//*[@id='virtualActions']//option[@value='cancel']")
    WebElement cancelAction;

    @FindBy(css = "#btnCancel")
    WebElement donotSendMail;

    public void adminCancelOpportunity(String opportunityName) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 3000);
        SoftAssert soft_assert = new SoftAssert();
        wait.until(ExpectedConditions.visibilityOf((locateSearch)));
        wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
        locateSearch.click();
        locateSearch.sendKeys(opportunityName);
        wait.until(ExpectedConditions.visibilityOf((locateGo)));
        wait.until(ExpectedConditions.elementToBeClickable(locateGo));
        locateGo.click();
        WebElement radioBtn = driver
                .findElement(By.xpath("//a[contains(text(),'" + opportunityName + "')]/../../../td/div[1]/input"));
        wait.until(ExpectedConditions.visibilityOf(radioBtn));
        wait.until(ExpectedConditions.elementToBeClickable(radioBtn));
        radioBtn.click();
        wait.until(ExpectedConditions.visibilityOf(chooseAction));
        wait.until(ExpectedConditions.elementToBeClickable(chooseAction));
        chooseAction.click();
        LOGGER.info("Clicked on dropdown");
        wait.until(ExpectedConditions.visibilityOf(cancelAction));
        wait.until(ExpectedConditions.elementToBeClickable(cancelAction));
        cancelAction.click();
        LOGGER.info("Clicked on cancel opp option");
        wait.until(ExpectedConditions.visibilityOf(goAction));
        wait.until(ExpectedConditions.elementToBeClickable(goAction));
        goAction.click();
        LOGGER.info("Clicked on Actions Go btn");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf(donotSendMail));
        wait.until(ExpectedConditions.elementToBeClickable(donotSendMail));
        donotSendMail.click();
        LOGGER.info("Clicked on Do not send btn");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf((locateSearch)));
        wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
        locateSearch.click();
        locateSearch.clear();
        locateSearch.sendKeys("");
        LOGGER.info("Clicked on search box");
        Thread.sleep(3000);
        locateSearch.sendKeys(opportunityName);
        LOGGER.info("Typed opp name ");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf((locateGo)));
        wait.until(ExpectedConditions.elementToBeClickable(locateGo));
        locateGo.click();
        LOGGER.info("Clicked on Search Go btn");
        Thread.sleep(3000);
        WebElement cancelledText = driver.findElement(By.xpath(
                "//a[contains(text(),'" + opportunityName + "')]/../../div[@class='opp-status-flag cancelled']"));
        wait.until(ExpectedConditions.visibilityOf(cancelledText));
        soft_assert.assertTrue(cancelledText.isDisplayed());
        LOGGER.info("Verified opp is cancelled ");
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//*[@id='virtualActions']//option[@value='get-categories']")
    WebElement applyHashtagAction;

    @FindBy(css = "#checkAllHashTags")
    WebElement checkAllHashtags;

    @FindBy(css = "#btnAddHashTag")
    WebElement applyAllHashtags;

    public void adminApplyHashtag(String opportunityName) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        wait.until(ExpectedConditions.visibilityOf((locateSearch)));
        wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
        locateSearch.click();
        LOGGER.info("Clicked on search box");
        Thread.sleep(3000);
        locateSearch.sendKeys(opportunityName);
        LOGGER.info("Typed opp name ");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf((locateGo)));
        wait.until(ExpectedConditions.elementToBeClickable(locateGo));
        locateGo.click();
        LOGGER.info("Clicked on Search Go btn");
        Thread.sleep(3000);
        WebElement radioBtn = driver
                .findElement(By.xpath("//a[contains(text(),'" + opportunityName + "')]/../../../td/div[1]/input"));
        wait.until(ExpectedConditions.visibilityOf(radioBtn));
        wait.until(ExpectedConditions.elementToBeClickable(radioBtn));
        radioBtn.click();
        LOGGER.info("Clicked on checkbox");
        wait.until(ExpectedConditions.visibilityOf(chooseAction));
        wait.until(ExpectedConditions.elementToBeClickable(chooseAction));
        chooseAction.click();
        LOGGER.info("Clicked on dropdown");
        wait.until(ExpectedConditions.visibilityOf(applyHashtagAction));
        wait.until(ExpectedConditions.elementToBeClickable(applyHashtagAction));
        applyHashtagAction.click();
        LOGGER.info("Clicked on apply hashtag option");
        wait.until(ExpectedConditions.visibilityOf(goAction));
        wait.until(ExpectedConditions.elementToBeClickable(goAction));
        goAction.click();
        LOGGER.info("Clicked on Actions Go btn");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf(checkAllHashtags));
        wait.until(ExpectedConditions.elementToBeClickable(checkAllHashtags));
        checkAllHashtags.click();
        LOGGER.info("Clicked on Apply All hashtags checkbox");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf(applyAllHashtags));
        wait.until(ExpectedConditions.elementToBeClickable(applyAllHashtags));
        applyAllHashtags.click();
        LOGGER.info("Clicked on Apply btn");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf((locateSearch)));
        wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
        locateSearch.click();
        locateSearch.clear();
        locateSearch.sendKeys("");
        LOGGER.info("Clicked on search box");
        Thread.sleep(3000);
        locateSearch.sendKeys(opportunityName);
        LOGGER.info("Typed opp name ");
        Thread.sleep(3000);
        wait.until(ExpectedConditions.visibilityOf((locateGo)));
        wait.until(ExpectedConditions.elementToBeClickable(locateGo));
        locateGo.click();
        LOGGER.info("Clicked on Search Go btn");
        Thread.sleep(3000);
        WebElement addedHashtags = driver.findElement(
                By.xpath("//a[contains(text(),'" + opportunityName + "')]/../../table/tbody/tr[1]/td[2]/a"));
        wait.until(ExpectedConditions.visibilityOf(addedHashtags));
        soft_assert.assertTrue(addedHashtags.isDisplayed());
        LOGGER.info("Verified opp has hashtags ");
        soft_assert.assertAll();
    }

    @FindBy(css = "#stage")
    WebElement stageDropDown;

    @FindBy(xpath = "//input[@class='go-button btn btn-primary' and @id ='Go1']")
    WebElement goToBtn;

    @FindBy(xpath = "//input[@id='searchOpp']")
    WebElement searchtxt;

    @Step("Select Stage of Opportunity")
    public void searchOppUsingStages(String oppName, String actionName) {
        LOGGER.info("Opportunity name" + oppName);
        LOGGER.info("Stage name" + actionName);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        searchtxt.sendKeys(oppName);
        wait.until(ExpectedConditions.visibilityOf(stageDropDown));
        Select stageDropdown = new Select(stageDropDown);
        switch (actionName) {
        case "Stage1":
            stageDropdown.selectByIndex(1);
            goToBtn.click();
            break;
        case "Stage2":
            stageDropdown.selectByIndex(2);
            goToBtn.click();
            break;
        case "Stage3":
            stageDropdown.selectByIndex(3);
            goToBtn.click();
            break;
        case "Stage4":
            stageDropdown.selectByIndex(4);
            goToBtn.click();
            break;
        case "Stage5":
            stageDropdown.selectByIndex(5);
            goToBtn.click();
            break;
        case "Stage6":
            stageDropdown.selectByIndex(6);
            goToBtn.click();
            break;
        case "Stage7":
            stageDropdown.selectByIndex(7);
            goToBtn.click();
            break;
        case "Cancelled":
            stageDropdown.selectByIndex(8);
            goToBtn.click();
            break;
        }
    }

    @FindBy(css = "#selWithin")
    WebElement selectWithinDropDown;

    @Step("Search Opp with Given parameter")
    public void searchOppWithGivenAction(String oppData, String action, String startDate, String endDate)
            throws Exception {
        LOGGER.info("Opportunity name" + oppData);
        LOGGER.info("Stage name" + action);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(selectWithinDropDown));
        Select selectDropDown = new Select(selectWithinDropDown);
        switch (action) {
        case "Title and description":
            selectDropDown.selectByIndex(1);
            searchtxt.sendKeys(oppData);
            clickonGoToBtn();
            break;
        case "Opportunity title":
            selectDropDown.selectByIndex(2);
            searchtxt.sendKeys(oppData);
            clickonGoToBtn();
            Thread.sleep(1000);
            this.validateOppWithTitle(oppData);
            break;
        case "Opportunity description":
            selectDropDown.selectByIndex(3);
            searchtxt.sendKeys(oppData);
            clickonGoToBtn();
            Thread.sleep(1000);
            validateOppWithDesc(oppData);
            break;
        case "Start date":
            selectDropDown.selectByIndex(5);
            Thread.sleep(1000);
            this.SelectDate("fromDts", startDate);
            Thread.sleep(1000);
            this.SelectDate("toDts", endDate);
            clickonGoToBtn();
            break;
        case "End date":
            selectDropDown.selectByIndex(6);
            Thread.sleep(1000);
            this.SelectDate("fromDts", startDate);
            Thread.sleep(1000);
            this.SelectDate("toDts", endDate);
            clickonGoToBtn();
            break;
        case "Apply by date":
            selectDropDown.selectByIndex(7);
            Thread.sleep(1000);
            this.SelectDate("fromDts", startDate);
            Thread.sleep(1000);
            this.SelectDate("toDts", endDate);
            clickonGoToBtn();
            break;
        case "Charity name":
            selectDropDown.selectByIndex(9);
            searchtxt.sendKeys(oppData);
            clickonGoToBtn();
            break;
        }
    }

    @FindBy(css = "#skill")
    WebElement skillDropdown;

    @Step("Clicking on Go To Button")
    private void clickonGoToBtn() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(goToBtn));
        Thread.sleep(1000);
        goToBtn.sendKeys("");
        goToBtn.click();
    }

    @Step("Search Opp with skill types")
    public void searchOppWithSkills(String oppName, String skillType) throws InterruptedException {
        LOGGER.info("Opportunity name" + oppName);
        LOGGER.info("Stage name" + skillType);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(skillDropdown));
        Select selectDropDown = new Select(skillDropdown);
        switch (skillType) {
        case "Coaching":
            selectDropDown.selectByIndex(1);
            clickonGoToBtn();
            break;
        case "Education":
            selectDropDown.selectByIndex(2);
            clickonGoToBtn();
            break;
        case "HR":
            selectDropDown.selectByIndex(3);
            clickonGoToBtn();
            break;
        case "Legal":
            selectDropDown.selectByIndex(4);
            clickonGoToBtn();
            break;
        case "Management":
            selectDropDown.selectByIndex(5);
            clickonGoToBtn();
            break;
        case "Accounting / Finance":
            selectDropDown.selectByIndex(6);
            clickonGoToBtn();
            break;
        case "Communication":
            selectDropDown.selectByIndex(7);
            clickonGoToBtn();
            break;
        case "IT":
            selectDropDown.selectByIndex(8);
            clickonGoToBtn();
            break;
        case "Leadership":
            selectDropDown.selectByIndex(9);
            clickonGoToBtn();
            break;
        case "Marketing / Comms":
            selectDropDown.selectByIndex(10);
            clickonGoToBtn();
            break;
        case "Mentoring":
            selectDropDown.selectByIndex(11);
            clickonGoToBtn();
            break;
        case "Motivation":
            selectDropDown.selectByIndex(12);
            clickonGoToBtn();
            break;
        case "Office Admin":
            selectDropDown.selectByIndex(13);
            clickonGoToBtn();
            break;
        case "Operational Support":
            selectDropDown.selectByIndex(14);
            clickonGoToBtn();
            break;
        case "Presentation":
            selectDropDown.selectByIndex(15);
            clickonGoToBtn();
            break;
        case "Problem Solving":
            selectDropDown.selectByIndex(16);
            clickonGoToBtn();
            break;
        case "Project Management":
            selectDropDown.selectByIndex(17);
            clickonGoToBtn();
            break;
        case "Strategy":
            selectDropDown.selectByIndex(18);
            clickonGoToBtn();
            break;
        case "Team Working":
            selectDropDown.selectByIndex(19);
            clickonGoToBtn();
            break;
        case "Other":
            selectDropDown.selectByIndex(20);
            clickonGoToBtn();
            break;
        }
    }

    private void validateOppWithTitle(String oppTitle) {
        LOGGER.info("Opportunity title is" + oppTitle);
        WebElement element = driver.findElement(By.xpath("//a[contains(text(),'" + oppTitle + "')]"));
        Assert.assertEquals(element.isDisplayed(), true);
    }

    private void validateOppWithDesc(String desc) {
        LOGGER.info("Opportunity description is" + desc);
        String oppDesc = driver.findElement(By.xpath("//p[contains(text(),'" + desc + "')]")).getText();
        Assert.assertEquals(oppDesc.equals(desc), true);
    }

    @FindBy(css = "#within")
    WebElement appDropDown;

    @FindBy(css = "#search")
    WebElement serachAppTxt;

    @Step("Search Application with Given parameter")
    public void searchAppWithGivenAction(String opptype, String action, String startDate, String endDate)
            throws Exception {
        LOGGER.info("Opportunity name" + opptype);
        LOGGER.info("Stage name" + action);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(appDropDown));
        Select selectDropDown = new Select(appDropDown);
        switch (action) {
        case "Reference":
            selectDropDown.selectByIndex(1);
            serachAppTxt.clear();
            serachAppTxt.sendKeys(opptype);
            clickOnContinueButton(14);
            break;
        case "Applicant":
            selectDropDown.selectByIndex(2);
            serachAppTxt.clear();
            serachAppTxt.sendKeys(opptype);
            clickOnContinueButton(14);
            Thread.sleep(1000);
            this.validateOppWithTitle(opptype);
            break;
        case "Applied date":
            selectDropDown.selectByIndex(3);
            serachAppTxt.clear();
            serachAppTxt.sendKeys(opptype);
            clickOnContinueButton(14);
            break;
        case "Start date":
            selectDropDown.selectByIndex(4);
            Thread.sleep(1000);
            this.SelectDate("fromDts", startDate);
            Thread.sleep(1000);
            this.SelectDate("toDts", endDate);
            clickOnContinueButton(14);
            break;
        case "End date":
            selectDropDown.selectByIndex(5);
            Thread.sleep(1000);
            this.SelectDate("fromDts", startDate);
            Thread.sleep(1000);
            this.SelectDate("toDts", endDate);
            clickOnContinueButton(14);
            break;
        case "Opportunity":
            selectDropDown.selectByIndex(6);
            serachAppTxt.clear();
            serachAppTxt.sendKeys(opptype);
            Thread.sleep(1000);
            clickOnContinueButton(14);
            Thread.sleep(1000);
            break;
        case "Charity":
            selectDropDown.selectByIndex(7);
            serachAppTxt.clear();
            serachAppTxt.sendKeys(opptype);
            clickonGoToBtn();
            break;
        case "Team member":
            selectDropDown.selectByIndex(8);
            serachAppTxt.clear();
            serachAppTxt.sendKeys(opptype);
            clickOnContinueButton(14);
            break;
        }
    }

    @Step("validate Application based on Opportunity name")
    public void validateApp(String oppTitle) {
        LOGGER.info("Opportunity Title" + oppTitle);
        String oppName = driver.findElement(By.xpath("//td[contains(text(),'" + oppTitle + "')]")).getText();
        Assert.assertEquals(oppName.equals(oppTitle), true);
    }

    private void verifyAppCancel(String oppName, String cancelText) {
        LOGGER.info("Cancel Message" + cancelText);
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("css=span.noty_text")));
        WebElement element = driver.findElement(By.xpath("//td[contains(text(),'" + oppName + "')]/../td[2]"));
        wait.until(ExpectedConditions.visibilityOf(element));
        String canceltxt = element.getText();
        LOGGER.info("cancel Text" + canceltxt);
        // Assert.assertTrue(cancelText.equalsIgnoreCase(canceltxt));
    }

    @FindBy(css = "#actionGo")
    WebElement actionGoBtn;

    @FindBy(id = "actions")
    WebElement action;

    @FindBy(xpath = "//input[@id='actionGo']")
    WebElement goBtn;

    @FindBy(id = "subject")
    WebElement subjectTxt;

    @FindBy(id = "messageBody")
    WebElement messageBodyTxt;

    @FindBy(id = "btnSendEmail")
    WebElement sendMailBtn;

    @FindBy(xpath = "//input[@value='Go' and @class='go-button btn btn-primary']")
    WebElement searchGoBtn;

    @FindBy(css = "input[value='dontsend']")
    WebElement doNotSendBtn;

    public void adminCancelApp(String opportunityName, String notyMsg) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 5000);
        wait.until(ExpectedConditions.visibilityOf((searchGoBtn)));
        wait.until(ExpectedConditions.elementToBeClickable(searchGoBtn));
        searchGoBtn.click();
        WebElement checkbox = driver
                .findElement(By.xpath("//td[contains(text(),'" + opportunityName + "')]/../td/div/input[1]"));
        wait.until(ExpectedConditions.visibilityOf((checkbox)));
        wait.until(ExpectedConditions.elementToBeClickable(checkbox));
        checkbox.click();
        Select actionDropdown = new Select(action);
        actionDropdown.selectByVisibleText("Cancel");
        LOGGER.info("Clicked on cancel opp option");
        wait.until(ExpectedConditions.visibilityOf(goBtn));
        wait.until(ExpectedConditions.elementToBeClickable(goBtn));
        goBtn.click();
        LOGGER.info("Clicked on Actions Go btn");
        subjectTxt.sendKeys("Test Subject");
        messageBodyTxt.sendKeys("Test Message");
        Thread.sleep(1000);
        wait.until(ExpectedConditions.visibilityOf(doNotSendBtn));
        wait.until(ExpectedConditions.elementToBeClickable(doNotSendBtn));
        doNotSendBtn.click();
        wait.until(ExpectedConditions.visibilityOf(sendMailBtn));
        wait.until(ExpectedConditions.elementToBeClickable(sendMailBtn));
        sendMailBtn.click();
        checkNotyMessage(notyMsg);
        verifyAppCancel(opportunityName, "Cancelled");
    }

    @Step("clicking on Application Link")
    public void clickOnApplication(String oppName) {
        LOGGER.info("Opportunity Name" + oppName);
        WebElement appName = driver.findElement(By.xpath("//td[contains(text(),'" + oppName + "')]/../td[3]/a"));
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(appName));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            appName.sendKeys("");
            appName.click();
        } else {
            appName.click();
        }
    }

    @FindBy(xpath = "//a[@id='stage_noteTrigger_2']/img")
    WebElement makeNoteLink;

    @FindBy(id = "activity_details_2")
    WebElement noteTxt;

    @FindBy(css = "#add_note_2")
    WebElement addNoteBtn;

    @Step("Make Super Note")
    public void makeNote(String note) throws InterruptedException {
        LOGGER.info("Note is" + note);
        WebDriverWait wait = new WebDriverWait(driver, 4000);
        wait.until(ExpectedConditions.elementToBeClickable(makeNoteLink));
        makeNoteLink.click();
        noteTxt.sendKeys(note);
        wait.until(ExpectedConditions.elementToBeClickable(addNoteBtn));
        addNoteBtn.click();
    }

    @FindBy(xpath = "//select[@id='volEmailTemplates']")
    WebElement templateOption;

    @FindBy(css = "#btnSendEmail")
    WebElement btnSendMail;

    @Step("Messgage All to opportunity")
    public void MessageAllAction(String notyMsg) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 200);
        wait.until(ExpectedConditions.visibilityOf(templateOption));
        Thread.sleep(3000);
        Select emailDropdown = new Select(templateOption);
        Thread.sleep(3000);
        emailDropdown.selectByIndex(1);
        wait.until(ExpectedConditions.visibilityOf(btnSendMail));
        wait.until(ExpectedConditions.elementToBeClickable(btnSendMail));
        Thread.sleep(3000);
        btnSendMail.click();
        checkNotyMessage(notyMsg);
    }

    @Step("Entering contact name,contact number and Email_ID")
    public void selectVolContact(String name, String phone, String mail) {
        LOGGER.info("Inside selectVolSharedContact");
        try {

            String cname = FormFieldSettings.getInstance().getSetting("contact_name", "ADMIN_VOL_OPP_ADD");

            LOGGER.info("cname formfield  :  " + cname);
            if (cname.equalsIgnoreCase("A")) {
                enterContactName(name);
            }

            String Cmail = FormFieldSettings.getInstance().getSetting("contact_email", "ADMIN_VOL_OPP_ADD");
            LOGGER.info(" cmail formfield : " + Cmail);

            if (Cmail.equalsIgnoreCase("A")) {
                enterContactEmail(mail);
            }

            String cmob = FormFieldSettings.getInstance().getSetting("contact_tel", "ADMIN_VOL_OPP_ADD");
            LOGGER.info(" cmob formfield  :  " + cmob);

            if (cmob.equalsIgnoreCase("A")) {
                enterContactPhone(phone);
            }
        } catch (Exception e) {
            takeScreenshot("selectVolSharedContact");
            LOGGER.error(" selectVolSharedContact" + e.getMessage());
        }
    }

    /*
     * /* * Date of change : 17- Sep - 2018 Usage : This funcation verify
     * application stage is in correct stage * this funcation accepting integer
     * value which is applicatin stage. * volunteering module Modification
     * History : Changed function : Modified By * :Rajesh Patil
     */

    @Step("Verify Application stage")
    public void verifyApplicationStage(int i) {
        String stage = this.getAppActiveStage();
        int result = Integer.parseInt(stage);
        LOGGER.info("This Application Stage  is " + result);
        Assert.assertEquals(result, i);
    }

    @FindBy(xpath = "//input[@value='+ Add a new rule']")
    WebElement addRuleBtn;

    @Step("Clicking on add rule button")
    public void clickOnAddRule() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.visibilityOf(addRuleBtn));
        Assert.assertTrue(addRuleBtn.isDisplayed());
        addRuleBtn.click();
    }

    @Step("Select Questaionair dropdown")
    public void selectQuestionaire() throws InterruptedException {
        WebElement element = driver.findElement(By.xpath("//select[@id='question_set_id']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", element);
        Thread.sleep(2000);
        Actions builder = new Actions(driver);
        Action mouseOver = builder.moveToElement(element).build();
        mouseOver.perform();
        driver.findElement(By.xpath("//select[@id='question_set_id']/option[2]")).click();
        Thread.sleep(1000);
    }

    @FindBy(xpath = "//input[@id='status']")
    WebElement statuscheckBox;

    @Step("Select rule status")
    public void clickOnRuleStatus() throws InterruptedException {
        Actions action = new Actions(driver);
        if (!statuscheckBox.isSelected()) {
            action.moveToElement(statuscheckBox).build().perform();
            Thread.sleep(1000);
            statuscheckBox.click();
        }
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

    @Step("Selecting program type")
    public void selectProgramType(String type) {
        LOGGER.info("Prgram rule Type" + type);
        WebElement element = driver.findElement(By.xpath("//select[@id='progRuleType']"));
        Select dropdown = new Select(element);
        dropdown.selectByVisibleText(type);
    }

    @Step("Verify Success message on page")
    public void verifySuccessmsg(String msg) {
        String actualMsg = driver.findElement(By.xpath("//div[contains(@class,'alert')]")).getText();
        LOGGER.info("Actual message is" + actualMsg);
        Assert.assertTrue(actualMsg.equals(msg));
    }

    @FindBy(xpath = "//a[@id='addProgLimit']")
    WebElement addlimitLink;

    @Step("Clicking on Limit Link")
    public void clickOnLimitLink() {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView();", addlimitLink);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(addlimitLink));
        addlimitLink.click();
    }

    @Step("Select Program rule")
    public void selectProgramRule(String ruleName) throws InterruptedException {
        LOGGER.info("Rule Name is" + ruleName);
        Thread.sleep(1000);
        WebElement element = driver.findElement(By
                .xpath("//a[@id='addProgLimit']/../../../../following-sibling::tr//input[@value='Choose programmes']"));
        Actions builder = new Actions(driver);
        builder.moveToElement(element).click().perform();
        WebDriverWait wait = new WebDriverWait(driver, 30);
        WebElement rule = driver.findElement(By
                .xpath("//a[contains(text(),'Add a new programme limit')]/../../../../following-sibling::tr//ul[@class='chzn-results']/li[contains(text(),'"
                        + ruleName + "')]"));
        wait.until(ExpectedConditions.elementToBeClickable(rule));
        rule.click();
    }

    @Step("Select Value from DropDown")
    private void selectDropDownForLimit(WebElement element, String value) {
        LOGGER.info("hours for all employees per " + value);
        Select dropDown = new Select(element);
        dropDown.selectByVisibleText(value);
    }

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/input[2]")
    WebElement softLimittxt;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/input[2]/../div/input")
    WebElement appPerEmp;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/input[3]")
    WebElement hrsPerEmployee;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/select")
    WebElement hrsPerAllEmp;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/following-sibling::div/input[2]")
    WebElement hardLimittxt;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/following-sibling::div/div/input[1]")
    WebElement noOfApplication;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/following-sibling::div/input[3]")
    WebElement hourPerAllEmp;

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div/select/following-sibling::div[2]/following-sibling::div/select")
    WebElement dropdown;

    @FindBy(xpath = "//input[@value='Update limits']")
    WebElement updateLimitBtn;

    @Step("Enter soft Limit")
    public void enterSoftLimit(String limit, String appPerEmployee, String hrsPerEmp, String limitValue,
            String hardLimit) {
        LOGGER.info("Limit" + limit);
        LOGGER.info("Application Per Employee" + appPerEmployee);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(softLimittxt));
        softLimittxt.clear();
        softLimittxt.sendKeys(limit);
        wait.until(ExpectedConditions.visibilityOf(appPerEmp));
        appPerEmp.clear();
        appPerEmp.sendKeys(appPerEmployee);
        wait.until(ExpectedConditions.visibilityOf(hrsPerEmployee));
        hrsPerEmployee.clear();
        hrsPerEmployee.sendKeys(hrsPerEmp);
        wait.until(ExpectedConditions.visibilityOf(hrsPerAllEmp));
        selectDropDownForLimit(hrsPerAllEmp, limitValue);
        wait.until(ExpectedConditions.visibilityOf(hardLimittxt));
        hardLimittxt.clear();
        hardLimittxt.sendKeys(hardLimit);
        wait.until(ExpectedConditions.visibilityOf(noOfApplication));
        noOfApplication.clear();
        noOfApplication.sendKeys(appPerEmployee);
        wait.until(ExpectedConditions.visibilityOf(hourPerAllEmp));
        hourPerAllEmp.clear();
        hourPerAllEmp.sendKeys(hrsPerEmp);
        wait.until(ExpectedConditions.visibilityOf(dropdown));
        selectDropDownForLimit(dropdown, limitValue);
        wait.until(ExpectedConditions.elementToBeClickable(updateLimitBtn));
        updateLimitBtn.click();
    }

    @FindBy(css = "div#selectCodingTag1_chzn")
    WebElement themelist;

    @FindBy(css = "div#selectCodingTag1_chzn >div >ul >li:nth-child(1)")
    WebElement theme11;

    @Step("Select Theme")
    public void adminSideThemeselect() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        if (isElementExists(By.cssSelector("div#selectCodingTag1_chzn"))) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#selectCodingTag1_chzn")));
            themelist.click();
        }
        Thread.sleep(500);
        if (isElementExists(By.cssSelector("div#selectCodingTag1_chzn >div >ul >li:nth-child(1)"))) {
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.cssSelector("div#selectCodingTag1_chzn >div >ul >li:nth-child(1)")));
            theme11.click();
        }
    }

    @FindBy(css = "div#selectCodingTag2_chzn >div>ul >li:nth-child(2)")
    WebElement programme2;

    @FindBy(css = "div#selectCodingTag2_chzn")
    WebElement proginput;

    @Step("Clicking on coding2 tag")
    public void adminSidecheckProgramme2() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        if (isElementExists(By.cssSelector("#selectCodingTag2_chzn"))) {
            proginput.click();
        }
        Thread.sleep(1000);
        if (isElementExists(By.cssSelector("div#selectCodingTag2_chzn >div>ul >li:nth-child(2)"))) {
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.cssSelector("div#selectCodingTag2_chzn >div>ul >li:nth-child(2)")));
            programme2.click();
        }
    }

    @FindBy(css = "div#selectCodingTag3_chzn >div>ul >li:nth-child(1)")
    WebElement programme3;
    @FindBy(css = "div#selectCodingTag3_chzn")
    WebElement proginput3;

    @Step("Clicking on coding3 tag")
    public void adminSidecheckProgramme3() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        if (isElementExists(By.cssSelector("div#selectCodingTag3_chzn"))) {
            wait.until(ExpectedConditions.elementToBeClickable(proginput3));
            proginput3.click();
        }
        Thread.sleep(1000);
        if (isElementExists(By.cssSelector("div#selectCodingTag3_chzn >div>ul >li:nth-child(1)"))) {
            wait.until(ExpectedConditions.elementToBeClickable(programme3));
            programme3.click();
        }
    }

    @FindBy(xpath = "//input[@id='search']")
    WebElement appSearchBox;

    @FindBy(xpath = "//div[@class='noty_message']/span[@class='noty_text']")
    WebElement favoriteNotyMsg;

    @FindBy(xpath = "//input[@value='Go']")
    WebElement appActionsGo;

    @Step("Search Application admin-side")
    public void adminSearchApp(String oppTitle) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf((appSearchBox)));
        wait.until(ExpectedConditions.elementToBeClickable(appSearchBox));
        appSearchBox.click();
        appSearchBox.clear();
        appSearchBox.sendKeys(oppTitle);
        wait.until(ExpectedConditions.visibilityOf((appActionsGo)));
        wait.until(ExpectedConditions.elementToBeClickable(appActionsGo));
        appActionsGo.click();
    }

    @Override
    @Step("Set or Unset an application as favorite")
    public void adminSetUnsetFavorite(String oppTitle, String favoriteAction) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement favorite = driver.findElement(By
                .xpath("//td[contains(text(), '" + oppTitle + "')]/../td[1]/div/img[contains(@id, 'img_favourite_')]"));
        wait.until(ExpectedConditions.visibilityOf((favorite)));
        wait.until(ExpectedConditions.elementToBeClickable(favorite));
        switch (favoriteAction) {
        case "set":
            wait.until(ExpectedConditions.visibilityOf((favorite)));
            System.out.println(favorite.getAttribute("src"));
            if (favorite.getAttribute("src").endsWith("favourite.png")) {
                LOGGER.info("Already favorite");
            } else {
                favorite.click();
                wait.until(ExpectedConditions.visibilityOf((favoriteNotyMsg)));
                String notyText = favoriteNotyMsg.getText();
                System.out.println("Message on noty: " + notyText);
                soft_assert.assertEquals(notyText, "Application starred");
            }
            break;
        case "unset":
            wait.until(ExpectedConditions.visibilityOf((favorite)));
            System.out.println(favorite.getAttribute("src"));
            if (favorite.getAttribute("src").endsWith("favourite.png")) {
                favorite.click();
                wait.until(ExpectedConditions.visibilityOf((favoriteNotyMsg)));
                String notyText = favoriteNotyMsg.getText();
                System.out.println("Message on noty: " + notyText);
                soft_assert.assertEquals(notyText, "Application un-starred");
            } else {
                LOGGER.info("Already not favorite");
            }
            break;
        }
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//a[contains(text(), 'Starred')]")
    WebElement starredLink;

    /*
     * Method to click on Starred Link
     */
    public void clickOnStarredAplication() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf((starredLink)));
        wait.until(ExpectedConditions.elementToBeClickable(starredLink));
        starredLink.click();
    }

    /*
     * Method to verify an application is starred or not
     */
    public boolean verifyStarredApplications(String oppTitle) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement starredApplication = driver.findElement(By.xpath("//*[contains(text(), '" + oppTitle + "')]"));
        wait.until(ExpectedConditions.visibilityOf((starredApplication)));
        if (starredApplication.isDisplayed()) {
            LOGGER.info("Starred application found");
            return true;
        } else {
            LOGGER.error("Starred application found");
            return false;
        }
    }

    /*
     * This method is for calling execute cron method and then verifying the
     * active stage
     */
    @Step("Run Volunteering Cron and verify the stage")
    public void runCronAndVerifyStage(String stage) {
        try {
            LOGGER.info("Calling execute cron method ");
            executeVolOppCron();
            String currentStage = this.getAppActiveStage();
            LOGGER.info("Getting active stage: " + currentStage);
            LOGGER.info("Actual active stage: " + currentStage);
            LOGGER.info("Expected active stage: " + stage);
            Thread.sleep(3000);
            // soft_assert.assertEquals(currentStage, stage);
            LOGGER.info("Moved to stage: " + stage);
        } catch (Exception e) {
            takeScreenshot("runCronAndVerifyStage");
            LOGGER.error("runCronAndVerifyStage : " + e.getMessage());
        }
        soft_assert.assertAll();
    }

    /*
     * This method is for moving opp from stage 4 to stage 5
     */
    @Step("Moving the opportunity to Stage 5")
    public void moveOppToStage5Admin() {
        try {
            runCronAndVerifyStage("5");
        } catch (Exception e) {
            takeScreenshot("moveOppToStage5Admin");
            LOGGER.error("moveOppToStage5Admin : " + e.getMessage());
        }
        soft_assert.assertAll();
    }

    /* This method is for moving opp from stage 5 to stage 6 */
    @Step("Moving the opportunity to Stage 6")
    public void moveOppToStage6Admin() {
        try {
            selectStartDate(getCurrentDate(-1));
            selectApplyByDate(getCurrentDate(-1));
            clickOnContinueButton(7);
            runCronAndVerifyStage("6");
        } catch (Exception e) {
            takeScreenshot("moveOppToStage6Admin");
            LOGGER.error("moveOppToStage6Admin : " + e.getMessage());
        }
    }

    @Step("Click on feedbackForm")
    public void checkFeedBackForm() throws InterruptedException {
        driver.findElement(By.xpath("//input[@name='q_id-802[]']")).click();
        Thread.sleep(300);
        driver.findElement(By.xpath("//input[@name='q_id-904[]']")).click();
    }

    @Step("Validating hard limit error on page")
    public void validateHardLimitMsg(String expectedMsg) {
        LOGGER.info("Expected message" + expectedMsg);
        String actualMsg = driver.findElement(By.xpath("//span[@id='userLockDivMsg']")).getText();
        LOGGER.info("Actual message" + actualMsg);
        Assert.assertTrue(expectedMsg.equalsIgnoreCase(actualMsg));
    }

    @FindBy(xpath = "//input[@id='searchRule']")
    WebElement searchRuletxt;

    @Step("Search and set program rule as inactive")
    public void searchProgramRule(String ruleName) throws Exception {
        LOGGER.info("Rule name" + ruleName);
        searchRuletxt.sendKeys(ruleName);
        this.clickOnContinueButton(14);
        driver.findElement(By.xpath("//a[contains(text(),'" + ruleName + "')]")).click();
        Thread.sleep(1000);
        this.clickOnRuleStatus();
        this.clickOnContinueButton(16);
    }

    /*
     * This function is for validating the applicatio is on 2nd stage
     */
    @Step("Validating Stage 2")
    public void validateAppSecondStage() throws InterruptedException {
        String activeStage = this.getAppActiveStage();
        LOGGER.info("Moved to Current Stage: " + activeStage);
        Thread.sleep(3000);
        soft_assert.assertEquals(activeStage, "2");
    }

    @FindBy(xpath = "//input[@id='btnApContinue_2']")
    WebElement locateAppContinue;

    @FindBy(xpath = "//*[@id='ap_subject_2']")
    WebElement locateTitle;

    @FindBy(xpath = "//*[@id='ap_messageText_2']")
    WebElement locateMessageTxt;

    /*
     * This function is for moving applicatio from 2th stage to 3rd stage
     */
    @Step("Moving application to Stage 3")
    public void moveAppToStage3Admin() throws InterruptedException {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(locateAllow));
            locateAllow.click();
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf(locateTitle));
            locateTitle.sendKeys("Title");
            Thread.sleep(3000);
            wait.until(ExpectedConditions.visibilityOf(locateMessageTxt));
            locateMessageTxt.sendKeys("Message");
            Thread.sleep(3000);
            wait.until(ExpectedConditions.elementToBeClickable(locateDonotSendEmailOption));
            locateDonotSendEmailOption.click();
            Thread.sleep(3000);
            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript("arguments[0].click();", locateDonotSendEmailOption);
            wait.until(ExpectedConditions.elementToBeClickable(locateAppContinue));
            locateAppContinue.click();
            Thread.sleep(5000);
            String currentStage = this.getAppActiveStage();
            System.out.println("Moved to Current Stage: " + currentStage);
            Thread.sleep(5000);
            soft_assert.assertEquals(currentStage, "3");
        } catch (Exception e) {
            takeScreenshot("moveOppToStage3Admin");
            LOGGER.error("moveOppToStage3Admin : " + e.getMessage());
        }
        soft_assert.assertAll();
    }

    /* This function is for moving applicatio from 3rd stage to 4th stage */
    @Step("Moving application to Stage 4")
    public void moveAppToStage4Admin() throws InterruptedException {
        executeVolAppCron();
        Thread.sleep(5000);
        String activeStage = this.getAppActiveStage();
        LOGGER.info("Moved to Current Stage: " + activeStage);
        Thread.sleep(5000);
        soft_assert.assertEquals(activeStage, "4");
    }

    /* This function is for moving applicatio from 4th stage to 5th stage */
    @Step("Moving application to Stage 5")
    public void moveAppToStage5Admin(String oppTitle) throws Exception {
        Overview overviewPage = new Overview(driver);
        overviewPage.clickOnAdminOpp();
        openOppAdmin(oppTitle);
        selectStartDate(getCurrentDate(-1));
        selectApplyByDate(getCurrentDate(-1));
        estimatedHours("1", "0");
        clickOnContinueButton(7);
        clickOnContinueButton(7);
        Thread.sleep(3000);
        overviewPage.clickOnApplicationSearch();
        adminSearchApp(oppTitle);
        openApplication(oppTitle);
        Thread.sleep(3000);
        executeVolAppCron();
        Thread.sleep(5000);
        String activeStage = this.getAppActiveStage();
        LOGGER.info("Moved to Current Stage: " + activeStage);
        Thread.sleep(5000);
        soft_assert.assertEquals(activeStage, "5");
    }

    @FindBy(xpath = "//input[@class='btn btn-primary' and @name='btnSave']")
    WebElement appSave;

    /*
     * This function is for moving applicatio from 5th stage to 6th stage
     */
    @Step("Moving application to Stage 6")
    public void moveAppToStage6Admin() throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        Thread.sleep(3000);
        ContentRecordOpportunity feedbackPage = new ContentRecordOpportunity(driver);
        feedbackPage.setTeamFeedback();
        wait.until(ExpectedConditions.visibilityOf(appSave));
        wait.until(ExpectedConditions.elementToBeClickable(appSave));
        appSave.click();
        checkForClashPopUp();
        Thread.sleep(5000);
        String activeStage = this.getAppActiveStage();
        LOGGER.info("Moved to Current Stage: " + activeStage);
        Thread.sleep(5000);
        soft_assert.assertEquals(activeStage, "6");
    }

    @Step("Searching and opening opportunity after adding search-within filter")
    public void openSearchedOpp(String oppTitle, Boolean isVirtual) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        SoftAssert soft_assert = new SoftAssert();
        if (isVirtual == true) {
            wait.until(ExpectedConditions.elementToBeClickable(
                    driver.findElement(By.xpath("//a[contains(text(),'Virtual volunteering')]"))));
            driver.findElement(By.xpath("//a[contains(text(),'Virtual volunteering')]")).click();
        }
        boolean flag = textExistsOnPage(oppTitle);
        if (flag == false && isElementVisible(By.xpath("//div[1]/*/*/a[@title='Next']"))) {
            do {
                nextbutton.click();
                flag = textExistsOnPage(oppTitle);
            } while (flag == false);
            try {
                openRecord(oppTitle);
            } catch (InterruptedException e) {

                e.printStackTrace();
            }
        } else {
            openRecord(oppTitle);
        }
        soft_assert.assertAll();
    }

    /*
     * This function is for opening the application
     */
    public void openApplication(String oppTitle) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement starredApplication = driver
                .findElement(By.xpath("//td[contains(text(),'" + oppTitle + "')]/../td/a[@class='no-wrap']"));
        wait.until(ExpectedConditions.visibilityOf(starredApplication));
        wait.until(ExpectedConditions.elementToBeClickable(starredApplication));
        starredApplication.click();
    }

    @FindBy(xpath = "//select[@id='risk_programme_id']")
    WebElement progRuleDropdown;

    /*
     * This function is to change the program rule admin side
     */
    @Step("Change the program rule admin side")
    public void adminSelectProgRule(String ruleName) {
        LOGGER.info("In changing prog rule function");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.visibilityOf(progRuleDropdown));
            wait.until(ExpectedConditions.elementToBeClickable(progRuleDropdown));
            progRuleDropdown.click();
            List<WebElement> progRuleList = driver.findElements(By.xpath("//select[@id='risk_programme_id']/option"));
            for (WebElement pr : progRuleList) {
                if (pr.getText().trim().equalsIgnoreCase(ruleName)) {
                    LOGGER.info("RuleName from Test Data is :" + ruleName);
                    LOGGER.info("Selected Test data is  :" + pr.getText());
                    wait.until(ExpectedConditions.visibilityOf(pr));
                    wait.until(ExpectedConditions.elementToBeClickable(pr));
                    pr.click();
                    soft_assert.assertTrue(true, "Selected the required prog rule");
                    break;
                }
            }
            wait.until(ExpectedConditions.visibilityOf(appSave));
            wait.until(ExpectedConditions.elementToBeClickable(appSave));
            appSave.click();
        } catch (Exception e) {
            LOGGER.error(e);
            this.takeScreenshot("adminSelectProgRule");
        }
        soft_assert.assertAll();
    }

    /*
     * This Method click on hyperlink text (first occurance) which passed.
     * Written By: Rajesh Patil Date: 4/Jan/2019
     */
    public void clickVolAppHyper(String volAppNumber) {
        try {
            driver.findElement(By.xpath("//a[contains(text(),'" + volAppNumber + "')]")).click();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @FindBy(css = "input#rank")
    WebElement rankBtn;

    @Step("Click On feature This opportunity Button")
    public void clickOnfeatureOpp(String flag) {
        LOGGER.info("Flag" + flag);
        if (flag.equalsIgnoreCase("Y") && isElementExists(By.cssSelector("input#rank"))) {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(rankBtn));
            rankBtn.click();
        }
    }

    @FindBy(css = "input#official_type")
    WebElement officialTyepBtn;

    @Step("Click On Official This Opportunity Button")
    public void clickOnOfficialOpp(String flag) {
        LOGGER.info("Flag" + flag);
        if (flag.equalsIgnoreCase("Y") && isElementExists(By.cssSelector("input#official_type"))) {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(officialTyepBtn));
            officialTyepBtn.click();
        }
    }

    @FindBy(css = "input#is_training_provided")
    WebElement istrainingProvidedBtn;

    @Step("Click On Training Provided Button")
    public void clickOnTrainingProviedBtn(String flag) {
        LOGGER.info("Flag" + flag);
        if (flag.equalsIgnoreCase("Y") && isElementExists(By.cssSelector("input#is_training_provided"))) {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(istrainingProvidedBtn));
            istrainingProvidedBtn.click();
        }
    }

    @FindBy(css = "input#max_team_count")
    WebElement maxTeamCount;

    @Step("Enter Max Team Count")
    public void enterMaxTeamCount(String flag, String teamCount) {
        LOGGER.info("Flag" + flag);
        LOGGER.info("Team Count" + teamCount);
        if (isElementExists(By.cssSelector("input#max_team_count")) && flag.equalsIgnoreCase("Y")) {
            maxTeamCount.sendKeys(teamCount);
        }
    }

    @FindBy(css = "input#min_team_size")
    WebElement minTeamSize;

    @FindBy(css = "input#max_team_size")
    WebElement maxTeamSize;

    @Step("Enter Minimun And Maximum Team Size")
    public void enterMinAndMaxTeamSize(String flag, String minSize, String maxSize) {
        LOGGER.info("Minimum Team Size" + minSize);
        LOGGER.info("maximun Team Size" + maxSize);
        if (flag.equalsIgnoreCase("Y")) {
            minTeamSize.sendKeys(minSize);
            maxTeamSize.sendKeys(maxSize);
        }
    }

    @Step("Selecting coding tags")
    public void adminvolCodingTags() {
        try {
            String codingField = GlobalSettings.getInstance().getSetting("coding_fields_vol");
            LOGGER.info("Global settting: " + codingField);
            String[] codingtags = codingField.split(",");
            for (String i : codingtags) {
                if (i.equals("CODING_1")) {
                    LOGGER.info("calling method for coding tag 1");
                    this.adminSideThemeselect();
                }
                Thread.sleep(500);
                if (i.equals("CODING_2")) {
                    LOGGER.info("calling method for coding tag 2");
                    this.adminSidecheckProgramme2();
                }
                Thread.sleep(500);
                if (i.equals("CODING_3")) {
                    LOGGER.info("calling method for coding tag 3");
                    this.adminSidecheckProgramme3();
                }
                Thread.sleep(500);
            }
        } catch (Exception e) {
            LOGGER.error("Error calling method for coding tags" + e.getMessage());
            this.takeScreenshot("Volcodingtags");
        }
    }

    @FindBy(css = "textarea#application_objectives")
    WebElement applicationObj;

    @Step("Enter Application Objectives")
    public void enterApplicationObjective(String objectives) {
        LOGGER.info("Application Objective" + objectives);
        applicationObj.sendKeys(objectives);
    }

    public void editApplicationBasedOnRole(String objective, String estimatedHrs, String estimatedMin)
            throws Exception {
        LOGGER.info("Estimated Hours" + estimatedHrs);
        LOGGER.info("Estimated Min" + estimatedMin);
    }

    @FindBy(css = "input#rdoProgRuleYes")
    WebElement programRuleChckBox;

    @Step("Click On Program Rule CheckBox")
    public void clickONProgramRuleChkBox() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(programRuleChckBox));
        programRuleChckBox.click();
    }

    @FindBy(css = "select#risk_programme_id")
    WebElement riskProgramId;
    @FindBy(css = "select#programme_id")
    WebElement programId;

    @Step("Check Program Rule DropDown")
    public void checkProgramRuleDropDown(String programRule) throws InterruptedException {
        LOGGER.info("Program Rule" + programRule);
        Select s = new Select(programId);
        s.selectByIndex(1);
        Thread.sleep(300);
        Select se = new Select(riskProgramId);
        se.selectByVisibleText(programRule);
    }

    @FindBy(css = "input[name='q_id-802[]']")
    WebElement questCheckBox;

    @FindBy(css = "input[name='q_id-904[]']")
    WebElement confirmationChkBox;

    @Step("Click On Check Boxes")
    public void clickOnCheckBoxes() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(questCheckBox));
        questCheckBox.click();
        wait.until(ExpectedConditions.elementToBeClickable(confirmationChkBox));
        confirmationChkBox.click();
    }

    /**
     * This method checks if checkbox for is_access_private_opp_by_link is
     * present to admin side Written By: Rajesh Patil
     */

    public void verifyIsAccessPrivateOppLinkExists() {
        SoftAssert soft_assert = new SoftAssert();
        new WebDriverWait(driver, 2000);
        try {
            String flag = FormFieldSettings.getInstance().getSetting("is_access_private_opp_by_link",
                    "USER_VOL_OPP_EDIT");
            LOGGER.info("Flag for is_access_private_opp_by_link is " + flag);
            if (flag.equalsIgnoreCase("A")) {
                if (driver.findElements(By.cssSelector("a.btn.btn-primary")).size() != 0) {
                    LOGGER.info("verify Is Access Private Opp Link checkbox is dispalyed");
                    soft_assert.assertTrue(true, "Verify Is Access Private Opp Link checkbox is dispalyed");
                } else {
                    LOGGER.info("verify Is Access Private Opp Link checkbox is not dispalyed");
                    soft_assert.assertTrue(false, "Verify Is Access Private Opp Link checkbox is dispalyed");
                }
            } else {
                LOGGER.info("Flag for is_access_private_opp_by_link is " + flag);
            }
        } catch (Exception e) {
            takeScreenshot("verifyIsAccessPrivateOppLinkExists");
            LOGGER.error("verifyIsAccessPrivateOppLinkExists :" + e.getMessage());
            soft_assert.fail(
                    "Exception Found in verifyIsAccessPrivateOppLinkExists(), while open opporunity in Edit mode", e);

        }
        soft_assert.assertAll();
    }

    @Step("Click On Record Application Link")
    public void clickOnApplicationLink(String applicationLink) {
        LOGGER.info("Application link" + applicationLink);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'" + applicationLink + "')] "));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @FindBy(css = "a#addProgLimit")
    WebElement programLimitLink;

    @Step("Click On Program Limit Link")
    public void clickOnProgramLimitLink() {
        ((JavascriptExecutor) driver).executeScript("scroll(0,2000)");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(programLimitLink));
        programLimitLink.click();
    }

    @FindBy(xpath = "//*[@id='addProgLimit']/../../../../following-sibling::tr//select")
    WebElement programRuledropDn;

    @Step("Select Program Rule")
    public void selectProgramRule() {
        programRuledropDn.click();
        Select se = new Select(programRuledropDn);
        se.selectByIndex(1);
    }

    @FindBy(xpath = "//*[@id='1-S-value']")
    WebElement softLimitPerEmp;

    @FindBy(xpath = "//*[@id='1-S-value_all']")
    WebElement softLimitAllEmp;

    @FindBy(xpath = "//*[@id='1-H-value']")
    WebElement hardLimit;

    @FindBy(xpath = "//*[@id='1-H-app_count']")
    WebElement appCount;

    @FindBy(xpath = "//*[@id='1-H-value_all']")
    WebElement hrsPerEmp;

    @Step("Enter Limit Data")
    public void enterLimitData(String softLimit, String softLimit1, String hardLimitperEmp, String count, String hrs) {
        LOGGER.info("Soft Limit Per Employee" + softLimit);
        LOGGER.info("Soft Limit For All Employee" + softLimitAllEmp);
        softLimitPerEmp.clear();
        softLimitPerEmp.sendKeys(softLimit);
        softLimitAllEmp.clear();
        softLimitAllEmp.sendKeys(softLimit1);
        hardLimit.clear();
        hardLimit.sendKeys(hardLimitperEmp);
        appCount.clear();
        appCount.sendKeys(count);
        hrsPerEmp.clear();
        hrsPerEmp.sendKeys(hrs);
    }

    @FindBy(css = "input[name='save']")
    WebElement updateLimitBtn1;

    @Step("Click On Update Limit Button")
    public void clickOnUpdateLimit() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(updateLimitBtn1));
        updateLimitBtn1.click();
    }

    @FindBy(css = "div.form-submit >input[value='Continue >'][type='button']")
    WebElement clickOnCnt;

    @Step("Click On Continue Button")
    public void clickOnCntBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnCnt));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            System.out.println("Inside IE method");
            clickOnCnt.sendKeys("");
            clickOnCnt.click();
        } else {
            clickOnCnt.click();
        }
        try {
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickRecContinue");
        }
    }

    @FindBy(id = "btnAddTeamMember")
    WebElement addTeamButton;

    @FindBy(css = "input#memberType")

    WebElement addTeamPopup;

    @FindBy(id = "memberType")
    WebElement colleague;

    @FindBy(id = "colleagueName")
    WebElement colleageTxt;

    @FindBy(xpath = "//body/ul/li")
    WebElement list;

    @FindBy(id = "inviteButton")
    WebElement inviteButton;

    @FindBy(xpath = ".//button[contains(text(), 'Add Colleague to the Team')]")
    WebElement addColleagueToTeam;

    @FindBy(css = "button.btn.btn-default")
    WebElement closeTeamMemberPopup;

    @Step("Add team member to team")
    public void addTeamMembers(String teamMember) throws InterruptedException {
        try {
            SoftAssert soft_assert = new SoftAssert();
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            String stat = GlobalSettings.getInstance().getSetting("vol_guests_allowed");
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            soft_assert.assertTrue(addTeamButton.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
            addTeamButton.click();
            LOGGER.info("Clicked on Team Member Button");
            wait.until(ExpectedConditions.visibilityOf(colleageTxt));
            if (stat.equals("A")) {
                soft_assert.assertTrue(colleague.isDisplayed());
                colleague.click();
            }
            colleageTxt.sendKeys(teamMember);
            Thread.sleep(1000);
            driver.findElement(By.xpath("//a[contains(.,'" + teamMember + "')]")).click();
            LOGGER.info("Added Team Member " + teamMember);
            Thread.sleep(1000);
            driver.findElements(By.cssSelector(".btn.btn-success.colleagueItem")).size();
            Actions actions = new Actions(driver);
            if (true) {
                if (isElementExists(By.xpath("//button[@id='inviteButton']"))) {
                    if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                        inviteButton.sendKeys("");
                        inviteButton.click();
                    } else {
                        actions.moveToElement(inviteButton).click().perform();
                    }
                } else {
                    if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                        addColleagueToTeam.sendKeys("");
                        addColleagueToTeam.click();
                    } else {
                        actions.moveToElement(addColleagueToTeam).click().perform();
                    }
                }
                LOGGER.info("Clicked on add colleague button");
                wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
                closeTeamMemberPopup.sendKeys("");
                closeTeamMemberPopup.click();
                Thread.sleep(1000);
                if (this.isElementPresent(By.xpath("//input[(@type='hidden') and (@value ='" + teamMember + "')]"))) {
                    LOGGER.info("User " + teamMember + " Successfully added as Team Member");
                } else {
                    LOGGER.info("Not able to add user" + teamMember);
                }
            }
        } catch (Exception e) {
            LOGGER.error("Not able to add Team Member " + teamMember, e);
            this.takeScreenshot("clickRecordAddTeamMember");
        }
    }

    @FindBy(xpath = "//input[@name='E-2-S-app_count']")
    WebElement employeeCountSoftLimit;

    @FindBy(xpath = "//input[@name='E-2-H-app_count']")
    WebElement employeeCountHardLimit;

    @FindBy(xpath = "//input[@name='E-2-S-value']")
    WebElement employeeMoneySoftLimit;

    @FindBy(xpath = "//input[@name='E-2-H-value']")
    WebElement employeeMoneyHardLimit;

    @FindBy(xpath = "//tr[@class='en_GB-employee-limit odd']/td/a")
    WebElement copyLimitsBtn;

    /*
     * This function is for entering employee matching limits
     */
    @Step("Updating the employee matching limits")
    public void updateEmployeeMatchingLimits(String countSoftLimit, String countHardLimit, String moneySoftLimit,
            String moneyHardLimit) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(employeeCountSoftLimit));
            employeeCountSoftLimit.clear();
            employeeCountSoftLimit.sendKeys(countSoftLimit);
            LOGGER.info("Entered the count soft limit");
            wait.until(ExpectedConditions.visibilityOf(employeeCountHardLimit));
            employeeCountHardLimit.clear();
            employeeCountHardLimit.sendKeys(countHardLimit);
            LOGGER.info("Entered the count hard limit");
            wait.until(ExpectedConditions.visibilityOf(employeeMoneySoftLimit));
            employeeMoneySoftLimit.clear();
            employeeMoneySoftLimit.sendKeys(moneySoftLimit);
            LOGGER.info("Entered the money soft limit");
            wait.until(ExpectedConditions.visibilityOf(employeeMoneyHardLimit));
            employeeMoneyHardLimit.clear();
            employeeMoneyHardLimit.sendKeys(moneyHardLimit);
            LOGGER.info("Entered the money hard limit");
            wait.until(ExpectedConditions.elementToBeClickable(copyLimitsBtn));
            copyLimitsBtn.click();
            LOGGER.info("Clicked on copy to others link");
        } catch (Exception e) {
            this.takeScreenshot("updateEmployeeMatchingLimits");
            LOGGER.error("updateEmployeeMatchingLimits  :" + e.getMessage());
        }
    }

    @FindBy(css = "input[value ='Next']")
    WebElement clickOnNext;

    @Step("Click on Next button")
    public void clickNext() {
        try {
            Assert.assertTrue(clickOnNext.isDisplayed());
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnNext));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                clickOnNext.sendKeys("");
                clickOnNext.click();
            } else {
                clickOnNext.click();
            }
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("clickNext");
        }
    }

    @FindBy(css = "input#max_applicants")
    WebElement maxApplicant;

    @Step("Enter Max Applicant No")
    public void enterMaxapplicants(String applicantNo) {
        LOGGER.info("Max Applicant No" + applicantNo);
        maxApplicant.sendKeys(applicantNo);
    }
}
