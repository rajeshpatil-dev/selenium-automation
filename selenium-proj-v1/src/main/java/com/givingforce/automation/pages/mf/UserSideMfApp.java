package com.givingforce.automation.pages.mf;

import java.io.IOException;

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

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class UserSideMfApp extends BasePage {

    Logger LOGGER = Logger.getLogger(UserSideMfApp.class);

    // Constructor
    public UserSideMfApp(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "input#event_name")
    WebElement eventName;

    @Step("Enter Event Name")
    public void enterEventName(String name) {
        LOGGER.info("Event Name" + name);
        eventName.clear();
        eventName.sendKeys(" ");
        eventName.sendKeys(name);
    }

    @FindBy(css = "textarea#details")
    WebElement detailsTxt;

    @Step("Enter Event Details")
    public void enterDetails(String details) {
        LOGGER.info("Details" + details);
        if (isElementExists(By.cssSelector("textarea#details"))) {
            detailsTxt.clear();
            detailsTxt.sendKeys(details);
        }
    }

    @FindBy(css = "input[name='preferences[]']")
    WebElement prefCheckBox;

    @Step("Click On Preferences Check Box")
    public void clickOnPreferencesChkBox() {
        LOGGER.info("Inside Click On Preferences CheckBox");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(prefCheckBox));
        JavascriptExecutor jse = (JavascriptExecutor) driver;
        jse.executeScript("scroll(0, 250)");
        prefCheckBox.click();
    }

    @FindBy(xpath = "//*[@id='btnAddTeamMember']")
    WebElement addTeamMemberBtn;

    @FindBy(id = "colleagueName")
    WebElement colleageTxt;

    @FindBy(xpath = "//*[@id='memberTypeP']")
    WebElement participantTxt;

    @FindBy(xpath = "//select[@name='appItem2']")
    WebElement capsDropDown;

    @FindBy(xpath = "//select[@name='appItem1']")
    WebElement tshirtDropDown;

    @FindBy(css = "button.btn.btn-success.colleagueItem")

    WebElement addCollegueToteam;

    @FindBy(xpath = "//*[contains(@class,'btn-success guestItem')]")
    WebElement addGuestToteam;

    @FindBy(xpath = "//button[contains(text(),'fundraiser')]")
    WebElement fundraiserBtn;

    @FindBy(xpath = "//input[@id='fn']")
    WebElement firstName;

    @FindBy(xpath = "//input[@id='ln']")
    WebElement lastName;

    @FindBy(xpath = "//input[@id='email']")
    WebElement email;

    /*
     * This Function is used to add team member to team with participant ,guest
     * and merchandies
     */
    @Step("Add team member to team")
    public void addTeamMember(String teamMember, String capsSize, String tshirtSize, String isParticipantAllowed,
            String isguestAllowed, String fName, String lstName, String emailId) throws Exception {
        LOGGER.info("Team Member is" + teamMember);
        LOGGER.info("Caps Size" + capsSize);
        LOGGER.info("Tshirt Size" + capsSize);
        LOGGER.info("ParticipantAllowed Flag" + isParticipantAllowed);
        LOGGER.info("Guest Allowed" + isguestAllowed);

        WebDriverWait wait = new WebDriverWait(driver, 1000);

        String isTeamavailable = GlobalSettings.getInstance().getSetting("is_mf_team_available");
        LOGGER.info("Is Team available setting" + isTeamavailable);
        if (isTeamavailable.equalsIgnoreCase("Y")) {
            wait.until(ExpectedConditions.elementToBeClickable(addTeamMemberBtn));
            addTeamMemberBtn.click();
            try {
                Thread.sleep(300);
                if (isElementExists(By.xpath("//*[@id='memberTypeP']")) && isParticipantAllowed.equalsIgnoreCase("Y")
                        && isElementVisible(By.xpath("//*[@id='memberTypeP']"))) {
                    LOGGER.info("Inside Click On Participant Link");
                    participantTxt.click();
                    this.clickOnAddTeamMember(teamMember, capsSize, tshirtSize, isParticipantAllowed);
                    Thread.sleep(1000);
                } else {
                    LOGGER.info("Inside Add Merchandies Method");
                    Thread.sleep(200);
                    this.clickOnAddTeamMember(teamMember, capsSize, tshirtSize, isParticipantAllowed);
                    Thread.sleep(1000);
                }
                this.enterMerchandies(capsSize, tshirtSize);
                wait.until(ExpectedConditions.elementToBeClickable(addCollegueToteam));
                addCollegueToteam.click();
                Thread.sleep(500);
                this.addGuestToTeam(fName, lstName, emailId, isguestAllowed, capsSize, tshirtSize);
                Thread.sleep(500);
            } catch (InterruptedException e) {
                LOGGER.error("Exception" + e.getMessage());
                this.takeScreenshot("addTeamMember");
            }
        }
    }

    /* This function is used to add guest to team in mf application */
    @Step("Add Guest To The Team")
    private void addGuestToTeam(String fName, String lstName, String emailId, String isguestAllowed, String capsSize,
            String tshirtSize) {
        LOGGER.info("Inside Add Guset to team method");
        LOGGER.info("First Name" + fName);
        LOGGER.info("Last Name" + lstName);
        LOGGER.info("Email address" + emailId);
        LOGGER.info("Caps size for guest " + capsSize);
        WebDriverWait wait = new WebDriverWait(driver, 500);
        if (isElementExists(By.xpath("//*[@id='memberTypeG']")) && isguestAllowed.equalsIgnoreCase("Y")) {
            LOGGER.info("Inside Add guest to team member method");
            addTeamMemberBtn.click();
            WebElement guestRadioBtn = driver.findElement(By.xpath("//*[@id='memberTypeG']"));
            wait.until(ExpectedConditions.elementToBeClickable(guestRadioBtn));
            guestRadioBtn.click();
            firstName.clear();
            firstName.sendKeys(fName);
            lastName.clear();
            lastName.sendKeys(lstName);
            email.clear();
            email.sendKeys(emailId);
            this.enterMerchandies(capsSize, tshirtSize);
            wait.until(ExpectedConditions.elementToBeClickable(addGuestToteam));
            addGuestToteam.click();
        }
    }

    /* This function is used to click on add team member button */
    @Step("Click On Add Team Member")
    private void clickOnAddTeamMember(String teamMember, String capsSize, String tshirtSize,
            String isParticipantAllowed) throws Exception {
        LOGGER.info(isParticipantAllowed);
        LOGGER.info("Team Member" + teamMember);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(colleageTxt));
        Thread.sleep(1000);
        colleageTxt.sendKeys("");
        colleageTxt.sendKeys(teamMember);
        Thread.sleep(1000);
        WebElement teamMemberLink = driver.findElement(By.xpath("//a[contains(.,'" + teamMember + "')]"));
        Thread.sleep(1000);
        teamMemberLink.click();
        LOGGER.info("Added Team Member " + teamMember);
        Thread.sleep(1000);
    }

    /* This Function is used for adding merchandies for team member */
    @Step("Enter Merchandies")
    private void enterMerchandies(String capsSize, String tshirtSize) {
        WebDriverWait wait = new WebDriverWait(driver, 30);
        LOGGER.info("Inside Enter Merchandies method");
        if (isElementExists(By.xpath("//select[@name='appItem2']"))) {
            LOGGER.info("Inside Select Caps Dropdown");
            Select capsDropDn = new Select(capsDropDown);
            LOGGER.info(capsSize);
            capsDropDn.selectByVisibleText(capsSize);
        }
        if (isElementExists(By.xpath("//select[@name='appItem1']"))) {
            LOGGER.info("Inside Select tshirt Dropdown");
            wait.until(ExpectedConditions.visibilityOf(tshirtDropDown));
            Select tshirtDropDn = new Select(tshirtDropDown);
            LOGGER.info(tshirtSize);
            tshirtDropDn.selectByVisibleText(tshirtSize);
        }
    }

    /* MF Application Risk Assesment Form */
    @Step("Mf Application Risk Assesment Form")
    public void checkMfApplicationRiskAss() {
        LOGGER.info("Inside Mf Risk Assesment Form Method");
        try {
            checkQuestionnaire(404);
            checkQuestionnaire(405);
            checkQuestionnaire(479);
            checkQuestionnaire(481);
            checkQuestionnaire(483);
            checkQuestionnaire(485);
            checkQuestionnaire(1402);
            checkQuestionnaire(1403);
            checkQuestionnaire(1404);
            checkQuestionnaire(1405);
        } catch (InterruptedException e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("checkMfApplicationRiskAss");
        }
    }

    @FindBy(css = "input[name='confirm[]']")

    WebElement confirmationChkBox;

    /*
     * This function is used to click on confirmation checkbox for mf
     * application
     */
    @Step("Clicking On Confirmation CheckBox")
    public void clickOnConfirmationChkBox() {
        LOGGER.info("Inside click on confirmation checkbox method.");
        if (!confirmationChkBox.isSelected()) {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(confirmationChkBox));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                confirmationChkBox.sendKeys("");
                confirmationChkBox.click();
            } else {
                confirmationChkBox.click();
            }
        }
    }

    /*
     * This funcation is used to get no of days mf employee can edit existing
     * created application
     */
    @Step("Get No Of Days For Employee Can Edit Application")

    public int getNoOfdays() throws IOException {
        String setting = GlobalSettings.getInstance().getSetting("mf_employee_can_edit_app_upto_days");
        LOGGER.info("Setting" + setting);
        int days = Integer.parseInt(setting);
        LOGGER.info("No of Days " + days);
        return days;
    }

    @FindBy(xpath = "//a[contains(text(),'Your')]")
    WebElement clickOnYourAppLink;

    @Step("Clicking On Your Application Link")
    public void clickOnYourApplicationLink() {
        LOGGER.info("Inside Click on your application link");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnYourAppLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnYourAppLink.sendKeys("");
            clickOnYourAppLink.click();
        } else {
            clickOnYourAppLink.click();
        }
    }

    @FindBy(xpath = "//input[@class='btn btn-primary' and @value = 'Continue >']")
    WebElement clickOncnt;

    @Step("Clicking On Continue Button")
    public void clickOnContinueBtn() {
        LOGGER.info("Inside Click On Continue Button");
        try {
            Assert.assertTrue(clickOncnt.isDisplayed());
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(clickOncnt));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                clickOncnt.sendKeys("");
                clickOncnt.click();
            } else {
                clickOncnt.click();
            }
            this.checkForClashPopUp();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnContinueBtn");
        }
    }

    @Step("Clicking On  Application Link")
    public void clickOnApplicationLink(String eventName) {
        LOGGER.info("Event Name" + eventName);
        WebElement applicationLink = driver.findElement(By.xpath("//a[contains(text(),'" + eventName + "')]"));
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(applicationLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            applicationLink.sendKeys("");
            applicationLink.click();
        } else {
            applicationLink.click();
        }
    }

    @Step("Select Program Rule")
    public void clickOnSelectProgramRule(String ruleName) {
        LOGGER.info("Rule Name is" + ruleName);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        WebElement radioBtn = driver.findElement(By.xpath("//*[contains(text(),'" + ruleName + "')]/input"));
        Assert.assertTrue(radioBtn.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(radioBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            radioBtn.sendKeys("");
            radioBtn.click();
        } else {
            radioBtn.click();
        }
    }

    @FindBy(css = "div.form-submit >input#continue_button")

    WebElement clickOnCntinue;

    @Step("Click On Continue Button")
    public void clickOnContinue() {
        LOGGER.info("Inside Click On Continue Button");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            Assert.assertTrue(clickOnCntinue.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(clickOnCntinue));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                clickOnCntinue.sendKeys("");
                clickOnCntinue.click();
            } else {
                clickOnCntinue.click();
            }
            this.checkForClashPopUp();
        } catch (Exception e) {
            this.takeScreenshot("clickOnContinue");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(css = "div.form-submit> input[value='Continue >']")
    WebElement clickOnNextBtn;

    @Step("Click On Next Button")
    public void clickOnNextButton() {
        Assert.assertTrue(clickOnNextBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnNextBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            clickOnNextBtn.sendKeys("");
            clickOnNextBtn.click();
        } else {
            clickOnNextBtn.click();
        }
    }

    @FindBy(xpath = "//*[@id='amount_raised_local_M']")
    WebElement localRaisedAmt;
    @FindBy(xpath = "//*[@id='amount_requested_local_M']")
    WebElement requestAmt;

    @Step("Enter Local Raised Amount")
    private void enterRaisedLocalAmt(String raisedLocal) {
        LOGGER.info("Raised Amount Local" + raisedLocal);
        localRaisedAmt.sendKeys(raisedLocal);
    }

    @Step("Enter Requested Amount")
    private void enterRequestedAmt(String reqAmt) {
        LOGGER.info("Raised Amount Local" + reqAmt);
        requestAmt.sendKeys(reqAmt);
    }

    @Step("Enter Requested And Raised Amount Based On Setting")

    public void enterAmount(String raisedLocal, String reqAmt) throws IOException {
        String mfFutureDatedEvent = GlobalSettings.getInstance().getSetting("is_mf_future_dated_event");
        LOGGER.info("is_mf_future_dated_event setting is" + mfFutureDatedEvent);
        if (mfFutureDatedEvent.equalsIgnoreCase("N")) {
            LOGGER.info("Inside MF future dated event =N");
            enterRaisedLocalAmt(raisedLocal);
            enterRequestedAmt(reqAmt);
        }
    }

    @FindBy(css = "input#evidence_link")
    WebElement evidenceLink;

    @Step("Enter Evidence Link")
    public void enterEvidenceLink(String link) {

        if (isElementExists(By.cssSelector("input#evidence_link"))) {
            LOGGER.info("Evidence Link" + link);
            evidenceLink.sendKeys(link);
        }

    }

    @Step("Get Application Reference No")
    public String getApplicationRefNo() {
        String refNo = driver.findElement(By.xpath("//p[contains(text(),'reference')]//a")).getText();
        LOGGER.info("MF Application Refernce No is" + refNo);
        return refNo;
    }

    @Step("Click On Provide Evidence Link")
    private void clickOnProvideEvidenceLink(String applicationName, String expectedTxt) {
        LOGGER.info("Application Name" + applicationName);
        WebDriverWait wait = new WebDriverWait(driver, 400);
        String provideEvidenceTxt = driver
                .findElement(By.xpath("//*[contains(text(),'" + applicationName + "')]/following::td/a")).getText();
        LOGGER.info("provide evidence text" + provideEvidenceTxt);
        Assert.assertTrue(expectedTxt.equalsIgnoreCase(provideEvidenceTxt));
        WebElement provideEvidenceLink = driver
                .findElement(By.xpath("//*[contains(text(),'" + applicationName + "')]"));
        Assert.assertTrue(provideEvidenceLink.isDisplayed());
        wait.until(ExpectedConditions.elementToBeClickable(provideEvidenceLink));
        provideEvidenceLink.click();
    }

    @FindBy(xpath = "//*[@id='evidence_link']")
    WebElement evidenceLinktxt;

    @Step("Enter Evidence Url")

    private void addEvidenceLink(String url) throws Exception {
        if (isElementPresent(By.cssSelector("input#evidence_link"))) {
            LOGGER.info("Evidence Url" + url);
            evidenceLinktxt.clear();
            evidenceLinktxt.sendKeys(url);
        }
    }

    @FindBy(css = "input#evidence_note")
    WebElement evidenceNote;

    @Step("Enter Evidence Note")
    private void addEvidenceNote(String note) throws Exception {
        if (isElementPresent(By.cssSelector("input#evidence_note"))) {
            LOGGER.info("Evidence Note" + note);
            evidenceNote.clear();
            evidenceNote.sendKeys(note);
        }
    }

    @FindBy(xpath = "//*[@id='btnSubmitEvidence']")
    WebElement submitEvidenceBtn;

    @Step("Click On Submit Evidence Button")
    private void clickOnProvideEvidenceBtn() {
        LOGGER.info("Inside Click On Submit Evidence Button Method");
        Assert.assertTrue(submitEvidenceBtn.isDisplayed());
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(submitEvidenceBtn));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            submitEvidenceBtn.sendKeys("");
            submitEvidenceBtn.click();
        } else {
            submitEvidenceBtn.click();
        }
    }

    @Step("Verify Evidence is Updated Or Not")
    private void verifyEvidenceUpdated(String expectedMsg) {
        String actualMsg = driver.findElement(By.xpath("//*[contains(@class,'alert-success')]")).getText();
        LOGGER.info("Actual Message" + actualMsg);
        LOGGER.info("Expected Message" + expectedMsg);
        Assert.assertTrue(actualMsg.equalsIgnoreCase(expectedMsg));
    }

    @Step("Provide Evidence")
    public void provideEvidence(String applicationName, String expectedTxt, String url, String note, String expectedMsg,

            String evidenceMsg) throws Exception {

        clickOnProvideEvidenceLink(applicationName, expectedTxt);
        addEvidenceLink(url);
        addEvidenceNote(note);
        clickOnProvideEvidenceBtn();
        verifyEvidenceUpdated(expectedMsg);
        LOGGER.info("Evidence Message" + evidenceMsg);
        Assert.assertTrue(
                driver.findElement(By.xpath("//*[contains(text(),'" + applicationName + "')]/../following-sibling::td"))
                        .getText().equalsIgnoreCase(evidenceMsg));
    }

    @FindBy(xpath = "//div[contains(@class,'left-inner')]//input[contains(@name,'amount_raised_local')]")
    WebElement amountRaisedlocal;

    public void enterRaisedAmount(String amount) {
        if (isElementExists(
                By.xpath("//div[contains(@class,'left-inner')]//input[contains(@name,'amount_raised_local')]"))) {
            LOGGER.info("Amount" + amount);
            amountRaisedlocal.sendKeys(amount);
        }
    }

    @FindBy(xpath = "//div[contains(@class,'left-inner')]//input[contains(@name,'amount_requested_local')]")
    WebElement amountRequestLocal;

    public void enterReqAmount(String amount) {
        if (isElementExists(
                By.xpath("//div[contains(@class,'left-inner')]//input[contains(@name,'amount_requested_local')]"))) {
            LOGGER.info("Amount" + amount);
            amountRequestLocal.sendKeys(amount);
        }
    }

    @FindBy(css = "input#checkbox18")
    WebElement checkBox;

    public void enterEvidence(String flag, String url, String note) throws Exception {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Flag" + flag);
        LOGGER.info("Evidence Url" + url);
        LOGGER.info("Evidence Note" + note);
        if (flag.equalsIgnoreCase("Yes")) {
            addEvidenceLink(url);
            addEvidenceNote(note);
        } else if (flag.equalsIgnoreCase("No") && isElementPresent(By.cssSelector("input#checkbox18"))) {
            wait.until(ExpectedConditions.elementToBeClickable(checkBox));
        }
    }

    @Step("Selectiong coding tags")
    public void mfCodingTags() {
        try {
            String codingField = GlobalSettings.getInstance().getSetting("coding_fields_mf");
            LOGGER.info("Global settting: " + codingField);
            String[] codingtags = codingField.split(",");
            for (String i : codingtags) {
                if (i.equals("CODING_1")) {
                    LOGGER.info("calling method for coding tag 1" + i);
                    themeselect();
                }
                if (i.equals("CODING_2")) {
                    LOGGER.info("calling method for coding tag 2" + i);
                    checkProgramme2();
                }
                Thread.sleep(1000);
                if (i.equals("CODING_3")) {
                    LOGGER.info("calling method for coding tag 3" + i);
                    checkProgramme3();
                }
                Thread.sleep(1000);
                if (i.equals("CODING_4")) {
                    LOGGER.info("calling method for coding tag 4" + i);
                    checkProgramme4();
                }
            }
        } catch (Exception e) {
            LOGGER.error("Error calling method for coding tags" + e.getMessage());
            this.takeScreenshot("Volcodingtags");
        }
    }

}
