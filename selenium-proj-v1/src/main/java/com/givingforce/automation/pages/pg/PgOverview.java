/**
 *
 */
package com.givingforce.automation.pages.pg;

/**
 * @author rajeshpatil
 *
 */

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class PgOverview extends BasePage {
    Logger LOGGER = Logger.getLogger(PgOverview.class);

    public PgOverview(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /* This method is used to click on Payroll Giving Module */

    @FindBy(xpath = "//a[contains(@href, 'pg/req/overview')]")
    WebElement pgmodule;

    @Step("Opening PG Module Page")
    public PgOverview openOverviewPage() {
        try {
            LOGGER.info("Clicked On Payroll Giving Module Link");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(pgmodule));
            pgmodule.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on Payroll Giving Moduel", e);
            this.takeScreenshot("Click on Payroll Module()");
        }
        return this;
    }

    /* This method is used to click on Donate Link */

    @FindBy(xpath = "//p//a[contains(@href, '/userpg/req/add') and @class='btn btn-primary']")
    WebElement donateBtn;

    @Step("Clicking on Donate Now")
    public PgReqNew clickDonate() {
        try {
            LOGGER.info("Clicked On Donate Link From User Side");
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(donateBtn));
            donateBtn.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on Donate Link", e);
            this.takeScreenshot("Click on Donate Link");
        }
        return new PgReqNew(driver);
    }

    /* This method is used to click on your Instruction Link */

    @FindBy(xpath = "//li//a[contains(@href, '/userpg/req/add')]/../following-sibling::li/a")
    WebElement yourInstruction;

    @Step("Clicking on your Instruction Now")
    public PgReqList clickYourInstrction() {
        try {
            LOGGER.info("Clicked On your Instruction Link From User Side");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(yourInstruction));
            yourInstruction.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on your Instruction Link", e);
            this.takeScreenshot("Click on your Instruction Link");
        }
        return new PgReqList(driver);
    }

    /* This method is used to click on Signup Pennis For Heven */

    @FindBy(xpath = "//a[contains(@href, '/userpg/req/add-pfh')]")
    WebElement signupPennisForHeven;

    @Step("Clicking on your Signup Pennis For Heven")
    public PgOverview clickSignupPennisForHeven() {
        try {
            LOGGER.info("Clicked On Signup Pennis For Heven From User Side");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(signupPennisForHeven));
            signupPennisForHeven.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on Signup Pennis For Heven Link", e);
            this.takeScreenshot("signupPennisForHeven");
        }
        return this;
    }

    @FindBy(xpath = "//*[@href='/adminpg/req']")
    WebElement clickOnPayrollInstruction;

    @Step("Clicking On  Payroll Giving Request")
    public AdminPgInstruction clickOnPayrollInstruction() {
        try {
            LOGGER.info("Clicked On Sumit Payroll Giving Request");
            WebDriverWait wait = new WebDriverWait(driver, 100);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnPayrollInstruction));
            clickOnPayrollInstruction.click();
        } catch (Exception e) {
            LOGGER.error("Exception" + e.getMessage());
            this.takeScreenshot("clickOnSubmitPayrollRequest");
        }
        return new AdminPgInstruction(driver);
    }

    @FindBy(xpath = "//*[@href='/adminpg/schedule']")
    WebElement clickOnScheduleLink;

    @Step("Click On Schedule Link")
    public PgSchedule clickOnSchedulePage() {
        try {
            LOGGER.info("Click On Schedule Link Method");
            WebDriverWait wait = new WebDriverWait(driver, 100);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnScheduleLink));
            clickOnScheduleLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception" + e.getMessage());
            this.takeScreenshot("clickOnSchedulePage()");
        }
        return new PgSchedule(driver);
    }
}
