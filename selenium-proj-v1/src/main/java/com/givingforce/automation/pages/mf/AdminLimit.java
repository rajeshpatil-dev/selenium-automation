package com.givingforce.automation.pages.mf;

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
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminLimit extends BasePage {
    Logger log = Logger.getLogger(AdminLimit.class);

    /* Constructor */
    public AdminLimit(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    SoftAssert softAssert = new SoftAssert();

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
            log.info("Entered the count soft limit");
            wait.until(ExpectedConditions.visibilityOf(employeeCountHardLimit));
            employeeCountHardLimit.clear();
            employeeCountHardLimit.sendKeys(countHardLimit);
            log.info("Entered the count hard limit");
            wait.until(ExpectedConditions.visibilityOf(employeeMoneySoftLimit));
            employeeMoneySoftLimit.clear();
            employeeMoneySoftLimit.sendKeys(moneySoftLimit);
            log.info("Entered the money soft limit");
            wait.until(ExpectedConditions.visibilityOf(employeeMoneyHardLimit));
            employeeMoneyHardLimit.clear();
            employeeMoneyHardLimit.sendKeys(moneyHardLimit);
            log.info("Entered the money hard limit");
            wait.until(ExpectedConditions.elementToBeClickable(copyLimitsBtn));
            copyLimitsBtn.click();
            log.info("Clicked on copy to others link");
        } catch (Exception e) {
            this.takeScreenshot("updateEmployeeMatchingLimits");
            log.error("updateEmployeeMatchingLimits  :" + e.getMessage());
        }
    }

    @FindBy(xpath = "//input[@id='1-S-value']")
    WebElement softAmount;

    @FindBy(xpath = "//input[@id='1-S-app_count']")
    WebElement softApps;

    @FindBy(xpath = "//input[@id='1-S-value_all']")
    WebElement softAllEmp;

    @FindBy(xpath = "//input[@id='1-H-value']")
    WebElement hardAmount;

    @FindBy(xpath = "//input[@id='1-H-app_count']")
    WebElement hardApps;

    @FindBy(xpath = "//input[@id='1-H-value_all']")
    WebElement hardAllEmp;

    /*
     * This function is for entering the soft limit settings
     */
    @Override
    @Step("Enter the soft and hard limit settings")
    public void softLimitSetting(String softAmountValue, String softAppsValue, String softAllEmpValue,
            String softFrequencyValue) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(softAmount));
            log.info("Cleared soft amount");
            softAmount.clear();
            log.info("Cleared soft amount");
            softAmount.sendKeys(softAmountValue);
            log.info("Entered the amount soft limit");
            wait.until(ExpectedConditions.visibilityOf(softApps));
            softApps.clear();
            log.info("Cleared soft apps");
            softApps.sendKeys(softAppsValue);
            log.info("Entered the apps soft limit");
            wait.until(ExpectedConditions.visibilityOf(softAllEmp));
            softAllEmp.clear();
            log.info("Cleared soft all emp");
            softAllEmp.sendKeys(softAllEmpValue);
            log.info("Entered the soft amount of all employees");
            if (softFrequencyValue.equalsIgnoreCase("Month")) {
                Select softFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-S-period']")));
                softFrequency.selectByVisibleText("Month");
                log.info("Selected the soft frequency: " + softFrequencyValue);
            } else if (softFrequencyValue.equalsIgnoreCase("Year")) {
                Select softFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-S-period']")));
                softFrequency.selectByVisibleText("Year");
                log.info("Selected the soft frequency: " + softFrequencyValue);
            }
        } catch (Exception e) {
            this.takeScreenshot("softlimitSetting");
            log.error("softlimitSetting  :" + e.getMessage());
        }
    }

    /*
     * This function is for entering the hard limit settings
     */
    @Override
    @Step("Enter the soft and hard limit settings")
    public void hardLimitSetting(String hardAmountValue, String hardAppsValue, String hardAllEmpValue,
            String hardFrequencyValue) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(hardAmount));
            hardAmount.clear();
            log.info("Cleared hard amount");
            hardAmount.sendKeys(hardAmountValue);
            log.info("Entered the amount hard limit");
            wait.until(ExpectedConditions.visibilityOf(hardApps));
            hardApps.clear();
            log.info("Cleared hard apps");
            hardApps.sendKeys(hardAppsValue);
            log.info("Entered the apps hard limit");
            wait.until(ExpectedConditions.visibilityOf(hardAllEmp));
            hardAllEmp.clear();
            log.info("Cleared hard all employees");
            hardAllEmp.sendKeys(hardAllEmpValue);
            log.info("Entered the hard amount of all employees");
            if (hardFrequencyValue.equalsIgnoreCase("Month")) {
                Select hardFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-H-period']")));
                hardFrequency.selectByVisibleText("Month");
                log.info("Selected the hard frequency: " + hardFrequencyValue);
            } else if (hardFrequencyValue.equalsIgnoreCase("Year")) {
                Select hardFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-H-period']")));
                hardFrequency.selectByVisibleText("Year");
                log.info("Selected the hard frequency: " + hardFrequencyValue);
            }
        } catch (Exception e) {
            this.takeScreenshot("softlimitSetting");
            log.error("softlimitSetting  :" + e.getMessage());
        }
    }

    @FindBy(xpath = "//input[@id='M-S-value']")
    WebElement softGlobalLimit;

    @FindBy(xpath = "//input[@id='M-H-value']")
    WebElement hardGlobalLimit;

    @FindBy(xpath = "//input[@class='btn btn-primary' and @type='submit']")
    WebElement updateLimitsBtn;

    /*
     * This function is for entering soft MF global limit
     */
    @Step("Enter MF global limit")
    public void updateSoftMFGlobalLimits(String softLimitValue, String softLimitFrequencyValue) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(softGlobalLimit));
            softGlobalLimit.clear();
            softGlobalLimit.sendKeys(softLimitValue);
            log.info("Entered the global soft limit");
            if (softLimitFrequencyValue.equalsIgnoreCase("Month")) {
                Select softFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-S-period']")));
                softFrequency.selectByVisibleText("Month");
                log.info("Selected the global soft frequency");
            } else if (softLimitFrequencyValue.equalsIgnoreCase("Year")) {
                Select softFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-S-period']")));
                softFrequency.selectByVisibleText("Year");
                log.info("Selected the global soft frequency");
            }
        } catch (Exception e) {
            this.takeScreenshot("updatesoftMFGlobalLimits");
            log.error("updatesoftMFGlobalLimits  :" + e.getMessage());
        }
    }

    /*
     * This function is for entering hard MF global limit
     */
    @Step("Enter MF global limit")
    public void updateHardMFGlobalLimits(String hardLimitValue, String hardLimitFrequencyValue) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 10);
            wait.until(ExpectedConditions.visibilityOf(hardGlobalLimit));
            hardGlobalLimit.clear();
            hardGlobalLimit.sendKeys(hardLimitValue);
            log.info("Entered the global hard limit");
            if (hardLimitFrequencyValue.equalsIgnoreCase("Month")) {
                Select hardFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-H-period']")));
                hardFrequency.selectByVisibleText("Month");
                log.info("Selected the global hard frequency");
            } else if (hardLimitFrequencyValue.equalsIgnoreCase("Year")) {
                Select hardFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-H-period']")));
                hardFrequency.selectByVisibleText("Year");
                log.info("Selected the global hard frequency");
            }
        } catch (Exception e) {
            this.takeScreenshot("updatehardMFGlobalLimits");
            log.error("updatehardMFGlobalLimits  :" + e.getMessage());
        }
    }

    @FindBy(xpath = "//div[@class='alert alert-success' and @id='cmsg_1']")
    WebElement updateSuccessMsg;

    /*
     * Save the MF limits
     */
    @Step("Save the MF limits")
    public void submitMFLimits(String updateLimitsMsg) {
        try {
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.elementToBeClickable(updateLimitsBtn));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                updateLimitsBtn.sendKeys("");
                updateLimitsBtn.click();
            } else {
                updateLimitsBtn.click();
            }
            log.info("Clicked on update limits");
            wait.until(ExpectedConditions.elementToBeClickable(updateSuccessMsg));
            log.info("Update limits success msg: " + updateSuccessMsg);
            softAssert.assertEquals(updateSuccessMsg.getText(), updateLimitsMsg);
        } catch (Exception e) {
            this.takeScreenshot("submitMFLimits");
            log.error("submitMFLimits  :" + e.getMessage());
        }
    }

    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div[2]/div//div[2]//input")
    WebElement softAmtPerEmp;
    @FindBy(xpath = "//a[@id='addProgLimit']/../../../../following-sibling::tr//div[3]//div[2]//input")
    WebElement hardAmtPerEmp;

    @Step("Enter Limit For Amount Per Employee")
    public void enterLimitForAmtPerEmp(String softAmt, String hardAmt) {
        log.info("Soft Limit For Amount Per Employee" + softAmt);
        softAmtPerEmp.sendKeys(softAmt);
        log.info("Hard Limit For Amount Per Employee" + softAmt);
        hardAmtPerEmp.sendKeys(hardAmt);
    }

    @Step("Verify Limit Updated Or Not")
    private void verifyUpdateLimitMsg(String msg) {
        log.info("Update Limit Msg " + msg);
        Assert.assertTrue(msg.equalsIgnoreCase(
                driver.findElement(By.xpath("//*[contains(@class,'alert-success')]//span")).getText()));

    }

    @FindBy(xpath = "//*[@value='Update limits']")
    WebElement updateLimit;

    @Step("Click On Update Limit Button")
    public void clickOnUpdateLimit(String msg) {
        log.info("Inside Click On submit Button");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(updateLimit));
        if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
            updateLimit.sendKeys("");
            updateLimit.click();
        } else {
            updateLimit.click();
        }
        verifyUpdateLimitMsg(msg);
    }
}
