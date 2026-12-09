package com.givingforce.automation.pages.cd;

import java.text.ParseException;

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

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminCdApplication extends BasePage {
    Logger LOGGER = Logger.getLogger(AdminCdCreateNew.class);

    /* Constructor */
    public AdminCdApplication(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@id='search']")
    WebElement searchTxt;

    @Step("Enter Search Text")
    private void enterSearchTxt(String applicationName) {
        LOGGER.info("Application Name" + applicationName);
        searchTxt.sendKeys(applicationName);
    }

    @FindBy(xpath = "//*[@id='stages']")
    WebElement stages;

    @Step("Search Application With Stage No")
    private void searchWithStageNo(String stageNo) {
        LOGGER.info("stage No" + stageNo);
        Select se = new Select(stages);
        se.selectByVisibleText(stageNo);
    }

    @FindBy(xpath = "//*[@value='Go' and @type='submit']")
    WebElement clickOnGotoBtn;

    @Step("Click On Go To Button")
    private void clickOnGoToBtn() {
        LOGGER.info("Inside Click On Go To Button");
        WebDriverWait wait = new WebDriverWait(driver, 500);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnGotoBtn));
        clickOnGotoBtn.click();
    }

    @Step("Search Cd Application")
    public void searchApplication(String applicationName, String stageNo) {
        this.enterSearchTxt(applicationName);
        this.clickOnGoToBtn();
    }

    @Step("Click On Application Link")
    public void clickOnApplicationLink(String refNo) {
        LOGGER.info("Reference No" + refNo);
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        WebElement element = driver.findElement(By.xpath("//*[contains(text(),'" + refNo + "')]"));
        wait.until(ExpectedConditions.elementToBeClickable(element));
        element.click();
    }

    @Step("Change charity based on flag")
    public void changeCharityFlag(String flag, String charityName) {
        LOGGER.info("Flag" + flag);
        LOGGER.info("Charity Name" + charityName);
        if (flag.equalsIgnoreCase("A")) {
            clickOnChangeCharity();
            enterCharityName(charityName);
            saveCharityLink();
        }
    }

    @FindBy(css = "input#btnSubmit")
    WebElement submitBtn;

    @Step("Click On Submit Button")
    public void clickOnSubmitBtn() {
        LOGGER.info("Inside Click On Submit Button");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
        submitBtn.click();
    }

    @Step("Select Expected Payment Date")
    public void selectReconcilePaymentDate(String date) throws ParseException, InterruptedException //
    {
        WebElement cal = driver.findElement(By.xpath("//*[@name='reconcile_payment_date']"));
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(cal));
        cal.click();
        wait.until(ExpectedConditions
                .elementToBeClickable(driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]"))));
        driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot//*[text()='Clear']")).click();
        cal.click();
        selectCalDate(date);
    }

    @FindBy(xpath = "input#reconcile_payment_method_id")
    WebElement paymentMethod;

    @Step("Enter Payment Method")
    private void enterPaymentMethod(String option) {
        LOGGER.info("Payment method option" + option);
        Select select = new Select(paymentMethod);
        select.selectByValue(option);
    }

    @FindBy(xpath = "input#reconcile_payment_reference")
    WebElement paymentRefNo;

    @Step("Enter Payment Reference No")
    private void enterPaymentRefNo(String refNo) {
        LOGGER.info("payment Reference No" + refNo);
        paymentRefNo.sendKeys(refNo);
    }

    @FindBy(xpath = "//*[contains(@id,'btnAllowStage')]")
    WebElement clickOnAllowBtn;

    /* This function is used to allow application to next stage */
    @Step("Click On Allow Button")
    public void clickOnAllowBtn() {
        LOGGER.info("Inside Click On Allow Button");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 2000);
            Assert.assertTrue(clickOnAllowBtn.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(clickOnAllowBtn));
            clickOnAllowBtn.click();
            wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@class='noty_text']")));
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnAllowBtn()");
        }
    }

    @Step("Move CD Application from 5th Stage to 6th Stage")
    public void moveCdApplicationTo6thStage(String date, String option, String refNo) {
        try {
            LOGGER.info("Reconcile Payment date" + date);
            this.selectReconcilePaymentDate(date);
            LOGGER.info("Payment method" + option);
            this.enterPaymentMethod(option);
            LOGGER.info("Payment Reference No" + refNo);
            this.enterPaymentRefNo(refNo);
            this.clickOnAllowBtn();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("moveCdApplicationTo6thStage()");
        }
    }
}
