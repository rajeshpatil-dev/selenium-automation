package com.givingforce.automation.pages.cd;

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

import ru.yandex.qatools.allure.annotations.Step;

public class CdApplyRecord extends BasePage {
    Logger LOGGER = Logger.getLogger(CdApplyRecord.class);

    /* Constructor */
    public CdApplyRecord(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(css = "textarea[name='description']")
    WebElement desc;

    @Step("Enter Description")
    public void enterDescription(String description) {
        LOGGER.info("Description" + description);
        WebDriverWait wait = new WebDriverWait(driver, 300);
        wait.until(ExpectedConditions.visibilityOf(desc));
        desc.clear();
        desc.sendKeys(description);
    }

    @FindBy(css = "input#paidLocally")
    WebElement paidLocally;

    @Step("Click On Pay Locally")
    private void payLocalyBtn() {
        LOGGER.info("Inside Pay Locally Method");
        LOGGER.info("Inside Pay Locally");
        if (!paidLocally.isSelected()) {
            paidLocally.click();
        }
    }

    @FindBy(css = "input#paidHeadOffice")
    WebElement paidCenrally;

    @Step("Click On Pay Centrally")
    private void payCentrally() {
        LOGGER.info("Inside Pay Centrally Method");
        if (!paidCenrally.isSelected()) {
            paidCenrally.click();
        }
    }

    @FindBy(css = "input#amount_donated_local")
    WebElement amountDonatedLocal;

    @Step("Enter Donation Amount")
    private void enterDonationAmount(String amount) {
        LOGGER.info("Donation Amount" + amount);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.visibilityOf(amountDonatedLocal));
        amountDonatedLocal.clear();
        amountDonatedLocal.sendKeys(amount);
    }

    @Step("Enter Payment Method")
    public void enterPayment(String method, String amount) {
        LOGGER.info("Payment Method" + method);
        if (method.equalsIgnoreCase("locally")) {
            this.payLocalyBtn();
        } else if (method.equalsIgnoreCase("centrally")) {
            this.payCentrally();
        }
        this.enterDonationAmount(amount);
    }

    @FindBy(css = "textarea#details")
    WebElement detailstxt;

    @Step("Enter Details")
    public void enterDetails(String details) {
        LOGGER.info("Enter Details" + details);
        detailstxt.clear();
        detailstxt.sendKeys(details);
    }

    @FindBy(css = "div.form-submit >input.btn.btn-primary:nth-child(2)")
    WebElement continueBtn;

    public void clickOnContinueBtn() {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 2000);
            wait.until(ExpectedConditions.visibilityOf(continueBtn));
            Assert.assertTrue(continueBtn.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
            continueBtn.click();
            this.checkForClashPopUp();
        } catch (Exception e) {
            this.takeScreenshot("clickOnContinueBtn()");
            LOGGER.error("Exception is" + e.getMessage());
        }
    }

    @FindBy(css = "label.radio-inline >input[value='myself']")
    WebElement applyForMyself;

    @Step("Click On Apply For MySelf")
    private void applyForMySelf() {
        LOGGER.info("Inside Apply For MySelf Method");
        if (!applyForMyself.isSelected()) {
            applyForMyself.click();
        }
    }

    @FindBy(id = "colleagueName")
    private WebElement pleaseSearchForTheirNameBelow;
    @FindBy(xpath = "//*[@id='details_myself']/div/div/div[1]/div/span[1]")

    private WebElement employeeReference;
    @FindBy(css = "input[value='someone_else']")
    WebElement clickOnSomeOneElseField;

    @Step("Select Someone else on cdApplyRecord Page")
    private void selectSomeoneelse(String teamMemberName) {
        LOGGER.info("Team Member" + teamMemberName);
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            SoftAssert soft_assert = new SoftAssert();
            LOGGER.info("In selectSomeoneelse()");
            wait.until(ExpectedConditions.elementToBeClickable(clickOnSomeOneElseField));
            clickOnSomeOneElseField.click();
            wait.until(ExpectedConditions.elementToBeClickable(pleaseSearchForTheirNameBelow));
            setPleaseSearchForTheirNameBelowTextField(teamMemberName);
            soft_assert.assertTrue(employeeReference.getText().contains(teamMemberName),
                    "Clicked on Some One Else for user" + employeeReference.getText());
        } catch (Exception e) {
            LOGGER.error("Exception in method " + e);
            this.takeScreenshot("selectSomeoneelse");
        }
    }

    public void selectFormDetails(String name, String teamMemberName) {
        LOGGER.info("Name" + name);
        LOGGER.info("Team Member Name" + teamMemberName);
        if (name.equalsIgnoreCase("self")) {
            this.applyForMySelf();
        } else if (name.equalsIgnoreCase("someone")) {
            this.selectSomeoneelse(teamMemberName);
        }

    }

    /**
     * Set default value to Please Search For Their Name Below Text field.
     *
     * @return the CdApplyRecord class instance.
     */
    private CdApplyRecord setPleaseSearchForTheirNameBelowTextField(String emp) {
        try {
            LOGGER.info("In setPleaseSearchForTheirNameBelowTextField()");
            WebDriverWait wait = new WebDriverWait(driver, 5);
            pleaseSearchForTheirNameBelow.sendKeys(emp);
            LOGGER.info("Entered User " + emp + " in Search  for their name below text box");
            wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id='ui-id-4']"))));
            driver.findElement(By.partialLinkText(emp)).click();
            LOGGER.info("Select User " + emp + " from list");
        } catch (Exception e) {
            LOGGER.error("Exception in method " + e);
            this.takeScreenshot("setPleaseSearchForTheirNameBelowTextField");
        }
        return this;
    }

    @FindBy(xpath = "*//label[@class='radio-inline'][2]//input[@name='completing_for']")
    WebElement applyForsomeOneElse;

    @Step("Click On Apply For SomeOneElse")
    public void applyForSomeOneElse() {
        LOGGER.info("Inside Apply For SomeOne Else Method");
        if (!applyForsomeOneElse.isSelected()) {
            applyForsomeOneElse.click();
        }
    }

    @Override
    @Step("Get Application Reference No")
    public String getApplicationRefernceNo() {
        String applicationRefNo = driver.findElement(By.xpath("//*[@class='thanks']//following-sibling::p[3]/a"))
                .getText();
        LOGGER.info("Application Reference No" + applicationRefNo);
        return applicationRefNo;
    }

    @Step("Validate Charity Name Field")
    public void validateCharityName(String charityName) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(charityName);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='charity_name']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(charityName), true);
        soft_assert.assertAll();
    }

    @Step("Validate Description Field")
    public void validateDescription(String msg) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(msg);
        String error = this.getFieldErrorMessage(By.xpath("//*[@name='description']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(msg), true);
        soft_assert.assertAll();
    }

    @Step("Validate Actual start date Field")
    public void validateExpectedPaymentDate(String startDts) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(startDts);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='expected_payment_date']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(startDts), true);
        soft_assert.assertAll();
    }

    @Step("Validate Donation Amount Field")
    public void validateDonationAmount(String amount) {
        SoftAssert soft_assert = new SoftAssert();
        LOGGER.info(amount);
        String error = this.getFieldErrorMessage(By.xpath("//*[@id='amount_donated_local']"));
        soft_assert.assertEquals(error.equalsIgnoreCase(amount), true);
        soft_assert.assertAll();
    }
}
