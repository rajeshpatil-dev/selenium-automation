package com.givingforce.automation.pages.vg;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class AdminRule extends BasePage {
	Logger log = Logger.getLogger(AdminRule.class);
	SoftAssert softAssertion = new SoftAssert();
	
	public AdminRule(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//input[@name='name']")
    WebElement ruleName;

	/*
	 * This function is to Enter Program rule Name
	 */
    @Step("Enter Program rule Name")
    public void enterRuleName(String name) {
        log.info("Prgram rule name" + name);
        ruleName.clear();
        ruleName.sendKeys(name);
    }
    
    @FindBy(xpath = "//textarea[@name='description']")
    WebElement ruleDesc;

    /*
     * This function is to Enter rule Description
     */
    @Step("Enter rule Description")
    public void enterRuleDesc(String desc) {
        log.info("Prgram rule name" + desc);
        ruleDesc.clear();
        ruleDesc.sendKeys(desc);
    }
    
    @FindBy(xpath = "//input[@id='min_team_size']")
    WebElement teamSizeLocator;
    
    @FindBy(xpath = "//input[@id='min_raised_amount']")
    WebElement minGrantLocator;
    
    @FindBy(xpath = "//input[@id='max_raised_amount']")
    WebElement maxGranteLocator;
    
    /*
     * This function is to Enter requested grants
     */
    @Step("Enter requested grants")
    public void requestGrant(String teamSize, String minGrant, String maxGrant) {
    	try {
    		WebDriverWait wait = new WebDriverWait(driver, 10);
    		wait.until(ExpectedConditions.visibilityOf((teamSizeLocator)));
    		teamSizeLocator.sendKeys(teamSize);
    		log.info("Team size entered: " + teamSize);
    		wait.until(ExpectedConditions.visibilityOf((minGrantLocator)));
    		minGrantLocator.sendKeys(minGrant);
    		log.info("Min grant entered: " + minGrant);
    		wait.until(ExpectedConditions.visibilityOf((maxGranteLocator)));
    		maxGranteLocator.sendKeys(maxGrant);
    		log.info("Max grant entered: " + maxGrant);
    	} catch (Exception e) {
    		this.takeScreenshot("requestGrant");
    		log.error("requestGrant  :" + e.getMessage());
    		Assert.fail("Exception occurred");
    	}
    }
    
    /*
     * This function is to Enter the fixed and max match amounts
     */
    @Step("Enter the fixed and max match amounts")
    public void enterAmount(String fixedAmount, String maxMatch) {
    	try {
    		WebDriverWait wait = new WebDriverWait(driver, 10);
    		wait.until(ExpectedConditions.visibilityOf((fixedAmountLocator)));
    		fixedAmountLocator.sendKeys(fixedAmount);
    		String textFixedAmount = fixedAmountLocator.getAttribute("value");
    		softAssertion.assertTrue(!textFixedAmount.isEmpty(), "Value is entered");
    		log.info("Fixed amount entered: " + fixedAmount);
    		wait.until(ExpectedConditions.visibilityOf((maxMatchLocator)));
    		maxMatchLocator.sendKeys(maxMatch);
    		String textmaxMatchLocator = fixedAmountLocator.getAttribute("value");
    		softAssertion.assertTrue(!textmaxMatchLocator.isEmpty(), "Value is entered");
    		log.info("Max match entered: " + maxMatch);
    	} catch (Exception e) {
    		this.takeScreenshot("enterAmount");
    		log.error("enterAmount  :" + e.getMessage());
    		Assert.fail("Exception occurred");
    	}
    }
    
    @FindBy(xpath = "//input[@id='fixed_match_amount']")
    WebElement fixedAmountLocator;
    
    @FindBy(xpath = "//input[@name='max_match_amount']")
    WebElement maxMatchLocator;
    
    @FindBy(xpath = "//input[@id='variable_match_amount2']")
    WebElement ratioCheckboxLocator;
    
    @FindBy(xpath = "//input[@name='variable_match_amount_ratio']")
    WebElement ratioAmountLocator;
    
    @FindBy(xpath = "//input[@id='variable_match_amount3']")
    WebElement ratioSteppedCheckboxLocator;
    
    @FindBy(xpath = "//input[@name='0-stepped_ratio_end']")
    WebElement steppedRatioEndLocator;
    
    @FindBy(xpath = "//input[@name='0-stepped_ratio_match']")
    WebElement steppedRatioMatchLocator;
    
    @FindBy(xpath = "//input[@id='variable_match_amount4']")
    WebElement fixedSteppedCheckboxLocator;
    
    @FindBy(xpath = "//input[@name='0-stepped_fixed_end']")
    WebElement fixedSteppedEndLocator;
    
    @FindBy(xpath = "//input[@name='0-stepped_fixed_match']")
    WebElement fixedSteppedMatchLocator;
    
    @FindBy(xpath = "//input[@id='variable_match_amount1' ]")
    WebElement noneCheckboxLocator;
    
    /*
     * This function is select the ratio
     */
    @Step("Enter ratio")
    public void enterRatio(String variableAmountType, String variableAmount, String ratioAmount, String steppedRatioMatch, String steppedFixedMatch) {
    	try {
    		WebDriverWait wait = new WebDriverWait(driver, 10);
    		wait.until(ExpectedConditions.visibilityOf((fixedAmountLocator)));
    		if (variableAmountType.equalsIgnoreCase("Ratio")) {
    			wait.until(ExpectedConditions.elementToBeClickable(ratioCheckboxLocator));
    			ratioCheckboxLocator.click();
    			wait.until(ExpectedConditions.visibilityOf((ratioAmountLocator)));
    			ratioAmountLocator.sendKeys(ratioAmount);
    		}
/*
 * The code below is commented because this functionality does not work on the portal also it is not used by the clients.
 * Once the issue is addressed and fixed, this code should be uncommented. 
*/
//    		    	else if (variableAmountType.equalsIgnoreCase("Stepped ratio")) {
//    		    		wait.until(ExpectedConditions.elementToBeClickable(ratioSteppedCheckboxLocator));
//    		    		ratioSteppedCheckboxLocator.click();
//    		    		wait.until(ExpectedConditions.visibilityOf((steppedRatioEndLocator)));
//    		    		steppedRatioEndLocator.sendKeys(steppedRatioEnd);
//    		    		wait.until(ExpectedConditions.visibilityOf((steppedRatioMatchLocator)));
//    		    		steppedRatioMatchLocator.sendKeys(steppedRatioMatch);
//    		    	}
//    		    	else if (variableAmountType.equalsIgnoreCase("Stepped fixed")) {
//    		    		wait.until(ExpectedConditions.elementToBeClickable(fixedSteppedCheckboxLocator));
//    		    		fixedSteppedCheckboxLocator.click();
//    		    		wait.until(ExpectedConditions.visibilityOf((fixedSteppedEndLocator)));
//    		    		fixedSteppedEndLocator.sendKeys(steppedFixedEnd);
//    		    		wait.until(ExpectedConditions.visibilityOf((fixedSteppedMatchLocator)));
//    		    		fixedSteppedMatchLocator.sendKeys(steppedFixedMatch);
//    		    	}
    		else {
    			wait.until(ExpectedConditions.elementToBeClickable(noneCheckboxLocator));
    			noneCheckboxLocator.click();
    		}
    	} catch (Exception e) {
    		this.takeScreenshot("enterRatio");
    		log.error("enterRatio  :" + e.getMessage());
    		Assert.fail("Exception occurred");
    	}
    }
    
    /*
     * This function is to select payment mechanism
     */
    @Step("Set Payment Mechanism")
    public void selectPaymentMechanism(String paymentMechanismType) {
    	try {
    		Select paymentMechanismLocator = new Select(driver.findElement(By.xpath("//select[@id='payment_method_id']")));
   			paymentMechanismLocator.selectByVisibleText(paymentMechanismType);
    	} catch (Exception e) {
    		this.takeScreenshot("selectPaymentMechanism");
    		log.error("selectPaymentMechanism  :" + e.getMessage());
    		Assert.fail("Exception occurred");
    	}
    }
    
    @FindBy(xpath = "//input[@id='status']")
    WebElement statuscheckBox;

    /*
     * This function is to set rule as active
     */
    @Step("Set rule status as active")
    public void clickOnRuleStatus() throws InterruptedException {
    	try {
    		Actions action = new Actions(driver);
    		action.moveToElement(statuscheckBox).build().perform();
    		Thread.sleep(1000);
    		statuscheckBox.click();
    		softAssertion.assertTrue(statuscheckBox.isSelected(), "Checkbox is selected");
    		log.info("Rule is active now");
    	} catch (Exception e) {
    		this.takeScreenshot("clickOnRuleStatus");
    		log.error("clickOnRuleStatus  :" + e.getMessage());
    		Assert.fail("Exception occurred");
    	}
    }
    
    /*
     * This function is to verify success message
     */
    @Step("Verify Success message on page")
    public void verifySuccessmsg(String msg) {
    	try {
    		String actualMsg = driver.findElement(By.xpath("//div[contains(@class,'alert')]")).getText();
    		log.info("Actual message is" + actualMsg);
    		Assert.assertTrue(actualMsg.equals(msg));
    	} catch (Exception e) {
    		this.takeScreenshot("verifySuccessmsg");
    		log.error("verifySuccessmsg  :" + e.getMessage());
    		Assert.fail("Exception occurred");
    	}
    }
}
