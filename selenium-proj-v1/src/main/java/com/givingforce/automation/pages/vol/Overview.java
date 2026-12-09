package com.givingforce.automation.pages.vol;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.pages.bi.BIHome;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

/**
 * Project Name : com.givingforce Author : Rajesh Patil Version : V1.0 Date of
 * Creation : 12-Feb-18 Modification History : Date of change : 12-Feb-18
 * Version : V1.1 Usage : This class is used for Overview Page (Shared
 * Opportunity) in volunteering module changed function : def func1 change
 * description : Modified By :
 */

public class Overview extends BasePage {

    Logger LOGGER = Logger.getLogger(Overview.class);

    @FindBy(partialLinkText = "Volunt")
    WebElement volLink;

    public Overview(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @Step("Opening Overview Page")
    public Overview openOverviewPage() throws InterruptedException {
        LOGGER.info("Inside openOverviewPage ");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(volLink));
        volLink.click();
        return this;
    }

    @Step("Clicking on Reserved Individual Opportunity")
    public AddOwnOpportunity clickOnReservedIndOpp() throws InterruptedException {
        LOGGER.info("Inside clickOnReservedIndOpp");
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/add-own/type/I");
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnReservedIndOpp");
        }
        return new AddOwnOpportunity(driver);

    }

    @Step("Clicking on Reserved Team Opportunity")
    public AddOwnOpportunity clickOnReservedTeamOpp() throws InterruptedException {
        LOGGER.info("Inside clickOnReservedTeamOpp");
        driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/add-own/type/T");
        return new AddOwnOpportunity(driver);
    }

    @Step("Click on Admin Closed CMT Link")
    public AdminVolTest clickOnClosedCMT() throws InterruptedException {
        Thread.sleep(1000);
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/opp/add/type/C/private/Y");
            Thread.sleep(1000);
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnClosedCMT");
        }
        return new AdminVolTest(driver);
    }

    @Step("Clicking on Open Individual Opportunity")
    public SharedOpportunity clickOnOpenIndOpp() throws InterruptedException {
        Thread.sleep(1000);
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/add/type/I");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnOpenIndOpp");
        }
        Thread.sleep(1000);

        return new SharedOpportunity(driver);
    }

    @Step("Clicking on Open Team Opportunity")
    public SharedOpportunity clickOnOpenTeamOpp() throws InterruptedException {

        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/add/type/T");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnPrivateIndOpp");
        }
        return new SharedOpportunity(driver);
    }

    @Step("Clicking on Individual Opportunity")
    public ContentRecordOpportunity clickOnIndLink1() throws InterruptedException {
        Thread.sleep(1000);
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/record/type/I");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnIndLink1");
        }
        Thread.sleep(1000);
        return new ContentRecordOpportunity(driver);
    }

    @Step("Clicking on Team Opportunity")
    public ContentRecordOpportunity clickOnTeamLink() throws InterruptedException {
        Thread.sleep(1000);
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/record/type/T");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnRecordTeamLink");
        }
        Thread.sleep(3000);
        return new ContentRecordOpportunity(driver);
    }

    @Step("Clicking on Open Team Opportunity")
    public SharedOpportunity clickOnPrivateCMT() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/add/type/C/private/Y");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnPrivateCMT");
        }

        return new SharedOpportunity(driver);
    }

    @Step("Clicking on Open Team Opportunity")
    public SharedOpportunity clickOnPublicCMT() throws InterruptedException {
        Thread.sleep(1000);
        driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/add/type/C");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new SharedOpportunity(driver);
    }

    @FindBy(xpath = "//div[@class='account col-sm-4']/p/a[2]")
    WebElement switchToadminLink;

    @Step("Switching to Admin side")
    public AddOwnOpportunity clickOnSwitchAdmin() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 3000);
        wait.until(ExpectedConditions.elementToBeClickable(switchToadminLink));
        switchToadminLink.click();
        return new AddOwnOpportunity(driver);
    }

    @Step("Clicking on Admin View All Opportunities")

    public AddOwnOpportunity clickOnAdminOpp() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/opp/search");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnAdminOpp");
        }
        LOGGER.info("Return AddOwnOpportunity Pages");
        return new AddOwnOpportunity(driver);
    }

    @Step("Clicking on Admin Search Application")
    public AdminVolTest clickOnApplicationSearch() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/application");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnApplicationSearch");
        }

        return new AdminVolTest(driver);
    }

    @Step("Clicking on Search Opportunities")
    public SharedOpportunity clickOnSharedSearchOpp() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/opp/search");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnSharedSearchOpp");
        }
        return new SharedOpportunity(driver);
    }

    @Step("Clicking on Your Volunteering")
    public AddOwnOpportunity clickOnYourVolunteering() {
        LOGGER.info("Inside clickOnYourVolunteering");
        try {
            driver.get(TestConfig.getProperty("application_url") + "/uservol/application/list-all");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnYourVolunteering");
        }
        return new AddOwnOpportunity(driver);
    }

    @Step("Clicking on adminside Search Opportunities")

    public AddOwnOpportunity clickOnadminsearch() {
        LOGGER.info("Inside clickOnadminsearch");
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/opp/search");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnadminsearch");
        }
        return new AddOwnOpportunity(driver);
    }

    @Step("Click on Admin CMT Link")
    public AdminVolTest clickOnCMT() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/opp/add/type/C");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnCMT");
        }
        return new AdminVolTest(driver);
    }

    @Step("Click on Admin IND Link")
    public AdminVolTest clickOnIND() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/opp/add/type/I");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnIND");
        }
        return new AdminVolTest(driver);
    }

    @Step("Click on Admin EMT Link")
    public AdminVolTest clickOnEMT() {
        try {
            driver.get(TestConfig.getProperty("application_url") + "/adminvol/opp/add/type/E");
            if (checkAccessWarningExists()) {
                verifyAccessArea();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnEMT");
        }
        return new AdminVolTest(driver);
    }

    @Step("Clicking on program rule")
    public AdminVolTest clickOnrule() {
        driver.get(TestConfig.getProperty("application_url") + "/admin/rule");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new AdminVolTest(driver);
    }

    @Step("Clicking on program Limit")
    public AdminVolTest clickOnLimit() {
        driver.get(TestConfig.getProperty("application_url") + "/admin/rule/limit");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new AdminVolTest(driver);
    }

    /*
     *
     * Click on Reports Link.**@return the BIHome
     *
     * class instance.*@throws InterruptedException
     */
    public BIHome clickReportsLink() throws InterruptedException {
        // reports.click();
        driver.get(TestConfig.getProperty("application_url") + "/admin/bi");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new BIHome(driver);
    }

    /**
     * This method is used to switch to Employee area
     */
    @FindBy(css = "a[href*='admin/index/switch']")
    WebElement switchToEmpLink;

    public void clickOnSwitchEmp() {
        WebDriverWait wait = new WebDriverWait(driver, 3000);
        if (driver.findElements(By.cssSelector("a[href*='admin/index/switch']")).size() != 0) {
            wait.until(ExpectedConditions.elementToBeClickable(switchToEmpLink));
            switchToEmpLink.click();
        }
    }

    @FindBy(xpath = "//a[@href='/adminvol/application/overview']")
    WebElement volunterringLink;

    @Step("clicking on volunteering link from admin side")
    public void clickOnVolLink() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1500);
        LOGGER.info("clicking on link from admin side");
        wait.until(ExpectedConditions.elementToBeClickable(volunterringLink));
        volunterringLink.click();
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        Thread.sleep(1000);
    }

    @FindBy(xpath = "//a[@href='/uservol/application/overview']")
    WebElement volenteringLink;

    @Step("clicking on vol link from user side")
    public void clickVolLink() {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(volenteringLink));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            volenteringLink.sendKeys("");
            volenteringLink.click();
        } else {
            volenteringLink.click();
        }
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
    }

    @FindBy(xpath = "//*[@id='bs-example-navbar-collapse-1']/div[1]/ul/li[4]/a")
    WebElement adminVolLink;

    @Step("Clicking on vol link from admin side")
    public void clickOnAdminVolLink() throws InterruptedException {
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(adminVolLink));
        adminVolLink.click();
        Thread.sleep(1000);
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
    }
}
