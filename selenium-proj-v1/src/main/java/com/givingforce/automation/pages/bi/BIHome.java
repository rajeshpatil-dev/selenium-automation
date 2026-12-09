package com.givingforce.automation.pages.bi;

import static org.testng.Assert.assertEquals;

import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.CacheLookup;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Step;

public class BIHome extends BasePage {
	Logger LOGGER = Logger.getLogger(BIHome.class);
	private Map<String, String> data;

	private int timeout = 15;

	@FindBy(css = "#bs-example-navbar-collapse-2 div:nth-of-type(1) ul.nav.navbar-nav.navigation li:nth-of-type(1) a")
	@CacheLookup
	private WebElement businessIntelligenceHome;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/10']")
	@CacheLookup
	private WebElement charity;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/19']")
	@CacheLookup
	private WebElement cxVolunteering;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/24']")
	@CacheLookup
	private WebElement employeeSession;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/23']")
	@CacheLookup
	private WebElement userSurvey;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/20']")
	@CacheLookup
	private WebElement cxMatching;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/25']")
	@CacheLookup
	private WebElement cxPayrollGiving;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/14']")
	@CacheLookup
	private WebElement corporateDonationApplications;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/7']")
	@CacheLookup
	private WebElement employeeWithRole;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/26']")
	@CacheLookup
	private WebElement employee;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/28']")
	@CacheLookup
	private WebElement adminWithOrgLevel;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/3']")
	@CacheLookup
	private WebElement matching;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/15']")
	@CacheLookup
	private WebElement matchingTeam;

	@FindBy(css = "a[href='/admin/bi/snapshots/status/M']")
	@CacheLookup
	private WebElement mySnapshots;

	@FindBy(css = "a[href='/admin/bi/views/status/M']")
	@CacheLookup
	private WebElement myViews;

	private final String pageLoadedText = "";

	private final String pageUrl = "/admin/bi";

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/6']")
	@CacheLookup
	private WebElement payrollInstructions;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/5']")
	@CacheLookup
	private WebElement payrollLog;

	@FindBy(css = "a[href='/admin/bi/snapshots/status/P']")
	@CacheLookup
	private WebElement publishedSnapshots;

	@FindBy(css = "a[href='/admin/bi/views/status/P']")
	@CacheLookup
	private WebElement publishedViews;

	@FindBy(xpath = "/a[contains(@href, '/admin/bi')]")
	@CacheLookup
	private WebElement reports;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/13']")
	@CacheLookup
	private WebElement volunteeringApplications;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/2']")
	@CacheLookup
	private WebElement volunteeringFeedback;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/18']")
	@CacheLookup
	private WebElement volunteeringFeedbackAll;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/17']")
	@CacheLookup
	private WebElement volunteeringGrantApplications;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/1']")
	@CacheLookup
	private WebElement volunteeringOpportunities;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/21']")
	@CacheLookup
	private WebElement volunteeringSearches;

	@FindBy(css = "a[href='/admin/bifm/definition/domain_id/12']")
	@CacheLookup
	private WebElement volunteeringSkills;

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Applications')]/div/.")
	private WebElement volApplication;

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Contact')]/div/.")
	private WebElement volContact;

	@FindBy(xpath = "//*[contains(text(), 'Employee Details')]/div/.")
	private WebElement empDetails;

	@FindBy(xpath = "//*[contains(text(), 'Employee information')]/div/.")
	private WebElement empInformation;

	@FindBy(xpath = "//*[contains(text(), 'Hours')]/div/.")
	private WebElement hours;

	@FindBy(xpath = "//*[contains(text(), 'Matching Application')]/div/.")
	private WebElement matchingApplication;

	@FindBy(xpath = "//*[contains(text(), 'Questions')]/div/.")
	private WebElement quesitons;

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Search')]/div/.")
	private WebElement volSearch;

	@FindBy(xpath = "//*[@id='saveSnapshot']")
	@CacheLookup
	private WebElement saveSnapshotBtn;

	@FindBy(css = "#save-data-view")
	private WebElement saveDataViewPopup;

	@FindBy(xpath = "//*[@id='bi_snapshot_name']")
	@CacheLookup
	private WebElement enterSnapshotTxtBox;

	@FindBy(xpath = "//*[@id='save-definition']")
	@CacheLookup
	private WebElement saveViewTxtBox;

	@FindBy(xpath = "//*[@id='biSnapshotSaveBtn']")
	@CacheLookup
	private WebElement saveDataViewBtn;

	@FindBy(css = "#search")
	private WebElement searchTxtBox;

	@FindBy(xpath = "//form/div[3]/input")
	private WebElement goButton;

	@FindBy(xpath = "//*[@id='bi_definition_name']")
	@CacheLookup
	private WebElement enterDataViewTxt;

	@FindBy(xpath = "//*[@id='biDefinitionSaveBtn']")
	@CacheLookup
	private WebElement saveDataView;

	public BIHome() {
	}

	public BIHome(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/**
	 * Click on Business Intelligence Home Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIHome clickBusinessIntelligenceHomeLink() {
		businessIntelligenceHome.click();
		return this;
	}

	/**
	 * Click on Charity Link.
	 *
	 * @return the BIDomain10 class instance.
	 */
	@Step("Click on Charity Link")
	public BIDomain10 clickCharityLink() {
		charity.click();
		LOGGER.info("Clicked on Charity Link");
		return new BIDomain10(driver);
	}

	/**
	 * Click on Corporate Donation Applications Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIHome clickCorporateDonationApplicationsLink() {
		corporateDonationApplications.click();
		return this;
	}

	/**
	 * Click on Corporate Donation Applications Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIHome clickCaputureXVolunteeringLink() {
		cxVolunteering.click();
		return this;
	}

	/**
	 *
	 */
	public BIHome clickCXMatching() {
		cxMatching.click();
		return this;
	}

	/**
	 *
	 */
	public BIHome clickCXPayrollGiving() {
		// cxPayrollGiving.click();
		try {
			driver.get(TestConfig.getProperty("application_url") + "/admin/bifm/definition/domain_id/25");
			Thread.sleep(500);
		} catch (InterruptedException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return this;
	}

	/**
	 * Click on Employee Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Employee Link")
	public BIDomain7 clickEmployeeLink() {
		employeeWithRole.click();
		LOGGER.info("Clicked on Employee Link");
		return new BIDomain7(driver);
	}


	/**
	 * Click on Employee Without OrgLevl Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Employee Without OrgLevl Link")
	public BIDomain26 clickEmployeeWithoutOrgLevlLink() {
		employeeWithRole.click();
		LOGGER.info("Clicked on Employee Without Org Link");
		return new BIDomain26(driver);
	}

	/**
	 * Click on Admin Without Org Level Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Admin Without Org Level Link")
	public BIDomain28 clickAdminWithOrgLevelLink() {
		employeeWithRole.click();
		LOGGER.info("Clicked on Admin Without Org Level Link");
		return new BIDomain28(driver);
	}

	/**
	 * Click on Matching Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Matching Link")
	public BIDomain3 clickMatchingLink() {
		matching.click();
		LOGGER.info("Click on Matching Link");
		return new BIDomain3(driver);
	}

	/**
	 * Click on Matching Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Matching Link")
	public BIDomain15 clickMatchTeamingLink() {
		matchingTeam.click();
		LOGGER.info("Click on Matching Link");
		return new BIDomain15(driver);
	}

	/**
	 * Click on My Snapshots Link.
	 *
	 * @param driver2
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on modify Fields Filters Button")
	public MySnapshot clickMySnapshotsLink() {
		try {
			LOGGER.info("Driver in clickMySnapshotsLink at Last" + driver);
			driver.get(TestConfig.getProperty("application_url") + "/admin/bi/snapshots/status/M");
			Thread.sleep(5000);
			//driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.MINUTES);
			LOGGER.info("Clicked on modify Fields Filters Button Button");
		} catch (InterruptedException e) {
			LOGGER.error("Error Ocucred in clickMySnapshotsLink", e);
		}
		return new MySnapshot(driver);

	}

	/**
	 * Click on My Views Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on My View Link Button")
	public MyView clickMyViewsLink() {
		try {
			LOGGER.info("Driver in clickMySnapshotsLink at Last" + driver);
			driver.get(TestConfig.getProperty("application_url") + "/admin/bi/views/status/M");
			Thread.sleep(5000);
			//driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.MINUTES);
			LOGGER.info("Clicked on modify Fields Filters Button Button");
		} catch (InterruptedException e) {
			LOGGER.error("Error Occured in MyViews", e);
		}
		return new MyView(driver);
	}

	/**
	 * Click on Payroll Instructions Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Payroll Instructions Link Button")
	public BIDomain6 clickPayrollInstructionsLink() {
		payrollInstructions.click();
		LOGGER.info("Clicked on Payroll Instructions Link");
		return new BIDomain6(driver);
	}

	/**
	 * Click on Payroll Log Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Payroll Log Link Button")
	public BIDomain5 clickPayrollLogLink() {
		payrollLog.click();
		LOGGER.info("Clicked on Payroll Log Link");
		return new BIDomain5(driver);
	}

	@FindBy(xpath = "//div[contains(@class,'left-box-big-header-title')]/h2")
	private WebElement heading;

	/**
	 * Click on Published Snapshots Link.
	 *
	 * @return the BIHome class instance.
	 */
	@Step("Click on Published Snapshot link Button")
	public PublishedSnapshots clickPublishedSnapshotsLink() {
		try {
			LOGGER.info("In clickPublishedSnapshotsLink()");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("$.noty.closeAll();");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			LOGGER.info("Clicked on Published Snapshot Link");
			publishedSnapshots.click();
			Thread.sleep(5000);
			//driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.MINUTES);
			wait.until(ExpectedConditions.urlContains("snapshots/status/P"));
			LOGGER.info("Heading of page is : " + heading.getAttribute("InnherText"));
		} catch (InterruptedException e) {
			LOGGER.error("Exception Occure in clickPublishedSnapshotsLink() " + e);
		}
		return new PublishedSnapshots(driver);
	}

	/**
	 * Click on Published Views Link.
	 *
	 * @return the BIHome class instance.
	 */
	public PublishedViews clickPublishedViewsLink() {
		try {
			LOGGER.info("In clickPublishedViewsLink()");
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("$.noty.closeAll();");
			WebDriverWait wait = new WebDriverWait(driver, 30);
			publishedViews.click();
			LOGGER.info("Clicked on Published View Link");
			Thread.sleep(5000);
			//driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.MINUTES);
			wait.until(ExpectedConditions.urlContains("views/status/P"));
			LOGGER.info("Heading of page is : " + heading.getAttribute("InnherText"));

		} catch (InterruptedException e) {
			LOGGER.error("Exception Occure in clickPublishedViewsLink() " + e);
		}
		return new PublishedViews(driver);
	}

	/**
	 * Click on Volunteering Applications Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIDomain13 clickVolunteeringApplicationsLink() {
		volunteeringApplications.click();
		return new BIDomain13(driver);
	}

	/**
	 * Click on Volunteering Feedback All Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIDomain18 clickVolunteeringFeedbackAllLink() {
		volunteeringFeedbackAll.click();
		return new BIDomain18(driver);
	}

	/**
	 * Click on Volunteering Feedback Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIDomain2 clickVolunteeringFeedbackLink() {
		volunteeringFeedback.click();
		return new BIDomain2(driver);
	}

	/**
	 * Click on Volunteering Grant Applications Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIHome clickVolunteeringGrantApplicationsLink() {
		volunteeringGrantApplications.click();
		return this;
	}

	/**
	 * Click on Volunteering Opportunities Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIDomain1 clickVolunteeringOpportunitiesLink() {
		volunteeringOpportunities.click();
		return new BIDomain1(driver);
	}

	/**
	 * Click on Volunteering Searches Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIDomain21 clickVolunteeringSearchesLink() {
		volunteeringSearches.click();
		return new BIDomain21(driver);
	}

	/**
	 * Click on Volunteering Skills Link.
	 *
	 * @return the BIHome class instance.
	 */
	public BIDomain12 clickVolunteeringSkillsLink() {
		volunteeringSkills.click();
		return new BIDomain12(driver);
	}

	/**
	 * Verify that the page loaded completely.
	 *
	 * @return the BIHome class instance.
	 */
	public BIHome verifyPageLoaded() {
		(new WebDriverWait(driver, timeout)).until(new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver d) {
				return d.getPageSource().contains(pageLoadedText);
			}
		});
		return this;
	}

	/**
	 * Verify that current page URL matches the expected URL.
	 *
	 * @return the BIHome class instance.
	 */
	public BIHome verifyPageUrl() {
		(new WebDriverWait(driver, timeout)).until(new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver d) {
				return d.getCurrentUrl().contains(pageUrl);
			}
		});
		return this;
	}

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Opportunity')]/div/.")
	private WebElement volunteeringOpportunity;

	/**
	 * Set Volunteering Opportunity Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Checked Volunteering Opporunity checkbox ")
	public void setVolunteeringOpportunityCheckboxField() {
		try {
			LOGGER.info("In setVolunteeringOpportunityCheckboxField()");
			WebDriverWait wait = new WebDriverWait(driver, 30);
			wait.until(ExpectedConditions.elementToBeClickable(volunteeringOpportunity));
			if (!volunteeringOpportunity.isSelected()) {
				volunteeringOpportunity.click();
				LOGGER.info("Clicking on volunteeringOpportunity checkbox");
			}
			Thread.sleep(500);
		} catch (Exception e) {
			LOGGER.error("Exception Occured in setVolunteeringOpportunityCheckboxField() ", e);
		}
	}

	@FindBy(xpath = "//*[@id='fieldsSet']/div/div/div[2]/h4/span/label/div")
	private WebElement charityDetails;

	/**
	 * Set Charity Details Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Charity Detail Checkbox ")
	public BIHome setCharityDetailsCheckboxField() {
		WebDriverWait wait = new WebDriverWait(driver, 30);
		try {
			LOGGER.info("In setCharityDetailsCheckboxField() ");
			wait.until(ExpectedConditions.elementToBeClickable(charityDetails));
			String flag = driver.findElement(By.xpath("//*[contains(text(), 'Charity Details')]/div/."))
					.getAttribute("aria-checked");
			if (flag.equalsIgnoreCase("false")) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();",
						driver.findElement(By.xpath("//*[contains(text(), 'Charity Details')]/div/.")));
				LOGGER.info("Clicked on Charity Details checkbox" + flag);
			}

		} catch (Exception e) {
			LOGGER.error("Error Occured in  setCharityDetailsCheckboxField ", e);
		}
		return this;
	}

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Contact')]/div/.")
	private WebElement volunteeringContact;

	/**
	 * Set Volunteering Contact Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Checked Volunteering Contact Checkbox")
	public void setVolunteeringContactCheckboxField() {
		LOGGER.info("In setVolunteeringContactCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(volunteeringContact));
			if (!volunteeringContact.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", volunteeringContact);
				LOGGER.info("Clicked on Volunteering Contact Checkbox");
			}
		} catch (Exception e) {
			LOGGER.error("Exception in method setVolunteeringContactCheckboxField()", e);
			this.takeScreenshot("setVolunteeringContactCheckboxField");
		}
	}

	@FindBy(xpath = "//*[contains(text(), 'Charity Address')]/div/.")
	private WebElement charityAddress;

	/**
	 * Set Charity Address Checkbox field.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Set Charity Address Checkbox field")
	public void setCharityAddressCheckboxField() {
		LOGGER.info("In mehtod setCharityAddressCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(charityAddress));

			if (!charityAddress.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", charityAddress);
				LOGGER.info("Set Charity Address Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setCharityAddressCheckboxField()", e);
			this.takeScreenshot("setCharityAddressCheckboxField");
		}
	}

	@FindBy(xpath = "//*[contains(@class,'run-view')] ")
	private WebElement runView;

	/**
	 * Click on Run View Button.
	 *
	 * @return the domain1 class instance.
	 */
	@Step("Click on Run View Button")
	public void clickRunViewButton() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 500);
			wait.until(ExpectedConditions.elementToBeClickable(runView));
			// runView.click();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", runView);
			Thread.sleep(4000);
			driver.findElement(By.cssSelector(".fm-ui-btn-dark")).click();
			LOGGER.info("Clicked on Run View Button");
		} catch (Exception e) {
			LOGGER.error("Exception in clickRunViewButton()", e);
			this.takeScreenshot("clickRunViewButton()");
		}
	}

	@FindBy(xpath = "//*[@id='fm-fields-view']")
	WebElement fieldPopUp;

	@Step("Select All Filed after Run View")
	public void selectAllField() {
		/*
		 * boolean flag = false; flag = this.isThereJSErrorOnThePage(); if (flag ==
		 * true) { try { Thread.sleep(1000);
		 * System.out.println("JS Error in page is "+this. isThereJSErrorOnThePage());
		 * Assert.fail("Javascript Error found"); } catch (InterruptedException e) { //
		 * TODO Auto-generated catch block LOGGER.error("Error in JS error", e); } }
		 */
		LOGGER.info("In selectAllField() method");
		WebDriverWait wait = new WebDriverWait(driver, 30);
		wait.until(
				ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[@id='definitionModify']"))));
		List<WebElement> tickedCheckboxes = driver
				.findElements(By.xpath("//div[contains(@class,'col-md-3')]/div[contains(@class,'checked')]")); // stored
		// all
		// checked
		// check
		// boxes
		tickedCheckboxes.iterator();
		ArrayList<String> reportlist = new ArrayList<String>();
		for (WebElement g : tickedCheckboxes) {
			LOGGER.info("Checking all checked checkboxes shows in Field Popup");
			reportlist
			.add(g.findElement(By.xpath("../label/span[1]")).getAttribute("textContent").trim().toLowerCase());
			LOGGER.info("Compaired checkbox "
					+ g.findElement(By.xpath("../label/span[1]")).getAttribute("textContent").trim().toLowerCase()
					+ " is as per checked");
		}
		String winHandleBefore = driver.getWindowHandle();
		try {
			ArrayList<String> fieldlist = new ArrayList<String>();
			if (fieldPopUp.isEnabled()) {
				driver.getWindowHandles();
				if (driver.findElements(By.xpath("//*[@id='fm-fields-view']")).size() != 0) {
					List<WebElement> fieldcheckbx = driver
							.findElements(By.xpath("//*[@id='fm-lst-hierarchies']//span[2]"));
					for (WebElement a : fieldcheckbx) {
						LOGGER.info("Checking all Columns as per checkboxes shows in Report");
						fieldlist.add(a.getText().trim().toLowerCase());
						LOGGER.info("Compaired checkbox " + a.getText().trim().toLowerCase() + " is as per checked");
					}
					driver.findElement(By.xpath("//*[@id='fm-fields-view']/div[1]/div[2]/a[3]")).click();
					LOGGER.info("Clicked on 'Apply Button in Filed Popup");
					ExpectedConditions.invisibilityOfElementLocated(By.xpath("//*[@id='fm-toolbar-wrapper']"));
					driver.switchTo().window(winHandleBefore);
					Assert.assertEquals(true, driver.findElement(By.xpath("//*[@id='fm-cols-sheet']/div")).isEnabled());
				}
			}
			Collections.sort(fieldlist);

			// Set set = new HashSet(fieldlist);
			// Set set2 = new HashSet(reportlist);
			// System.out.println(set.containsAll(set2));
			//
			// System.out.println(fieldlist);
			// System.out.println(reportlist);
			//
			// //fieldlist.removeAll(reportlist);
			// reportlist.removeAll(fieldlist);
			// System.out.println("Result: " + reportlist);
			//
			// Assert.assertEquals(fieldlist, reportlist);

			ArrayList<String> actualColumn = new ArrayList<String>();
			List<WebElement> actualCol = driver.findElements(
					By.xpath("//*[@id='fm-cols-sheet']/div/div[2]/div[contains(@class,'fm-filter-header')]"));
			for (WebElement actCol : actualCol) {
				actualColumn.add(actCol.getAttribute("textContent").trim().toLowerCase());
			}
			Collections.sort(actualColumn);
			LOGGER.info("Compaire report list against report list");
			// Assert.assertEquals(actualColumn, reportlist);
		} catch (Exception e) {
			LOGGER.error("Expection shows in selectAllField()", e);

			// this.takeScreenshot("selectAllField");
		}
	}

	public static <T> List<Set<T>> getUniqueElements(Collection<? extends Collection<T>> collections) {

		List<Set<T>> allUniqueSets = new ArrayList<Set<T>>();
		for (Collection<T> collection : collections) {
			Set<T> unique = new LinkedHashSet<T>(collection);
			allUniqueSets.add(unique);
			for (Collection<T> otherCollection : collections) {
				if (collection != otherCollection) {
					unique.removeAll(otherCollection);
				}
			}
		}

		return allUniqueSets;
	}

	/**
	 * This method is used for click on checkbox Volunteering Applications 'All'
	 */

	@Step("Checked Volunteer Application Checkbox")
	public void setVolApplicationAllCheckboxField() {
		LOGGER.info("In mehtod setVolApplicationAllCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(volApplication));

			if (!volApplication.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", volApplication);
				LOGGER.info("Set Volunteering Applications Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setVolApplicationAllCheckboxField()", e);
			this.takeScreenshot("setVolApplicationAllCheckboxField");
		}
	}

	/**
	 * This method is used for click on checkbox Volunteering Contact
	 */
	@Step("Checked Volunteer Contact Checkbox")
	public void setVolContactCheckField() {
		LOGGER.info("In mehtod setVolApplicationAllCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(volContact));

			if (!volContact.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", volContact);
				LOGGER.info("Set Volunteering Contact Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setVolContactCheckField()", e);
			this.takeScreenshot("setVolContactCheckField");
		}
	}

	/**
	 * Check Employee Detail Checkbox
	 */
	@Step("Checked Employee Detail Checkbox")
	public void setEmployeeDetailCheckboxField() {
		LOGGER.info("In mehtod setemployeeDetailCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(empDetails));

			if (!empDetails.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", empDetails);
				LOGGER.info("Set Employee Details Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setemployeeDetailCheckboxField()", e);
			this.takeScreenshot("setemployeeDetailCheckboxField");
		}

	}

	/**
	 * Check Employee Information Checkbox
	 */

	@Step("Checked Employee Information Checkbox")
	public void setEmployeeInformationCheckboxField() {
		LOGGER.info("In mehtod setemployeeInformationCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(empInformation));

			if (!empInformation.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", empInformation);
				LOGGER.info("Set Employee Information Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setemployeeInformationCheckboxField()", e);
			this.takeScreenshot("setemployeeInformationCheckboxField");
		}

	}

	/**
	 * Check Hours Checkbox
	 */
	@Step("Checked Hours Checkbox")
	public void setHoursCheckboxField() {
		LOGGER.info("In mehtod setHoursCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(hours));

			if (!hours.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", hours);
				LOGGER.info("Set hours Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setHoursCheckboxField()", e);
			this.takeScreenshot("setHoursCheckboxField");
		}

	}

	/**
	 * Check Questions Checkbox
	 */
	@Step("Checked Questions Checkbox")
	public void setQuestionsCheckboxField() {
		LOGGER.info("In mehtod setQuestionsCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(quesitons));

			if (!quesitons.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", quesitons);
				LOGGER.info("Set quesitons Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setQuestionsCheckboxField()", e);
			this.takeScreenshot("setQuestionsCheckboxField");
		}
	}

	/**
	 * check Volunteering Search checkboxfield
	 */
	@Step("Checked Volunteering Search Checkbox")
	public void setVolunteeringSearchCheckboxField() {
		LOGGER.info("In mehtod setQuestionsCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(volSearch));

			if (!volSearch.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", volSearch);
				LOGGER.info("Set volunteering Search Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setVolunteeringSearchCheckboxField()", e);
			this.takeScreenshot("setVolunteeringSearchCheckboxField");
		}

	}

	/**
	 * Save Snapshot
	 */
	@Step("Search sanpshot in Button")
	public void clickSaveSnapshotButton(String snapShotName) {
		LOGGER.info("In mehtod setQuestionsCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 500);
		try {
			System.out.println("Driver in clickSaveSnapshotButton " + driver);
			String winHandleBefore = driver.getWindowHandle();
			wait.until(ExpectedConditions.elementToBeClickable(saveSnapshotBtn));
			// JavascriptExecutor js = (JavascriptExecutor) driver;
			// js.executeScript("arguments[0].click();", saveSnapshotBtn);
			LOGGER.info("Click on saveSnapshotBtn field");
			driver.findElement(By.xpath("//*[@id='saveSnapshot']/a")).click();
			driver.getWindowHandles();
			wait.until(ExpectedConditions.visibilityOf(saveDataViewPopup));
			enterSnapshotTxtBox.sendKeys(snapShotName);
			saveDataViewBtn.click();
			wait.until(ExpectedConditions.invisibilityOf(saveDataViewPopup));
			wait.until(ExpectedConditions
					.visibilityOf(driver.findElement(By.xpath("//*[@id='noty_top_layout_container']/li"))));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("$.noty.closeAll();");
			// this.checkNotyMessage("Snapshot saved successfully");
			driver.switchTo().window(winHandleBefore);
			System.out.println("Driver in clickSaveSnapshotButton at Last" + driver);

		} catch (Exception e) {
			LOGGER.error("Exception Occured in clickSaveSnapshotButton", e);
			// this.takeScreenshot("saveSnapshotBtn");
		}
	}

	@Step("Search sanpshot in MySnapshot")
	public void searchReport(String snapshot) {
		try {
			this.verifyPageLoaded();
			LOGGER.info("In searchSnapshot(): ");
			WebDriverWait wait = new WebDriverWait(driver, 30);
			wait.until((ExpectedConditions.elementToBeClickable(searchTxtBox)));
			driver.findElement(By.cssSelector("#search")).sendKeys(snapshot);
			Select module = new Select(driver.findElement(By.xpath("//*[@id='searchWithin']")));
			module.selectByVisibleText("Volunteering");
			goButton.click();
			this.verifyPageLoaded();
			wait.until(ExpectedConditions
					.visibilityOf(driver.findElement(By.xpath("//*[contains(@class, 'results-table')]"))));
			List<WebElement> allSnapshot = driver.findElements(By.xpath("//table/tbody//td[3]/a"));
			for (WebElement a : allSnapshot) {
				LOGGER.info("Checking all Columns as per checkboxes shows in Report");
				if (a.getText().trim().equalsIgnoreCase(snapshot)) {
					a.findElement(By.xpath("//../../td[1]/div//*")).click();
					LOGGER.info("Get snapshot " + a.getText().trim().toLowerCase() + " is as per checked");
					return;
				}
				LOGGER.info("Snapshot name which is searching not found");
			}
		} catch (Exception e) {
			LOGGER.error("Error Occured in searchReport", e);
		}
	}

	@FindBy(xpath = "//*[@id='actions']")
	@CacheLookup
	private WebElement test;

	@FindBy(xpath = "//*[@id='actionGo']")
	@CacheLookup
	private WebElement goBtn;

	protected void selectAction(String actionName) {
		try {
			Thread.sleep(500);
			LOGGER.info("In selectAction() ");
			Select action = new Select(test);
			// action.selectByVisibleText(actionName);
			action.selectByValue(actionName);
			LOGGER.info("Click on Go button ");
			goBtn.click();
			driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.MINUTES);
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("$.noty.closeAll();");
			driver.manage().timeouts().pageLoadTimeout(5, TimeUnit.MINUTES);
		} catch (Exception e) {
			LOGGER.error("Error Occured in SelectAction", e);
		}
	}

	/*
	 * Save View Button
	 */
	@Step("Click on View in Button")
	public void clickSaveViewButton(String snapShotName) {
		LOGGER.info("In mehtod clickSaveViewButton()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			System.out.println("Driver in clickSaveSnapshotButton " + driver);
			String winHandleBefore = driver.getWindowHandle();
			wait.until(ExpectedConditions.elementToBeClickable(saveViewTxtBox));
			// JavascriptExecutor js = (JavascriptExecutor) driver;
			// js.executeScript("arguments[0].click();", saveSnapshotBtn);
			LOGGER.info("Click on saveViewBtn field");
			driver.findElement(By.xpath("//*[@id='save-definition']/a")).click();
			driver.getWindowHandles();
			wait.until(ExpectedConditions.visibilityOf(saveDataView));
			enterDataViewTxt.sendKeys(snapShotName);
			saveDataView.click();
			wait.until(ExpectedConditions.invisibilityOf(saveDataView));
			wait.until(ExpectedConditions
					.visibilityOf(driver.findElement(By.xpath("//*[@id='noty_top_layout_container']/li"))));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("$.noty.closeAll();");
			// this.checkNotyMessage("Snapshot saved successfully");
			driver.switchTo().window(winHandleBefore);

		} catch (Exception e) {
			LOGGER.error("Exception Occured in clickSaveSnapshotButton", e);
			// this.takeScreenshot("saveSnapshotBtn");
		}
	}

	public void waitForPageLoaded() {
		ExpectedCondition<Boolean> expectation = new ExpectedCondition<Boolean>() {
			@Override
			public Boolean apply(WebDriver driver) {
				return ((JavascriptExecutor) driver).executeScript("return document.readyState").toString()
						.equals("complete");
			}
		};
		try {
			Thread.sleep(1000);
			WebDriverWait wait = new WebDriverWait(driver, 300);
			wait.until(expectation);
		} catch (Throwable error) {
			Assert.fail("Timeout waiting for Page Load Request to complete.");
		}
	}

	/**
	 * Check Employee Information Checkbox
	 */

	@Step("Checked Matching Application Checkbox")
	public void setMatchingApplication() {
		LOGGER.info("In mehtod setMatchingApplication()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(matchingApplication));

			if (!matchingApplication.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", matchingApplication);
				LOGGER.info("Set Matching Applicaiton Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setMatchingApplication()", e);
			this.takeScreenshot("setMatchingApplication");
		}

	}

	@FindBy(xpath = "//*[contains(text(), 'Payroll Department')]/div/.")
	private WebElement payrollDepartment;

	/**
	 * Check Payroll Department Checkbox
	 */
	@Step("Checked Payroll Department Checkbox")
	public void setPayrollDepartmentCheckboxField() {
		LOGGER.info("In mehtod setPayrollDepartmentCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(payrollDepartment));

			if (!payrollDepartment.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", payrollDepartment);
				LOGGER.info("Set Payroll Department Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setPayrollDepartmentCheckboxField()", e);
			this.takeScreenshot("setPayrollDepartmentCheckboxField");
		}

	}

	@FindBy(xpath = "//*[contains(text(), 'Payroll Donation')]/div/.")
	private WebElement payrollDonation;

	/**
	 * Check Payroll Donation Checkbox
	 */
	@Step("Checked Payroll Donation Checkbox")
	public void setPayrollDonationCheckboxField() {
		LOGGER.info("In mehtod setPayrollDonationCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(payrollDonation));

			if (!payrollDonation.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", payrollDonation);
				LOGGER.info("Set Payroll Donation Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setPayrollDonationCheckboxField()", e);
			this.takeScreenshot("setPayrollDonationCheckboxField");
		}

	}

	/**
	 *
	 */
	@FindBy(xpath = "//*[contains(text(), 'Payroll Instruction')]/div/.")
	private WebElement payrollInstruction;

	@Step("Checked Payroll Instrunctions Checkbox")
	public void setPayrollInstructionCheckboxField() {
		LOGGER.info("In mehtod setPayrollInstructionCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(payrollInstruction));

			if (!payrollInstruction.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", payrollInstruction);
				LOGGER.info("Set Payroll Instrunctions Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setPayrollInstructionCheckboxField()", e);
			this.takeScreenshot("setPayrollInstructionCheckboxField");
		}

	}

	@FindBy(xpath = "//*[contains(text(), 'Soliciting Employee')]/div/.")
	private WebElement solicitingEmployee;

	@Step("Checked Soliciting Employee Checkbox")
	public void setSolicitingEmployee() {
		LOGGER.info("In mehtod setSolicitingEmployee()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(solicitingEmployee));

			if (!solicitingEmployee.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", solicitingEmployee);
				LOGGER.info("Set soliciting Employees Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setSolicitingEmployee()", e);
			this.takeScreenshot("solicitingEmployee");
		}

	}

	/**
	 * Click on CD Application checkbox in report
	 */

	@FindBy(xpath = "//*[contains(text(), 'CD applications')]/div/.")
	private WebElement cdApplication;

	@Step("Checked cd Application Checkbox")
	public void setCDApplication() {
		LOGGER.info("In mehtod setCDApplication()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(cdApplication));

			if (!cdApplication.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", cdApplication);
				LOGGER.info("Set CD Application Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setCDApplication()", e);
			this.takeScreenshot("setCDApplication");
		}

	}

	/**
	 * Set Wokflow Checkbox
	 */

	@FindBy(xpath = "//*[contains(text(), 'Workflow')]/div/.")
	private WebElement workflow;

	@Step("Checked set Workflow Checkbox")
	public void setWorkflow() {
		LOGGER.info("In mehtod setWorkflow()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(workflow));

			if (!workflow.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", workflow);
				LOGGER.info("Set Workflow Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setWorkflow()", e);
			this.takeScreenshot("setWorkflow ");
		}
	}

	/**
	 * Click on Set Vol Grant Applicaiton checkbox
	 */

	@FindBy(xpath = "//*[contains(text(), 'Volunteering Grant Application')]/div/.")
	private WebElement volGrantApplication;

	public void setVolGrantApplications() {
		LOGGER.info("In mehtod setWorkflow()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(volGrantApplication));

			if (!volGrantApplication.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", volGrantApplication);
				LOGGER.info("Set volGrantApplication Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setVolGrantApplication()", e);
			this.takeScreenshot("setWorkflow");
		}

	}

	public void getAllBIDomainAndRun(BIHome bihome) {
		LOGGER.info("In getAllBIDomainAndRun()");
		WebDriverWait wait = new WebDriverWait(driver, 3000);
		ArrayList<String> mylist = new ArrayList<String>();
		SoftAssert softassert = new SoftAssert();
		java.util.List<WebElement> links = driver.findElements(By.cssSelector("a.view-icon"));
		LOGGER.info("Total Links Found are " + links.size());
		try {
			for (WebElement element : links) {
				String className = element.getAttribute("href");
				LOGGER.info("Href of webelemet is " + className);
				mylist.add(className);
			}
			Iterator itr = mylist.iterator();
			while (itr.hasNext()) {
				String test = (String) itr.next();
				driver.get(test);
				bihome.clickRunViewButton();
				bihome.selectAllField();
				wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[@id='fm-rows-sheet']"))));
				boolean flag = driver.findElement(By.xpath("//*[@id='fm-rows-sheet']")).isDisplayed();
				LOGGER.info("Bi Domain running is " + getString(test));
				softassert.assertTrue(flag, "For BI " + getString(test) + " report dispalyed is " + flag);
				driver.navigate().back();
			}
			softassert.assertAll();

		} catch (Exception e) {
			LOGGER.error("Exception Occured in method getAllBIDomainAndRun()", e);
		}
	}

	/*
	 * This method retrun Bi Domain id from URL e.g. if URL is
	 * http://barclays.givingforce.local/admin/bifm/definition/domain_id/25 this
	 * method will return domain_id/1
	 */
	private String getString(String test) {
		if (test.length() == 11) {
			return test;
		} else if (test.length() > 11) {
			return test.substring(test.length() - 11);
		} else {
			// whatever is appropriate in this case
			throw new IllegalArgumentException("word has less than 11 characters!");
		}
	}

	/**
	 * This method is for selecting value from optional Filter
	 */

	/* This Method is use for set Optional Filter in BI Report */
	@Step("Selecting value from optional filter")
	public void setOptionalFilter(String value) throws InterruptedException {
		LOGGER.info("In setOptionalFilter()");
		try {
			WebDriverWait wait = new WebDriverWait(driver, 5000);
			LOGGER.info("Field Name searching is "+value);
			Select OptionalFilter = new Select(driver.findElement(By.xpath("//*[@id='condFilterOptions']")));
			driver.findElement(By.xpath("//*[@id='condFilterOptions']")).click();
			OptionalFilter.selectByVisibleText(value);
			driver.findElement(By.xpath("//*[@id='addOptionalFilterButton']")).click();
			Thread.sleep(5000);
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(
					By.xpath("//*[@id='conditionSet']//div[@class='f-label' and contains(text(),'Is Virtual?')]"))));
		} catch (Exception e) {
			LOGGER.error("In setOptionalFilter() : ", e);
		}
	}

	/*
	 * This Method is use for set list / selection type control in optional Filter
	 */
	@Step("Selecting value from list")
	public void setSelectOption(String fieldName, String value) {
		try {
			LOGGER.info("In setSelectOption()");
			LOGGER.info("Field Name searching is " + fieldName + ", With visible text value is " + value);
			Select select = new Select(driver.findElement(By.xpath("//div[@class='f-label' and contains(., '"
					+ fieldName + "')] /following-sibling::*/select[@class='form-control']")));
			select.selectByVisibleText(value);
		} catch (Exception e) {
			LOGGER.error("In setSelectOption() : ", e);
		}
	}

	/* This Method is use for verify value in optional Filter */
	public void verifySelectOption(String fieldName, String value) {
		SoftAssert softAssertion = new SoftAssert();
		LOGGER.info("In verifySelectOption()");
		String defaultItem;
		try {
			Select select = new Select(driver.findElement(
					By.xpath("//div[@class='f-label' and contains(., '" + fieldName + "')]/following-sibling::div/*")));
			select.selectByVisibleText(value);
			WebElement option = select.getFirstSelectedOption();
			defaultItem = option.getText();
			LOGGER.info(defaultItem);
			softAssertion.assertEquals(value, defaultItem);
		} catch (Exception e) {
			softAssertion.fail("Not able to select option", e);
			e.printStackTrace();
		}
		softAssertion.assertAll();
	}

	/* This Method is use for set Input type control in optional Filter */
	@Step("Entering value in input")
	public void setInputOption(String fieldName, String value) {
		try {
			LOGGER.info("In setInputOption()");
			LOGGER.info("Field Name searching is " + fieldName + ", With visible text value is " + value);
			WebElement inputBox = driver.findElement(By.xpath("//div[@class='f-label' and contains(., '" + fieldName
					+ "')] /following-sibling::*/input[@class='form-control']"));
			inputBox.sendKeys(value);
		} catch (Exception e) {
			LOGGER.error("In setInputOption() : ", e);
		}
	}

	/* This Method is use for verify value in input field */
	public void verifyInputTextValue(String fieldName, String value) {
		LOGGER.info("In verifySelectOption()");
		SoftAssert softAssertion  = new SoftAssert();;
		try {
			WebElement inputText = driver.findElement(
					By.xpath("//div[@class='f-label' and contains(., '" + fieldName + "')]/following-sibling::div/*"));
			String defaultItem = inputText.getAttribute("value");
			LOGGER.info(defaultItem);
			softAssertion.assertEquals(value, defaultItem);
		} catch (Exception e) {
			softAssertion.fail("Not able to find input text", e);
			e.printStackTrace();
		}
		softAssertion.assertAll();
	}

	/* This Method is use for set date type control in optional Filter */
	@Step("Selecting value in Date control")
	public void setDateOption(String fieldName, String value, String date) {
		new WebDriverWait(driver, 30);
		try {
			LOGGER.info("In setDateOption()");
			setSelectOption(fieldName, value);
			String date1 = date.replace('/', ' ');
			LOGGER.info(date1);
			driver.findElement(By.xpath("//div[@class='f-label' and contains(., '" + fieldName
					+ "')]/following-sibling::*/div[contains(@class,'date')][not(contains(@style,'display:none'))]/input"))
			.sendKeys(date1);
			Thread.sleep(500);
		} catch (Exception e) {
			LOGGER.error("In setDateOption() : ", e);
			// } catch (InterruptedException e) {
			// e.printStackTrace();
		}
	}

	public void clickOnModifyFieldBtn() {
		LOGGER.info("In clickOnModifyFieldBtn()");
		WebDriverWait wait = new WebDriverWait(driver, 30);
		wait.until(
				ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//*[@id='definitionModify']"))));
		driver.findElement(By.xpath("//*[@id='definitionModify']")).click();
	}

	/**
	 * This funcation is for clicking on Employee Session BI Link
	 */
	public BIHome clickEmployeeSessionLink() {
		employeeSession.click();
		LOGGER.info("Clicked on Employee Session Link");
		return this;

	}

	/**
	 * This funcation is for clicking on User Survey BI Link
	 */
	public BIHome clickUserSurveyLink() {
		userSurvey.click();
		LOGGER.info("Clicked on userSurvey  Link");
		return this;

	}

	/**
	 * Click on Employee Session Checkbox Field
	 */

	@FindBy(xpath = "//*[contains(text(), 'Employee Session')]/div/.")
	private WebElement employeeSessions;

	public void setEmployeeSessionCheckboxField() {
		LOGGER.info("In mehtod setEmployeeSessionCheckboxField()");
		WebDriverWait wait = new WebDriverWait(driver, 10);
		try {
			wait.until(ExpectedConditions.elementToBeClickable(employeeSessions));

			if (!employeeSessions.isSelected()) {
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", employeeSessions);
				LOGGER.info("Set Payroll Department Checkbox field");
			}

		} catch (Exception e) {
			LOGGER.error("Exception Occured in setEmployeeSessionCheckboxField()", e);
			this.takeScreenshot("setEmployeeSessionCheckboxField");
		}
	}

	@FindBy(css = "li#fm-tab-export>a")
	private WebElement exportBtn;

	@FindBy(css = "li#fm-tab-export-html>a")
	private WebElement exportToHTML;

	@FindBy(css = "span#fm-message-label")
	private WebElement spinner;

	public void getTable() {
		String home = System.getProperty("user.home");
		removedAllFilesFromDownloads();
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(exportBtn));
		exportBtn.click();
		wait.until(ExpectedConditions.elementToBeClickable(exportToHTML));
		exportToHTML.click();
		wait.until(ExpectedConditions.invisibilityOf(spinner));
		switchToNewTab();
		driver.get("file:///" + home + "/Downloads/" + getFileName(".html"));
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		this.waitForPageLoaded();
		// getBIRowNumber("title","Test Opp");
		// getAllValueFromBITable().get("Title");
		// getBIColumnNumber(column);
		/*
		 *
		 * for(Map.Entry<String, List<String>> hashmap_data : test.entrySet()){ String
		 * key = hashmap_data.getKey(); // contains the keys List<String> val =
		 * hashmap_data.getValue(); // contains arraylists // print all the key and
		 * values in the hashmap System.out.println(key + ": " +val);
		 *
		 * // using interator to get the specific values arraylists Iterator<String> itr
		 * = val.iterator(); int i = 0; String[] data = new String[val.size()]; while
		 * (itr.hasNext()){ String array = itr.next(); data[i] = array;
		 * System.out.println(data[i]); // GET THE VALUE i++; } }
		 */

	}

	/**
	 * This Funcation returns true or flag if list of string exists in BI table. if
	 * any single string is not exists in BITable, it return false.
	 *
	 * @param String
	 * @return boolean verifyBITableRow("Yes,dhruvam,AB10 1AA,cn,17")
	 **/
	public boolean verifyBITableRow(@Parameter String[] strArray) {
		boolean found = false;
		LOGGER.info("In verifyBITableRow()");
		List<WebElement> rows = driver.findElements(By.xpath("/html/body/table/tbody/tr"));
		// read rows in BI Table
		List<String> actualstrings = Arrays.asList(strArray);
		// Stored passed string into list
		for (int i = 2; i < rows.size() + 1; i++)
			// itreate BI rows
		{
			int counter = 0;
			List<WebElement> listElements = driver.findElements(By.xpath("/html/body/table/tbody/tr[" + i + "]/td"));
			// stored row value into list
			List<String> strings = new ArrayList<String>();
			for (WebElement e : listElements) {
				strings.add(e.getText());
				// fetch row element value & stored into list
			}
			LOGGER.info("Array size is " + actualstrings.size());
			for (String object1 : actualstrings)
				// itreate values which passed as argument
			{
				for (String object2 : strings)
					// itreate values of BI table
				{
					if (object1.toLowerCase().contentEquals(object2.toLowerCase()))
						// compaire string passed to argument with BI table string
					{
						counter = counter + 1;
						// increment counter
						LOGGER.info("Found Matched " + object1 + " with" + object2);
					}
				}
				LOGGER.info("Flag return ");
			}
			if (counter == actualstrings.size())
				// check if counter size equals with argument passed.
			{
				found = true;
			}
			LOGGER.info("Occurance is " + counter);
			LOGGER.info("Array size is " + actualstrings.size());
		}
		LOGGER.info("return value from  size is " + actualstrings.size());
		return found;
	}

	/**
	 * This Funcation returns values of specific column Parameter : Actual Column
	 * Name, Actual Column Value, Expected Column Name To fetch values from this
	 * function you can use following way fetchColumnValueByOtherValue("Opportuntity
	 * ID","16","Start time"); Written By: Rajesh Patil
	 */
	private String fetchColumnValueByOtherValue(String actualColumn, String actualColumnValue, String expectedColumn) {
		LOGGER.info("In fetchColumnValueByOtherValue()");
		String value = null;
		HashMap<String, String> map = new HashMap<String, String>();
		map = getRowValue(actualColumn, actualColumnValue);
		// stored table into map
		for (Entry<String, String> entry : map.entrySet()) {
			LOGGER.info("New HashMap Value is " + entry.getKey() + "=" + entry.getValue());
			if (entry.getKey().equalsIgnoreCase(expectedColumn)) {
				value = entry.getValue();
			}
		}
		return value;
	}

	/**
	 * This Funcation retruns all values of row Parameter : Column Name, Column
	 * Value To fetch values from this function you can use following way
	 * HashMap<String, String> map = new HashMap<String, String>(); map =
	 * getRowValue("Opportuntity ID","16"); for (Entry<String, String> entry :
	 * map.entrySet()) { System.out.println("New HashMap Value is "+entry.getKey() +
	 * "=" + entry.getValue()); } Written By: Rajesh Patil
	 */
	private HashMap<String, String> getRowValue(String Column, String Value) {
		LOGGER.info("In Funcation getRowValue()");
		HashMap<String, String> data = new HashMap<String, String>();
		try {
			List<WebElement> Columns_headings = driver
					.findElements(By.xpath("//td[contains(@class, 'columnHeaderCell')]"));
			int columns_count = Columns_headings.size();
			int row_num = getBIRowNumber(Column, Value);
			for (int j = 1; j < columns_count; j++) {
				String keys = driver.findElement(By.xpath("/html/body/table/tbody/tr[1]/td[" + j + "]")).getText();
				String values = driver.findElement(By.xpath("/html/body/table/tbody/tr[" + row_num + "]/td[" + j + "]"))
						.getText();
				LOGGER.info("For Key " + keys + " Value is :" + values);
				data.put(keys, values);
			}
		} catch (Exception e) {
			LOGGER.error("Exception in getRowValue()", e);
			this.takeScreenshot("getRowValue()");
		}
		return data;
	}

	/**
	 * This Funcation assert all values of column
	 *
	 * @param : Column Name
	 */
	public void verifyColumnValues(String Column, String Value) {
		int i = 0;
		List<String> valueList = new ArrayList<String>();
		valueList = fetchColumnValues(Column);
		for (String g : valueList) {
			LOGGER.info("Values from list are " + g);
			if (g.equalsIgnoreCase(Value)) {
				i = i + 1;
			}
		}
		LOGGER.info("Actual Count of " + Value + " in BI table is " + i + " expected count is " + valueList.size());
		assertEquals(i, valueList.size());
	}

	/**
	 * This Funcation retruns all values of column
	 *
	 * @param : Column Name
	 * @return ArrayList<String>() To fetch values from this function you can use
	 *         following way List<String> valueList = new ArrayList<String>();
	 *         valueList = getActualValue("Is Virtual?"); for (String g: valueList)
	 *         { System.out.println(g);
	 * @author rajeshpatil
	 */
	private List fetchColumnValues(String Column) {
		LOGGER.info("In fetchColumnValues()");
		List<String> values = new ArrayList<String>();
		try {
			// read values from BI table
			Map<String, List<String>> test = getBITableData();
			// itreate values
			for (Map.Entry<String, List<String>> entry : test.entrySet()) {
				entry.getKey();
				if (entry.getKey().equalsIgnoreCase(Column)) {
					LOGGER.info("Column " + Column + " Values are " + test.get(Column));
					values.addAll(test.get(Column));
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception in fetchColumnValues()", e);
			this.takeScreenshot("fetchColumnValues()");
		}
		return values;
	}

	/**
	 * This Funcation read BI table from HTML page Parameter :
	 *
	 * @author rajeshpatil
	 */
	private Map<String, List<String>> getBITableData() {
		Map<String, List<String>> test = null;
		try {
			LOGGER.info("In getBITableData()");
			// No.of columns
			List<WebElement> col = driver.findElements(By.xpath("/html/body/table/tbody/tr[1]/td"));
			LOGGER.info("No of cols are : " + col.size());
			// No.of rows
			List<WebElement> rows = driver.findElements(By.xpath("/html/body/table/tbody/tr"));
			LOGGER.info("No of rows are : " + rows.size());
			test = new HashMap<String, List<String>>();
			new ArrayList<String>();
			List<String> values = new ArrayList<String>();
			// read all the columns
			for (int j = 1; j < col.size(); j++) {
				String keys = driver.findElement(By.xpath("/html/body/table/tbody/tr[1]/td[" + j + "]")).getText();
				LOGGER.info("Column Name is " + keys);
				// read all the values
				for (int i = 2; i < rows.size() + 1; i++) {
					int index = i - 2;
					values.add(index, driver.findElement(By.xpath("/html/body/table/tbody/tr[" + i + "]/td[" + j + "]"))
							.getText());
					LOGGER.info("Values " + i + " is " + values);
				}
				// Stored column & its all values
				test.put(keys, values);
				values = new ArrayList<String>();
			}
		} catch (Exception e) {
			LOGGER.error("Exception in getBITableData()", e);
			this.takeScreenshot("getBITableData()");
		}
		return test;
	}

	/**
	 * This Funcation is return row number
	 *
	 * @param Column Name, Column Value
	 * @author rajeshpatil
	 * @return int
	 **/
	private int getBIRowNumber(String Column, String value) {
		LOGGER.info("In getBIRowNumber()");
		int i = 0;
		try {
			// read all rows
			List<WebElement> rows = driver.findElements(By.xpath("/html/body/table/tbody/tr"));
			LOGGER.info("No of rows are : " + rows.size());
			for (i = 2; i < rows.size() + 1; i++) {
				LOGGER.info("printAllBIRowValue value is : " + driver
						.findElement(
								By.xpath("/html/body/table/tbody/tr[" + i + "]/td[" + getBIColumnNumber(Column) + "]"))
				.getText());
				// if value matched return occurance
				if (value.equalsIgnoreCase(driver
						.findElement(
								By.xpath("/html/body/table/tbody/tr[" + i + "]/td[" + getBIColumnNumber(Column) + "]"))
						.getText())) {
					LOGGER.info("Row  Number returned is " + i);
					return i;
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception in getBIRowNumber()", e);
			this.takeScreenshot("getBIRowNumber()");
		}
		return i;
	}

	/**
	 * This funcation is return column number in BI table
	 *
	 * @param Column
	 * @return int
	 * @author rajeshpatil
	 */
	private int getBIColumnNumber(String Column) {
		LOGGER.info("In getBIColumnNumber()");
		int k = 1;
		try {
			List<WebElement> col = driver.findElements(By.xpath("/html/body/table/tbody/tr[1]/td"));
			LOGGER.info("No of cols are : " + col.size());
			for (WebElement str : col) {
				LOGGER.info("Column value is " + str.getText());
				if (str.getText().equalsIgnoreCase(Column)) {
					LOGGER.info("Column No of virtual is" + k);
					return k;
				}
				k++;
			}
		} catch (Exception e) {
			LOGGER.error("Exception in getBIColumnNumber()", e);
			this.takeScreenshot("getBIColumnNumber()");
		}
		return k;
	}

	public void openNewTab() {
		LOGGER.info("In Open New Tab()");
		((JavascriptExecutor) driver).executeScript("window.open('about:blank','_blank');");
	}

	public void switchToNewTab() {
		try {
			LOGGER.info("In switchToNewTab()");
			Thread.sleep(500);
			openNewTab();
			String subWindowHandler = null;
			Set<String> handles = driver.getWindowHandles();
			LOGGER.info("Current Window Handler is " + handles);
			Iterator<String> iterator = handles.iterator();
			while (iterator.hasNext()) {
				subWindowHandler = iterator.next();
				LOGGER.info("Sub Window Handler is " + subWindowHandler);
			}
			driver.switchTo().window(subWindowHandler);
			LOGGER.info("Switched to New Window Handler is " + subWindowHandler);
		} catch (InterruptedException e) {
			LOGGER.error("Exception in switchToNewTab()", e);
			this.takeScreenshot("switchToNewTab()");
		}
	}

	/**
	 * @param extnesion This Method return Single file name from download folders
	 * @author rajeshpatil
	 */
	private String getFileName(String extnesion) {
		LOGGER.info("In getFileName()");
		String FileName = null;
		try {
			String home = System.getProperty("user.home");
			LOGGER.info("File with " + extnesion + " is looking into " + home + "directory");
			new File(home + "/Downloads");
			File folder = new File(home + "/Downloads");
			File[] listOfFiles = folder.listFiles();
			folder.listFiles();
			for (File listOfFile : listOfFiles) {
				if (listOfFile.getName().endsWith(extnesion)) {
					/*
					 * if (listOfFile.isFile()) { System.out.println("File " +
					 * listOfFile.getName()); } else if (listOfFile.isDirectory()) {
					 * System.out.println("Directory " + listOfFile.getName()); }
					 */
					FileName = listOfFile.getName();
					LOGGER.info("File Name in Download Folder is " + listOfFile.getName());
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception in getFileName()", e);
			this.takeScreenshot("getFileName()");
		}
		return FileName;
	}

	@FindBy(css = "li#fm-tab-export-csv>a")
	WebElement exportTocsvBtn;

	@Step("Click On Export To CSV Button")
	public void clickOnExportToCsvBtn() {
		SoftAssert soft_assert = new SoftAssert();
		try {
			LOGGER.info("In clickOnExportToCsvBtn funcation");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(exportBtn));
			this.removedAllFilesFromDownloads();
			exportBtn.click();
			wait.until(ExpectedConditions.elementToBeClickable(exportTocsvBtn));
			exportTocsvBtn.click();
			LOGGER.info("In clicked On ExportToCsvBtn");
			Thread.sleep(5000);
		} catch (InterruptedException e) {
			LOGGER.error("Error in clickOnExportToCsvBtn", e);
		}
		soft_assert.assertTrue(this.isFileDownloaded_Ext(".csv"), ".Csv File Downloaded Sucessfully");
		soft_assert.assertAll();
	}

	@FindBy(css = "li#fm-tab-export-excel>a")
	WebElement clickOnExportToExcelBtn;

	@Step("Click On Export To Excel Button")
	public void clickOnExportToExcel() {
		new SoftAssert();
		try {
			this.removedAllFilesFromDownloads();
			LOGGER.info("In clickOnExportToExcel funcation");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(clickOnExportToExcelBtn));
			clickOnExportToExcelBtn.click();
			LOGGER.info("In clicked On ExportToExcelBtn");
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			LOGGER.error("Error in clickOnExportToExcel", e);
		}
	}

	@FindBy(css = "li#fm-tab-export-pdf>a")
	WebElement clickOnExcelToPdf;

	@Step("Click On Excel To PDF Button")
	public void clickOnExcelToPdfButton() {
		new SoftAssert();
		try {
			this.removedAllFilesFromDownloads();
			LOGGER.info("In clickOnExcelToPdfButton funcation");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(clickOnExcelToPdf));
			clickOnExcelToPdf.click();
			LOGGER.info("In clicked On OnExcelToPdf");
			Thread.sleep(10000);
		} catch (InterruptedException e) {
			LOGGER.error("Error in clickOnExcelToPdfButton", e);
		}
	}

	public void clickOnExportButton() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(exportBtn));
		exportBtn.click();

	}

	/**
	 *
	 */
	@FindBy(xpath = "//a[contains(@href, '/admin/bifm/definition/domain_id/16')]")
	WebElement captureXLink;

	public void clickCaptureXLink() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(captureXLink));
		LOGGER.info("Clicked on CaptureX Link");
		captureXLink.click();

	}
}
