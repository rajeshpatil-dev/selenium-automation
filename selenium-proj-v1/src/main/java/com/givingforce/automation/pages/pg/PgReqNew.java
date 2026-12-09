/**
 *
 */
package com.givingforce.automation.pages.pg;

/**
 * @author rajeshpatil
 *
 */
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.DBConnection;

import ru.yandex.qatools.allure.annotations.Step;

public class PgReqNew extends BasePage {
    Logger LOGGER = Logger.getLogger(PgReqNew.class);

    /* Constructor */
    public PgReqNew(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[contains(@class,'radio')][1]//*[@value='Y' and @type='radio']")
    WebElement clickOnOrgnisationBtn;

    @Step("Clicking On Organization Button")
    public void clickOnOrganizationBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Organization Button Method");
        wait.until(ExpectedConditions.elementToBeClickable(clickOnOrgnisationBtn));
        clickOnOrgnisationBtn.click();
    }

    @FindBy(xpath = "//*[@value='N' and @type='radio' and @name='where_to_donate']")
    WebElement clickOnMyCharityAcc;

    @Step("Clicking On My Charity Account Button")
    private void clickOnMyCharityBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On My Charity Account Button Method");
        wait.until(ExpectedConditions.elementToBeClickable(clickOnMyCharityAcc));
        clickOnMyCharityAcc.click();
    }

    @FindBy(xpath = "//*[@name='other_amount']")
    WebElement otherAmttxt;

    @Step("Enter Amount")
    public void enterAmount(String amount) throws Exception {
        if (isElementPresent(By.xpath("//*[@name='other_amount']"))) {
            LOGGER.info("Amount" + amount);
            otherAmttxt.clear();
            otherAmttxt.sendKeys(amount);
        }
    }

    @FindBy(xpath = "//*[@id='note']")
    WebElement enterNote;

    @Step("Enter Note Text")
    public void enterNote(String note) {
        if (isElementExists(By.xpath("//*[@id='note']"))) {
            LOGGER.info("Note Text is" + note);
            enterNote.clear();
            enterNote.sendKeys(note);
        }
    }

    @FindBy(xpath = "//*[@name='is_recurring' and @value = 'N' ]")
    WebElement oneTimeBtn;

    @Step("Click On One Time Donate Button")
    private void clickOnOneTimeInsBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On One Time Instruction Button");
        wait.until(ExpectedConditions.elementToBeClickable(oneTimeBtn));
        oneTimeBtn.click();
    }

    @FindBy(xpath = "//*[@name='is_recurring' and @value = 'Y']")
    WebElement recurringBtn;

    @Step("Click On Recurring Donate Button")
    private void clickOnRecurringDonateBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Recurring Donation Button");
        wait.until(ExpectedConditions.elementToBeClickable(recurringBtn));
        recurringBtn.click();
    }

    @Step("Enter Instruction Type")
    public void enterInstructionType(String instructionType) {
        LOGGER.info("Instruction Type" + instructionType);
        if (instructionType.equalsIgnoreCase("one time")) {
            LOGGER.info("Inside One Time Instruction type");
            this.clickOnOneTimeInsBtn();
        } else if (instructionType.equalsIgnoreCase("recurring")) {
            LOGGER.info("Inside Recurring Instruction type");
            this.clickOnRecurringDonateBtn();
        }
    }

    @FindBy(css = "div#btnContinue >input")
    WebElement clickOnCntBtn;

    @Step("Click On Continue Button")
    public void clickOnCntButton() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Continue Button");
        wait.until(ExpectedConditions.elementToBeClickable(clickOnCntBtn));
        clickOnCntBtn.click();
    }

    @FindBy(css = "input#pref_contact_by_text")
    WebElement preferByText;

    @Step("Click On Prefer By Text Check Box")
    private void preferByText() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Prefer By Text Check Box Button");
        wait.until(ExpectedConditions.elementToBeClickable(preferByText));
        preferByText.click();
    }

    @FindBy(css = "#pref_contact_by_tel")
    WebElement preferByTel;

    @Step("Click On Prefer By Telephone Check Box")
    public void preferByTel() {
        WebDriverWait wait = new WebDriverWait(driver, 5);
        LOGGER.info("Inside Click On Prefer By Telephone Check Box Button");
        wait.until(ExpectedConditions.elementToBeClickable(preferByTel));
        preferByTel.click();
    }

    @FindBy(css = "input#pref_contact_by_post")
    WebElement preferByPost;

    @Step("Click On Prefer By Post Check Box")
    private void preferByPost() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Prefer By Post Check Box Button");
        wait.until(ExpectedConditions.elementToBeClickable(preferByPost));
        preferByPost.click();
    }

    @FindBy(xpath = "input#pref_contact_by_email")
    WebElement preferByMail;

    @Step("Click On Prefer By Mail Check Box")
    private void preferByMail() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Prefer By Mail Check Box Button");
        wait.until(ExpectedConditions.elementToBeClickable(preferByMail));
        preferByMail.click();
    }

    @FindBy(css = "input[name='confirm[]']")
    WebElement confirmationChkBox;

    @Step("Click On Confirmation CheckBox")
    public void clickOnConfirmationChkBx() {
        LOGGER.info("Inside Click On Confirmation CheckBox");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(confirmationChkBox));
        confirmationChkBox.click();
    }

    @FindBy(css = " input[name='Confirm']")
    WebElement submitInstruction;

    @Step("Click On Submit Your Instruction Button")
    public void submitYourInstBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        LOGGER.info("Inside Click On Submit Your Instruction Button");
        wait.until(ExpectedConditions.elementToBeClickable(submitInstruction));
        submitInstruction.click();
    }

    public void whereToDonateMethod(String type, String charityName) throws InterruptedException {
        if (type.equalsIgnoreCase("organization")) {
            LOGGER.info("Inside click On Organization method");
            LOGGER.info("Charity Name" + charityName);
            this.clickOnOrganizationBtn();
            this.enterCharityName(charityName);
        } else if (type.equalsIgnoreCase("my charity account")) {
            LOGGER.info("Inside click On my charity account");
            this.clickOnMyCharityBtn();
        }
    }

    public void clickOnPreferences(String preferenceType) {
        LOGGER.info("Preference Type" + preferenceType);
        switch (preferenceType) {
        case "Text":
            LOGGER.info("Inside Prefer By Text Case");
            this.preferByText();
            break;
        case "Tel ":
            LOGGER.info("Inside Prefer By Tel Case");
            this.preferByTel();
            break;
        case "Post":
            LOGGER.info("Inside Prefer By Post Case");
            this.preferByPost();
            break;
        case "mail":
            LOGGER.info("Inside Prefer by Mail Case");
            this.preferByMail();
            break;
        default:
            LOGGER.info("Inside default Case");
            this.preferByMail();
            break;
        }
    }

    @Step("Inactive Payroll Instruction ")
    public void inactivePayrollInstruction() {
        try {
            DBConnection con = new DBConnection();
            con.executeScriptsToUpdatePayrollInstruction();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("inactivePayrollInstruction()");
        }
    }

    @FindBy(xpath = "//*[@name='continue' and @type='submit'  and @value='Continue >']")
    WebElement clickOnNext;

    @Step("Click On Next Button")
    public void clickOnNextBtn() {
        LOGGER.info("Inside Click On Next Button Method");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnNext));
        clickOnNext.click();
    }

    @FindBy(css = "input#is_participate")
    WebElement participantChckBox;

    @Step("Click On Participant CheckBox")
    public void clickOnParticipateCheckBox() {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(participantChckBox));
        participantChckBox.click();
    }

    @FindBy(css = "input[name='apply_now']")
    WebElement continueBtn1;

    @Step("Click On Second Continue Button")
    public void clickOnContinueButton() {
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(continueBtn1));
        continueBtn1.click();
    }

    public void verifyInstructionIsCancelled(String msg) {
        LOGGER.info("Instruction cancelletion message" + msg);
        WebDriverWait wait = new WebDriverWait(driver, 10);
        WebElement successMsg = driver.findElement(By.xpath("*//div[contains(@class,'alert-success')]/span"));
        wait.until(ExpectedConditions.visibilityOf(successMsg));
        LOGGER.info("Success message" + successMsg.getText());
        Assert.assertTrue(msg.equalsIgnoreCase(successMsg.getText()));
    }

    @Step("Validate Amount Field")
    public void validateAmountMsg(String string) {
        SoftAssert soft_assert = new SoftAssert();
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='other_amount']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(string), true);
        soft_assert.assertAll();
    }

    public void verifyInstructionList(String count) {
        LOGGER.info("Instruction list" + count);
        String instructionCount = driver.findElement(By.xpath("//p[contains(text(),'Active')]/strong")).getText();
        LOGGER.info("Instruction count" + instructionCount);
        Assert.assertTrue(count.equalsIgnoreCase(instructionCount));
    }

}