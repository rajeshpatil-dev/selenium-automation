package com.givingforce.automation.pages.vol;

import java.io.IOException;
import java.text.ParseException;
import java.util.List;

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
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.DBConnection;
import com.givingforce.automation.util.FormFieldSettings;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

/**
 * Project Name : com.givingforce Author : Rajesh Patil Version : V1.0 Date of
 * Creation : 12-Feb-18 Modification History : Date of change : 12-Feb-18
 * Version : V1.1 Usage : This class is used for Open Team (Shared Opportunity)
 * in volunteering module changed function : def func1 change description :
 * Modified By :
 */

public class SharedOpportunity extends BasePage {

    Logger LOGGER = Logger.getLogger(SharedOpportunity.class);

    public SharedOpportunity(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SoftAssert soft_assert = new SoftAssert();

    @Step("Cliking on Vol shared coding tag")
    public void selectVolSharedCodingTag(String tag) {
        Actions action = new Actions(driver);
        try {
            String stat = FormFieldSettings.getInstance().getSetting("is_coding", "USER_VOL_OPP_ADD_OWN");
            LOGGER.info("status for is_coding form field is" + stat);
            if (stat.equals("A")) {
                WebDriverWait wait = new WebDriverWait(driver, 5);
                if (this.isElementPresent(
                        By.xpath("//h4[contains(text(),'Coding tags')]//following-sibling::div//li[contains(text(),'"
                                + tag + "')]/../../.."))) {
                    wait.until(ExpectedConditions.elementToBeClickable(By
                            .xpath("//h4[contains(text(),'Coding tags')]//following-sibling::div//li[contains(text(),'"
                                    + tag + "')]/../../..")));
                    driver.findElement(By
                            .xpath("//h4[contains(text(),'Coding tags')]//following-sibling::div//li[contains(text(),'"
                                    + tag + "')]/../../.."))
                            .click();

                    WebElement listUl = driver.findElement(By
                            .xpath("//h4[contains(text(),'Coding tags')]//following-sibling::div//li[contains(text(),'"
                                    + tag + "')]/.."));
                    listUl.findElements(By.tagName("li"));

                    WebElement element = driver.findElement(By
                            .xpath("//h4[contains(text(),'Coding tags')]//following-sibling::div//li[contains(text(),'"
                                    + tag + "')]/../li"));

                    action.moveToElement(element).click().build().perform();
                }
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("selectVolSharedCodingTag");
        }

    }

    @FindBy(css = "input[name='Confirm']")
    WebElement confirmButton;

    @Override
    @Step("Click on Submit & Signup button")
    public void clickSubmitAndFinish() throws InterruptedException {
        try {
            LOGGER.info("Inside click Submit And Finish Method");
            SoftAssert soft_assert = new SoftAssert();
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.visibilityOf(confirmButton));
            soft_assert.assertTrue(confirmButton.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                confirmButton.sendKeys("");
                confirmButton.click();
            } else {
                confirmButton.click();
            }
            soft_assert.assertAll();
            LOGGER.info("created opp");
        } catch (Exception e) {
            LOGGER.error("Exception in clickSubmitAndFinish() : " + e);
            this.takeScreenshot("clickSubmitAndFinish()");
        }
    }

    @FindBy(css = "div.form-submit >input.btn.btn-success")
    WebElement continueBtn;

    @Step("Click on Continue button")
    public void clickContinue() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        Assert.assertTrue(continueBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            continueBtn.sendKeys("");
            continueBtn.click();
        } else {
            continueBtn.click();
        }
        try {
            this.checkForClashPopUp();
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("clickContinue");
        }
    }

    @Step("Click on opportunity title confirmation")
    private void oppTitleConfirmopen(String title) {
        try {
            LOGGER.info("Opportunity Title is" + title);
            soft_assert.assertTrue(this.textExistsOnPage(title), "Title is verified");
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppTitleConfirmopen");
        }
        soft_assert.assertAll();
    }

    @Step("Select Additional Terms & Condiations")
    public void selectAdditionalTermsCondition() {
        WebDriverWait wait = new WebDriverWait(driver, 100);
        if (isElementExists(By.xpath("//h3[contains(text(),'Preference')]/following-sibling::div/div"))) {
            try {
                List<WebElement> els = driver
                        .findElements(By.xpath("//h3[contains(text(),'Preference')]/following-sibling::div/div"));
                wait.until(ExpectedConditions.visibilityOfAllElements(els));
                for (WebElement el : els) {
                    if (!el.isSelected()) {
                        el.click();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                LOGGER.error("Exception is" + e);
                this.takeScreenshot("selectAdditionalTermsCondition");
            }
        }
    }

    @FindBy(xpath = "//input[@name='Confirm' or @name='continue' and @type='button']")
    WebElement confirmButtonOpen;

    @Step("Clicking on the Confirm button")
    public void doConfirmOpen() {
        try {
            Assert.assertTrue((confirmButtonOpen.isDisplayed()), "Clicked  on Confirmed button");
            LOGGER.info("Clicking on Confirm Button");
            WebDriverWait wait = new WebDriverWait(driver, 2000);
            wait.until(ExpectedConditions.elementToBeClickable(confirmButtonOpen));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                confirmButtonOpen.sendKeys("");
                confirmButtonOpen.click();
            } else {
                confirmButtonOpen.click();
            }
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//input[@name='Confirm']")));
        } catch (Exception e) {
            this.takeScreenshot("doConfirmOpen");
            LOGGER.error("Exception While clicking on Confirm Button " + e);
        }
    }

    @FindBy(css = "#skills_details")
    private WebElement pleaseProvideDetailsAboutAnySkills;

    @FindBy(id = "is_training_provided")
    private WebElement trainingIsProvided;

    @Step("Clicking on the isTrainingProvided method")
    public void isTrainingProvoided(String TrainingDetail) {
        try {
            String trainingProvided = FormFieldSettings.getInstance().getSetting("is_training_provided",
                    "USER_VOL_OPP_ADD");
            LOGGER.info("Status for is_training_provided is" + trainingProvided);
            if (trainingProvided.equals("A")) {
                soft_assert.assertTrue(trainingIsProvided.isDisplayed(), "Training Provoided is dispalyed");
                this.checkCheckBox(By.id("is_training_provided"));
            }
        } catch (Exception e) {
            e.printStackTrace();
            this.takeScreenshot("isTrainingProvoided");
            LOGGER.error("Exception" + e);
        }
        soft_assert.assertAll();
    }

    @Step("Clicking on the selectOpenOppTermsCondition method")
    public void selectOpenOppTermsCondition() {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        try {
            List<WebElement> list = driver.findElements(By.cssSelector("div.checkbox input"));
            for (WebElement l : list) {
                if (!l.isSelected()) {
                    wait.until(ExpectedConditions.elementToBeClickable(l));
                    l.click();
                }
            }

        } catch (Exception e) {
            e.printStackTrace();
            this.takeScreenshot("selectOpenOppTermsCondition");
            LOGGER.error("Exception" + e);
        }
    }

    @FindBy(xpath = "//input[@name='apply'][1]")
    WebElement applyNowBtn;

    @Step("Clicking on Apply method")
    public void clickOnApply() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.elementToBeClickable(applyNowBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            applyNowBtn.sendKeys("");
            applyNowBtn.click();
        } else {
            applyNowBtn.click();
        }
        Thread.sleep(500);
    }

    @FindBy(xpath = "//input[@name='apply'][2]")
    WebElement editOppBtn;

    @Step("Clicking on Apply method")
    public void clickOnEditOpp() {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.visibilityOf(editOppBtn));
        wait.until(ExpectedConditions.elementToBeClickable(editOppBtn));
        soft_assert.assertTrue(editOppBtn.isDisplayed());
        editOppBtn.click();
        soft_assert.assertAll();
    }

    @FindBy(css = "div.btn-group.spots-free > [href*='view-teams']")
    WebElement applyNow2Btn;

    @FindBy(xpath = "//a[contains(@href,'/opp/join-team')]")
    WebElement locateJoinTeam;

    @FindBy(css = "input.btn.btn-primary")
    WebElement locateConfirmJoinTeam;

    @Step("Searching and Joining team")
    public void searchAndJoinTeamUser(String oppTitle) throws Exception {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        AddOwnOpportunity searchOpp = new AddOwnOpportunity(driver);
        String settingValue = GlobalSettings.getInstance().getSetting("vol_can_join_team");
        // System.out.println(settingValue);
        if (settingValue.equalsIgnoreCase("Y")) {
            LOGGER.info("The Setting is Y, searching the application and joining the team");
            searchOpp.openSeachOppWithPagination(oppTitle);
            wait.until(ExpectedConditions.elementToBeClickable(applyNow2Btn));
            soft_assert.assertTrue(applyNow2Btn.isDisplayed());
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                applyNow2Btn.sendKeys("");
                applyNow2Btn.click();
            } else {
                applyNow2Btn.click();
            }
            // Join team
            wait.until(ExpectedConditions.visibilityOf(locateJoinTeam));
            wait.until(ExpectedConditions.elementToBeClickable(locateJoinTeam));
            locateJoinTeam.click();
            wait.until(ExpectedConditions.visibilityOf(locateConfirmJoinTeam));
            wait.until(ExpectedConditions.elementToBeClickable(locateConfirmJoinTeam));
            soft_assert.assertTrue(locateConfirmJoinTeam.isDisplayed());
            locateConfirmJoinTeam.click();
            searchOpp.checkForClashPopUp();
        } else {
            LOGGER.info("The Setting is N, can't find the application so can't join the team");
            searchOpp.signOut();
        }
        soft_assert.assertAll();
    }

    @Step("checking FormField setting for start date")
    public void enterStartDts(String date) throws ParseException, InterruptedException {
        String stat = FormFieldSettings.getInstance().getSetting("start_dts", "USER_VOL_OPP_ADD");
        LOGGER.info("Status of start date formField is" + stat);
        if (stat.equals("A")) {
            selectStartDate(date);
        } else if (stat != "A" || stat == null) {
            LOGGER.info("Form Field for start date is not active");
        }
    }

    @Step("checking FormField setting for end date")
    public void enterEndDts(String date) throws ParseException, InterruptedException {
        String stat = FormFieldSettings.getInstance().getSetting("end_dts", "USER_VOL_OPP_ADD");
        LOGGER.info("Status of end date formField is" + stat);
        if (stat.equals("A")) {
            selectEndDates(date);
        } else if (stat != "A" || stat == null) {
            LOGGER.info("Form Field for end date is not active");
        }
    }

    @Step("clicking on Opportunity Link")
    public void clickOnOpp(String Opp) {
        LOGGER.info("Inside Clicking opportunity link");
        driver.findElement(By.xpath("//a[text()='" + Opp + "']")).click();
        LOGGER.info("Completed Clicking on opportunity link");
    }

    /**
     * This method is for Set estimated Hours & Min While user signup For Open
     * type of opportunity. Note: This setting is derivered from Global setting
     * 'is_estimated_hours_hidden'.
     */
    @Step("Enter Estimated Hours Min & Personal Hours Min")
    public void enterOpenEstimatedAndPersonHours(String WorkHours, String WorkMin, String PersonalHours,
            String PersonalMin) {
        try {
            String flag = GlobalSettings.getInstance().getSetting("is_estimated_hours_hidden");
            LOGGER.info("Global Setting is_estimated_hours_hidden is " + flag);
            if (flag.equalsIgnoreCase("N")) {
                setEstimatedWorkLog(WorkHours, WorkMin);
                setEstimatedPersonalLog(PersonalHours, PersonalMin);
                LOGGER.info("Entred Estimated Work Hours :" + WorkHours + ", Estimated Work Minutes " + WorkMin
                        + " & Personal Estimated Hours " + PersonalHours + ",Personal Estimated Minutes "
                        + PersonalMin);
            }
        } catch (Exception e) {
            this.takeScreenshot("enterOpenEstimatedAndPersonHours");
            LOGGER.error("Exception raised in enterOpenEstimatedAndPersonHours() " + e);
        }

    }

    public void openYourOppWithPagination(String opportunityName) throws InterruptedException {
        LOGGER.info("Opportunity Name" + opportunityName);
        boolean flag = textExistsOnPage(opportunityName);
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        if (flag == false && isElementVisible(By.xpath("//*[@id='content']//div[2]//a[@title='Next']"))) {
            do {
                wait.until(ExpectedConditions.elementToBeClickable(nxtbutton));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    nxtbutton.sendKeys("");
                    nxtbutton.click();
                } else {
                    nxtbutton.click();
                }
                flag = textExistsOnPage(opportunityName);
                LOGGER.info(" " + opportunityName + " " + flag);
            } while (flag == false);
            openRecord(opportunityName);
        } else {
            openRecord(opportunityName);
        }
    }

    @FindBy(css = "input#btnSave")
    WebElement adminOppSaveBtn;

    @Step("Click On Save Button")
    private void clickOnSaveBtn() {
        LOGGER.info("Inside Click On Save Button");
        if (isElementExists(By.cssSelector("input#btnSave"))) {
            WebDriverWait wait = new WebDriverWait(driver, 2000);
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("arguments[0].scrollIntoView();", adminOppSaveBtn);
            wait.until(ExpectedConditions.elementToBeClickable(adminOppSaveBtn));
            adminOppSaveBtn.click();
        }
    }

    public void editOpenOpp(String opportunityName, String newDiscription) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.visibilityOf((locateSearch)));
        wait.until(ExpectedConditions.elementToBeClickable(locateSearch));
        locateSearch.click();
        LOGGER.info("Clicked on search box");
        locateSearch.sendKeys(opportunityName);
        LOGGER.info("Typed opp name ");
        wait.until(ExpectedConditions.visibilityOf((locateGo)));
        wait.until(ExpectedConditions.elementToBeClickable(locateGo));
        locateGo.click();
        LOGGER.info("Clicked on Search Go btn");
        WebElement oppTitle = driver.findElement(By.xpath("//a[contains(text(),'" + opportunityName + "')]"));
        wait.until(ExpectedConditions.visibilityOf(oppTitle));
        wait.until(ExpectedConditions.elementToBeClickable(oppTitle));
        oppTitle.click();
        this.describeOpenOpportunity(newDiscription);
        Thread.sleep(2000);
        this.clickOnSaveBtn();
    }

    @FindBy(xpath = "//h2[contains(text(),'About the opportunity')]/../div")
    WebElement descriptionField;

    public void validateEditedOpenOpp(String opportunityName, String newDiscription) {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        SoftAssert soft_assert = new SoftAssert();
        wait.until(ExpectedConditions.visibilityOf((descriptionField)));
        String decription = descriptionField.getText();
        LOGGER.info("Description is: " + descriptionField);
        soft_assert.assertEquals(newDiscription, decription);
        // soft_assert.assertAll();
    }

    /* This Function is used to Enter Apply By Date On Opportunity Edit Page */
    @Step("Enter Apply By Date For Opp Edit Page")
    public void enterApplyByDateForOppEdit(String date) {
        String setting = FormFieldSettings.getInstance().getSetting("apply_by_dts", "USER_VOL_OPP_EDIT");
        LOGGER.info("Form Field Setting for apply by date" + setting);
        LOGGER.info("Apply By date" + date);
        try {
            if (setting.equalsIgnoreCase("A")) {
                this.selectApplyByDate(date);
            } else {
                LOGGER.info("Form Field Setting for apply by date is not active");
            }
        } catch (Exception e) {
            this.takeScreenshot("enterApplyByForOppAdd()");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @Step("Enter Max Applicant No On Opportunity Edit Page")
    public void entermaxApplicntForOppEdit(String applicantNo) {
        String settingName = FormFieldSettings.getInstance().getSetting("max_applicants", "USER_VOL_OPP_EDIT");
        LOGGER.info("Max Applicant Setting is " + settingName);
        if (settingName.equalsIgnoreCase("A")) {
            enterMaxapplicants(applicantNo);
        }
    }

    @FindBy(css = "input.btn.btn-primary[type='button'][value='Edit this opportunity']")
    WebElement clickOnEditBtn;

    @Step("Click On Edit Button")
    public void clickOnEditButton() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnEditBtn));
        clickOnEditBtn.click();
    }

    @FindBy(css = "input#apply_by_dts")
    WebElement applyByDateTxt;

    public void clearApplyByDate() {
        applyByDateTxt.clear();
    }

    @FindBy(css = "input#end_dts")
    WebElement endDate1;

    public void enterEndDate(String date) throws Exception {
        LOGGER.info("Date" + date);
        if (isElementPresent(By.cssSelector("input#end_dts"))) {
            endDate1.clear();
            endDate1.sendKeys(date);
        }
    }

    @FindBy(css = "input#start_dts")
    WebElement startDate;

    public void enterStartDate(String date) throws Exception {
        LOGGER.info("Date" + date);
        if (isElementPresent(By.cssSelector("input#start_dts"))) {
            startDate.clear();
            startDate.sendKeys(date);
        }
    }

    @FindBy(xpath = "//*[contains(@class,'alert-warning ')]")
    WebElement warningmsg;

    @Step("Verify Warning Message is displayed on page or not")
    public void verifyWarningPresentOnPage() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(warningmsg));
        LOGGER.info("Assert Message" + warningmsg.isDisplayed());
        Assert.assertTrue(warningmsg.isDisplayed());
    }

    @FindBy(xpath = "//a[@href='/uservol/application/list-all']")
    WebElement listAllLink;

    @Override
    @Step("Click on your volunteering link")
    public void clickOnYourVol() {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(listAllLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            listAllLink.sendKeys("");
            listAllLink.click();
        } else {
            listAllLink.click();
            driver.navigate().refresh();
        }

    }

    @Step("Click on opportunity contact mail confirmation")
    private void oppContactMailConfirmOpen(String contactMail) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("contact_email", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for contact_email is" + stat);
            if (stat.equals("A")) {
                soft_assert.assertTrue(this.textExistsOnPage(contactMail), "Contact Number is verified");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppContactMailConfirmOpen");
        }
        soft_assert.assertAll();
    }

    @Step("Click on opportunity contact no confirmation")
    private void oppContactNumberConfirmOpen(String ContactNumber) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("contact_tel", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for contact_tel is" + stat);
            if (stat.equals("A")) {
                soft_assert.assertTrue(this.textExistsOnPage(ContactNumber), "Contact Number is verified");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppContactNumberConfirmOpen");
        }
        soft_assert.assertAll();

    }

    @Step("Select Start Time & End Time")
    public void enterStartAndEndTimeOpen(String stime, String etime) throws InterruptedException {
        String startAtFlag = FormFieldSettings.getInstance().getSetting("start_at", "USER_VOL_OPP_ADD");
        LOGGER.info("Form Field setting for start_at" + startAtFlag);
        if (startAtFlag.equals("A")) {
            enterStartEndTime(stime, etime);
        } else if (startAtFlag == "I" || startAtFlag == null) {
            LOGGER.info("Form Field for start_at field is inactive");
        }
    }

    @Step("Clicking on search Opportunity Link")
    public void clickOnSearchOppLink() throws InterruptedException {
        LOGGER.info("Click On Search Opportunity from user side");
        driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/search");
    }

    @Step("Searching opp based on opp title")
    public void searchOppBasedOnOppTitle(String title) {
        LOGGER.info("Opp title is" + title);
        driver.findElement(By.xpath("//a[text()= '" + title + "']")).click();
    }

    @FindBy(xpath = "//div[@class='btn-group spots-free']/input[2]")
    WebElement EditOppBtn;

    @Step("Clicking on Edit opportunity Button")
    public void clickOnEditOppBtn() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.visibilityOf(EditOppBtn));
        Assert.assertTrue(EditOppBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(EditOppBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            EditOppBtn.sendKeys("");
            EditOppBtn.click();
        } else {
            EditOppBtn.click();
        }
    }

    @FindBy(css = "input.btn.btn-success")
    WebElement updateButton;

    @Step("Clicking on Update Button")
    public void clickOnUpdateBtn() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(updateButton));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            updateButton.sendKeys("");
            updateButton.click();
        } else {
            updateButton.click();
        }
    }

    @Step("Verifying opportunity Creation on Confirmation page")
    public void verifyOppOnConfirmationPage(String oppTitle, String charityName, String startTime, String endTime) {
        LOGGER.info("Opportunity title" + oppTitle);
        LOGGER.info("Charity Name" + charityName);
        LOGGER.info("Start time" + startTime);
        LOGGER.info("End time" + endTime);
        String arr[] = { oppTitle, charityName, startTime, endTime };
        verifytextBasedOnList(arr);
    }

    @Step("Verifying string based on getPageSource method")
    private void verifytextBasedOnList(String list[]) {
        SoftAssert softAssert = new SoftAssert();
        boolean verifyFlag = false;
        try {
            for (String param : list) {
                if (driver.getPageSource().contains(param)) {
                    verifyFlag = true;
                    LOGGER.info(verifyFlag);
                    softAssert.assertTrue(verifyFlag, "" + param + "Text is verifyed");
                    softAssert.assertAll();
                    break;
                }
            }
        } catch (Exception e) {
            this.takeScreenshot("verifyOppOnConfirmationPage");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(css = ".//*[@id='apply_vol_app']/div/div[6]/div/div/input[2]")
    WebElement ResIndSecondContinue;

    @Step("Select calendar")
    public void calsharedSelectToday() throws NullPointerException {
        new Actions(driver);
        WebDriverWait wait = new WebDriverWait(driver, 200);
        try {
            WebElement cal = driver.findElement(By.cssSelector("#start_dts"));
            cal.click();
            WebElement today = driver.findElement(By.xpath(
                    "//div[contains(@class, 'datepicker-days')]//table[contains(@class, 'table-condensed')]//tbody/tr/td[contains(@class, 'today')]"));
            wait.until(ExpectedConditions.elementToBeClickable(today));

            JavascriptExecutor executor = (JavascriptExecutor) driver;
            executor.executeScript("arguments[0].click();", today);
        } catch (NullPointerException e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("calsharedSelectToday");
        }

    }

    @FindBy(css = "input[value ='Next']")
    WebElement clickOnNext;

    @Override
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
            this.clickOnEstimatedHrsPopUp();
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("clickNext");
        }
    }

    @FindBy(css = "input[name='Apply']")
    WebElement SubmitSignupbtn;

    @Step("Click on Submit & Signup button")
    public void clickSubmitAndSignUp() throws InterruptedException {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.visibilityOf(SubmitSignupbtn));
        soft_assert.assertTrue(SubmitSignupbtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(SubmitSignupbtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            SubmitSignupbtn.sendKeys("");
            SubmitSignupbtn.click();
        } else {
            SubmitSignupbtn.click();
        }
        soft_assert.assertAll();
    }

    @FindBy(css = "input[id=end_dts][type=text]")
    WebElement endDate;

    @Step("Click on Open End date method")
    public void selectOpenEndDate(String date) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        try {
            String stat = FormFieldSettings.getInstance().getSetting("is_end_date", "USER_VOL_OPP_ADD");
            LOGGER.info("Date is" + date);
            LOGGER.info("status for is End date is" + stat);
            if (stat.equals("A")) {
                this.checkCheckBox(By.id("end_date_check"));
                wait.until(ExpectedConditions.elementToBeClickable(endDate));
                soft_assert.assertTrue(endDate.isEnabled(), "End date of Opportunity dispalyed");
                endDate.click();
                selectCalDate(date);
                soft_assert.assertAll();
            } else {
                LOGGER.info("Form filed for is_end date is not active");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("clickContinue");
        }
    }

    @Step("Click on Open Contact Details")
    public void addOpenOppContactDetails(String contactName, String contactTel, String contactEmail) {
        this.enterContactName(contactName);
        this.enterContactPhone(contactTel);
        this.enterContactEmail(contactEmail);

    }

    @Step("Click on Open Admin Note")
    public void addOpenAdminNote(String openNote) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("admin_note", "USER_VOL_OPP_ADD");
            LOGGER.info("status for openNotel formField is" + stat);
            if (stat.equals("A")) {
                this.enterAdminNote(openNote);
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("contact_telephone is not active");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("addOpenAdminNote");
        }

    }

    @Step("Click on check AddOwnTag")
    public void checkAddOwnTag(String tag) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("categories", "USER_VOL_OPP_ADD");
            LOGGER.info("status for categories formFields are" + stat);
            if (stat.equals("A")) {
                this.checkTag(tag);
            } else if (stat.equals("I") || stat == null) {
                LOGGER.info("categories is not active");
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("categories");
        }
    }

    @Step("Click on Describe opportunity")
    public void describeOpenOpportunity(String desc) {
        try {
            String descFlag = FormFieldSettings.getInstance().getSetting("description", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for description is" + descFlag);
            if (descFlag.equals("A")) {
                this.describeOpportunity(desc);
            } else if (descFlag.equals("I") || descFlag == null) {
                LOGGER.info("Description is not active");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("describeOpenOpportunity");
        }
    }

    /*
     * This Method is check if Max team size text box is enabled or not & then
     * entered the value if enabled.
     */
    @Step("Click on enter team size")
    public void enterTeamSize(String teamNumber) {
        try {
            String teamMemberFlag = FormFieldSettings.getInstance().getSetting("max_team_size", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for max_team_size is" + teamMemberFlag);
            if (teamMemberFlag.equals("A")) {
                WebElement teamSize = driver.findElement(By.xpath(".//*[@id='max_team_size']"));
                Assert.assertTrue(teamSize.isDisplayed(), "Max Team Size textbox textbox is dispalyed");
                teamSize.sendKeys(teamNumber);
            } else if (teamMemberFlag.equals("I") || teamMemberFlag == null) {
                Assert.assertFalse(driver.findElement(By.xpath(".//*[@id='max_team_size']")).isDisplayed(),
                        "Max Team Size textbox is dispalyed");
                LOGGER.info("Form Filed Setting for physical_requirements is not active");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("describeOpenOpportunity");
        }
    }

    @Step("Click on Confirmation of open opportunity")
    public void confirmCreationOpenOpp(String title, String charity, String StartDate, String EndDate,
            String StartandEndTime, String Contact, String ContactNumber, String ContactMail) {
        oppTitleConfirmopen(title);
        oppChairtyConfirmopen(charity);
        oppContactConfirmOpen(Contact);
        oppContactNumberConfirmOpen(ContactNumber);
        oppContactMailConfirmOpen(ContactMail);
    }

    @Step("Click on opportunity contact name confirmation")
    private void oppContactConfirmOpen(String Contact) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("contact_name", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for contact_name is" + stat);
            if (stat.equals("A")) {
                soft_assert.assertTrue(this.textExistsOnPage(Contact), "Contact is verified");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppContactConfirmOpen");
        }
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//*[@id='opp_title']/../..")
    WebElement startEndTime;

    @Step("Verify opportunity start And end time confirmation")
    private void oppStartAndEndTimeConfirmOpen(String StartandEndTime) {
        try {
            String cname = FormFieldSettings.getInstance().getSetting("start_at", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for start_at is" + cname);
            if (cname.equals("A")) {
                soft_assert.assertTrue(this.textExistsOnPage(StartandEndTime), "Start & End Time is verified");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppStartAndEndTimeConfirmOpen");
        }
        soft_assert.assertAll();
    }

    @Step("Click on opportunity end date confirmation")
    private void oppEndDateConfirmOpen(String EndDate) {
        try {
            String stat = FormFieldSettings.getInstance().getSetting("is_end_date", "USER_VOL_OPP_ADD");
            LOGGER.info("Status for is_end_date is" + stat);
            if (stat.equals("A")) {
                soft_assert.assertTrue(this.textExistsOnPage(EndDate), "End Date is verified");
            }
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppEndDateConfirmOpen");
        }
        soft_assert.assertAll();
    }

    @Step("Verify start date confirmation")
    private void oppStartDateConfirmOpen(String StartDate) {
        try {
            String startdate = driver
                    .findElement(By.cssSelector("#form > div > div > div > div.col-md-6 > div:nth-child(3)")).getText()
                    .trim();
            String strdate = startdate.replace("When: Start date: ", "");
            LOGGER.info("Start date is" + strdate);
            soft_assert.assertTrue(strdate.equals(StartDate), "Start Date is verified");
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppStartDateConfirmOpen");
        }
        soft_assert.assertAll();
    }

    @Step("Click on opportunity charity confirmation")
    private void oppChairtyConfirmopen(String charity) {
        try {
            LOGGER.info("Charity Name is" + charity);
            soft_assert.assertTrue(this.textExistsOnPage(charity), "Charity is verified");
        } catch (Exception e) {
            e.printStackTrace();
            LOGGER.error("Exception is" + e);
            this.takeScreenshot("oppChairtyConfirmopen");
        }
        soft_assert.assertAll();
    }

    @FindBy(css = "input#work_hours")

    WebElement estimatedWorkHourstxt;
    @FindBy(css = "input#workMin")
    WebElement estimatedWorkMinutestxt;

    public void setEstimatedWorkLog(String WrkHrs, String WrkMin) {
        try {
            if (isElementExists(By.cssSelector("input#work_hours"))) {
                estimatedWorkHourstxt.clear();
                estimatedWorkHourstxt.sendKeys(WrkHrs);
            }
            if (isElementExists(By.cssSelector("input#workMin"))) {
                estimatedWorkMinutestxt.clear();
                estimatedWorkMinutestxt.sendKeys(WrkMin);
            }
        } catch (Exception e) {
            LOGGER.error("In setEstimatedWorkLog(), Exception raised " + e);
        }
    }

    @FindBy(css = "input#personal_hours")
    WebElement estimatedPersonalHourstxt;

    @FindBy(css = "input#personalMin")
    WebElement estimatedPersonalMinutestxt;

    public void setEstimatedPersonalLog(String WrkHrs, String WrkMin) {
        try {
            if (isElementExists(By.cssSelector("#personal_hours"))) {
                estimatedPersonalHourstxt.clear();
                estimatedPersonalHourstxt.sendKeys(WrkHrs);
            }
            if (isElementExists(By.cssSelector("#personalMin"))) {
                estimatedPersonalMinutestxt.clear();
                estimatedPersonalMinutestxt.sendKeys(WrkMin);
            }
            LOGGER.info("In setEstimatedPersonalLog(), Entering Personal work Log");
        } catch (Exception e) {
            LOGGER.error("In setEstimatedPersonalLog(), Exception raised " + e);
        }
    }

    public void verifySignupWithCorrectUser(String UserName) {
        Boolean flag = false;
        try {
            List<WebElement> all_spans = driver.findElements(By.cssSelector("[class*='static-form voffset1'] > span"));
            for (WebElement e : all_spans) {
                if (all_spans.size() > 0) {
                    if ((e.getText()).toLowerCase().contains((UserName).toLowerCase())) {
                        LOGGER.info("Break & get this text :" + e.getText());
                        flag = true;
                        break;
                    }
                    LOGGER.info("Break & get this text :" + e.getText());
                }
            }
            Assert.assertTrue(flag, "Verified Signup with Correct user");
        } catch (Exception e) {
            LOGGER.error("Exception while verifying Signup User " + e);
        }
    }

    @FindBy(xpath = "//div[1]/*/*/a[@title='Next']")
    WebElement nextbutton;
    @FindBy(css = "input#searchOpp")
    WebElement searchTxt;
    @FindBy(css = "input[name='Go']")
    WebElement clickOnGotoBtn;

    @Override
    @Step("Searching opportunity with pagination support")
    public void openSeachOppWithPagination(String opportunityName) {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 2000);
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
        if (flag == false && isElementExists(By.xpath("//div[1]/*/*/a[@title='Next']"))) {
            do {
                soft_assert.assertTrue(nextbutton.isDisplayed());
                wait.until(ExpectedConditions.elementToBeClickable(nextbutton));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    nextbutton.sendKeys("");
                    nextbutton.click();
                } else {
                    nextbutton.click();
                }
                flag = textExistsOnPage(opportunityName);
            } while (flag == false);
            openRecord(opportunityName);
        } else {
            LOGGER.info("Opportunity on same page");
            openRecord(opportunityName);
            LOGGER.info("Found");
        }
    }

    @Step("Clicking opportunity")
    public boolean openRecord(String opportunityName) {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info(opportunityName);
        if (driver.findElements(By.linkText(opportunityName)).size() > 0) {
            LOGGER.info("Opening record");
            WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
            wait.until(ExpectedConditions.elementToBeClickable(record));
            soft_assert.assertTrue(record.isDisplayed());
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
            if (isElementExists(By.xpath("//*[contains(text(),'" + opportunityName + "')]"))) {
                WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
                wait.until(ExpectedConditions.elementToBeClickable(record));
                if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                    record.sendKeys("");
                    record.click();
                } else {
                    record.click();
                }
            }
            return true;
        }
    }

    @FindBy(xpath = "//*[@id='content']//div[2]//a[@title='Next']")
    WebElement nxtbutton;

    @FindBy(xpath = ".//input[@name='deregister']")
    WebElement withdrawBtn;

    public void clickOnWithdraw() {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(withdrawBtn));
        wait.until(ExpectedConditions.visibilityOf(withdrawBtn));
        soft_assert.assertTrue(withdrawBtn.isDisplayed());
        withdrawBtn.click();
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//button[contains(@class,'colleagueEditItem')]")
    WebElement saveECI;

    @Step("Update ECI of LoggedIn User")
    public void updateECIOfLoggedInUser(String ECIName, String ECICNumber, String ECIDesignation) {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        try {
            String flag = GlobalSettings.getInstance().getSetting("vol_emergency_contact_support_enabled");
            LOGGER.info("Global Setting vol_emergency_contact_support_enabled is " + flag);
            if (flag.equalsIgnoreCase("Y")) {
                if (driver.findElements(By.xpath("//*[@id='disp_eci_1']")).size() != 0) {
                    driver.findElement(By.xpath("//*[@id='editButton1']")).click();
                    LOGGER.info("Clicking on Edit ECI Button ");
                    Thread.sleep(500);
                    this.enterMarchandise("M", "S");
                    this.enterECIDetail(ECIName, ECICNumber, ECIDesignation);
                    LOGGER.info("Save ECI detail");
                    Thread.sleep(500);
                    saveECI.sendKeys("");
                    saveECI.click();
                    wait.until(ExpectedConditions.invisibilityOf(saveECI));
                } else if (driver.findElements(By.xpath("//*[@id='editButton1']")).size() != 0) {
                    if (driver.findElements(By.xpath("//*[@id='emergencycontactrow']")).size() != 0) {
                        this.enterECIDetail(ECIName, ECICNumber, ECIDesignation);
                        LOGGER.info("Save ECI detail");
                        Thread.sleep(500);
                        saveECI.sendKeys("");
                        saveECI.click();
                        wait.until(ExpectedConditions.invisibilityOf(saveECI));
                    }
                }
            }
            if (flag.equalsIgnoreCase("N") || flag == null) {
                if (driver.findElements(By.xpath("//*[@id='merchandiseRow']")).size() != 0) {
                    driver.findElement(By.xpath("//*[@id='editButton1']")).click();
                    Thread.sleep(500);
                    LOGGER.info("Save Marchandise");
                    this.enterMarchandise("M", "S");
                    saveECI.click();
                    wait.until(ExpectedConditions.invisibilityOf(saveECI));
                }
            }
        } catch (Exception e) {
            this.takeScreenshot("updateECIOfLoggedInUser(");
            LOGGER.error("Exception in method updateECIOfLoggedInUser() " + e);
        }
    }

    @FindBy(xpath = "//*[@name='file']")
    WebElement uploadDoc;

    @FindBy(xpath = "//*[@id=starts-with(text(),'noty_']/div/span")
    WebElement message;

    @Step("Upload Document")
    public void uploadDoc(String path_of_doc) {
        SoftAssert soft_assert = new SoftAssert();
        try {
            String stat = FormFieldSettings.getInstance().getSetting("opp_documents", "USER_VOL_OPP_ADD");
            LOGGER.info("Document upload formfield is " + stat);
            if (stat.equalsIgnoreCase("A")) {
                Boolean flag = false;
                LOGGER.info("Document to upload is " + path_of_doc);
                uploadDoc.sendKeys(path_of_doc);
                flag = path_of_doc.toLowerCase()
                        .contains(driver.findElement(By.xpath("//*[starts-with(@id, 'documetLabel')]")).getText());
                LOGGER.info("Document uploaded is" + flag);
                soft_assert.assertTrue(flag, "File Uploaded Succesfully");
            }
            soft_assert.assertAll();
        } catch (Exception e) {
            this.takeScreenshot("uploadDoc");
            LOGGER.error("Document uploaded is fail due to :" + e);
        }
    }

    @FindBy(xpath = "//*[@class='form-submit']/*[contains(@class, 'btn-primary')]")
    WebElement acceptInviteAndJoinTeamBtn;

    @Step("Click on acceptInviteAndJoinTeam Button")
    public void acceptInviteAndJoinTeam() {
        try {
            acceptInviteAndJoinTeamBtn.click();
            LOGGER.info("In acceptInviteAndJoinTeam()");
            this.clickOnTermsAndCondition();
            LOGGER.info("In acceptInviteAndJoinTeam(), Open invitation form");
            this.enterECIDetail("Test Name", "937484748", "Self");
            acceptInviteAndJoinTeamBtn.click();
            this.checkForClashPopUp();
        } catch (Exception e) {
            this.takeScreenshot("acceptInviteAndJoinTeam");
            LOGGER.error("Exception in acceptInviteAndJoinTeam()" + e);
        }
    }

    @FindBy(css = "input.btn.btn-danger")
    WebElement withdrawFromThisTeamBtn;

    @FindBy(xpath = "//*[@id='errMsg']/span")
    WebElement withdrawnMsg;

    public void withdrawnFromThisTeam() {
        LOGGER.info("In withdrawnFromThisTeam()");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(withdrawFromThisTeamBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            withdrawFromThisTeamBtn.sendKeys("");
            withdrawFromThisTeamBtn.click();
        } else {
            withdrawFromThisTeamBtn.click();
        }
        boolean flag = false;
        wait.until(ExpectedConditions.visibilityOf(withdrawnMsg));
        flag = withdrawnMsg.getText().contains("You have been withdrawn from this team");
        LOGGER.info("Message after windrawn team member is " + flag);
        Assert.assertTrue(flag, "Team Member Succesfully Withdrawn From Team");
    }

    @Step("Clicking on cocaption link")
    private void makeCocaption(String teamMember) {
        LOGGER.info("Inside make cocaption method");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        WebElement cocaptionLink = driver.findElement(By.xpath(
                "//table[@id='teamTable']//td//*[contains(text(),'" + teamMember + "')]/following-sibling::span[2]/a"));
        wait.until(ExpectedConditions.elementToBeClickable(cocaptionLink));
        LOGGER.info("team member" + teamMember);
        LOGGER.info("link is displayed" + cocaptionLink.isDisplayed());
        Assert.assertTrue(cocaptionLink.isDisplayed());
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            cocaptionLink.sendKeys("");
            cocaptionLink.click();
        } else {
            cocaptionLink.click();
        }
    }

    private boolean checkCocaption(String teamMember) {
        if (isElementExists(By.xpath("//span[contains(text(),'" + teamMember + "')]/following-sibling::span[2]/a "))) {
            return true;
        }
        return false;
    }

    private void removeCoCaption(String teamMember) {
        driver.findElement(By.xpath("//span[contains(text(),'" + teamMember + "')]/following-sibling::span[3]/a"))
                .click();
    }

    @Step("making team member as cocaption")
    public void enableCoCaption(String teamMember) {
        LOGGER.info(teamMember);
        try {
            String cocaptionSetting = GlobalSettings.getInstance().getSetting("vol_team_cocaptain_enabled");
            LOGGER.info("Global Setting for cocaption is " + cocaptionSetting);
            if (cocaptionSetting.equalsIgnoreCase("Y")) {
                System.out.println(teamMember);
                this.makeCocaption(teamMember);
            }
            if (this.checkCocaption(teamMember)) {
                removeCoCaption(teamMember);
                this.makeCocaption(teamMember);
            } else {
                LOGGER.info("Global Setting for cocaption is not active " + cocaptionSetting);
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("enableCoCaption");
        }
    }

    @FindBy(xpath = "//*[@id='textSearch']/div/input")
    WebElement locateSearch;
    @FindBy(xpath = "//*[@id='Go1']")
    WebElement locateGo;

    @FindBy(xpath = "//input[@id='min_team_size']")
    WebElement minTeamSize;
    @FindBy(xpath = "//input[@id='max_team_size']")
    WebElement maxTeamSize;

    @Step("Entering min and max team size")
    public void enterMinAndMaxTeamSize(String min, String max) {
        LOGGER.info("min team size" + min);
        LOGGER.info("max team size" + max);
        minTeamSize.clear();
        minTeamSize.sendKeys(min);
        maxTeamSize.clear();
        maxTeamSize.sendKeys(max);
    }

    @FindBy(xpath = "//input[@id='max_team_count']")
    WebElement maxTeamCount;

    @Step("Entering max team count in text field based on global setting")
    public void enterTeamLimit(String teamLimit) throws IOException {
        String empTeamLimitSetting = GlobalSettings.getInstance().getSetting("vol_emp_team_limit");
        LOGGER.info(empTeamLimitSetting);
        LOGGER.info(teamLimit);
        if (isElementExists(By.xpath("//input[@id='max_team_count']"))) {
            if (empTeamLimitSetting.equalsIgnoreCase("0")) {
                maxTeamCount.clear();
                maxTeamCount.sendKeys(teamLimit);
            }
        } else {
            LOGGER.info("max team count field is not visible");
        }
    }

    @FindBy(css = "#continue-button")
    WebElement contiuneOnClashPopup;
    @FindBy(xpath = "//h1[contains(text(),'Join')]/../div[1]//div[contains(@class,'join-team')]//a")
    WebElement joinTeamButtn;

    @Step("Searching and Joining team")
    public void joinTeam() throws Exception {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 50);
        String settingValue = GlobalSettings.getInstance().getSetting("vol_can_join_team");
        if (settingValue.equalsIgnoreCase("Y")) {
            wait.until(ExpectedConditions.visibilityOf(joinTeamButtn));
            wait.until(ExpectedConditions.elementToBeClickable(joinTeamButtn));
            soft_assert.assertTrue(joinTeamButtn.isDisplayed());
            joinTeamButtn.click();
            this.checkForClashPopUp();
        } else {
            LOGGER.info("The Setting is N, can't find the application so can't join the team");
        }
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//div[contains(@class,'create-own-team')]//a")
    WebElement createOwnTeamBtn;

    @Step("Creating own team by team leader")
    public void createOwnTeam() throws Exception {
        SoftAssert soft_assert = new SoftAssert();
        WebDriverWait wait = new WebDriverWait(driver, 50);
        String settingValue = GlobalSettings.getInstance().getSetting("vol_can_join_team");
        if (settingValue.equalsIgnoreCase("Y")) {
            wait.until(ExpectedConditions.visibilityOf(createOwnTeamBtn));
            wait.until(ExpectedConditions.elementToBeClickable(createOwnTeamBtn));
            soft_assert.assertTrue(createOwnTeamBtn.isDisplayed());
            createOwnTeamBtn.click();
            this.checkForClashPopUp();
        } else {
            LOGGER.info("The Setting is N, can't find the application so can't join the team");
        }
        soft_assert.assertAll();
    }

    @Step("Validate Opp Title Field")
    public void validateOppTitle(String title) {
        LOGGER.info(title);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='title']"));
        LOGGER.info("error message of title" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(title), true);
        soft_assert.assertAll();
    }

    @Step("Validate Charity Name Field")
    public void validateCharityName(String charityName) {
        LOGGER.info(charityName);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//input[@id='charity_name']"));
        LOGGER.info("error message of charity name" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(charityName), true);
        soft_assert.assertAll();
    }

    @Step("Validate Start Date Field")
    public void validateStartDate(String startDate) {
        LOGGER.info(startDate);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("start_dts", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='start_dts']"));
            LOGGER.info("error message of start date" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(startDate), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Start And End Time Field")
    public void validateStartAndEndTime(String startEndTime) {
        LOGGER.info(startEndTime);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("start_at", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='end_time']"));
            LOGGER.info("error message of start and end time" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(startEndTime), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Description Field")
    public void validateDescription(String desc) {
        LOGGER.info(desc);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("description", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//textarea[@id='description']"));
            LOGGER.info("error message of description" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(desc), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Contact Details Field")
    public void validateContactDetails(String contactName, String ContactPhone, String contactEmail) {
        this.validateContactName(contactName);
        this.validateContactPhone(ContactPhone);
        this.validateContactEmail(contactEmail);
    }

    @Step("Validate Contact Name Field")
    private void validateContactName(String contactName) {
        LOGGER.info(contactName);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("contact_name", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='contact_name']"));
            LOGGER.info("error message of contact name" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(contactName), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Contact Phone Field")
    private void validateContactPhone(String contactPhone) {
        LOGGER.info(contactPhone);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("contact_tel", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='contact_tel']"));
            LOGGER.info("error message of contact phone" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(contactPhone), true);
            soft_assert.assertAll();
        }
    }

    @Step("Validate Contact Email Field")
    public void validateContactEmail(String contactEmail) {
        LOGGER.info(contactEmail);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("contact_email", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='contact_email']"));
            LOGGER.info("error message of email" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(contactEmail), true);
            soft_assert.assertAll();
        }
    }

    public void validateMaxTeamSizeField(String teamSize) {
        LOGGER.info(teamSize);
        SoftAssert soft_assert = new SoftAssert();
        if (isFieldMandatory("max_team_size", "USER_VOL_OPP_ADD")) {
            String error = this.getFieldErrorMessage(By.xpath("//input[@id='max_team_size']"));
            LOGGER.info("error message of Team Size" + error);
            soft_assert.assertEquals(error.equalsIgnoreCase(teamSize), true);
            soft_assert.assertAll();
        }
    }

    public void validateTermsAndCon(String msg) {
        LOGGER.info(msg);
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//h2"));
        LOGGER.info("error message of terms And Con" + error);
        soft_assert.assertEquals(error.equalsIgnoreCase(msg), true);
        soft_assert.assertAll();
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

    @FindBy(xpath = "//button[@id='inviteButton']")
    WebElement inviteButton;

    @FindBy(css = ".btn.btn-success.colleagueItem")
    WebElement addColleagueToTeam;

    @FindBy(css = "button.btn.btn-default")
    WebElement closeTeamMemberPopup;

    @Step("Add Team Member teamMember")
    public void clickOnAddTeamMember(String teamMember, String Emergency_Contact_Name_text,
            String Emergency_Contact_Number_text, String Emergency_Contact_Relationship_text)
            throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
        addTeamButton.click();
        Thread.sleep(1000);
        colleageTxt.sendKeys(teamMember);
        driver.findElement(By.partialLinkText(teamMember)).click();
        wait.until(ExpectedConditions.elementToBeClickable(inviteButton));
        inviteButton.click();
        wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
        closeTeamMemberPopup.click();
        try {
            String volEmergencyContactSetting = GlobalSettings.getInstance()
                    .getSetting("vol_emergency_contact_support_enabled");
            if (volEmergencyContactSetting.equalsIgnoreCase("Y")) {
                this.enterECIDetail(Emergency_Contact_Name_text, Emergency_Contact_Number_text,
                        Emergency_Contact_Relationship_text);
            }
        } catch (Exception e) {
            LOGGER.info("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnAddTeamMember");
        }
    }

    /*
     * This function is for selecting a program rule
     */
    @Step("Change the program rule employee side")
    public void employeeSelectProgRule(String ruleName) {
        LOGGER.info("Inside selecting prog rule emp-side");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 5);
            List<WebElement> progRuleList = driver
                    .findElements(By.xpath("//div[@class='progLabel radio']/label[@class='radio-inline']"));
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
        } catch (Exception e) {
            LOGGER.error(e);
            this.takeScreenshot("employeeSelectProgRule");
        }
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//div[@class='progDesc alert alert-info' and @style='display:block']")
    WebElement progRuleDescription;

    /*
     * This function is to verify if the changed prog is correct
     */
    @Step("Change the program rule employee side")
    public void verifyChangedProgRule(String ruleDescription) {
        LOGGER.info("Inside verifying the changed prog rule emp-side");
        try {
            Thread.sleep(5000);
            WebDriverWait wait = new WebDriverWait(driver, 5);
            LOGGER.info("Description of prog rule: " + progRuleDescription.getText());
            wait.until(ExpectedConditions.visibilityOf(progRuleDescription));
            soft_assert.assertEquals(progRuleDescription.getText(), ruleDescription);
        } catch (Exception e) {
            LOGGER.error(e);
            this.takeScreenshot("verifyChangedProgRule");
        }
        soft_assert.assertAll();
    }

    @Step("Delete Program Rule")
    public void deleteProgramRule(String programRule) {
        LOGGER.info("Program Rule" + programRule);
    }

    @FindBy(xpath = "//td[@class='bottom-line middle']//h3/a[1]")
    WebElement openOpp;

    public void openYourOpp() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        wait.until(ExpectedConditions.elementToBeClickable(openOpp));
        openOpp.click();
    }

    /**
     * This method is for clicking on Apply For Match button on Thank you page
     * for open Team
     */

    @FindBy(xpath = "//*/div[contains(@class,'form-submit')]/a[2]")

    WebElement applyMFBtn;

    @Override
    @Step("Click on Apply for Match Button")
    public void clickApplyForMatch() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(applyMFBtn));
        Assert.assertEquals(applyMFBtn.isDisplayed(), true, "Display Apply For Match Button on Vol Thank you page");
        applyMFBtn.click();
    }

    @FindBy(xpath = "//div[@class='panel panel-default']")
    WebElement teamMembersSection;

    @FindBy(xpath = "//div[@id = 'colleagueStatus_2']//button[@class='btn btn-warning curStatus']")
    WebElement teamMemberStatus;

    @FindBy(xpath = "//div[@id = 'colleagueStatus_2']//button[@class='btn btn-warning dropdown-toggle']")
    WebElement teamMemberDropdown;

    @FindBy(xpath = "//button[@class='btn btn-warning dropdown-toggle']/../ul[@class='dropdown-menu nextActions']//a")
    WebElement approveOption;

    @FindBy(xpath = "//div[@class='form-submit']//input[@type='button' and @name='btnSave']")
    WebElement teamMemberSave;

    /*
     * This function is for approving the invited team member
     */
    @Step("Approve the invited team member")
    public void approveInvitedMember() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        try {
            wait.until(ExpectedConditions.visibilityOf(teamMembersSection));
            LOGGER.info("Team member section visible");
            Thread.sleep(3000);
            LOGGER.info("Team member status is: " + teamMemberStatus.getText());
            wait.until(ExpectedConditions.visibilityOf(teamMemberStatus));
            if (teamMemberStatus.getText().equalsIgnoreCase("Invited") && teamMemberDropdown.isDisplayed()) {
                LOGGER.info("Team member dropdown is displayed");
                Thread.sleep(3000);
                wait.until(ExpectedConditions.elementToBeClickable(teamMemberDropdown));
                teamMemberDropdown.click();
                LOGGER.info("Clicked on dropdown");
                Thread.sleep(3000);
                wait.until(ExpectedConditions.elementToBeClickable(approveOption));
                approveOption.click();
                LOGGER.info("Clicked on approved option");
                soft_assert.assertEquals(teamMemberStatus.getText(), "Approved");
                Thread.sleep(3000);
                wait.until(ExpectedConditions.elementToBeClickable(teamMemberSave));
                teamMemberSave.click();
                LOGGER.info("Saved the application");
            } else {
                LOGGER.info("Team member status is not invited or the dropdown is not visible");
            }
        } catch (Exception e) {
            takeScreenshot("approveInvitedMember");
            LOGGER.error("approveInvitedMember : " + e.getMessage());
        }
    }

    @FindBy(xpath = "//div[@class = 'col-md-12']/h2")
    WebElement teamMemberListSection;

    @FindBy(xpath = "//div[@class='col-md-12']//div[@class = 'item user'][2]")
    WebElement sameUser;

    @FindBy(xpath = "//div[@class='col-md-12']//div[@class = 'item user'][1]")
    WebElement teamLead;

    /*
     * This function is to verify the team member list
     */
    @Step("Verify the team member list")
    public void verifyTeamMemberList(String isAnonymous) throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(teamMemberListSection));
        Thread.sleep(3000);
        try {
            if (teamMemberListSection.isDisplayed()) {
                LOGGER.info("The team member list is displayed");
                if (isAnonymous.equalsIgnoreCase("n")) {
                    LOGGER.info("In not anonymous case");
                    wait.until(ExpectedConditions.visibilityOf(sameUser));
                    Thread.sleep(3000);
                    LOGGER.info("Text for the same logged in user: " + sameUser.getText());
                    soft_assert.assertEquals(sameUser.getText(), "YOU");
                } else {
                    LOGGER.info("In anonymous case");
                    wait.until(ExpectedConditions.visibilityOf(teamLead));
                    Thread.sleep(3000);
                    LOGGER.info("Text for the team lead: " + teamLead.getText());
                    soft_assert.assertEquals(teamLead.getText(), "Anonymous");
                }
            } else {
                LOGGER.info("The team member list is not displayed");
                soft_assert.fail("The team member list is not displayed");
            }
        } catch (Exception e) {
            takeScreenshot("verifyTeamMemberList");
            soft_assert.fail("Exception occured");
            LOGGER.error("verifyTeamMemberList : " + e.getMessage());
        }
    }

    /* This Function is used to Enter Apply By Date On Opportunity Add Page */
    @Step("Enter Apply By Date For Opp Add Page")
    public void enterApplyByForOppAdd(String date) {
        String setting = FormFieldSettings.getInstance().getSetting("apply_by_dts", "USER_VOL_OPP_ADD");
        LOGGER.info("Form Field Setting for apply by date" + setting);
        LOGGER.info("Apply By date" + date);
        try {
            if (setting.equalsIgnoreCase("A")) {
                this.selectApplyByDate(date);
            } else {
                LOGGER.info("Form Field Setting for apply by date is not active");
            }
        } catch (Exception e) {
            this.takeScreenshot("enterApplyByForOppAdd()");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(css = "input#max_applicants")
    WebElement maxApplicant;

    @Override
    @Step("Enter Max Applicant No")
    public void enterMaxapplicants(String applicantNo) {
        LOGGER.info("Max Applicant No" + applicantNo);
        maxApplicant.sendKeys(applicantNo);
    }

    @Step("Enter Max Applicant No On Opportunity Add Page")
    public void entermaxApplicntForOppAdd(String applicantNo) {
        String settingName = FormFieldSettings.getInstance().getSetting("max_applicants", "USER_VOL_OPP_ADD");
        LOGGER.info("Max Applicant Setting is " + settingName);
        if (settingName.equalsIgnoreCase("A")) {
            enterMaxapplicants(applicantNo);
        }
    }

    @FindBy(css = "input#estimated_hours")
    WebElement estimatedWorkHour;

    @FindBy(css = "input#estimatedMin")
    WebElement estimatedWorkMin;

    @Step("entering estimate hours and personal eestimate hours")
    public void estimatedHour(String estHours, String estMins) throws InterruptedException {
        LOGGER.info("Inside estimatedHour");
        if (isElementExists(By.cssSelector("input#estimated_hours"))) {
            estimatedWorkHour.sendKeys(estHours);
        }
        if (isElementExists(By.cssSelector("input#estimatedMin"))) {
            estimatedWorkMin.sendKeys(estMins);
        }
    }

    @Step("Select Start Time & End Time")
    public void enterVolStartEndTime(String stime, String etime) {
        LOGGER.info("Inside enterVolStartEndTime ");
        try {
            this.enterStartEndTime(stime, etime);
        } catch (InterruptedException e) {
            LOGGER.error("Exceptions is" + e.getMessage());
        }

    }

    @Step("Enter Line Manager Email Address")
    public void enterLineManagerDetails(String email) {
        String setting = FormFieldSettings.getInstance().getSetting("line_manager_email", "USER_VOL_APP_APPLY");
        String setting1 = FormFieldSettings.getInstance().getSetting("line_manager_email", "USER_VOL_APP_MANAGE");
        LOGGER.info("setting" + setting);
        LOGGER.info("Email Id" + email);
        if (setting.equalsIgnoreCase("A") || setting1.equalsIgnoreCase("A")) {
            this.updateLineManagerEmail(email);
        }
    }

    @FindBy(css = "div[style='line-height:30px']")
    WebElement warningMsg;

    @Step("Verify Warning Message")
    public void verifyWarningMsg(String msg) {
        WebDriverWait wait = new WebDriverWait(driver, 2000);
        wait.until(ExpectedConditions.visibilityOf(warningMsg));
        String warning = warningMsg.getText();
        LOGGER.info("Warning Message" + warning);
        LOGGER.info("Message" + msg);
        Assert.assertTrue(warning.equalsIgnoreCase(msg));
    }

    @FindBy(css = "input#end_date_check")
    WebElement checkEndDate;

    public void checkEndDateCheckBox() throws Exception {
        if (isElementPresent(By.cssSelector("input#end_date_check"))) {
            if (!checkEndDate.isSelected()) {
                checkEndDate.click();
            }
        }
    }

    @FindBy(css = "input#can_choose_when")
    WebElement canChoosechkBox;

    public void checkCanChooseCheckBox() throws Exception {
        if (isElementPresent(By.cssSelector("input#can_choose_when"))) {
            if (!canChoosechkBox.isSelected()) {
                canChoosechkBox.click();
            }
        }
    }

    @FindBy(css = "input#search")
    WebElement searchtext;

    public void enterSearchTxt(String applicationName) {
        LOGGER.info("Application Name" + applicationName);
        searchtext.sendKeys(applicationName);
    }

    @Step("Click On Go To Button")
    public void clickOnGotoBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnGotoBtn));
        clickOnGotoBtn.click();
    }

    @FindBy(xpath = "//*[contains(@href,'/uservol/opp/edit')]")
    WebElement editLink;

    @Step("Click On Edit Link")
    public void clickOnEditLink() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(editLink));
        editLink.click();
    }

    @FindBy(css = "input#max_team_size")
    WebElement maxTeamsize;

    @Step("Enter Maximum Team Size")
    public void enterMaxTeamSize(String teamSize) throws Exception {
        if (isElementPresent(By.cssSelector("input#max_team_size"))) {
            LOGGER.info("Maximum Team Size" + teamSize);
            maxTeamsize.sendKeys(teamSize);
        }
    }

    @FindBy(xpath = "//*[contains(@class,'btn-primary active')]")
    WebElement waitlistBtn;

    @Step("Check Join WaitList Button")
    public void checkJoinwaitListBtn() {
        String setting = GlobalSettings.getInstance().getSetting("waitlist_type");
        LOGGER.info("Setting" + setting);
        if (setting.equalsIgnoreCase("basic")) {
            LOGGER.info(waitlistBtn.isDisplayed());
            Assert.assertTrue(waitlistBtn.isDisplayed());
        }
    }

    @FindBy(xpath = "//a[contains(@href,'/uservol/application/manage/volapp_id')]")
    WebElement refNo;

    public String getApplicationRefNo() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(refNo));
        String refno = refNo.getText();
        LOGGER.info("Reference No" + refno);
        System.out.print(refNo);
        return refno;
    }

    /*
     *
     *
     * public void updateSettingForCalculateEstimatedHrs() { DBConnection con =
     * new DBConnection(); con.executeScriptToUpdateSetting(); }
     */

    @FindBy(css = "select#actions")
    WebElement actionDropDown;

    @FindBy(css = "input#actionGo")
    WebElement goToBtn;

    @Step("Enable or Disable org level based on setting")
    public void enableOrDisableOrgLevel(String string, String string2) {
        LOGGER.info(string + " " + string2);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'" + string2 + "')]/../td[1]/input"));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
        Select s = new Select(actionDropDown);
        s.selectByVisibleText(string);
        wait.until(ExpectedConditions.elementToBeClickable(goToBtn));
        goToBtn.click();
    }

    @FindBy(css = "button#shareOpp")
    WebElement shareOppBtn;
    @FindBy(css = "input#copyLink")
    WebElement copyTxt;

    @Step("Click On Share this Application Button")
    public String shareThisOppLink() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(shareOppBtn));
        String winHandleBefore = driver.getWindowHandle();
        shareOppBtn.click();
        driver.getWindowHandles();
        driver.switchTo().window(winHandleBefore);
        String link = copyTxt.getAttribute("value");
        LOGGER.info("Link Text" + link);
        return link;
    }

    @Step("Update Vol Application Stage No based On Reference Id")
    public void updateVolApplicationStage(String refNo2) {
        LOGGER.info("Reference No" + refNo2);
        DBConnection con = new DBConnection();
        con.executeScriptToUpdateSetting(
                "UPDATE `bigco`.`vol_applications` SET `stage`='5' WHERE  `reference_id`=" + refNo2 + ";");
    }

    public void executeUpdateScript(String query) {
        LOGGER.info("My sql script" + query);
        DBConnection con = new DBConnection();
        con.executeScriptToUpdateSetting(query);
    }

    public String getQueryToInactiveOppStatus() {
        return "update bigco.vol_applications set status = 'I' ;";
    }

    @Step("Get Opportunity Link")
    public String getOpportunityLink() {
        LOGGER.info(driver.findElement(By.id("copyLink")).getAttribute("value"));
        return driver.findElement(By.id("copyLink")).getAttribute("value");
    }

    @FindBy(xpath = "//*[contains(@id,'btnCancel_')]")
    WebElement cancelBtn;

    @FindBy(css = "button#button-0")
    WebElement okBtn;

    public void cancelOpportunity() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(cancelBtn));
        cancelBtn.click();
        if (isElementExists(By.cssSelector("span.noty_text"))) {
            wait.until(ExpectedConditions.visibilityOf(okBtn));
            okBtn.click();
        }
    }

    @FindBy(css = "div.alert.alert-danger ")
    WebElement errorMsg;

    @Step("Verify Error Message is displayed on page or not")
    public void verifyErrorsPresentOnPage(String error) {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(errorMsg));
        LOGGER.info("Error message" + errorMsg);
        LOGGER.info("Actual error messgage" + errorMsg.getText());
        Assert.assertTrue(error.equalsIgnoreCase(errorMsg.getText()));
    }

    /**
     * This method is click on Join Team Button
     */

    @FindBy(css = "div.join-team > a.btn-success")
    WebElement joinTeamBtn;

    public void clickJoinTeamBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(joinTeamBtn));
        wait.until(ExpectedConditions.elementToBeClickable(joinTeamBtn));
        LOGGER.info("Clicking on Join Team Button");
        soft_assert.assertTrue(joinTeamBtn.isDisplayed(), "Join Team Button Displayed");
        joinTeamBtn.click();
        soft_assert.assertAll();
    }

    @FindBy(xpath = "//*[contains(@class,'progLabel')][2]//input")
    WebElement clickOnProgramRuleBtn;

    @Step("Click On Program Rule Button")
    public void clickOnProgramRuleBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnProgramRuleBtn));
        clickOnProgramRuleBtn.click();
    }

    /**
     * This method return email id from global setting
     */
    @Override
    public String getOppAdminMail() {
        String mailID = GlobalSettings.getInstance().getSetting("suggested_opp_admin_email");
        LOGGER.info("Admin mail id is " + mailID);
        return mailID;
    }

    /**
     * This method return mail id of the user
     */
    @Override
    public String getUserMailID(String userSearchTxt) {
        return this.getUserPrefMailID(this.getUserID(userSearchTxt));
    }

    @FindBy(xpath = "//li//a[@href='/uservol/opp/search']")
    WebElement searchLink;

    @Override
    @Step("Clicking on search Opportunity link")
    public void searchOpportunity() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(searchLink));
        searchLink.sendKeys("");
        searchLink.click();
    }

    @Step("Select Preferences CheckBoxes")
    public void selectPreferencesCheckBoxs() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        if (isElementExists(By.cssSelector("div.checkbox >label>input"))) {
            try {
                List<WebElement> els = driver.findElements(By.cssSelector("div.checkbox >label>input"));
                wait.until(ExpectedConditions.visibilityOfAllElements(els));
                for (WebElement el : els) {
                    if (!el.isSelected()) {
                        el.click();
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
                LOGGER.error("Exception is" + e);
                this.takeScreenshot("selectAdditionalTermsCondition");
            }
        }
    }

    /**
    *
    */
    @FindBy(css = "input.btn-primary")
    WebElement joinBtn;

    public void clickJoinBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(joinBtn));
        wait.until(ExpectedConditions.elementToBeClickable(joinBtn));
        LOGGER.info("Clicking on Join Button");
        try {
            this.clickOnTermsAndCondition();
            // this.enterECIDetail("Test Name", "937484748", "Self");
            this.enterMarchandise("L", "S");
            soft_assert.assertTrue(joinBtn.isDisplayed(), "Join Button Displayed");
            joinBtn.click();
            Thread.sleep(2000);
            this.checkForClashPopUp();
        } catch (Exception e) {
            soft_assert.fail("Exception in clickJoinBtn", e);
            LOGGER.error("Exception in clickJoinBtn", e);
        }
        soft_assert.assertAll();
    }
}
