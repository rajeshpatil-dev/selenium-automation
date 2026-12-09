package com.givingforce.automation.pages.cd;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class CdOverview extends BasePage {
    Logger LOGGER = Logger.getLogger(CdOverview.class);

    public CdOverview(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    /* This method is used to click on Corporate Donation Module */

    @FindBy(xpath = "//a[contains(@href,'cd/app/overview')]")
    WebElement cdmodule;

    @Step("Opening Corporate Donation Module Page")
    public CdOverview openCDOverviewPage() {
        try {
            LOGGER.info("Clicked On Payroll Giving Module Link");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(cdmodule));
            cdmodule.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on Payroll Giving Moduel", e);
            this.takeScreenshot("Click on Payroll Module()");
        }
        return this;
    }

    /* This method is used to Apply to New Corporate Donation from user side */

    @FindBy(xpath = "//a[contains(@href, 'usercd/app/add')]")
    WebElement applyToCD;

    @Step("Opening Apply To CD Corporate Donation Module Page")
    public CdApplyRecord openApplyToCD() {
        try {
            LOGGER.info("Clicked On apply To Corporate Donation");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(applyToCD));
            applyToCD.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on apply To Corporate Donation", e);
            this.takeScreenshot("Click on applyToCD()");
        }
        return new CdApplyRecord(driver);
    }

    /* This method is used to active List Corporate Donation from user side */

    @FindBy(xpath = "//a[contains(@href, 'usercd/app/list/status/A')]")
    WebElement activeList;

    @Step("Opening Apply To CD Corporate Donation Module Page")
    public CdActiveList clickCDActiveList() {
        try {
            LOGGER.info("Clicked On apply To Corporate Donation");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(activeList));
            activeList.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on activeList To Corporate Donation", e);
            this.takeScreenshot("Click on CDactiveList()");
        }
        return new CdActiveList(driver);
    }

    /* This method is used to Cancel List Corporate Donation from user side */

    @FindBy(xpath = "//a[contains(@href, 'usercd/app/list/status/C')]")
    WebElement cancelList;

    @Step("Opening Apply To CD Corporate Donation Module Page")
    public CdCancelledList clickCDCancelList() {
        try {
            LOGGER.info("Clicked On cancel List To Corporate Donation");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(cancelList));
            cancelList.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on cancel List To Corporate Donation", e);
            this.takeScreenshot("Click on CDCancelledeList()");
        }
        return new CdCancelledList(driver);
    }

    @FindBy(xpath = "//a[@href='/admincd/app/employee']")
    WebElement createNewLink;

    @Step("Opening Create New Page From Admin Side")
    public AdminCdCreateNew clickOnCreateNewLink() {
        try {
            LOGGER.info("Inside Click On Create New Link");
            WebDriverWait wait = new WebDriverWait(driver, 500);
            wait.until(ExpectedConditions.elementToBeClickable(createNewLink));
            createNewLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception Got while clicking on Create New Link", e);
            this.takeScreenshot("clickOnCreateNewLink()");
        }
        return new AdminCdCreateNew(driver);
    }

    @FindBy(xpath = "//a[@href='/admincd/app']")
    WebElement clickOnApplicationLink;

    @Step("Opening CD Application From Admin Side")
    public AdminCdApplication clickOnApplicationLink() {
        try {
            LOGGER.info("Inside Click On Application Link");
            WebDriverWait wait = new WebDriverWait(driver, 500);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnApplicationLink));
            clickOnApplicationLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception ", e);
            this.takeScreenshot("clickOnApplicationLink()");
        }
        return new AdminCdApplication(driver);
    }

}
