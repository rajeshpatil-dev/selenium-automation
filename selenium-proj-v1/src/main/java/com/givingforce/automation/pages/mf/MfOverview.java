package com.givingforce.automation.pages.mf;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class MfOverview extends BasePage {
    Logger LOGGER = Logger.getLogger(MfOverview.class);

    public MfOverview(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(partialLinkText = "Matched")
    WebElement mfModule;

    @Step("Opening MF Module Page")
    public MfOverview openOverviewPage() throws InterruptedException {
        try {
            LOGGER.info("Inside Open OverviewPage");
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(mfModule));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                mfModule.sendKeys("");
                mfModule.click();
            } else {
                mfModule.click();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("openOverviewPage");
        }
        return this;
    }

    @FindBy(xpath = "//p//*[@href='/usermf/app/add']")
    WebElement clickOnMatchLink;

    @Step("Click On Apply For Match Link")
    public UserSideMfApp clickOnApplyForMatchLinkFromUserSide() {
        LOGGER.info("Inside click On apply for match link");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnMatchLink));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                clickOnMatchLink.sendKeys("");
                clickOnMatchLink.click();
            } else {
                clickOnMatchLink.click();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("clickOnApplyForMatchLink");
        }
        return new UserSideMfApp(driver);
    }

    @FindBy(xpath = "//*[@href='/adminmf/rule/limit']")
    WebElement clickOnLimitLink;

    public AdminLimit openAdminSideLimitPage() {
        LOGGER.info("Inside Open AdminSide LimitPage");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnLimitLink));
            clickOnLimitLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("openAdminSideLimitPage");
        }
        return new AdminLimit(driver);
    }

    @FindBy(xpath = "//*[contains(text(),'Applications')]")
    WebElement clickOnApplicationLink;

    @Step("Clicking On Admin Side Application Page")
    public AdminSideMfApp openApplicationPage() {
        LOGGER.info("Inside Open Admin Side MatchingApplication Page");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnApplicationLink));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                clickOnApplicationLink.sendKeys("");
                clickOnApplicationLink.click();
            } else {
                clickOnApplicationLink.click();
            }
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("openApplicationPage");
        }
        return new AdminSideMfApp(driver);
    }

    @FindBy(xpath = "//*[@href='/adminmf/rule']")
    WebElement clickOnRuleLink;

    @Step("Clicking On Admin Side Rule  Page")
    public AdminRule openRulePage() {
        LOGGER.info("Inside Open Rule Page");
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.elementToBeClickable(clickOnRuleLink));
            clickOnRuleLink.click();
        } catch (Exception e) {
            LOGGER.error("Exception is" + e.getMessage());
            this.takeScreenshot("openRulePage");
        }
        return new AdminRule(driver);
    }
    
    @Step("Clicking on program Limit")
    public AdminRule clickOnMFLimit() {
        driver.get(TestConfig.getProperty("application_url") + "/adminmf/rule/limit");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new AdminRule(driver);
    }

    @FindBy(xpath = "//a[@href='/adminmf/app/employee']")
    WebElement createNewLink;

    @Step("Click On Create New Link")
    public AdminSideMfApp clickOnCreateNewLink() {
        LOGGER.info("Inside Click New Link Method");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(createNewLink));
        createNewLink.click();
        return new AdminSideMfApp(driver);
    }
    
    @Step("Clicking on program Rule")
    public AdminRule clickOnRulesPage() {
        driver.get(TestConfig.getProperty("application_url") + "/adminmf/rule");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new AdminRule(driver);
    }
    
    @Step("Clicking add program Rule")
    public AdminRule clickOnMFAddProgram() {
        driver.get(TestConfig.getProperty("application_url") + "/adminmf/rule/add");
        if (checkAccessWarningExists()) {
            verifyAccessArea();
        }
        return new AdminRule(driver);
    }

    @FindBy(xpath = "//a[contains(text(),'Overview')]")
    WebElement clickOnOverViewBtn;

    @Step("Click On Overview Page")
    public MfOverview openAppOverViewPage() {
        LOGGER.info("Inside Open Overview Page");
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(clickOnOverViewBtn));
        clickOnOverViewBtn.click();
        return new MfOverview(driver);
    }

    @Step("Verify MF Application Count On Overview Page")
    public String verifyMFAppCount() {
        String applicationTxt = driver.findElement(By.xpath("//*[@class='dashboard ']/div[2]//div//div[1]/h4"))
                .getText();
        LOGGER.info("Application Text" + applicationTxt);
        String arr[] = applicationTxt.split(" ");
        LOGGER.info("Applications Count" + arr[0]);
        return arr[0];
    }
}
