/**
 *
 */
package com.givingforce.automation.pages.vg;

import java.util.List;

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

/**
 * @author rajeshpatil
 *
 */
public class VGAdminApplication extends BasePage{
	Logger LOGGER = Logger.getLogger(VGAdminApplication.class);

	public VGAdminApplication(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/**
	 * This method is used to click on Apply For Grant button by passing vol application number.
	 * @param volAppNumber
	 * @throws
	 * Written By: Rajesh Patil
	 * Date: 7/Jan/2019
	 */
	@Step ("Click on Apply For Grant Button")
	public void clickApplyForGrant(String volAppNumber) {
		try {
			LOGGER.info("In Method clickApplyForGrant");
			Thread.sleep(5000);
			LOGGER.info("In Method clicking on  Apply For Grant for Vol Application number "+volAppNumber);
			driver.findElement(By.xpath("//a[contains(text(),'"+volAppNumber+"')]/../../td[9]/a")).click();
			WebDriverWait wait = new WebDriverWait(driver, 40);
			wait.until(ExpectedConditions.elementToBeClickable(By.id("amount_raised_local")));//wait untill Total Grant Required filed displayed
			String URL = driver.getCurrentUrl();
			LOGGER.info("Assert on page URL :"+URL);
			Assert.assertEquals(URL.contains("apply-for-grant"), true, "Apply For Grant Page is opened.");
		} catch (InterruptedException e) {
			LOGGER.error("Exception found in method clickApplyForGrant", e);
			this.takeScreenshot("clickApplyForGrant");
			Assert.fail("Excpetion Occured in clickApplyForGrant() method", e);
		}

	}

	@FindBy(xpath = "//a[contains(.,'Apply for Grant')][1]")
	WebElement applyForGrant;
	/**
	 * This method will click on First 'Apply for Grant button' in table.
	 */
	public void clickApplyForGrant() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 100);
			wait.until(ExpectedConditions.elementToBeClickable(applyForGrant));
			applyForGrant.click();
			wait.until(ExpectedConditions.elementToBeClickable(By.id("amount_raised_local")));//wait untill Total Grant Required filed displayed
			String URL = driver.getCurrentUrl();
			LOGGER.info("Assert on page URL :"+URL);
			Assert.assertEquals(URL.contains("apply-for-grant"), true, "Apply For Grant Page is opened.");
		} catch (Exception e) {
			LOGGER.error("Exception found in method clickApplyForGrant", e);
			this.takeScreenshot("clickApplyForGrant");
			Assert.fail("Excpetion Occured in clickApplyForGrant() method", e);
		}
	}

	/**
	 *
	 */
	public void enterGrantDetail(String rule) {
		try {
			Thread.sleep(6000);
			List<WebElement> element = driver
					.findElements(By.xpath("//div[contains(@id, 'editProgRule')]//div[contains(@class, 'progLabel')]//text()"));
			for (WebElement e : element) {
				if (e.getText().equals(rule)) {
					e.findElement(By.xpath("/preceding-sibling::label/input")).click();
					//e.click();
					return;
				}
			}
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	/**
	 * This method is used to click on Apply For Grant button by passing vol application number.
	 * @param volAppNumber
	 * Written By: Rajesh Patil
	 * Date: 7/Jan/2019
	 */
	@Step ("Click on Apply For Grant Button")
	public void clickUpdateForGrant(String volAppNumber) {
		try {
			LOGGER.info("In Method clickApplyForGrant");
			Thread.sleep(5000);
			LOGGER.info("In Method clicking on  Update For Grant for Vol Application number "+volAppNumber);
			driver.findElement(By.xpath("//a[contains(text(),'"+volAppNumber+"')]/../../td[9]/a")).click();
			WebDriverWait wait = new WebDriverWait(driver, 40);
			wait.until(ExpectedConditions.elementToBeClickable(By.id("amount_raised_local")));//wait untill Total Grant Required filed displayed
			String URL = driver.getCurrentUrl();
			LOGGER.info("Assert on page URL :"+URL);
			Assert.assertEquals(URL.contains("Update"), true, "Update Grant Page is opened.");
		} catch (InterruptedException e) {
			LOGGER.error("Exception found in method clickUpdateGrant", e);
			this.takeScreenshot("clickUpdateGrant");
			Assert.fail("Excpetion Occured in clickUpdateGrant() method", e);
		}

	}

	/* This method is used search Grant application from admin side.
	 * @param volAppNumber, search_criteria, stage
	 * Written By: Rajesh Patil
	 * Date: 29/Jan/2019
	 */
	@Step ("Click on Apply For Grant Button")
	public void searchForGrantApplication(String volAppNumber, String search_criteria,String stage) {
		LOGGER.info("In Method clicking on  Update For Grant for Vol Application number "+volAppNumber);
		try {
			WebDriverWait wait = new WebDriverWait(driver, 40);
			wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("search"))));
			driver.findElement(By.id("search")).sendKeys(volAppNumber);
			serchWithIn(search_criteria);
			searchStage(stage);
			this.clickOnContinueButton(14);
			wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector("div.alert.alert-info")));
			if(driver.findElements(By.cssSelector("div.alert-warning")).size()!=0){
				LOGGER.info("No Record Found, After search warning is showing :"+driver.findElement(By.cssSelector("div.alert-warning>span")).getText());
			}
			else if(driver.findElements(By.cssSelector(".table.results-table")).size()!=0){
				LOGGER.info("Records found in search criteria");
			}
			Thread.sleep(500);
		} catch (Exception e) {
			LOGGER.error("Exception found in searchForGrantApplication :", e);
			this.takeScreenshot("searchForGrantApplication");
			Assert.fail("Exception found in searchForGrantApplication", e);
		}
	}

	/* This method is used search Grant application from admin side with search WithIn listbox.
	 * @param search_criteria
	 * Written By: Rajesh Patil
	 * Date: 29/Jan/2019
	 */
	@Step ("Select Criteria in SearchWithin")
	private void serchWithIn(String search_criteria) {
		try {
			LOGGER.info("In Method serchWithIn");
			Thread.sleep(5000);
			WebDriverWait wait = new WebDriverWait(driver, 40);
			Select within = new Select(driver.findElement(By.id("within")));
			wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("within"))));//wait untill element clickable
			switch(search_criteria.toLowerCase())
			{
			case "application reference":
				within.selectByValue("reference");
				LOGGER.info("Search value selected VG application is Application reference");
				break;
			case "applied date":
				within.selectByValue("applied_dts");
				LOGGER.info("Search value selected VG application is Applied date");
				break;
			case "event date":
				within.selectByValue("event_dts");
				LOGGER.info("Search value selected VG application is Event date");
				break;
			case "applicant":
				within.selectByValue("applicant");
				LOGGER.info("Search value selected VG application is Applicant");
				break;
			case "charity":
				within.selectByValue("charity");
				LOGGER.info("Search value selected VG application is Charity");
				break;
			case "event":
				within.selectByValue("event");
				LOGGER.info("Search value selected VG application is Event");
				break;
			case "status":
				within.selectByValue("opp_status");
				LOGGER.info("Search value selected VG application is Status");
				break;
			case "team member":
				within.selectByValue("team_member");
				LOGGER.info("Search value selected VG application is Team member");
				break;
			case "opportunity reference":
				within.selectByValue("volopp_id");
				LOGGER.info("Search value selected VG application is Opportunity reference");
				break;
			case "charity ID":
				within.selectByValue("charity_id");
				LOGGER.info("Search value selected VG application is Charity ID");
				break;
			default:
				within.selectByValue("all");
				LOGGER.info("Search value selected VG application is All Columns");
				break;
			}
			LOGGER.info("Search Criteria for SearchWithing in VG application is :"+search_criteria);
		} catch (InterruptedException e) {
			LOGGER.error("Exception found in method serchWithIn", e);
			this.takeScreenshot("serchWithIn");
		}
	}

	/* This method is used search Grant application from admin side with search Stage listbox.
	 * @param stage
	 * Written By: Rajesh Patil
	 * Date: 29/Jan/2019
	 */
	@Step ("Select Criteria in Stage")
	private void searchStage(String stage) throws InterruptedException {
		LOGGER.info("In Method serchStages");
		WebDriverWait wait = new WebDriverWait(driver, 40);
		Select within = new Select(driver.findElement(By.id("stages")));
		wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.id("stages"))));//wait untill element clickable
		switch(stage.toLowerCase())
		{
		case "charity approval":
			within.selectByValue("1");
			LOGGER.info("Search value for Stage search in VG application is 'Charity Approval'");
			break;
		case "allow to proceed":
			within.selectByValue("2");
			LOGGER.info("Search value for Stage search in VG application is 'Allow to Proceed'");
			break;
		case "confirm evidence":
			within.selectByValue("3");
			LOGGER.info("Search value for Stage search in VG application is 'Confirm Evidence'");
			break;
		case "authorise payment":
			within.selectByValue("4");
			LOGGER.info("Search value for Stage search in VG application is 'Authorise Payment'");
			break;
		case "make payment":
			within.selectByValue("5");
			LOGGER.info("Search value for Stage search in VG application is 'Make Payment'");
			break;
		case "reconcile payment":
			within.selectByValue("6");
			LOGGER.info("Search value for Stage search in VG application is 'Reconcile Payment'");
			break;
		case "paid":
			within.selectByValue("7");
			LOGGER.info("Search value for Stage search in VG application is 'Paid'");
			break;
		case "cancelled":
			within.selectByValue("cancelled");
			LOGGER.info("Search value for Stage search in VG application is 'Cancelled'");
			break;
		default:
			within.selectByVisibleText("All stages");
			LOGGER.info("Search value for Stage search in VG application is 'All Stages'");
			break;
		}
		LOGGER.info("Search Criteria for SearchWithing in VG application is :"+stage);
	}

	/**
	 * On adminvg/app page, open VG application (It open first VG application)
	 */
	public void openVGApplication() {
		try{
			driver.findElement(By.xpath("//a[contains(@href, 'adminvg/app/edit/id')]")).click();
			WebDriverWait wait = new WebDriverWait(driver, 40);
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("div.progress-box"))));//wait untill Total Grant Required filed displayed
			String URL = driver.getCurrentUrl();
			LOGGER.info("Assert on page URL :"+URL);
			Assert.assertEquals(URL.contains("edit"), true, "Grant Application "+driver.findElement(By.cssSelector("div.breadcrumb>span")).getText() + " is opened");
		}catch (Exception e) {
			LOGGER.error("Exception found in method openVGApplication", e);
			this.takeScreenshot("openVGApplication");
			Assert.fail("Excpetion Occured in openVGApplication() method", e);
		}

	}

	/**
	 * This method is use to change charity from vg applicaiton from admin side.
	 * @param string
	 */

	public void changeCharity(String string) {
		try {
			clickOnChangeCharity();
			enterCharityName(string);
			saveCharityLink();
		} catch (Exception e) {
			LOGGER.error("Exception found in method changeCharity()", e);
			this.takeScreenshot("changeCharity()");
		}

	}

}