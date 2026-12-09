package com.givingforce.automation.pages.mf;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminRule extends BasePage {

    Logger log = Logger.getLogger(AdminRule.class);

    SoftAssert softAssert = new SoftAssert();

    public AdminRule(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//input[@id='min_raised_amount']")
    WebElement minAmountRaised;
    
    @FindBy(xpath = "//input[@id='max_raised_amount']")
    WebElement maxAmountRaised;
    
    @FindBy(xpath = "//input[@id='min_raised_time']")
    WebElement minTimeVolunteered;
    
    @FindBy(xpath = "//input[@id='max_raised_time']")
    WebElement maxTimeVolunteered;
    
    @FindBy(xpath = "//input[@id='time-or-money1']")
    WebElement selectMoneyRule;
    
    @FindBy(xpath = "//input[@id='time-or-money2']")
    WebElement selectTimeRule;
    
    @FindBy(xpath = "//div[@class='form-group  ']/label")
    WebElement whatLocator;

    /*
    * This function is for selecting a rule type in MF
    */
    @Step("Selecting MF rule type")
    public void selectRuleType(String ruleType, String minAmount, String maxAmount, String minTime, String maxTime) {
    	try{
    		log.info("In creating MF prog rule function");
    		WebDriverWait wait = new WebDriverWait(driver, 10);
    		if (ruleType.equalsIgnoreCase("money")) {
    			wait.until(ExpectedConditions.visibilityOf(selectMoneyRule));
    			selectMoneyRule.click();
    			Thread.sleep(3000);
    			wait.until(ExpectedConditions.visibilityOf(minAmountRaised));
    			minAmountRaised.sendKeys(minAmount);
    			wait.until(ExpectedConditions.visibilityOf(maxAmountRaised));
    			Thread.sleep(3000);
    			maxAmountRaised.sendKeys(maxAmount);
    			Thread.sleep(3000);
    		} else if (ruleType.equalsIgnoreCase("time")) {
    			wait.until(ExpectedConditions.visibilityOf(selectTimeRule));
    			selectTimeRule.click();
    			Thread.sleep(3000);
    			wait.until(ExpectedConditions.visibilityOf(minTimeVolunteered));
    			minTimeVolunteered.sendKeys(minTime);
    			Thread.sleep(3000);
    			wait.until(ExpectedConditions.visibilityOf(maxTimeVolunteered));
    			maxTimeVolunteered.sendKeys(maxTime);
    			Thread.sleep(3000);
    		}
    	} catch (Exception e) {
    		takeScreenshot("selectRuleType");
    		softAssert.fail("Exception occurred");
    		log.error("selectRuleType : " + e.getMessage());
    	}
    	softAssert.assertAll();
    }

    /* This function is for selecting a rule type in MF  */
    @Step("Selecting MF rule type")
    public void selectRuleType(String ruleType) {
        try {
            log.info("In creating MF prog rule function");
            WebDriverWait wait = new WebDriverWait(driver, 10);
            if (ruleType.equalsIgnoreCase("money")) {
                wait.until(ExpectedConditions.visibilityOf(selectMoneyRule));
                selectMoneyRule.click();
                softAssert.assertTrue(whatLocator.isDisplayed(), "The what section is displayed");
                wait.until(ExpectedConditions.visibilityOf(minAmountRaised));
                minAmountRaised.sendKeys("50");
                wait.until(ExpectedConditions.visibilityOf(maxAmountRaised));
                maxAmountRaised.sendKeys("150");
            } else if (ruleType.equalsIgnoreCase("time")) {
                wait.until(ExpectedConditions.visibilityOf(selectTimeRule));
                selectTimeRule.click();
                softAssert.assertTrue(whatLocator.isDisplayed(), "The what section is displayed");
                wait.until(ExpectedConditions.visibilityOf(minTimeVolunteered));
                minTimeVolunteered.sendKeys("5");
                wait.until(ExpectedConditions.visibilityOf(maxTimeVolunteered));
                maxTimeVolunteered.sendKeys("15");
            }
        } catch (Exception e) {
            takeScreenshot("selectRuleType");
            softAssert.fail("Exception occurred");
            log.error("selectRuleType : " + e.getMessage());
        }
        softAssert.assertAll();
    }

    @FindBy(xpath = "//input[contains(@value,'new rule')]")
    WebElement addRuleBtn;

    public void clickOnAddRuleBtn() {
        WebDriverWait wait = new WebDriverWait(driver, 10);
        wait.until(ExpectedConditions.elementToBeClickable(addRuleBtn));
        addRuleBtn.click();
    }

    @FindBy(xpath = "//*[@id='coding_1_chzn']")
    WebElement coding1;
    @FindBy(css = "#coding_1_chzn_o_0")
    WebElement theme11;

    @Step("Click On Coding Tags")
    private void clickOnCodingTheme() {
        WebDriverWait wait = new WebDriverWait(driver, 30);
        if (isElementExists(By.xpath("//*[@id='coding_1_chzn'] "))) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='coding_1_chzn'] ")));
            log.info("Inside  Coding theme method");
            coding1.click();
        }
        if (isElementExists(By.cssSelector("#coding_1_chzn_o_0"))) {
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#coding_1_chzn_o_0")));
            log.info("Inside  Click On Coding theme method");
            theme11.click();
        }
    }

    @FindBy(css = ".chzn-results > li[id=coding_2_chzn_o_0]")
    WebElement programme2;

    @FindBy(css = "#coding_2_chzn")
    WebElement proginput;

    @Step("Click On Rule Program")
    private void clickOnPrgram() {
        WebDriverWait wait = new WebDriverWait(driver, 30);
        if (isElementExists(By.cssSelector("#coding_2_chzn"))) {
            log.info("Inside Click On Program Input");
            proginput.click();
        }
        if (isElementExists(By.cssSelector(".chzn-results > li[id=coding_2_chzn_o_0]"))) {
            wait.until(ExpectedConditions
                    .visibilityOfElementLocated(By.cssSelector(".chzn-results > li[id=coding_2_chzn_o_0]")));
            log.info("Inside Click On Program");
            programme2.click();
        }
    }

    @Step("Program Rule Coding ")
    public void CodingTags() {
        clickOnCodingTheme();
        clickOnPrgram();
    }

    @FindBy(xpath = "//*[@type='radio' and @value='M']")
    WebElement moneyBasedChkbx;
    @FindBy(xpath = "//*[@type='radio' and @value='T']")
    WebElement timeBasedChkbox;

    @Step("Click On Rule Type")
    public void clickOnRuleType(String ruleType) {
        log.info("Rule Type" + ruleType);
        if (ruleType.equalsIgnoreCase("Money")) {
            moneyBasedChkbx.click();
        } else if (ruleType.equalsIgnoreCase("Time")) {
            timeBasedChkbox.click();
        }
    }

    @FindBy(xpath = "//*[@id='fixed_match_amount']")
    WebElement fixedamount;

    @Step("Enter Fixed Amount")
    private void enterFixedAmount(String fixedAmount) {
        log.info("Fixed Amount" + fixedAmount);
        fixedamount.sendKeys(fixedAmount);
    }

    @FindBy(xpath = "//*[@id='variable_match_amount2']")
    WebElement ratioRadioBtn;
    @FindBy(xpath = "//*[@name='variable_match_amount_ratio']")
    WebElement variableAmtTxt;

    @Step("Enter Variable Amount")
    private void enterVariableAmount(String variableAmt) {
        log.info("Variable Amount" + variableAmt);
        ratioRadioBtn.click();
        variableAmtTxt.sendKeys(variableAmt);
    }

    @Step("Enter Match Amount")
    public void enterHowMuchAmtMatch(String matchAmtFlag, String fixedAmount, String variableAmt) {
        log.info("Match Amount Flag" + matchAmtFlag);
        if (matchAmtFlag.equalsIgnoreCase("Fixed")) {
            log.info("Inside Enter Fixed Amount");
            enterFixedAmount(fixedAmount);
        } else if (matchAmtFlag.equalsIgnoreCase("Variable")) {
            log.info("Inside Enter Variable Amount");
            ratioRadioBtn.click();
            variableAmtTxt.sendKeys(variableAmt);
        }
    }

    @FindBy(xpath = "//*[@name='is_participants_allowed']")
    WebElement isParticipantAllowed;

    @Step("Click On Is Participant Allowed CheckBox")
    public void clickOnParticipantChkBx(String isParticipntAllowed) throws InterruptedException {
        log.info(isParticipntAllowed);
        if (isParticipntAllowed.equalsIgnoreCase("Y")) {
            log.info("Inside Particiapnt allowed method");
            Actions action = new Actions(driver);
            if (!isParticipantAllowed.isSelected()) {
                action.moveToElement(isParticipantAllowed).build().perform();
                Thread.sleep(200);
                isParticipantAllowed.click();
            }
        }
    }
}
