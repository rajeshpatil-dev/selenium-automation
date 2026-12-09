package com.givingforce.automation.pages;

import java.io.File;
import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.remote.Augmenter;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Parameters;
import org.testng.asserts.SoftAssert;

import com.givingforce.automation.pages.common.TopMenu;
import com.givingforce.automation.pages.mf.UserSideMfApp;
import com.givingforce.automation.util.DBConnection;
import com.givingforce.automation.util.ExcelWriter;
import com.givingforce.automation.util.FormFieldSettings;
import com.givingforce.automation.util.GlobalSettings;
import com.givingforce.automation.util.MailClient;
import com.givingforce.automation.util.RunBatchFile;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Parameter;
import ru.yandex.qatools.allure.annotations.Step;

/**
 * @author rajeshpatil
 *
 */

public class BasePage {

	private static final boolean True = false;
	public WebDriver driver;
	public TopMenu menu;

	/**
	 * @author rajeshpatil constructor is defining for topmenu for all pages.
	 */
	public BasePage() {
	}

	public BasePage(WebDriver driver) {
		this.driver = driver;
		menu = (TopMenu) driver;

	}

	Logger LOGGER = Logger.getLogger(BasePage.class);
	@FindBy(xpath = "//a[@href='/adminvol/opp/home']")
	WebElement createLink;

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
	WebElement volLink;

	@Step("clicking on vol link from user side")
	public void clickVolLink() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(volLink));
		if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
			volLink.sendKeys("");
			volLink.click();
		} else {
			volLink.click();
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

	@FindBy(xpath = "//li//a[@href='/uservol/opp/search']")
	WebElement searchLink;

	@Step("Clicking on search Opportunity link")
	public void searchOpportunity() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(searchLink));
		searchLink.sendKeys("");
		searchLink.click();
	}

	/*
	 * <<<<<<< HEAD This method is use for selection of the calendar Parameter
	 * passing to this method is in dd/mmm/yyyy format i.e. 18/Jun/2018 ======= This
	 * method is use for selection of the calendar Parameter passing to this method
	 * is in dd/mmm/yyyy format i.e. 18/Jun/2018 >>>>>>> origin/develop
	 */
	public void selectCalDate(String date) throws ParseException, InterruptedException {
		try {
			LOGGER.info(" inside  selectCalDate");
			DateFormat formatter;
			formatter = new SimpleDateFormat("MM/dd/yyyy");
			Calendar c = Calendar.getInstance();
			String splitter[] = date.split("/");
			String month = splitter[1]; // get month from user input
			String day = splitter[0]; // get day from user input
			String year = splitter[2]; // get year from user input

			String NewDate = month + "/" + year; // get month/year from user
			// input
			DateFormat dateFormat1 = new SimpleDateFormat("MMMM/yyyy");
			// get current date time with Date()
			Date currentDate = new Date(); // get current date
			Date inputDate = new SimpleDateFormat("MMM/yyyy").parse(NewDate);
			// parsing user inputdate
			String date3 = dateFormat1.format(inputDate); // parse user input
			// date into MMMM/YYYY
			// (November/2018)
			// format
			String splitter1[] = date3.split("/"); // split date
			String month1 = splitter1[0]; // get month i.e. November
			String year1 = splitter1[1]; // get year i.e. 2019
			String month_year = month1 + " " + year1; // build new string i.e

			c.setTime(inputDate);
			c.add(Calendar.DATE, Integer.parseInt(day) - 1);
			new SimpleDateFormat("E MMM dd HH:mm:ss Z yyyy");
			Date currentDatePlusOne = c.getTime();
			formatter.format(currentDatePlusOne);
			WebElement activeTable = driver
					.findElement(By.xpath(".//div[@class='datepicker-days']/table/thead/tr/th/../../..")); // get
			WebElement monthYear = driver.findElement(By.cssSelector(
					"body > div.datepicker.datepicker-dropdown.dropdown-menu.datepicker-orient-left.datepicker-orient-bottom > div.datepicker-days > table > thead > tr > th.datepicker-switch"));

			WebElement prevButton = activeTable.findElement(By.xpath("//thead/tr/th[@class='prev']"));
			WebElement nextButton = activeTable.findElement(By.xpath("//thead/tr/th[@class='next']")); // get
			// calendar
			// next
			// button
			if (monthYear.getText().equals(month_year)) // check if user input
			{

				Boolean isPresent = driver
						.findElements(By.cssSelector("div.datepicker-days > table > tbody > tr > td.today.day"))
						.size() > 0;

				if (isPresent
						&& driver.findElement(By.cssSelector("div.datepicker-days > table > tbody > tr > td.today.day"))
								.getText().equals(day)) // check if today is
				// equal with input date
				// day field
				{
					WebElement tday = driver
							.findElement(By.cssSelector("div.datepicker-days > table > tbody > tr > td.today.day"));
					WebDriverWait wait = new WebDriverWait(driver, 10);
					wait.until((ExpectedConditions.visibilityOf(tday)));
					JavascriptExecutor executor = (JavascriptExecutor) driver;
					executor.executeScript("arguments[0].click();", tday); // click
					return;
				} else {
					List<WebElement> days = activeTable.findElements(By.xpath("//tbody/tr/td[@class='day']")); // get
					for (WebElement d : days) {
						if (d.getText().equals(day)) { // if input date day is
							// match with active days
							// in calendar
							JavascriptExecutor executor = (JavascriptExecutor) driver;
							executor.executeScript("arguments[0].click();", d);
							return;
						}
					}
				}
			} else if (currentDate.before(currentDatePlusOne)) {
				if (nextButton.isDisplayed()) {
					WebDriverWait wait = new WebDriverWait(driver, 15);
					wait.until(ExpectedConditions.visibilityOf(nextButton));
					nextButton.click(); // click on next button of calendar
					selectCalDate(date);
				} else {
					LOGGER.info("Next button of calendar is disabled, date is invalid");
				}
			}
			if (currentDate.after(currentDatePlusOne)) {
				if (prevButton.isDisplayed()) {
					WebDriverWait wait = new WebDriverWait(driver, 15);
					wait.until(ExpectedConditions.visibilityOf(prevButton));
					prevButton.click(); // click on previous button of calendar
					selectCalDate(date);
				} else {
					LOGGER.info("Previous button of calendar is disabled, date is invalid");
				}
			}
		} catch (Exception e) {
			takeScreenshot("selectCalDate");
			LOGGER.error("selectCalDate : " + e.getMessage());
		}
	}

	/* This method is useful for select Marchandise cap & Tshirt */

	@FindBy(css = "#merchandiseRow > div.col-md-10.form-inline.fieldset")
	WebElement merchandiseSection;

	@FindBy(css = "#appItem2")
	WebElement Item2;

	@FindBy(css = "#appItem1")
	WebElement Item1;

	@Step("Enter Marchandise Detail")
	public void enterMarchandise(String CapSize, String TshirtSize) {
		LOGGER.info("Inside enterMarchandise");
		LOGGER.info(CapSize);
		LOGGER.info(TshirtSize);
		try {
			if (merchandiseSection.isDisplayed()) {
				Select cap = new Select(driver.findElement(By.xpath("//*[@id='appItem2']")));
				Select Tshirt = new Select(driver.findElement(By.xpath("//*[@id='appItem1']")));
				cap.selectByVisibleText(CapSize);
				Tshirt.selectByVisibleText(TshirtSize);
			} else {
				LOGGER.info("Marchandise is not enabled");
			}
		} catch (Exception e) {
			this.takeScreenshot("select Marchandise");
			LOGGER.error("enterMarchandise  :" + e.getMessage());

		}
	}

	@Step("Enter Physical Requirements")
	@Parameters({ "reqText" })
	public void enterVolResPhysicalReq(String reqText) {
		LOGGER.info("Inside enterVolResPhysicalReq");
		SoftAssert soft_assert = new SoftAssert();
		try {
			String stat = FormFieldSettings.getInstance().getSetting("physical_requirements", "USER_VOL_OPP_ADD_OWN");
			LOGGER.info(stat);
			if (stat.equals("A")) {
				WebElement phyreq = driver.findElement(By.xpath(".//*[@id='physical_requirements']"));
				soft_assert.assertTrue(phyreq.isDisplayed(), "Physical Requirements textbox is dispalyed");
				phyreq.sendKeys(reqText);
			}
		} catch (Exception e) {
			takeScreenshot("enterVolResPhysicalReq");
			LOGGER.error("enterVolResPhysicalReq :" + e.getMessage());
		}

	}

	@FindBy(css = "#continue-button")
	WebElement cntbtn;

	@Step("Click on Clash Popup")
	public void checkForClashPopUp() {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 500);
			if (isElementPresent(By.xpath("//span[contains(text(),'Please confirm estimated hours')]"))) {
				wait.until(ExpectedConditions.elementToBeClickable((cntbtn)));
				cntbtn.sendKeys("");
				cntbtn.click();
			}
			Thread.sleep(1000);
			if (isElementPresent(By.xpath("//div[contains(@class,'ui-dialog')]//span[contains(text(),'Warning')]"))) {
				Thread.sleep(1000);
				cntbtn.sendKeys("");
				cntbtn.click();
			}
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("checkForClashPopUp");
			e.printStackTrace();
		}
	}

	@FindBy(css = ".btn.btn-primary")
	WebElement recLogContinueBtn;

	public void clickRecLogHoursContinue() {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", recLogContinueBtn);
		try {
			this.checkForClashPopUp();
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clickRecLogHoursContinue");
			e.printStackTrace();
		}
	}

	// used to take screenshot whenever exception is occured
	public void takeScreenshot(String method) {
		String timeStamp = new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new Date());
		String path = (TestConfig.getProperty("pathforscreenshot") + "/" + method + timeStamp + ".png");
		try {
			WebDriver augmentedDriver = new Augmenter().augment(driver);
			File source = ((TakesScreenshot) augmentedDriver).getScreenshotAs(OutputType.FILE);
			FileUtils.copyFile(source, new File(path));
		} catch (IOException e) {
			path = "Failed to capture screenshot: " + e.getMessage();
		}
	}

	@FindBy(css = "input#physical_location2")
	WebElement virtualvol;

	@Step("Select Virtual Volunteering")
	public void setVirtualVol() {
		try {
			LOGGER.info("Inside setVirtualVol");
			if (this.isElementPresent(By.cssSelector("input#physical_location2"))) {
				WebDriverWait wait = new WebDriverWait(driver, 500);
				wait.until(ExpectedConditions.visibilityOf((virtualvol)));
				JavascriptExecutor executor = (JavascriptExecutor) driver;
				executor.executeScript("arguments[0].click();", virtualvol);
			}
		} catch (Exception e) {
			takeScreenshot("setVirtualVol");
		}
	}

	@FindBy(css = "#coding_1_chzn")
	WebElement themelist;

	@FindBy(css = "#coding_1_chzn >div.chzn-drop>ul >li:nth-child(1)")
	WebElement theme11;

	@Step("Select Theme")
	public void themeselect() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		if (isElementExists(By.cssSelector("#coding_1_chzn"))) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#coding_1_chzn ")));
			wait.until(ExpectedConditions.elementToBeClickable(themelist));
			themelist.click();
		}
		Thread.sleep(1000);
		if (isElementExists(By.cssSelector("#coding_1_chzn >div.chzn-drop>ul >li:nth-child(1)"))) {
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.cssSelector("#coding_1_chzn >div.chzn-drop>ul >li:nth-child(1)")));
			wait.until(ExpectedConditions.elementToBeClickable(theme11));
			theme11.click();
		}
	}

	@FindBy(css = "#start_dts")
	WebElement startdts;

	@FindBy(css = "div#oppTag_chzn")
	WebElement discription_dropdwn;

	@FindBy(css = "div#oppTag_chzn >div>ul>li:nth-child(2)")
	WebElement discription_dropdwn_item;

	@Step("Select Theme")
	public void description_dropdown() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		LOGGER.info("Inside description_dropdown");
		if (isElementExists(By.cssSelector("div#oppTag_chzn"))) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("div#oppTag_chzn")));
			discription_dropdwn.click();
		}
		Thread.sleep(2000);

		if (isElementExists(By.cssSelector("div#oppTag_chzn >div>ul>li:nth-child(2)"))) {
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.cssSelector("div#oppTag_chzn >div>ul>li:nth-child(2)")));
			discription_dropdwn_item.click();
		}
		Thread.sleep(2000);
	}

	@FindBy(css = "textarea#description")
	WebElement textarea;

	@Step("Enter Data in 'Provide a description' text area")
	public void describeOpportunity(String Oppdescription) {
		LOGGER.info(Oppdescription);
		if (isElementExists(By.cssSelector("textarea#description"))) {
			SoftAssert soft_assert = new SoftAssert();
			textarea.clear();
			textarea.sendKeys(Oppdescription);
			soft_assert.assertEquals(true, textarea.isDisplayed());
			soft_assert.assertAll();
		}
	}

	@FindBy(css = "#oppSkills_chzn > ul.chzn-choices")
	WebElement skillTraingTxtBox;

	@FindBy(css = "#oppSkills_chzn > div.chzn-drop > ul.chzn-results > li:first-child")
	WebElement skillsitem;

	@Step("Entering Skills and Training")
	public void selectSkillsTraining() throws ElementNotVisibleException {
		LOGGER.info("Inside skill and training");
		try {
			if (this.isElementPresent(By.cssSelector("#oppSkills_chzn > ul.chzn-choices"))) {
				if (this.isElementVisible(By.cssSelector("#oppSkills_chzn > ul.chzn-choices"))) {
					skillTraingTxtBox.click();
					Assert.assertEquals(true, skillTraingTxtBox.isDisplayed());
					skillsitem.click();
					LOGGER.info("clicked on skill item");
				}
			}
		} catch (Exception e) {
			takeScreenshot("selectSkillsTraining");
			LOGGER.error("selectSkillsTraining  :" + e.getMessage());
		}
	}

	@FindBy(xpath = "//*[@id='coding_2']/following-sibling::div/div//li[1]")
	WebElement programme2;

	@FindBy(css = "#coding_2_chzn")
	WebElement proginput;

	@Step("Clicking on coding2 tag")
	public void checkProgramme2() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 30);
		if (isElementExists(By.cssSelector("#coding_2_chzn"))) {
			wait.until(ExpectedConditions.visibilityOf(proginput));
			wait.until(ExpectedConditions.elementToBeClickable(proginput));
			proginput.click();
		}
		Thread.sleep(1000);
		if (isElementExists(By.cssSelector("#coding_2_chzn >div.chzn-drop>ul >li:nth-child(1)"))) {
			wait.until(ExpectedConditions.visibilityOf(programme2));
			wait.until(ExpectedConditions.elementToBeClickable(programme2));
			programme2.click();
		}
	}

	@FindBy(css = "#coding_2_chzn")
	WebElement programmelist1;

	@FindBy(css = "#coding_3_chzn >div.chzn-drop>ul >li:nth-child(1)")
	WebElement programme3;

	@FindBy(css = "#coding_3_chzn")
	WebElement proginput3;

	@Step("Clicking on coding3 tag")
	public void checkProgramme3() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (isElementExists(By.cssSelector("#coding_3_chzn"))) {
			wait.until(ExpectedConditions.visibilityOf(proginput3));
			wait.until(ExpectedConditions.elementToBeClickable(proginput3));
			proginput3.click();
		}
		Thread.sleep(500);
		if (isElementExists(By.cssSelector("#coding_3_chzn >div.chzn-drop>ul >li:nth-child(1)"))) {
			wait.until(ExpectedConditions.visibilityOf(programme3));
			wait.until(ExpectedConditions.elementToBeClickable(programme3));
			programme3.click();
		}
	}

	@FindBy(css = "#coding_4_chzn")
	WebElement dropInput4;

	@FindBy(css = "#coding_4_chzn >div.chzn-drop>ul >li:nth-child(1)")
	WebElement dropDown4;

	@Step("Clicking on coding4 tag")
	public void checkProgramme4() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (isElementExists(By.cssSelector("#coding_4_chzn"))) {
			dropInput4.click();
		}
		Thread.sleep(1000);
		if (isElementExists(By.cssSelector("#coding_4_chzn >div.chzn-drop>ul >li:nth-child(1)"))) {
			wait.until(ExpectedConditions.elementToBeClickable(dropDown4));
			dropDown4.click();
		}
	}

	@FindBy(css = "#contact_name")
	WebElement ContactName;

	@FindBy(css = "#contact_tel")
	WebElement ContactPhone;

	@FindBy(css = "#contact_email")
	WebElement ContactEmail;

	@Step("Enter Contact Details")
	public void contactDetails(String cname, String cphone, String cmail) {
		enterContactName(cname);
		enterContactPhone(cphone);
		enterContactEmail(cmail);
	}

	@Step("Enter Contact Email")
	public void enterContactEmail(String cmail) {
		LOGGER.info("Inside enterContactEmail");
		if (isElementExists(By.cssSelector("#contact_email"))) {
			ContactEmail.clear();
			ContactEmail.sendKeys(cmail);
			Assert.assertTrue(ContactEmail.isDisplayed());
		}
	}

	@Step("Enter Contact Phone")
	public void enterContactPhone(String cphone) {
		LOGGER.info("Inside enterContactPhone");
		if (isElementExists(By.cssSelector("#contact_tel"))) {
			ContactPhone.clear();
			ContactPhone.sendKeys(cphone);
			Assert.assertTrue(ContactPhone.isDisplayed());
		}
	}

	@Step("Enter Contact Name")
	public void enterContactName(String cname) {
		LOGGER.info("Inside enterContactName");
		if (isElementExists(By.cssSelector("#contact_name"))) {
			ContactName.clear();
			ContactName.sendKeys(cname);
			Assert.assertTrue(ContactName.isDisplayed());
		}
	}

	@FindBy(id = "btnAddTeamMember")
	WebElement addTeamButton;

	@FindBy(css = "input#memberType")

	WebElement addTeamPopup;

	@FindBy(id = "memberType")
	WebElement colleague;

	@FindBy(id = "colleagueName")
	WebElement colleageTxt;

	@FindBy(xpath = "//body/ul/li")
	WebElement list;

	@FindBy(id = "inviteButton")
	WebElement inviteButton;

	@FindBy(xpath = ".//button[contains(text(), 'Colleague to')]")
	WebElement addColleagueToTeam;

	@FindBy(css = "button.btn.btn-default")
	WebElement closeTeamMemberPopup;

	@Step("Add team member to team")
	public void addTeamMembers(String teamMember) throws InterruptedException {
		try {
			SoftAssert soft_assert = new SoftAssert();
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			String stat = GlobalSettings.getInstance().getSetting("vol_guests_allowed");
			wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
			soft_assert.assertTrue(addTeamButton.isDisplayed());
			wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
			addTeamButton.click();
			LOGGER.info("Clicked on Team Member Button");
			wait.until(ExpectedConditions.visibilityOf(colleageTxt));
			if (stat.equals("A")) {
				soft_assert.assertTrue(colleague.isDisplayed());
				colleague.click();
			}
			colleageTxt.sendKeys(teamMember);
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[contains(.,'" + teamMember + "')]")).click();
			LOGGER.info("Added Team Member " + teamMember);
			Thread.sleep(1000);
			driver.findElements(By.cssSelector(".btn.btn-success.colleagueItem")).size();
			Actions actions = new Actions(driver);
			if (true) {
				if (isElementExists(By.xpath("//button[@id='inviteButton']"))) {
					if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
						inviteButton.sendKeys("");
						inviteButton.click();
					} else {
						actions.moveToElement(inviteButton).click().perform();
					}
				} else {
					if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
						addColleagueToTeam.sendKeys("");
						addColleagueToTeam.click();
					} else {
						actions.moveToElement(addColleagueToTeam).click().perform();
					}
				}
				LOGGER.info("Clicked on add colleague button");
				wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
				closeTeamMemberPopup.sendKeys("");
				closeTeamMemberPopup.click();
				Thread.sleep(1000);
				if (this.isElementPresent(By.xpath("//input[(@type='hidden') and (@value ='" + teamMember + "')]"))) {
					LOGGER.info("User " + teamMember + " Successfully added as Team Member");
				} else {
					LOGGER.info("Not able to add user" + teamMember);
				}
			}
		} catch (Exception e) {
			LOGGER.error("Not able to add Team Member " + teamMember, e);
			this.takeScreenshot("clickRecordAddTeamMember");
		}
	}

	@Step("Enter ECI Detail of the Team Member. ")
	public void enterECIDetail(String Emergency_Contact_Name_text, String Emergency_Contact_Number_text,
			String Emergency_Contact_Relationship_text) throws IOException {
		String s = GlobalSettings.getInstance().getSetting("vol_emergency_contact_support_enabled");
		LOGGER.info("ECI DEATILS :  " + s);
		SoftAssert softAssertion = new SoftAssert();
		try {
			if (s.equalsIgnoreCase("Y")) {
				WebDriverWait wait = new WebDriverWait(driver, 500);
				wait.until(ExpectedConditions.elementToBeClickable(emergency_contact_name_text)); // Enter
				emergency_contact_name_text.clear();
				emergency_contact_name_text.sendKeys(Emergency_Contact_Name_text);
				softAssertion.assertEquals(emergency_contact_name_text.getText(), Emergency_Contact_Name_text);
				wait.until(ExpectedConditions.elementToBeClickable(emergency_contact_number_text)); // Enter
				emergency_contact_number_text.clear();
				emergency_contact_number_text.sendKeys(Emergency_Contact_Number_text);
				softAssertion.assertEquals(emergency_contact_number_text.getText(), Emergency_Contact_Number_text);
				wait.until(ExpectedConditions.elementToBeClickable(emergency_contact_relationship_text)); // Enter
				emergency_contact_relationship_text.clear();
				emergency_contact_relationship_text.sendKeys(Emergency_Contact_Relationship_text);
				softAssertion.assertEquals(emergency_contact_relationship_text.getText(),
						Emergency_Contact_Relationship_text);
			}
		} catch (Exception e) {
			this.takeScreenshot("ECI Snapshot");
			LOGGER.error("enterECIDetail  : " + e);
		}
	}

	@FindBy(css = "#emergency_contact_name")
	WebElement emergency_contact_name_text;

	@FindBy(css = "#emergency_contact_number")

	WebElement emergency_contact_number_text;

	@FindBy(css = "#emergency_contact_relationship")
	WebElement emergency_contact_relationship_text;

	@FindBy(css = "#content > div.modal.fade.addEditPopup.in > div > div > div.modal-footer > button.btn.btn-success.colleagueEditItem")
	WebElement eci_save;

	@FindBy(css = "#content > div.modal.fade.addEditPopup.in > div > div > div.modal-footer > button.btn.btn-default")
	WebElement eci_close;

	@FindBy(xpath = "//div[@class='form-submit']/input[@value='Continue >' and @type='button']")
	WebElement recContinueBtn;

	@Step("Click on Continue Button")
	public void clickRecContinue() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(recContinueBtn));
		if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
			System.out.println("Inside IE method");
			recContinueBtn.sendKeys("");
			recContinueBtn.click();
		} else {
			recContinueBtn.click();
		}
		try {
			this.checkForClashPopUp();
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clickRecContinue");
		}
	}

	@FindBy(css = ".alert-danger")
	WebElement errorMessage;

	/*
	 * This method is used to check error message is displayed on page or not"
	 */
	public boolean hasError() {
		try {
			return errorMessage.isDisplayed();
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public void checkCheckBox(By by) throws InterruptedException {
		if (!driver.findElement(by).isSelected()) {
			LOGGER.info("inside actual clicked...!");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(by));
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				driver.findElement(by).sendKeys("");
				driver.findElement(by).click();
			} else {
				driver.findElement(by).click();
			}
		}
	}

	public void uncheckCheckBox(By by) {
		driver.findElement(by).click();
	}

	@FindBy(xpath = ".//input[ @id='estimated_work_hours'] | .//input[@id='estimated_hours']")

	WebElement estiHours;

	@FindBy(xpath = ".//input[@id='estimatedMin'] | .//input[@id='estimatedWorkMin']")

	WebElement estiMin;

	@FindBy(xpath = "//*[@id='calEtimatedHours']")

	WebElement estiHoursBtn;

	@Step("Estimated hours and minutes")
	public void estimatedHours(String estHours, String estMins) throws Exception {
		String estimatedHoursGlobalSetting = GlobalSettings.getInstance().getSetting("calculate_estimated_hours");
		LOGGER.info(estimatedHoursGlobalSetting);
		LOGGER.info("Estimated Hours" + estHours);
		LOGGER.info("Estimated Min" + estMins);
		if (isElementExists(By.xpath(".//input[ @id='estimated_work_hours'] | .//input[@id='estimated_hours']"))) {
			estiHours.sendKeys(estHours);
		}
		if (isElementExists(By.xpath(".//input[@id='estimatedMin'] | .//input[@id='estimatedWorkMin']"))) {
			estiMin.sendKeys(estMins);
		}

	}

	@FindBy(xpath = ".//input[@id='estimated_personal_hours' or @id='personal_hours']")
	WebElement ePHours;
	@FindBy(xpath = ".//input[@id='estimatedPersonalMin' or @id='personalMin']")
	WebElement ePMins;

	@Step("Entering Personal Estimate Hours")
	public void estimatedPersonalHours(String estHours, String estMins) throws InterruptedException {
		LOGGER.info("Inside Personal estimatedHours");
		ePHours.clear();
		ePHours.sendKeys(estHours);
		ePMins.clear();
		ePMins.sendKeys(estMins);
	}

	@FindBy(xpath = ".//*[@id='oppTag_chzn_o_0']")
	WebElement categoryTag;

	@FindBy(xpath = ".//*[@id='oppTag_chzn']")
	WebElement categoryTagLocate;

	@Step("Choose Choose tags to assign to this opportunity")
	public void checkTag(String tag) {
		WebDriverWait wait = new WebDriverWait(driver, 30);
		wait.until(ExpectedConditions.elementToBeClickable(categoryTagLocate));
		categoryTagLocate.click();
		wait.until(ExpectedConditions.elementToBeClickable(categoryTag));
		WebElement tagUL = driver.findElement(By.xpath(".//*[@id='oppTag_chzn']/div/ul"));
		List<WebElement> tagList = tagUL.findElements(By.tagName("li"));
		for (WebElement li : tagList) {
			if (li.getText().equals(tag)) {
				li.clear();
				li.click();
			}
		}
	}

	@Step("Enter Data in Note For Admin")
	public void enterAdminNote(String noteText) {
		SoftAssert soft_assert = new SoftAssert();
		WebElement adminNote = driver.findElement(By.xpath(".//*[@id='admin_note']"));
		adminNote.sendKeys(noteText);
		soft_assert.assertEquals(adminNote.getText(), noteText);
	}

	public String getErrorText() {
		return errorMessage.getText();
	}

	public boolean isElementPresent(By by) throws Exception {
		try {
			if (driver.findElements(by).size() > 0) {
				return true;
			} else {
				return false;
			}
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	public boolean isElementExists(By by) {
		try {
			driver.findElement(by);
			return true;
		} catch (NoSuchElementException e) {
			return false;
		}
	}

	@FindBy(css = "input[value='Confirm']")
	WebElement confirmBtn;

	@Step("Clicking on the Confirm button")
	public void doConfirm() {
		LOGGER.info("Inside doConfirm");
		WebDriverWait wait = new WebDriverWait(driver, 1500);
		Assert.assertTrue(confirmBtn.isDisplayed());
		wait.until(ExpectedConditions.elementToBeClickable(confirmBtn));
		try {
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				confirmBtn.sendKeys("");
				confirmBtn.click();
			} else {
				confirmBtn.click();
			}
			Thread.sleep(500);
		} catch (InterruptedException e) {
			this.takeScreenshot("doConfirm");
			LOGGER.error("Exception in doConfirm method" + e);
		}
	}

	@FindBy(xpath = "//*[contains(@href,'/login/switch')]")
	WebElement switchAdminLink;

	@Step("Clicking on Switch to Admin link")
	public void switchToAdmin() throws InterruptedException {
		MailClient db = new MailClient();
		db.executeScriptToDeleteEmailLog();
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		if (isElementExists(By.xpath("//*[contains(@href,'/login/switch')]"))) {
			wait.until(ExpectedConditions.elementToBeClickable(switchAdminLink));
			switchAdminLink.click();
		}
		Thread.sleep(1000);
		twoFactorAuth();
	}

	@Step("Clicking on Return to Employee link")
	public void returnToEmployee() {
		if (isElementExists(By.xpath("//*[contains(@href,'/admin/index/switch')]"))) {
			driver.findElement(By.xpath("//*[contains(@href,'/admin/index/switch')]")).click();
			WebDriverWait wait = new WebDriverWait(driver, 500);
			wait.until(ExpectedConditions
					.visibilityOf(driver.findElement(By.xpath("//*[contains(@href,'/login/switch')]"))));
		}
	}

	@FindBy(css = "input#title")
	WebElement title;

	@Step("Entering Title of Opportunity")
	public void oppTitle(String OppTitle) {
		LOGGER.info("Inside oppTitle");
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.visibilityOf(title));
		try {
			title.clear();
			title.sendKeys(OppTitle);
			Assert.assertEquals(true, title.isDisplayed());
		} catch (Exception e) {
			this.takeScreenshot("oppTitle");
			LOGGER.error("oppTitle Exception :" + e.getMessage());
		}
	}

	@FindBy(xpath = "//*[@value='Confirm']")
	WebElement confirmButtn;

	@Step("Clicking on confirm button")
	public void clickOnConfirm() throws Exception {
		LOGGER.info("Inside Click On confirm Button method");
		Assert.assertTrue(confirmButtn.isDisplayed());
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		wait.until(ExpectedConditions.elementToBeClickable(confirmButtn));
		if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
			confirmButtn.sendKeys("");
			confirmButtn.click();
		} else {
			confirmButtn.click();
		}
		this.checkForClashPopUp();
	}

	@FindBy(css = "#commonPopup")
	WebElement clashOfDatePopup;

	@FindBy(css = "#continue-button")
	WebElement contiuneOnClashPopup;

	@FindBy(css = "//div[@class='ui-dialog ui-widget ui-widget-content ui-corner-all ui-front ui-dialog-buttons']")
	WebElement popup;

	@Step("Click on Contiune button")
	public void clickContiuneButton(By by) {
		try {
			WebElement contiuneBtn = driver.findElement(by);
			driver.findElement(By.cssSelector(".error-message.help-block"));
			contiuneBtn.isDisplayed();
			contiuneBtn.click();
			if (isElementPresent(By.xpath("//div[contains(@class,'ui-dialog')]//span[contains(text(),'Warning')]"))) {
				contiuneOnClashPopup.click();
			}
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clickContiuneButton()");
		}
	}

	@Step("Click on Contiune button")
	public void clickOnCntButton(By by) throws Exception {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (isElementExists(by)) {
			WebElement contiuneBtn = driver.findElement(by);
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
			Assert.assertTrue(contiuneBtn.isDisplayed());
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				contiuneBtn.sendKeys("");
				contiuneBtn.click();
			} else {
				contiuneBtn.click();
			}
		}
		Thread.sleep(1000);
		this.checkForClashPopUp();
	}

	@Step("Clicking on confirm button")
	public void clickOnContinueButton(int num) throws Exception {
		LOGGER.info(num);
		switch (num) {
		case 1:
			this.clickOnCntButton(By.xpath("//*[@name='continue' and @value='Continue >' and @type='button']"));
			break;
		case 2:
			this.clickOnCntButton(By.xpath("//input[@class='btn btn-primary']"));
			break;
		case 3:
			this.clickOnCntButton(By.cssSelector("input[name='continue']"));
			break;
		case 4:
			this.clickOnCntButton(By.xpath("//input[contains(@class, 'btn btn-primary')]"));
			break;
		case 5:
			this.clickOnCntButton(By.xpath("//input[@class='form-submit submit button']/input[2]"));
			break;
		case 6:
			this.clickOnCntButton(By.xpath("//span[@class='questionnaire-QUEBTN']/input"));
			break;
		case 7:
			this.clickOnCntButton(By.cssSelector("input#btnSave"));
			break;
		case 8:
			this.clickOnCntButton(By.cssSelector("input[name='continue']"));
			break;
		case 9:
			this.clickOnCntButton(By.xpath("//input[@name='continue' and @class='btn btn-success']"));
			break;
		case 10:
			this.clickOnCntButton(By.cssSelector("input[name='Confirm']"));
			break;
		case 11:
			this.clickOnCntButton(By.cssSelector("input#locActionsGo"));
			break;
		case 12:
			this.clickOnCntButton(By.cssSelector("input[value='Next']"));
			break;
		case 13:
			this.clickOnCntButton(By.cssSelector("input#btnConfirm"));
			break;
		case 14:
			this.clickOnCntButton(By.xpath("//input[@class='go-button btn btn-primary' and @name='Go']"));
			break;
		case 15:
			this.clickOnCntButton(By.xpath("//*[@class='form-submit']/input[@value='Continue  > >']"));
			break;
		case 16:
			this.clickOnCntButton(By.cssSelector("input[name='save']"));
			break;
		case 17:
			this.clickOnCntButton(By.xpath("//input[@id='btnSubmit']"));
			break;
		case 18:
			this.clickOnCntButton(By.xpath("//input[contains(@class, 'btn btn-primary') and @name='actionGo']"));
			break;
		case 19:
			this.clickOnCntButton(By.cssSelector("input[value='Continue >']"));
			break;
		case 20:
			this.clickOnCntButton(By.xpath("//input[@class='btn btn-primary' and @value='Continue > >']"));
			break;
		}

	}

	public void clickcButton(int num) throws Exception {
		if (num == 1) {
			this.clickContiuneButton(By.xpath("(//input[@name='continue'])[3]"));
		}
		if (num == 2) {
			this.clickContiuneButton(By.xpath("//input[@class='btn btn-primary']"));
		}
		if (num == 3) {
			this.clickContiuneButton(By.xpath("//input[@name='continue']"));
		}
		if (num == 4) {
			this.clickOnCntButton(By.xpath("//input[@class='btn btn-primary']"));
		}
		if (num == 5) {
			this.clickOnCntButton(By.xpath("//input[@class='form-submit submit button']/input[2]"));
		}
		if (num == 6) {
			this.clickOnQuestionairBtn(By.xpath("//span[@class='questionnaire-QUEBTN']/input"));
			this.clickOnCntButton(By.xpath("//span[@class='questionnaire-QUEBTN']/input"));
		}
		if (num == 7) {
			this.clickOnCntButton(By.cssSelector("input#btnSave"));
		}
		if (num == 8) {
			this.clickOnCntButton(By.xpath("//input[@class='form-submit submit button']/input[2]"));
		}
		if (num == 9) {
			this.clickOnCntButton(By.xpath("//span[@class='questionnaire-QUEBTN']/input"));
		}
		if (num == 10) {
			this.clickOnCntButton(By.xpath("//input[@id='btnSave']"));

		}
	}

	@Step("Entering Start and End TIme")
	public void enterStartEndTime(String stime, String etime) throws InterruptedException {
		LOGGER.info("Inside enterStartEndTime");
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (isElementExists(By.cssSelector("input#start_time"))) {
			wait.until(ExpectedConditions.elementToBeClickable(StartTime));
			Thread.sleep(1000);
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				StartTime.clear();
				StartTime.sendKeys("");
				StartTime.sendKeys(stime);
			} else {
				StartTime.clear();
				StartTime.sendKeys(stime);
			}
		}
		if (isElementExists(By.cssSelector("input#end_time"))) {
			wait.until(ExpectedConditions.elementToBeClickable(EndTime));
			Thread.sleep(1000);
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				EndTime.clear();
				EndTime.sendKeys("");
				EndTime.sendKeys(etime);
			} else {
				EndTime.clear();
				EndTime.sendKeys(etime);
			}
		}
	}

	@Step("Select Start date")
	public void selectstartdate(String date) throws ParseException {
		WebElement cal = driver.findElement(By.cssSelector("#actual_start_dts"));
		WebDriverWait wait = new WebDriverWait(driver, 5000);
		wait.until(ExpectedConditions.elementToBeClickable(cal));
		cal.click();
		String splitter[] = date.split("/");
		String month = splitter[1];
		String day = splitter[0];
		String year = splitter[2];
		String month_year = month + " " + year;
		String NewDate = month + "/" + year;
		DateFormat dateFormat = new SimpleDateFormat("MMM/yyyy");
		Date currentDate = new Date();
		Date inputDate = new SimpleDateFormat("MMM/yyyy").parse(NewDate);
		dateFormat.format(currentDate);
		dateFormat.format(inputDate);
		WebElement monthYear = driver.findElement(
				By.xpath(".//div[contains(@class,'datepicker-days')]/table/thead/tr/th[@class='datepicker-switch']"));
		if (monthYear.getText().equals(month_year)) {
			List<WebElement> days = driver.findElements(
					By.xpath(".//div[contains(@class,'datepicker-days')]/table/tbody/tr/td[@class='day']"));
			for (WebElement d : days) {
				if (d.getText().equals(day)) {
					d.click();
					return;
				}
			}
		}
		WebElement prevButton = driver
				.findElement(By.xpath(".//div[contains(@class,'datepicker-days')]/table/thead/tr/th[@class='prev']"));
		WebElement nextButton = driver
				.findElement(By.xpath(".//div[contains(@class,'datepicker-days')]/table/thead/tr/th[@class='next']"));
		if (currentDate.before(inputDate)) {
			nextButton.click();
			selectstartdate(date);
		}
		if (currentDate.after(inputDate)) {
			prevButton.click();
			selectstartdate(date);
		}
	}

	@Step("Select Start date")
	public void selectEndDates(String date) throws ParseException, InterruptedException //
	{
		try {
			if (driver.findElement(By.cssSelector("#end_dts")).isDisplayed())
			{
			WebElement cal = driver.findElement(By.cssSelector("#end_dts"));
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			LOGGER.info("Date in calendar is " + date);
			wait.until(ExpectedConditions.elementToBeClickable(cal));
			cal.click();
			wait.until(ExpectedConditions.elementToBeClickable(
					driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
			driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th")).click();
			cal.click();
			selectCalDate(date);
			}
		} catch (Exception e) {
			takeScreenshot("selectStartDates");
			LOGGER.error("selectStartDates :" + e);
		}
	}

	@Step("Select Apply by date")
	public void selectApplyByDate(String date) throws ParseException, InterruptedException //
	{
		WebElement cal = driver.findElement(By.cssSelector("#apply_by_dts"));
		WebDriverWait wait = new WebDriverWait(driver, 5);
		wait.until(ExpectedConditions.elementToBeClickable(cal));
		cal.click();
		wait.until(ExpectedConditions
				.elementToBeClickable(driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]"))));
		driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot//*[text()='Clear']")).click();
		cal.click();
		selectCalDate(date);

	}

	public void selectActualStartDate(String date) throws ParseException, InterruptedException //
	{
		WebElement cal = driver.findElement(By.cssSelector("#actual_start_dts"));
		WebDriverWait wait = new WebDriverWait(driver, 5);
		wait.until(ExpectedConditions.elementToBeClickable(cal));
		cal.click();
		wait.until(ExpectedConditions.elementToBeClickable(
				driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot/tr[2]/th"))));
		driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot/tr[2]/th")).click();
		cal.click();
		selectCalDate(date);
	}

	@FindBy(xpath = "//a[text()='Sign out']")
	WebElement signOutofTheApp;

	@Step("Clicking on Signup")
	public void signOut() throws InterruptedException {
		LOGGER.info("Signing Out");
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		wait.until(ExpectedConditions.elementToBeClickable(signOutofTheApp));
		if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
			signOutofTheApp.sendKeys("");
			signOutofTheApp.click();
		} else {
			// signOutofTheApp.click();
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", signOutofTheApp);
		}
		driver.manage().deleteAllCookies();
		checkExceptionMail();
	}

	/**
	 * * @param Method check if control is visible on page
	 */
	public boolean isElementVisible(By by) {
		if (driver.findElement(by).isDisplayed()) {
			return true;
		} else {
			return false;
		}
	}

	/**
	 * <<<<<<< HEAD
	 *
	 * @param Method check if text is present on page =======
	 * @param Method check if text is present on page >>>>>>> origin/develop
	 */
	public boolean textExistsOnPage(String textToBeCheck) {
		LOGGER.info(textToBeCheck);
		if (driver.getPageSource().contains(textToBeCheck)) {
			return true;
		} else {
			return false;
		}
	}

	@Step("This method is used for checking checkbox By Element")
	public void checkCheckBoxByElement(WebElement wb) {
		if (!wb.isSelected()) {
			wb.click();
		}
	}

	@Step("Selectiong coding tags")
	public void volCodingTags() {
		try {
			String codingField = GlobalSettings.getInstance().getSetting("coding_fields_vol");
			LOGGER.info("Global settting: " + codingField);
			String[] codingtags = codingField.split(",");
			for (String i : codingtags) {
				if (i.equals("CODING_1")) {
					LOGGER.info("calling method for coding tag 1" + i);
					themeselect();
				}
				if (i.equals("CODING_2")) {
					LOGGER.info("calling method for coding tag 2" + i);
					checkProgramme2();
				}
				Thread.sleep(1000);
				if (i.equals("CODING_3")) {
					LOGGER.info("calling method for coding tag 3" + i);
					checkProgramme3();
				}
				Thread.sleep(1000);
				if (i.equals("CODING_4")) {
					LOGGER.info("calling method for coding tag 4" + i);
					checkProgramme4();
				}
			}
		} catch (Exception e) {
			LOGGER.error("Error calling method for coding tags" + e.getMessage());
			this.takeScreenshot("Volcodingtags");
		}
	}

	@Step("Get Unique String based on timestamp")
	public String getUniqueStringData(String data) {
		try {
			data = data.concat(new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss").format(new java.util.Date()));
			LOGGER.info(data);
			return data;
		} catch (Exception e) {
			this.takeScreenshot("getUniqueStringData");
			LOGGER.error("Exception is" + e.getMessage());
		}
		return data;
	}

	@Step("Select Start date")
	public void selectStartDate(String date) throws ParseException, InterruptedException {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			WebElement cal = driver.findElement(By.xpath("//*[@id='start_dts']"));
			LOGGER.info("Date in parameter is" + date);
			LOGGER.info("Date in calendar is " + date);
			wait.until(ExpectedConditions.elementToBeClickable(cal));
			cal.click();
			wait.until(ExpectedConditions.elementToBeClickable(
					driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
			cal.click();
			selectCalDate(date);
			cal.sendKeys(Keys.TAB);
		} catch (Exception e) {
			LOGGER.info("Exception is" + e.getMessage());
			this.takeScreenshot("selectStartDate");
		}
		
	}

	@Step("Get current Date")
	public String getCurrentDate(int value) {
		Calendar calendar = Calendar.getInstance();
		calendar.add(Calendar.DAY_OF_YEAR, value);
		SimpleDateFormat dateFormat = new SimpleDateFormat("d/MMM/yyyy");
		Date Date = calendar.getTime();
		LOGGER.info("Current Date is:" + Date);
		String date = dateFormat.format(Date);
		LOGGER.info("Formated Date:" + date);
		return date;
	}

	@Step("Select org level checkbox")
	public void selectOrgLevel() throws InterruptedException {
		LOGGER.info("inside selectOrgLevel");
		checkCheckBox(By.cssSelector("#checkAll"));
	}

	@Step("UnSelect org level checkbox")
	public void unSelectOrgLevel() {
		LOGGER.info("inside selectOrgLevel");
		uncheckCheckBox(By.cssSelector("#checkAll"));
	}

	@Step("validating Opportunity creation")
	public void validateOppCreation() throws InterruptedException {
		boolean validationFlag = this.textExistsOnPage("Thank you!");
		LOGGER.info(validationFlag);
		Assert.assertEquals(validationFlag, true, "verified Opportunity Creation");
	}

	@FindBy(css = ".nameDate strong a")

	WebElement loggedInUserName;

	@Step("Get LoggedIn User Name")
	public String getLoggedInUserName() {
		return loggedInUserName.getText();
	}

	@FindBy(css = "input.btn.btn-success")
	WebElement ContinueBtn;

	@Step("clicking on second continue button")
	public void clickonContinueBtn() throws Exception {
		if (isElementExists(By.cssSelector("input.btn.btn-success"))) {
			WebDriverWait wait = new WebDriverWait(driver, 2000);
			wait.until(ExpectedConditions.elementToBeClickable(ContinueBtn));
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				ContinueBtn.sendKeys("");
				ContinueBtn.click();
			} else {
				ContinueBtn.click();
			}
			this.checkForClashPopUp();
		}
	}

	@FindBy(xpath = "//div[@class='form-submit']//input[2][@name='continue']")
	WebElement vgContinueButton;

	@Step("clicking on continue button")
	public void clickOnVgContinueBtn() throws Exception {
		if (isElementExists(By.xpath("//div[@class='form-submit']//input[2][@name='continue']"))) {
			WebDriverWait wait = new WebDriverWait(driver, 2000);
			wait.until(ExpectedConditions.elementToBeClickable(vgContinueButton));
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				vgContinueButton.sendKeys("");
				vgContinueButton.click();
			} else {
				vgContinueButton.click();
			}
			this.checkForClashPopUp();
		}
	}

	@Step("Click on Questionair Button")
	private void clickOnQuestionairBtn(By by) {
		if (isElementExists(by)) {
			WebElement quesBtn = driver.findElement(by);
			Assert.assertTrue(quesBtn.isDisplayed());
			quesBtn.click();
		} else {
			LOGGER.info("Questionair button is not exist");
		}
	}

	@Step("This method is used for Opportunity Risk Assesment")
	public void checkRiskAssesmentForm() throws InterruptedException {
		LOGGER.info("Inside checkRiskAssesmentForm() method");
		checkQuestionnaire(802);
		checkQuestionnaire(805);
		checkQuestionnaire(811);
		checkQuestionnaire(815);
		checkQuestionnaire(817);
		enterQuestionnairetxt(819);
		checkQuestionnaire(820);
		checkQuestionnaire(821);
		enterQuestionnairetxt(823);
		checkQuestionnaire(824);
		checkQuestionnaire(829);
		checkQuestionnaire(834);
		checkQuestionnaire(838);
		checkQuestionnaire(842);
		checkQuestionnaire(846);
		checkQuestionnaire(848);
		enterQuestionnairetxt(850);
		checkQuestionnaire(851);
		checkQuestionnaire(852);
		enterQuestionnairetxt(854);
		checkQuestionnaire(904);
	}

	@Step("This method is used for Application Risk Assesment")
	public void checkAppRiskAssesmentForm() throws InterruptedException {
		LOGGER.info("Inside checkAppRiskAssesmentForm() method");
		checkQuestionnaire(604);
		checkQuestionnaire(605);
		checkQuestionnaire(664);
		checkQuestionnaire(665);
		checkQuestionnaire(677);
		checkQuestionnaire(678);
	}

	@Step("check questionair check boxes")
	protected void checkQuestionnaire(int qid) throws InterruptedException {
		LOGGER.info("Inside Questionair method" + qid);
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		if (isElementExists(By.xpath("//input[@name='q_id-" + qid + "[]']"))) {
			wait.until(ExpectedConditions.elementToBeClickable(driver.findElement(By.xpath("//input[@name='q_id-" + qid + "[]']"))));
			checkCheckBox(By.xpath("//input[@name='q_id-" + qid + "[]']"));
		} else {
			LOGGER.info("Element is not exist");
		}
	}

	@Step("Entering questionair text")
	private void enterQuestionnairetxt(int qid) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 20);
		if (isElementExists(By.xpath("//textarea[@name='q_id-" + qid + "']"))) {
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//textarea[@name='q_id-" + qid + "']")));
			driver.findElement(By.xpath("//textarea[@name='q_id-" + qid + "']")).sendKeys("test");
			Thread.sleep(500);
		} else {
			LOGGER.info("Element is not exist");
		}
	}

	@FindBy(css = "input#q_id-42")
	WebElement workHours;

	public void feedBackWorkHours(String hrs) throws InterruptedException {
		if (isElementExists(By.cssSelector("input#q_id-42"))) {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.visibilityOf(workHours));
			workHours.clear();
			workHours.sendKeys(hrs);
		}
	}

	/*
	 * This method is for remove all files from download folders in user home
	 * directory Written By: Rajesh Patil 9/Aug/2018
	 */
	public void removedAllFilesFromDownloads() {
		LOGGER.info("In removedAllFilesFromDownloads()");
		try {
			String home = System.getProperty("user.home");
			File dir = new File(home + "/Downloads");
			LOGGER.info("Path of download fiel is " + home + "/Downloads");
			for (File file : dir.listFiles()) {
				if (!file.isDirectory()) {
					LOGGER.info("File deleting from directory is " + file.getName());
					file.delete();
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception Found while deleting files", e);
		}
	}

	/*
	 * This method is for check if file some name is exists or not Written By:
	 * Rajesh Patil 9/Aug/2018
	 */

	public boolean isFileDownloaded(String fileName) {
		boolean flag = false;
		String home = System.getProperty("user.home");
		File dir = new File(home + "/Downloads");
		LOGGER.info("In function isFileDownloaded()");
		File[] dir_contents = dir.listFiles();
		for (File dir_content : dir_contents) {
			LOGGER.info("File found in " + home + "/Downloads is " + dir_content.getName());
			if (dir_content.getName().equals(fileName)) {
				LOGGER.info("File found hence flag return is true");
				return flag = true;
			}
		}
		return flag;
	}

	/*
	 * This method is for check if file of some extension is exists or not Written
	 * By: Rajesh Patil Modification date: 9/Aug/2018 ======= This method is for
	 * check if file of some extension is exists or not Written By: Rajesh Patil
	 * Modification date: 9/Aug/2018 >>>>>>> origin/develop
	 */
	public boolean isFileDownloaded_Ext(String ext) {
		boolean flag = false;
		String home = System.getProperty("user.home");
		File dir = new File(home + "/Downloads");
		LOGGER.info("In function isFileDownloaded_Ext()");
		File[] files = dir.listFiles();
		if (files == null || files.length == 0) {
			LOGGER.info("File extension Not found hence flag return is false");
		}
		for (int i = 1; i < files.length; i++) {
			LOGGER.info("File found in " + dir + " is " + files[i]);
			if (files[i].getName().contains(ext)) {
				LOGGER.info("File extension found hence flag return is true");
				flag = true;
			}
		}
		return flag;
	}
	/*
	 * <<<<<<< HEAD This method is for download & check attendes reprot link on Your
	 * Volunteering link Written By: Rajesh Patil Modification date: 9/Aug/2018
	 * ======= This method is for download & check attendes reprot link on Your
	 * Volunteering link Written By: Rajesh Patil Modification date: 9/Aug/2018
	 * >>>>>>> origin/develop
	 */

	@FindBy(xpath = "//div[2]/*/*/a[@title='Next']")
	WebElement nextbutton;

	@Step("Check Attendes Report Link")
	public boolean getAttendesReport(String applicationName) {
		boolean openedReport = false;
		boolean flag;
		flag = checkApplicationExists(applicationName);
		LOGGER.info("Test " + flag);
		if (flag == false && isElementVisible(By.xpath("//div[2]/*/*/a[@title='Next']"))) {
			do {
				nextbutton.click();
				flag = checkApplicationExists(applicationName);
			} while (flag == false);
			openedReport = openAttendesReport(applicationName);
		} else {
			openedReport = openAttendesReport(applicationName);
		}
		return openedReport;
	}

	@Step("check Application exists or not")
	private boolean checkApplicationExists(String applicationName) {
		boolean flag = false;
		if (driver.findElements(By.xpath("//*[@id='content']/div//h2[contains(text(), '" + applicationName + "')]"))
				.size() > 0) {
			flag = true;
		}
		return flag;
	}

	/* This method is used to downlode attendee report */
	private boolean openAttendesReport(String applicationName) {
		boolean flag = false;
		try {

			if (driver.findElements(By.xpath("//*[@id='content']/div//h2[contains(text(), '" + applicationName
					+ "')]/ancestor::div[contains(@class,'new-application-list')]//a[@class='attendee-report']"))

					.size() != 0) {
				removedAllFilesFromDownloads();
				driver.findElement(By.xpath("//*[@id='content']/div//h2[contains(text(), '" + applicationName
						+ "')]/ancestor::div[contains(@class,'new-application-list')]//a[@class='attendee-report']"))
						.click();
				Thread.sleep(500);
				Assert.assertTrue(isFileDownloaded_Ext(".pdf"));
				flag = true;
				LOGGER.info("Attendes report is downloaded Sucessfully");
			} else {
				LOGGER.info("Attendes report link not found");
			}
		} catch (Exception e) {
			this.takeScreenshot("getAttendesReport()");
			LOGGER.error("Error Found while download Attendes report" + e);
		}
		return flag;
	}

	/*
	 * This method is for download & check ICAL link on Thank You Page Written By:
	 * Rajesh Patil Modification date: 9/Aug/2018
	 */
	@Step("Check ICAL Invtation")
	public boolean getICALInvitation() throws IOException {
		String icalSetting = GlobalSettings.getInstance().getSetting("vol_is_send_ical_invitation");
		LOGGER.info("Ical invitation setting is" + icalSetting);
		boolean flag = false;
		if (icalSetting.equalsIgnoreCase("Y")) {
			try {
				removedAllFilesFromDownloads();
				driver.findElement(By.xpath("//a[contains(@href,'manage/format/vcal')]")).click();
				Thread.sleep(500);
				flag = true;
				Assert.assertTrue(isFileDownloaded_Ext(".ics"));
				LOGGER.info(flag);
				LOGGER.info("ICAL is downloaded Sucessfully");
			} catch (InterruptedException e) {
				this.takeScreenshot("getICALInvitation()");
				LOGGER.error("Error Found while download ICAL invitation" + e);
			}
		} else {
			LOGGER.info("Global setting for ical is not active");
		}
		return flag;
	}

	/*
	 * This method is used to select date .it is common method for all datepickers
	 * in system Ashwini ghuge.20 Aug 2018
	 */
	public void selectDate(String date, By by) throws ParseException, InterruptedException {
		try {
			WebElement cal = driver.findElement(by);
			LOGGER.info("Date in parameter is" + date);
			WebDriverWait wait = new WebDriverWait(driver, 5);
			LOGGER.info("Date in calendar is " + date);
			wait.until(ExpectedConditions.elementToBeClickable(cal));
			cal.click();
			wait.until(ExpectedConditions.elementToBeClickable(
					driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th"))));
			driver.findElement(By.xpath("//div[@class='datepicker-days']//tfoot/tr[2]/th")).click();
			cal.click();
			selectCalDate(date);
		} catch (Exception e) {
			LOGGER.info("Exception is" + e.getMessage());
			this.takeScreenshot("selectStartDate");
		}
	}

	/*
	 * This method is common fo all types of date Modified By Ashwini
	 */
	@Step("Select date")
	public void SelectDate(String name, String date) throws ParseException, InterruptedException {
		LOGGER.info("date" + date);
		switch (name) {
		case "actualStartDts":
			this.selectDate(date, By.cssSelector("#actual_start_dts"));
			break;
		case "actualEndDts":
			this.selectDate(date, By.cssSelector("#actual_end_dts"));
			break;
		case "startDts":
			this.selectDate(date, By.cssSelector("#start_dts"));
			break;
		case "applyByDts":
			this.selectDate(date, By.cssSelector("#apply_by_dts"));
			break;
		case "endDts":
			this.selectDate(date, By.cssSelector("#end_dts"));
			break;
		case "fromDts":
			this.selectDate(date, By.cssSelector("#from_dt"));
			break;
		case "toDts":
			this.selectDate(date, By.cssSelector("#to_dt"));
			break;
		case "eventDts":
			this.selectDate(date, By.xpath("//*[@name='event_dts']"));
			break;
		case "adminEventDts":
			this.selectDate(date, By.xpath("//*[@id='txtEventDate']"));
			break;
		}
	}

	public boolean isFieldMandatory(String key, String form) {
		boolean flag = false;
		LOGGER.info("In method getValidation()");
		if (FormFieldSettings.getInstance().getSetting(key, form).equalsIgnoreCase("A")) {
			LOGGER.info("Setting for " + key + "," + form + " Found A");
			if (FormFieldSettings.getInstance().getValidation(key, form).equalsIgnoreCase("N")) {
				LOGGER.info("Validation for " + key + "," + form + " Found N");
				flag = true;
				return flag;
			} else {
				LOGGER.info("Validation for " + key + "," + form + " Found "
						+ FormFieldSettings.getInstance().getValidation(key, form));
			}
		} else {
			LOGGER.info("Setting for " + key + "," + form + " Found "
					+ FormFieldSettings.getInstance().getSetting(key, form));
		}
		return flag;
	}

	@Step("Validate error message for Field")
	public String getFieldErrorMessage(By by) {
		LOGGER.info("In method getFieldErrorMessage()");
		try {
			WebElement myElement = driver.findElement(by);
			if (myElement.isDisplayed()) {
				String errortxt = myElement.findElement(By.xpath("parent::*//following-sibling::*[@role='alert']"))
						.getText();
				LOGGER.info("Element for Error Message is displayed and error message on element is : " + errortxt);
				return errortxt;
			} else {
				LOGGER.info("Element for Error Message is not displayed");
			}
		} catch (Exception e) {
			this.takeScreenshot("getFieldErrorMessage" + by);
			LOGGER.error("Exception in getFieldErrorMessage()", e);
		}
		return null;
	}

	@FindBy(id = "charity_name")

	WebElement charitytextbox;

	@FindBy(css = "#btn_autocomplete")
	WebElement searchbtn;

	@Step("Entering Charity Name")
	public void enterCharityName(@Parameter String charityName) {
		SoftAssert soft_assert = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		LOGGER.info("Inside enterCharityName");
		try {
			charitytextbox.clear();
			charitytextbox.sendKeys(charityName);
			LOGGER.info("Entered Charity Name as " + charityName);
			soft_assert.assertEquals(true, charitytextbox.isDisplayed());
			soft_assert.assertAll();
			wait.until(ExpectedConditions.elementToBeClickable(searchbtn));
			searchbtn.click();
			Thread.sleep(1000);
			LOGGER.info("Clicked on Search Button");
			if (isElementExists(By.xpath("//*[@class='charity-hover ']/a/b[contains(text(),'" + charityName + "')]"))) {
				LOGGER.info("Found Charity " + charityName + " in List");
				WebElement menuitem = driver.findElement(
						By.xpath("//*[@class='charity-hover ']/a/b[contains(text(),'" + charityName + "')]"));
				wait.until(ExpectedConditions.elementToBeClickable(menuitem));
				JavascriptExecutor js = (JavascriptExecutor) driver;
				js.executeScript("arguments[0].click();", menuitem);
				LOGGER.info("Selected Charity " + charityName);
			} else {
				LOGGER.info("Not Found Charity " + charityName + " in List, Hence navigate to Suggest Charity");
				this.suggestCharity(charityName);
			}

		} catch (Exception e) {
			LOGGER.error("enterCharityName Exception :" + e);
			this.takeScreenshot("enterCharityName");
		}
	}

	@FindBy(css = "span.noty_text")
	WebElement notymsg;

	@Step("This Method is for finding text of Noty messages (yellow bar)")
	public void checkNotyMessage(String notyMessage) {
		try {
			LOGGER.info("In checkNotyMessage() Method");
			if (isElementExists(By.cssSelector("span.noty_text"))) {
				WebDriverWait wait = new WebDriverWait(driver, 2000);
				wait.until(ExpectedConditions.visibilityOf(notymsg));
				LOGGER.info("Noty message is " + notymsg.getText());
				System.out.println(notymsg.getText());
				Assert.assertEquals(notyMessage, notymsg.getText());
			}
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("checkNotyMessage");
		}
	}

	@Step("Validate if error message is exists on page")
	public void validateErrorOnPage(String expectedError) {
		boolean flag = false;
		SoftAssert soft_assert = null;
		try {
			soft_assert = new SoftAssert();
			LOGGER.info("In method validateErrorOnPage()");
			for (WebElement errorElement : driver.findElements(By.xpath(
					".//*[(contains(@class,'error-message') and not(contains(@style,'none'))) or(contains(@class,'alert alert-danger'))]"))) {
				if (errorElement.isDisplayed() && flag == false) {
					LOGGER.info("Found Error Message " + errorElement.getText());
					if (errorElement.getText().equalsIgnoreCase(expectedError)
							|| errorElement.getText().contains(expectedError)) {
						LOGGER.info("Found Error Message which is expected " + expectedError);
						flag = true;

					} else {
						LOGGER.info("Not Found Any Error Message");
						flag = false;
					}
				}
			}

		} catch (Exception e) {
			flag = false;
			this.takeScreenshot("validateErrorOnPage");
			// soft_assert.assertFalse(false, "Exception Found while validate
			// error message on page");
			LOGGER.error("Exception Found is as " + e);
		}
		soft_assert.assertTrue(flag);
		soft_assert.assertAll();
	}

	@Step("Entering Date on date field")
	public void checkInvalidDate(String date, String dateType) {
		LOGGER.info(date);
		LOGGER.info(dateType);
		WebElement element = driver.findElement(By.xpath("//input[@id='" + dateType + "']"));
		element.clear();
		element.sendKeys(date);
	}

	/*
	 * This method is for suggested charity When No charity found this method
	 * navigate to suggest charity Creater : Rajesh Patil
	 */
	@FindBy(css = "#suggestCharity")
	WebElement Link;

	@FindBy(css = "button#cant_find_charity")
	WebElement canNotFindBtn;

	@FindBy(css = "input#txtLegalName")
	WebElement orgnisationTxtBox;

	@FindBy(css = "input#txtPostCode")
	WebElement postCodeTxtBox;

	@FindBy(css = "input#btnSuggest")
	WebElement suggestCharity;

	@FindBy(css = "input#txtLegalName")
	WebElement legelName;

	@FindBy(css = "button#cant_find_charity")
	WebElement cantFindCharityBtn;

	@Step("Suggest Charity Name")

	public void suggestCharity(String CharityName) throws InterruptedException {
		LOGGER.info("Inside suggestCharity");
		WebDriverWait wait = new WebDriverWait(driver, 20);
		WebElement link = driver.findElement(By.linkText("Can't find the organisation?"));
		String winHandleBefore = driver.getWindowHandle();
		if (link.isEnabled()) {
			Link.click();
			LOGGER.info("Clicked on Link 'Can't find the organisation?'");
			wait.until(ExpectedConditions
					.visibilityOfElementLocated(By.xpath("//span[text()='Suggest an organisation']")));
			driver.getWindowHandles();
			driver.manage().window().maximize();
			if (driver.findElements(By.xpath("//div[contains(@class, 'charity-choose-button-group')]")).size() != 0) {
				LOGGER.info("Charity found in charity list");
				List<WebElement> elements = driver.findElements(By.cssSelector("li.ui-menu-item"));
				for (WebElement ele : elements) {
					LOGGER.info("Charity Found as" + ele.findElement(By.xpath(".//strong")).getText());
					if (ele.findElement(By.xpath(".//strong")).getText().equalsIgnoreCase(CharityName)) {
						ele.findElement(By.xpath(".//button[contains(@class, 'success')]")).click();
						LOGGER.info("Select Charity from charity list");
						wait.until(ExpectedConditions
								.visibilityOf(driver.findElement(By.xpath("//*[@id='confirmation']"))));
						wait.until(
								ExpectedConditions.invisibilityOfElementLocated(By.xpath("xpath=//div[@id='loader']")));
						wait.until(
								ExpectedConditions.invisibilityOfElementLocated(By.xpath("xpath=//li/div/div/span")));
						JavascriptExecutor js = (JavascriptExecutor) driver;
						js.executeScript("arguments[0].click();",
								driver.findElement(By.cssSelector("#btnCloseSuggCharityPopup")));
						LOGGER.info("Clicked on Close charity Popup Button");
						return;
					}
				}
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button#cant_find_charity")));
			canNotFindBtn.click();
			LOGGER.info("Entered Orgnization in text box as " + CharityName);
			orgnisationTxtBox.clear();
			orgnisationTxtBox.sendKeys(CharityName);
			wait.until(ExpectedConditions.visibilityOf(orgnisationTxtBox));
			orgnisationTxtBox.clear();
			orgnisationTxtBox.sendKeys(CharityName);
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button#cant_find_charity")));
			canNotFindBtn.click();
			LOGGER.info("Entered Orgnization in text box as " + CharityName);
			wait.until(
					ExpectedConditions.visibilityOf(driver.findElement(By.cssSelector("#btnCloseSuggCharityPopup"))));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript("arguments[0].click();", driver.findElement(By.cssSelector("#btnCloseSuggCharityPopup")));
			LOGGER.info("Clicked on Close charity Popup Button");
		}
		driver.switchTo().window(winHandleBefore);
		Thread.sleep(1000);
	}

	public static String getVolTestData() {
		return (System.getProperty("user.dir") + "/src/main/resources/data/vol/");
	}

	public static String getCXTestData() {
		return (System.getProperty("user.dir") + "/src/main/resources/data/cx/");
	}

	public static String getMFTestData() {
		return (System.getProperty("user.dir") + "/src/main/resources/data/mf/");
	}

	public static String getVGTestData() {
		return (System.getProperty("user.dir") + "/src/main/resources/data/vg/");
	}

	public static String getPGTestData() {
		return (System.getProperty("user.dir") + "/src/main/resources/data/pg/");
	}

	boolean waitForPageLoad(WebDriver driver) throws InterruptedException {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		Thread.sleep(1000);
		if (js.executeScript("return document.readyState").toString().equals("complete")) {
			LOGGER.info("Page Loaded");
			return true;
		}
		return false;
	}

	public boolean checkAccessWarningExists() {
		Boolean Flag = false;
		if (driver.findElements(By.xpath("*//div[@id='content']//div[contains(@class,'alert-warning')]")).size() != 0) {
			Flag = true;
		}
		return Flag;
	}
	/*
	 * This Method is check if user or admin get message 'You are in admin/Employee
	 * mode. Access to user area is not allowed.' Then it click on 'switch to admin
	 * or Employee' Written By Rajesh Patil
	 */

	@FindBy(xpath = ".//a[text()='Switch to Admin mode']")
	WebElement switchToAdminLink;

	@FindBy(xpath = ".//a[text()='Return to Employee mode']")
	WebElement switchToEmployeeLink;

	public void verifyAccessArea() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (driver.findElement(By.xpath("//div[contains(@class,'alert-warning')]")).getText()
				.contains("You are in admin mode.")) {
			switchToEmployeeLink.click();
			LOGGER.info("Clicked on switchToEmployeeLink Link");
			wait.until(ExpectedConditions.visibilityOf(switchToAdminLink));

		} else if (driver.findElement(By.xpath("//div[contains(@class,'alert-warning')]")).getText()
				.contains("You are in employee mode")) {
			switchToAdminLink.click();
			LOGGER.info("Clicked on SwitchToAdmin Link");
			wait.until(ExpectedConditions.visibilityOf(switchToEmployeeLink));

		}
	}

	/*
	 * This method is for executing the volunteering opp cron
	 */
	@Step("Executing Volunteering Opp Cron")
	public void executeVolOppCron() {
		try {
			DBConnection db = new DBConnection();
			RunBatchFile batch = new RunBatchFile();
			LOGGER.info("Running volunteering opp core_cron-id: 25 ");
			db.executeCronQuery("25"); // Cron-id of Volunteering opportunity is
			// 25
			LOGGER.info("Running cron.sh");
			batch.runBatch("runCron.bat");
			LOGGER.info("Running vol opp cron successfull ");
			Thread.sleep(15000);
			driver.navigate().refresh();
		} catch (Exception e) {
			takeScreenshot("executeVolOppCron");
			LOGGER.error("executeVolOppCron : " + e.getMessage());
		}
	}

	/*
	 * This method is for executing the cron
	 */
	@Step("Executing Cron Based On Core Cron Id")
	public void executeCron(String cronId) {
		try {
			DBConnection db = new DBConnection();
			RunBatchFile batch = new RunBatchFile();
			LOGGER.info("Cron Id" + cronId);
			LOGGER.info("Running volunteering opp core_cron-id: 1 ");
			Thread.sleep(1000);
			db.executeCronQuery(cronId);
			Thread.sleep(1000);
			LOGGER.info("Running cron.sh");
			batch.runBatch("runCron.bat");
			LOGGER.info("Running Cron Successfully ");
			Thread.sleep(15000);
			driver.navigate().refresh();
		} catch (Exception e) {
			takeScreenshot("executeCron");
			LOGGER.error("executeCron : " + e.getMessage());
		}
	}

	@FindBy(xpath = "//div[@class='noty_message']/span[@class='noty_text']")
	WebElement favoriteNotyMsg;

	/*
	 * This function is for setting or unsetting as favorite to application
	 */
	@Step("Set or Unset an application as favorite")
	public void adminSetUnsetFavorite(String oppTitle, String favoriteAction) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		SoftAssert soft_assert = new SoftAssert();
		WebElement favorite = driver.findElement(By
				.xpath("//td[contains(text(), '" + oppTitle + "')]/../td[1]/div/img[contains(@id, 'img_favourite_')]"));
		wait.until(ExpectedConditions.visibilityOf((favorite)));
		wait.until(ExpectedConditions.elementToBeClickable(favorite));
		switch (favoriteAction) {
		case "unset":
			wait.until(ExpectedConditions.visibilityOf((favorite)));
			LOGGER.info(favorite.getAttribute("src"));
			if (favorite.getAttribute("src").endsWith("favourite.png")) {
				favorite.click();
				wait.until(ExpectedConditions.visibilityOf((favoriteNotyMsg)));
				String notyText = favoriteNotyMsg.getText();
				LOGGER.info("Message on noty: " + notyText);
				soft_assert.assertEquals(notyText, "Application un-starred");
			} else {
				LOGGER.info("Already not favorite");
			}
			break;
		default:
			wait.until(ExpectedConditions.visibilityOf((favorite)));
			LOGGER.info(favorite.getAttribute("src"));
			if (favorite.getAttribute("src").endsWith("favourite.png")) {
				LOGGER.info("Already favorite");
			} else {
				favorite.click();
				wait.until(ExpectedConditions.visibilityOf((favoriteNotyMsg)));
				String notyText = favoriteNotyMsg.getText();
				LOGGER.info("Message on noty: " + notyText);
				soft_assert.assertEquals(notyText, "Application starred");
			}
			break;
		}
		soft_assert.assertAll();
	}

	@FindBy(xpath = "//input[@id='search']")
	WebElement searchtxtField;

	@FindBy(xpath = "//input[@class='go-button btn btn-primary' and @name='Go']")
	WebElement goBtn;

	@FindBy(css = "#btnApplyFlag")
	WebElement applyFlag;

	/*
	 * This function is to search the application
	 */
	@Step("Search application")
	public void searchApp(String opportunityName) {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		LOGGER.info("Record Name" + opportunityName);
		searchtxtField.clear();
		searchtxtField.sendKeys(opportunityName);
		wait.until(ExpectedConditions.elementToBeClickable(goBtn));
		goBtn.click();
	}

	/*
	 * This function is to add flag to the application
	 */
	@Step("Add Flag")
	public void adminAddFlag(String opportunityName, String flag) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		SoftAssert soft_assert = new SoftAssert();
		try {
			searchApp(opportunityName);
			WebElement flagPopup = driver
					.findElement(By.xpath("(//td[contains(text(),'" + opportunityName + "')]/../td/div/a)"));
			wait.until(ExpectedConditions.visibilityOf(flagPopup));
			wait.until(ExpectedConditions.elementToBeClickable(flagPopup));
			flagPopup.click();
			LOGGER.info("Clicked on flag circle");
			Thread.sleep(3000);
			WebElement selectFlag = driver.findElement(By.xpath("(//span[@class='numberCircle flag" + flag + "'])"));
			wait.until(ExpectedConditions.visibilityOf(selectFlag));
			wait.until(ExpectedConditions.elementToBeClickable(selectFlag));
			selectFlag.click();
			LOGGER.info("Clicked on flag");
			Thread.sleep(3000);
			wait.until(ExpectedConditions.visibilityOf(applyFlag));
			wait.until(ExpectedConditions.elementToBeClickable(applyFlag));
			applyFlag.click();
			LOGGER.info("Clicked on Save btn on popup");
			Thread.sleep(3000);
			searchtxtField.clear();
			searchtxtField.sendKeys(opportunityName);
			wait.until(ExpectedConditions.elementToBeClickable(goBtn));
			goBtn.click();
			LOGGER.info("Clicked on Search Go btn");
			driver.navigate().refresh();
			Thread.sleep(5000);
			WebElement flagDetail = driver
					.findElement(By.xpath("(//td[contains(text(),'" + opportunityName + "')]/../td/div/a)"));
			LOGGER.info("Text : " + flagDetail.getText());
			soft_assert.assertEquals(flagDetail.getText(), flag);
			soft_assert.assertAll();
			LOGGER.info("Verified opp has flag");
		} catch (Exception e) {
			takeScreenshot("AddFlag");
			LOGGER.error("AddFlag : " + e.getMessage());
		}
	}

	/*
	 * Date of change : 17- Sep-2018 Usage : This funcation verify return vol
	 * application active stage Modified By * :Rajesh Patil
	 */

	public String getAppActiveStage() {
		String activeElement;
		String stage = null;
		List<WebElement> days = driver.findElements(By.cssSelector("div[class$='active'] div.number"));
		for (WebElement d : days) {
			{
				activeElement = d.getCssValue("color");
				if (activeElement.contains("255, 102")) {
					LOGGER.info("This Application Stage is on " + d.getText());
					stage = d.getText();
				}
			}
		}
		return stage;
	}

	@FindBy(xpath = "//input[(@class='btn btn-success' and (@id='btnAllowStage_2') or (@id='btnAllowStage_3') or (@id='btnAllowStage_4') or (@id='btnAllowStage_5'))]")
	WebElement btnSuccess;
	@FindBy(xpath = "//div[@class='progress-open-container clearfix']")
	WebElement locateApproveSection;

	@FindBy(xpath = "//*[@id='approveEmailTemplates_2']")
	WebElement locateReason;

	@FindBy(xpath = "//*[@id='approveEmailTemplates_2']/option[2]")
	WebElement locateEmailOption;

	@FindBy(xpath = "//*[@id='approveAppDiv_2']//input[@value='dontsend']")
	WebElement locateDonotSendEmailOption;

	@FindBy(xpath = "//input[@id='btnApContinue_2']")
	WebElement locateAppContinue;

	/*
	 * This function is for movement of stages.
	 */
	@Step("Movement of stages")
	public boolean stageMovement(String existingStage, String expectedStage) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		SoftAssert soft_assert = new SoftAssert();
		try {
			if (this.getAppActiveStage().equals(existingStage)) {
				soft_assert.assertTrue(true, "You are on the existing Stage");
				LOGGER.info("You are on the existing Stage" + existingStage);
				wait.until(ExpectedConditions.elementToBeClickable(btnSuccess));
				btnSuccess.click();
				LOGGER.info("Clicked on success button");
				Thread.sleep(3000);
				if (locateApproveSection.isDisplayed()) {
					this.approvalApplication();
				}
				Thread.sleep(3000);
				if (this.getAppActiveStage().equals(expectedStage)) {
					Thread.sleep(3000);
					soft_assert.assertTrue(true, "You are on the expected Stage");
					LOGGER.info("You are on the expected Stage" + expectedStage);
					return true;
				} else {
					Thread.sleep(3000);
					soft_assert.assertFalse(false, "You are not on the expected Stage");
					return false;
				}
			}
		} catch (Exception e) {
			takeScreenshot("moveToStageByAdmin");
			LOGGER.error("moveToStageByAdmin : " + e.getMessage());
		}
		Thread.sleep(3000);
		soft_assert.assertAll();
		return false;
	}

	/*
	 * This function is for approval of the application
	 */
	@Step("Approval of Application")

	public void approvalApplication() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(locateReason));
		locateReason.click();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(locateEmailOption));
		locateEmailOption.click();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.elementToBeClickable(locateDonotSendEmailOption));
		locateDonotSendEmailOption.click();
		Thread.sleep(3000);
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", locateDonotSendEmailOption);
		wait.until(ExpectedConditions.elementToBeClickable(locateAppContinue));
		locateAppContinue.click();
		Thread.sleep(3000);
	}

	/*
	 * This function is for providing Request
	 */

	@FindBy(xpath = "//div[contains(@aria-describedby,'dialog-request-match-hrs')]")
	WebElement requestForMatchPopup;

	@FindBy(xpath = "//*[@id='requestedHrs']")
	WebElement hoursTxtBox;

	@FindBy(xpath = "//*[@id='requestedEvidence']")
	WebElement evidenceLinkTxtBox;

	@FindBy(xpath = "//*[@id='acknowledgment']")
	WebElement acknowledgment;

	@FindBy(xpath = "//*[@id='requestMatchBtn']")
	WebElement requestMatchBtn;

	@FindBy(xpath = "//*[@id='dialog-thank-you']")
	WebElement thankYouPopup;

	@Step("Enter Data in Request for Match")
	public void enterRequestForMatch(String value, String link) {
		String winHandleBefore = driver.getWindowHandle();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		SoftAssert soft_assert = new SoftAssert();
		try {
			wait.until(ExpectedConditions.visibilityOf(requestForMatchPopup));
			hoursTxtBox.sendKeys(value);
			LOGGER.info("Entered Value " + value + " in Hours Text Box");
			UserSideMfApp mf = new UserSideMfApp(driver);
			mf.mfCodingTags();
			if(driver.findElement(By.xpath("//*[@id='requestedEvidence']")).isDisplayed())
			{
				evidenceLinkTxtBox.sendKeys(link);
				LOGGER.info("Entered Value " + link + " in Evidence Link Text Box");
			}
			this.checkCheckBoxByElement(acknowledgment);
			JavascriptExecutor executor = (JavascriptExecutor) driver;
			executor.executeScript("arguments[0].removeAttribute('disabled');",requestMatchBtn); //changing button property runtime(making visible)
			requestMatchBtn.click();
			LOGGER.info("Clicked on 'Request Match' Button");
			if (driver.findElements(By.xpath("//*[@id='dialog-thank-you']")).size() != 0) {
				soft_assert.assertEquals(thankYouPopup.isDisplayed(), True,
						"Confirmation or Thank you for Request Match displays");
				LOGGER.info("MF Application Created with Id"
						+ driver.findElement(By.xpath("//*[@id='matchingReferenceId']/a")).getText());
				LOGGER.info(driver.findElement(By.xpath("//*[@id='matchingReferenceId']/a")).getText());
				driver.findElement(By.xpath("//*[@id='ui-id-3']/following-sibling::button")).click();
			} else {
				LOGGER.info("Thank you or Confirmation for Request for MF is not dispalyed");
				soft_assert.fail("Confirmation not shown for Request for MF");
			}
		} catch (Exception e) {
			takeScreenshot("enterRequestForMatch");
			LOGGER.error("enterRequestForMatch() : " + e.getMessage());
		}
		soft_assert.assertAll();
		driver.switchTo().window(winHandleBefore);
	}

	@FindBy(xpath = "//*[contains(text(),'Thank You')]/following-sibling::button")
	WebElement closeBtn;

	public void requestForMatch() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 3000);
		JavascriptExecutor jse = (JavascriptExecutor) driver;
		wait.until(ExpectedConditions.visibilityOf(hoursTxtBox));
		hoursTxtBox.sendKeys("1");
		if (!acknowledgment.isSelected()) {
			jse.executeScript("arguments[0].click();", acknowledgment);
		}
		Thread.sleep(1000);
		this.volCodingTags();
		wait.until(ExpectedConditions.visibilityOf(requestMatchBtn));
		wait.until(ExpectedConditions.elementToBeClickable(closeBtn));
		closeBtn.click();
	}

	/**
	 * <<<<<<< HEAD This method is for clicking on Apply For Match button on Thank
	 * you page for open Team ======= This method is for clicking on Apply For Match
	 * button on Thank you page for open Team >>>>>>> origin/develop
	 */
	@FindBy(xpath = "//a[@class='btn btn-info dialog-request-match-hrs-link']")
	WebElement applyMFBtn;

	@Step("Click on Apply for Match Button")
	public void clickApplyForMatch() {
		new WebDriverWait(driver, 100);
	}

	@FindBy(xpath = "//input[@id='hiddencharity_id']")
	WebElement charityId;

	/*
	 * This method is to get the suggested charity-id
	 */
	@Step("Save the suggested charity-id")
	public String getCharityId() {
		String charityIdText = charityId.getAttribute("value");
		LOGGER.info("Charity-id generated: " + charityIdText);
		return charityIdText;
	}

	/*
	 * This method is to run the db script to approve the charity
	 */
	@Step("Run query to approve the charity")
	public void executeDbScriptToApproveCharity(String moduleNameFlag) {
		LOGGER.info(moduleNameFlag);
		String id = this.getCharityId();
		System.out.println("Charity id" + id);
		try {
			String query = "UPDATE `core`.`core_charity` SET `organisation_type`='1', `recheck_dts`='0000-00-00 00:00:00', `next_recheck_due_dts`='0000-00-00 00:00:00', `manual_check_dts`='0000-00-00 00:00:00',"
					+ moduleNameFlag + " , `status`='Approved' WHERE `charity_id`= '" + id + "';";
			LOGGER.info("The query to be executed is: " + query);
			System.out.println("The query to be executed is: " + query);
			DBConnection executeDbScript = new DBConnection();
			executeDbScript.executeUpdateQuery(query);
			LOGGER.info("The query executed successfully: " + query);
			Thread.sleep(5000);
		} catch (Exception e) {
			LOGGER.error("Could not executed update query in DB Connection, exception is " + e);
			e.printStackTrace();
		}
	}

	/*
	 * This method is for executing the volunteering app cron
	 */
	@Step("Executing Volunteering App Cron")
	public void executeVolAppCron() {
		try {
			DBConnection db = new DBConnection();
			RunBatchFile batch = new RunBatchFile();
			LOGGER.info("Running volunteering opp core_cron-id: 1 ");
			Thread.sleep(1000);
			db.executeCronQuery("1"); // Cron-id of Volunteering opportunity is
			// 1
			Thread.sleep(1000);
			LOGGER.info("Running cron.sh");
			batch.runBatch("runCron.bat");
			LOGGER.info("Running Vol Application Cron Successfully ");
			Thread.sleep(15000);
			driver.navigate().refresh();
		} catch (Exception e) {
			takeScreenshot("executeVolOppCron");
			LOGGER.error("executeVolOppCron : " + e.getMessage());
		}
	}

	@Step("Verify Active Stage No")
	public void verifyStageNo(String stgNo) {
		try {
			String activeStageNo = getApplicationActiveStageNo();
			LOGGER.info("Active Stage No is" + activeStageNo);
			Assert.assertTrue(stgNo.equalsIgnoreCase(activeStageNo));
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("verifyStageNo()");
		}

	}

	@FindBy(xpath = "//div[@class='form-submit']/input[@value='Continue >' and @type='button']")
	WebElement clickOnCnt;

	/**
	 * This Method is for apply for volunteering Grant from Volunteering Add a
	 * comment to this line
	 */

	@FindBy(xpath = "//*[@id='chkApplyForVg']")
	WebElement applyForGrantbutton;

	@FindBy(xpath = "//*[@id='chkApplyNoVg']")
	WebElement doNotApplyForGrantbutton;

	@FindBy(xpath = "//*[@id='amount_raised_local']")
	WebElement totalGrantRequiredInput;

	@FindBy(xpath = "//*[@id='details']")
	WebElement detailInput;

	@Step("Click on 'Apply for VG' radio Button")
	public void clickOnApplyVG(String grantAmt, String grantDetail) {
		SoftAssert soft_assert = new SoftAssert();
		try {
			String vgGrantEnable = GlobalSettings.getInstance().getSetting("is_vol_grant_enabled");
			if (vgGrantEnable.equalsIgnoreCase("Y")) {
				WebDriverWait wait = new WebDriverWait(driver, 200);
				if (isElementVisible(By.xpath("//*[@id='chkApplyForVg']"))) {
					LOGGER.info("Waiting for Apply For Grant button");
					wait.until(ExpectedConditions.elementToBeClickable(applyForGrantbutton));
					LOGGER.info("Found Apply For Grant button, Now asserting on button");
					soft_assert.assertEquals(applyForGrantbutton.isDisplayed(), true,
							"Display Apply For Grant Button on Volunteering Page");
					LOGGER.info("Asserting on button");
					applyForGrantbutton.click();
				}
				volGrantPage(grantAmt, grantDetail);
			} else {
				LOGGER.info("Global Setting 'is_vol_grant_enabled' is set as N, Hence Grant button not checked.");
			}
		} catch (Exception e) {
			this.takeScreenshot("clickOnApplyVG");
			LOGGER.error(e);
			soft_assert.fail("Exception Found in clickOnApplyVG() is : ", e);
		}
		soft_assert.assertAll();
	}

	/*
	 * <<<<<<< HEAD This method is for entering value in Volunteering Grant page
	 * Author: Rajesh Patil Date: 20/Dec/2018 ======= This method is for entering
	 * value in Volunteering Grant page Author: Rajesh Patil Date: 20/Dec/2018
	 * >>>>>>> origin/develop
	 */
	@Step("Entered value in Volunteering Grant page")
	public void volGrantPage(String grantAmt, String grantDetail) throws Exception {
		SoftAssert soft_assert = new SoftAssert();
		;
		try {
			soft_assert = new SoftAssert();
			WebDriverWait wait = new WebDriverWait(driver, 5);
			wait.until(ExpectedConditions.elementToBeClickable(totalGrantRequiredInput));
			soft_assert.assertEquals(totalGrantRequiredInput.isDisplayed(), true,
					"Input box for Total Grant is dispalyed");
			totalGrantRequiredInput.clear();
			totalGrantRequiredInput.sendKeys(grantAmt);
			LOGGER.info("Entered value in total GrantRequired Input");
			soft_assert.assertEquals(detailInput.isDisplayed(), true, "Input box for detail For Grant is dispalyed");
			detailInput.clear();
			detailInput.sendKeys(grantDetail);
			this.clickOnTermsAndCondition();
			LOGGER.info("Entered value in detailInput");
			clickOnContinueButton(4);
			LOGGER.info("Clicked on Contiue button");
		} catch (Exception e) {
			LOGGER.error("Exception Occured in volGrantPage", e);
			this.takeScreenshot("volGrantPage");
		}
		soft_assert.assertAll();
	}

	@Step("Click on 'Do Not Apply for VG' radio Button")
	public void clickOnDoNotApplyVG() {
		soft_assert = new SoftAssert();
		try {
			String vgGrantEnable = GlobalSettings.getInstance().getSetting("is_vol_grant_enabled");
			LOGGER.info("Global Setting 'is_vol_grant_enabled' is set as " + vgGrantEnable);
			if (vgGrantEnable.equalsIgnoreCase("Y")) {
				WebDriverWait wait = new WebDriverWait(driver, 5);
				wait.until(ExpectedConditions.elementToBeClickable(applyForGrantbutton));
				soft_assert.assertEquals(doNotApplyForGrantbutton.isDisplayed(), true,
						"Display Apply For Grant Button on Volunteering Page");
				doNotApplyForGrantbutton.click();
				clickOnContinueButton(4);
			} else {
				LOGGER.info("Global Setting 'is_vol_grant_enabled' is set as N, Hence Grant button not checked.");
			}
		} catch (Exception e) {
			this.takeScreenshot("clickOnDoNotApplyVG");
			LOGGER.error(e);
			soft_assert.fail("Exception Found in clickOnDoNotApplyVG() is : ", e);
		}
		soft_assert.assertAll();
	}

	/**
	 * <<<<<<< HEAD This method is for reading VG Application Number from Vol app
	 * confirmation page. ======= This method is for reading VG Application Number
	 * from Vol app confirmation page. >>>>>>> origin/develop
	 */

	@FindBy(xpath = "*//p[contains(text(),'Your grant')]/a")
	WebElement VGApplicationNumber;

	@Step("Get Application grant Reference No")
	public void getVGApplicationNumber() {
		WebDriverWait wait = new WebDriverWait(driver, 500);
		wait.until(ExpectedConditions.visibilityOf(VGApplicationNumber));
		Assert.assertEquals(VGApplicationNumber.isDisplayed(), true,
				"VG Application " + VGApplicationNumber.getText() + " Created Successfully");
		LOGGER.info("VG Application " + VGApplicationNumber.getText() + " Created Successfully");
	}

	@Step("Add Team Member teamMember")
	public void clickOnAddTeamButton(String teamMember, String Emergency_Contact_Name_text,
			String Emergency_Contact_Number_text, String Emergency_Contact_Relationship_text)
			throws InterruptedException {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			soft_assert.assertTrue(addTeamButton.isDisplayed());
			wait.until(ExpectedConditions.elementToBeClickable(addTeamButton));
			addTeamButton.click();
			wait.until(ExpectedConditions.visibilityOf(addTeamPopup));
			colleageTxt.sendKeys(teamMember);
			Thread.sleep(1000);
			driver.findElement(By.xpath("//a[contains(.,'" + teamMember + "')]")).click();
			LOGGER.info("Added Team Member " + teamMember);
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(addColleagueToTeam));
			addColleagueToTeam.click();
			wait.until(ExpectedConditions.elementToBeClickable(closeTeamMemberPopup));
			closeTeamMemberPopup.click();
		} catch (Exception e) {
			LOGGER.info("Exception is" + e.getMessage());
			this.takeScreenshot("clickOnAddTeamMember");
		}
		soft_assert.assertAll();
	}

	public void clickOnCntBtn() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(clickOnCnt));
		if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
			System.out.println("Inside IE method");
			clickOnCnt.sendKeys("");
			clickOnCnt.click();
		} else {
			clickOnCnt.click();
		}
		try {
			this.checkForClashPopUp();
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clickRecContinue");
		}
	}

	@FindBy(id = "physical_location1")
	WebElement physicalvol;

	@FindBy(id = "manualAddressEntry")
	WebElement manualentry;

	@FindBy(id = "street")
	WebElement street;

	@FindBy(id = "town")
	WebElement city;

	@FindBy(id = "locality")
	WebElement locality;

	@FindBy(id = "county")
	WebElement state;

	@FindBy(id = "postcode")
	WebElement postcode;

	@FindBy(id = "country")
	WebElement country;

	/*
	 * This function is for selecting physical type of volunteering
	 */
	@Step("Select Physical Volunteering")
	public void setPhysicalVol(String streetName, String cityName, String localityName, String stateName,
			String postCode, String countryName) {
		physicalvol.click();
		LOGGER.info("clicking on PhysicalVol");
		WebDriverWait wait = new WebDriverWait(driver, 5);
		wait.until(ExpectedConditions.elementToBeClickable(manualentry));
		manualentry.click();
		LOGGER.info("Clicked on ManualEntrylink");
		wait.until(ExpectedConditions.visibilityOf(street));
		LOGGER.info("Clearing street");
		street.sendKeys("");
		LOGGER.info("Cleared street");
		street.sendKeys(streetName);
		city.sendKeys(cityName);
		locality.sendKeys(localityName);
		state.sendKeys(stateName);
		postcode.sendKeys(postCode);
		country.sendKeys(countryName);
		LOGGER.info("Entered all detail for Physical Address");
	}

	/*
	 * This function is for selecting the volunteering type
	 */
	@Step("Selecting the volunteering type")
	public void setVolType(String volType, String streetName, String cityName, String locality, String state,
			String postcode, String country) {
		if (volType.equalsIgnoreCase("physical")) {
			this.setPhysicalVol(streetName, cityName, locality, state, postcode, country);
			LOGGER.info("Selected physical volunteering");
		} else {
			setVirtualVol();
			LOGGER.info("Selected virtual volunteering");
		}
	}

	@FindBy(xpath = "//input[@id='is_anonymous']")
	WebElement anonymousCheckbox;

	/*
	 * This function is for setting the anonymous flag
	 */
	@Step("Setting the anonymous flag")
	public void setAnonymous(String flag) {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		wait.until(ExpectedConditions.elementToBeClickable(anonymousCheckbox));
		if (flag.equalsIgnoreCase("Y") && anonymousCheckbox.isSelected()) {
			anonymousCheckbox.click(); // uncheck to set the flag
			LOGGER.info("Set the anonymous flag");
		}
	}

	SoftAssert soft_assert = new SoftAssert();

	/*
	 * This function is for verifying anonymous flag is set
	 */
	@Step("Verify the anonymous flag")
	public void verifyAnonymousFlag(String oppTitle, String anonymous) throws Exception {
		try {
			if (anonymous.equalsIgnoreCase("Y")) {
				WebDriverWait wait = new WebDriverWait(driver, 10);
				WebElement locateOpportunity = driver
						.findElement(By.xpath("//div[@class='col-md-9']//h2[contains(text(), '" + oppTitle + "')]"));
				wait.until(ExpectedConditions.visibilityOf(locateOpportunity));
				wait.until(ExpectedConditions.elementToBeClickable(locateOpportunity));
				locateOpportunity.click();
				clickOnContinueButton(9);
				if (anonymousCheckbox.isSelected()) {
					LOGGER.info("Anonymous flag is not set");
					soft_assert.fail("Anonymous flag not set");
				} else {
					LOGGER.info("Anonymous flag is set");
				}
			}
		} catch (Exception e) {
			takeScreenshot("verifyAnonymousFlag");
			soft_assert.fail("Exception Occured." + e);
			LOGGER.error("verifyAnonymousFlag : " + e.getMessage());
		}
		soft_assert.assertAll();
	}

	@FindBy(xpath = "//div[1]/*/*/a[@title='Next']")
	WebElement moveNextbutton;

	@Step("Click on Apply Grant On Your Volunteering Page with pagination support")

	public void clickApplyGrantOnYourVol(String applicationNumber, String grantAmt, String grantDetail) {
		SoftAssert soft_assert = new SoftAssert();
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		LOGGER.info(applicationNumber);
		boolean flag = textExistsOnPage(applicationNumber);
		LOGGER.info(flag);
		if (flag == false && isElementVisible(By.xpath("//div/*/*/a[@title='Next']"))) {
			do {
				soft_assert.assertTrue(nextbutton.isDisplayed());
				wait.until(ExpectedConditions.elementToBeClickable(nextbutton));
				if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
					nextbutton.sendKeys("");
					nextbutton.click();
					LOGGER.info("Click on Next Button.");
				} else {
					nextbutton.click();
					LOGGER.info("Click on Next Button");
				}
				flag = textExistsOnPage(applicationNumber);
			} while (flag == false);
			clickOnApplyGantLink(applicationNumber, grantAmt, grantDetail);
		} else {
			clickOnApplyGantLink(applicationNumber, grantAmt, grantDetail);
			LOGGER.info("Found");
		}
		soft_assert.assertAll();
	}

	private void clickOnApplyGantLink(String applicationNumber, String grantAmt, String grantDetail) {
		SoftAssert soft_assert = new SoftAssert();
		try {
			if (driver
					.findElements(
							By.xpath(".//a[contains(.,'" + applicationNumber + "')]/../following-sibling::td[1]/a"))
					.size() == 0) // Find for Grant button on Old UI
			{
				if (driver
						.findElements(By.xpath(".//a[contains(.,'" + applicationNumber
								+ "')]/../../following-sibling::div//span[contains(.,'Grant')]/./following-sibling::a"))
						.size() != 0) // Find for Grant button on New UI
				{
					driver.findElement(By.xpath(".//a[contains(.,'" + applicationNumber
							+ "')]/../../following-sibling::div//span[contains(.,'Grant')]/./following-sibling::a"))

							.click(); // Clicking on Grant button
				} else {
					System.out.println("Grant button not dispalyed");
					LOGGER.error("Grant button not dispalyed");
				}
			} else if (driver
					.findElements(
							By.xpath(".//a[contains(.,'" + applicationNumber + "')]/../following-sibling::td[1]/a"))
					.size() != 0) {
				driver.findElement(
						By.xpath(".//a[contains(.,'" + applicationNumber + "')]/../following-sibling::td[1]/a"))

						.click();
			}
			LOGGER.info("Click on Apply Grant Link For " + applicationNumber);
			volGrantPage(grantAmt, grantDetail);
		} catch (Exception e) {
			LOGGER.error("Exception Found in clickOnApplyGantLink", e);
			this.takeScreenshot("clickOnApplyGantLink");
			soft_assert.fail("Exception found While clicking on Apply for grant");
		}
		soft_assert.assertAll();
	}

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
			LOGGER.info("Entered the count soft limit");
			wait.until(ExpectedConditions.visibilityOf(employeeCountHardLimit));
			employeeCountHardLimit.clear();
			employeeCountHardLimit.sendKeys(countHardLimit);
			LOGGER.info("Entered the count hard limit");
			wait.until(ExpectedConditions.visibilityOf(employeeMoneySoftLimit));
			employeeMoneySoftLimit.clear();
			employeeMoneySoftLimit.sendKeys(moneySoftLimit);
			LOGGER.info("Entered the money soft limit");
			wait.until(ExpectedConditions.visibilityOf(employeeMoneyHardLimit));
			employeeMoneyHardLimit.clear();
			employeeMoneyHardLimit.sendKeys(moneyHardLimit);
			LOGGER.info("Entered the money hard limit");
			wait.until(ExpectedConditions.elementToBeClickable(copyLimitsBtn));
			copyLimitsBtn.click();
			LOGGER.info("Clicked on copy to others link");
		} catch (Exception e) {
			this.takeScreenshot("updateEmployeeMatchingLimits");
			LOGGER.error("updateEmployeeMatchingLimits  :" + e.getMessage());
		}
	}

	/*
	 * Choose a rule from the drop down
	 */
	@Step("Select Program rule")
	public void chooseProgramRule(String ruleName) throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 10);
		LOGGER.info("Rule Name is" + ruleName);
		Thread.sleep(1000);
		WebElement element = driver.findElement(By.xpath("//ul[@class='chzn-choices']"));
		Actions builder = new Actions(driver);
		builder.moveToElement(element).click().perform();
		WebElement rule = driver
				.findElement(By.xpath("//ul[@class='chzn-results']/li[contains(text(),'" + ruleName + "')]"));
		wait.until(ExpectedConditions.elementToBeClickable(rule));
		rule.click();
		LOGGER.info("Rule is selected: " + ruleName);
		String progRules = element.getText();
		LOGGER.info("List of prog rules: " + progRules);
		soft_assert.assertTrue(progRules.toLowerCase().contains(ruleName.toLowerCase()));
		LOGGER.info("Prog rule is selected from the list");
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
	@Step("Enter the soft and hard limit settings")
	public void softLimitSetting(String softAmountValue, String softAppsValue, String softAllEmpValue,
			String softFrequencyValue) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOf(softAmount));
			LOGGER.info("Cleared soft amount");
			softAmount.clear();
			LOGGER.info("Cleared soft amount");
			softAmount.sendKeys(softAmountValue);
			LOGGER.info("Entered the amount soft limit");
			wait.until(ExpectedConditions.visibilityOf(softApps));
			softApps.clear();
			LOGGER.info("Cleared soft apps");
			softApps.sendKeys(softAppsValue);
			LOGGER.info("Entered the apps soft limit");
			wait.until(ExpectedConditions.visibilityOf(softAllEmp));
			softAllEmp.clear();
			LOGGER.info("Cleared soft all emp");
			softAllEmp.sendKeys(softAllEmpValue);
			LOGGER.info("Entered the soft amount of all employees");
			if (softFrequencyValue.equalsIgnoreCase("Month")) {
				Select softFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-S-period']")));
				softFrequency.selectByVisibleText("Month");
				LOGGER.info("Selected the soft frequency: " + softFrequencyValue);
			} else if (softFrequencyValue.equalsIgnoreCase("Year")) {
				Select softFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-S-period']")));
				softFrequency.selectByVisibleText("Year");
				LOGGER.info("Selected the soft frequency: " + softFrequencyValue);
			}
		} catch (Exception e) {
			this.takeScreenshot("softlimitSetting");
			LOGGER.error("softlimitSetting  :" + e.getMessage());
		}
	}

	/*
	 * This function is for entering the hard limit settings
	 */
	@Step("Enter the soft and hard limit settings")
	public void hardLimitSetting(String hardAmountValue, String hardAppsValue, String hardAllEmpValue,
			String hardFrequencyValue) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOf(hardAmount));
			hardAmount.clear();
			LOGGER.info("Cleared hard amount");
			hardAmount.sendKeys(hardAmountValue);
			LOGGER.info("Entered the amount hard limit");
			wait.until(ExpectedConditions.visibilityOf(hardApps));
			hardApps.clear();
			LOGGER.info("Cleared hard apps");
			hardApps.sendKeys(hardAppsValue);
			LOGGER.info("Entered the apps hard limit");
			wait.until(ExpectedConditions.visibilityOf(hardAllEmp));
			hardAllEmp.clear();
			LOGGER.info("Cleared hard all employees");
			hardAllEmp.sendKeys(hardAllEmpValue);
			LOGGER.info("Entered the hard amount of all employees");
			if (hardFrequencyValue.equalsIgnoreCase("Month")) {
				Select hardFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-H-period']")));
				hardFrequency.selectByVisibleText("Month");
				LOGGER.info("Selected the hard frequency: " + hardFrequencyValue);
			} else if (hardFrequencyValue.equalsIgnoreCase("Year")) {
				Select hardFrequency = new Select(driver.findElement(By.xpath("//*[@id='1-H-period']")));
				hardFrequency.selectByVisibleText("Year");
				LOGGER.info("Selected the hard frequency: " + hardFrequencyValue);
			}
		} catch (Exception e) {
			this.takeScreenshot("softlimitSetting");
			LOGGER.error("softlimitSetting  :" + e.getMessage());
		}
	}

	@FindBy(xpath = "//input[@id='M-S-value']")
	WebElement softGlobalLimit;

	@FindBy(xpath = "//input[@id='M-H-value']")
	WebElement hardGlobalLimit;

	@FindBy(xpath = "//input[@class='btn btn-primary' and @type='submit']")
	WebElement updateLimitsBtn;

	/*
	 * This function is for entering soft global limit
	 */
	@Step("Enter global limit")
	public void updateSoftGlobalLimits(String softLimitValue, String softLimitFrequencyValue) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOf(softGlobalLimit));
			softGlobalLimit.clear();
			softGlobalLimit.sendKeys(softLimitValue);
			LOGGER.info("Entered the global soft limit");
			if (softLimitFrequencyValue.equalsIgnoreCase("Month")) {
				Select softFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-S-period']")));
				softFrequency.selectByVisibleText("Month");
				LOGGER.info("Selected the global soft frequency");
			} else if (softLimitFrequencyValue.equalsIgnoreCase("Year")) {
				Select softFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-S-period']")));
				softFrequency.selectByVisibleText("Year");
				LOGGER.info("Selected the global soft frequency");
			}
		} catch (Exception e) {
			this.takeScreenshot("updatesoftGlobalLimits");
			LOGGER.error("updatesoftGlobalLimits  :" + e.getMessage());
		}
	}

	/*
	 * This function is for entering hard global limit
	 */
	@Step("Enter global limit")
	public void updateHardGlobalLimits(String hardLimitValue, String hardLimitFrequencyValue) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.visibilityOf(hardGlobalLimit));
			hardGlobalLimit.clear();
			hardGlobalLimit.sendKeys(hardLimitValue);
			LOGGER.info("Entered the global hard limit");
			if (hardLimitFrequencyValue.equalsIgnoreCase("Month")) {
				Select hardFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-H-period']")));
				hardFrequency.selectByVisibleText("Month");
				LOGGER.info("Selected the global hard frequency");
			} else if (hardLimitFrequencyValue.equalsIgnoreCase("Year")) {
				Select hardFrequency = new Select(driver.findElement(By.xpath("//select[@id='M-H-period']")));
				hardFrequency.selectByVisibleText("Year");
				LOGGER.info("Selected the global hard frequency");
			}
		} catch (Exception e) {
			this.takeScreenshot("updatehardGlobalLimits");
			LOGGER.error("updatehardGlobalLimits  :" + e.getMessage());
		}
	}

	@FindBy(xpath = "//div[@class='alert alert-success' and @id='cmsg_1']")
	WebElement updateSuccessMsg;

	/*
	 * Save the limits
	 */
	@Step("Save the limits")
	public void submitLimits(String updateLimitsMsg) {
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.elementToBeClickable(updateLimitsBtn));
			updateLimitsBtn.click();
			LOGGER.info("Clicked on update limits");
			wait.until(ExpectedConditions.elementToBeClickable(updateSuccessMsg));
			LOGGER.info("Update limits success msg: " + updateSuccessMsg);
			soft_assert.assertEquals(updateSuccessMsg.getText(), updateLimitsMsg);
		} catch (Exception e) {
			this.takeScreenshot("submitLimits");
			LOGGER.error("submitLimits  :" + e.getMessage());
		}
	}

	/*
	 * <<<<<<< HEAD This Method return application number from thank you page
	 * Written By: Rajesh Patil Date: 4/Jan/2019 ======= This Method return
	 * application number from thank you page Written By: Rajesh Patil Date:
	 * 4/Jan/2019 >>>>>>> origin/develop
	 */
	@Step("Get Application Number from Thank you Page")
	public String getAppNumberOnThankyou() {
		// *[contains(text(),'reference')]//a
		String refNo = driver.findElement(By.xpath("//*[contains(text(),'reference')]//a[1]")).getText();
		LOGGER.info("MF Application Refernce No is" + refNo);
		return refNo;
	}

	public boolean isThereJSErrorOnThePage() {
		Set<String> errorStrings = new HashSet<>();
		errorStrings.add("SyntaxError");
		errorStrings.add("EvalError");
		errorStrings.add("ReferenceError");
		errorStrings.add("RangeError");
		errorStrings.add("TypeError");
		errorStrings.add("URIError");
		LogEntries logEntries = driver.manage().logs().get(LogType.BROWSER);
		for (LogEntry logEntry : logEntries) {
			for (String errorString : errorStrings) {
				if (logEntry.getMessage().contains(errorString)) {
					LOGGER.error("Java Script error has been detected:");
					LOGGER.error(new Date(logEntry.getTimestamp()) + " " + logEntry.getLevel() + " "
							+ logEntry.getMessage());
					return true;
				}
			}
		}
		return false;
	}

	/*
	 * This funcation is for click on Change charity link
	 */
	@FindBy(xpath = "//a[@id='linkCharityChange']")
	WebElement changeCharityLink;

	@Step("Click On Change Charity Link")
	public void clickOnChangeCharity() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(changeCharityLink));
		// changeCharityLink.click();
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].click();", changeCharityLink);
	}

	/*
	 * <<<<<<< HEAD This funcation is for click on Save charity link, This funcation
	 * use after clickOnChangeCharity() ======= This funcation is for click on Save
	 * charity link, This funcation use after clickOnChangeCharity() >>>>>>>
	 * origin/develop
	 */

	@FindBy(xpath = "//a[@id='linkCharitySave']")
	WebElement saveCharityLink;

	@Step("Click On Save Charity Link")
	public void saveCharityLink() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		Assert.assertTrue(saveCharityLink.isDisplayed());
		wait.until(ExpectedConditions.elementToBeClickable(saveCharityLink));
		try {
			saveCharityLink.click();
			Thread.sleep(4000);
		} catch (InterruptedException e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("saveCharityLink()");
		}
	}

	/*
	 * This funcation is for retruning application number from thank you page,
	 *
	 */
	public String getApplicationRefernceNo() {
		String applicationRefNo = driver.findElement(By.xpath("//*[@class='thanks']//following-sibling::p[3]/a"))
				.getText();
		LOGGER.info("Application Reference No" + applicationRefNo);
		return applicationRefNo;
	}

	@Step("Select Expected Payment Date")
	public void selectPaymentDate(String date) throws ParseException, InterruptedException //
	{
		WebElement cal = driver.findElement(By.xpath("//*[@name='expected_payment_date']"));
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.elementToBeClickable(cal));
		cal.click();
		wait.until(ExpectedConditions
				.elementToBeClickable(driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]"))));
		driver.findElement(By.xpath("//div[contains(@class,'datepicker-days')]//tfoot//*[text()='Clear']")).click();
		cal.click();
		selectCalDate(date);
	}

	public static String getCDTestDate() {
		return (System.getProperty("user.dir") + "/src/main/resources/data/cd/");
	}

	@FindBy(xpath = "*//*[contains(@class,'-active')]//*[@class='number']")
	WebElement activeStage;

	@Step("Get Applications Active Stage No")
	public String getApplicationActiveStageNo() {
		String stageNo = activeStage.getText();
		LOGGER.info("Active Stage No is" + stageNo);
		return stageNo;
	}

	/**
	 * <<<<<<< HEAD This funcation is for reading mail history from AdminVol page
	 * call for this funcation should be .readMailHistory().get("Subject")); or
	 * ======= This funcation is for reading mail history from AdminVol page call
	 * for this funcation should be .readMailHistory().get("Subject")); or >>>>>>>
	 * origin/develop .readMailHistory().get("Message")); etc
	 */

	@FindBy(css = "#mailHistory_head > a")
	WebElement mailHistoryLink;

	@FindBy(xpath = "//*[@id='preview-email']")
	WebElement previewEmail;

	public Map<String, String> readMailHistory() {
		int i = 0;
		new ArrayList<String>();
		Map<String, String> values = new HashMap<String, String>();
		try {
			LOGGER.info("In readMailHistory() funcation");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			Thread.sleep(1000);
			wait.until(ExpectedConditions.elementToBeClickable(mailHistoryLink));
			mailHistoryLink.sendKeys("");
			mailHistoryLink.click();
			LOGGER.info("Open Mail History Link");
			wait.until(ExpectedConditions
					.visibilityOf(driver.findElement(By.cssSelector("div#mailHistory_head.right-menu-head-open"))));
			i = driver
					.findElements(
							By.xpath("//*[@id='mailHistory']/div[@class ='right-menu-body-item']/div[@class ='date']"))
					.size();
			LOGGER.info("Mails in Mail History occurance count is " + i);
			if (i > 0) {
				String winHandleBefore = driver.getWindowHandle();
				Thread.sleep(1000);
				driver.findElement(
						By.xpath("//*[@id='mailHistory']/div[@class ='right-menu-body-item']/div[@class ='date']['" + i
								+ "']/following-sibling::div/a"))
						.click();
				LOGGER.info("Clicked on See More link");
				wait.until(ExpectedConditions.visibilityOf(previewEmail));
				LOGGER.info("Opened Preview Email Popup");
				for (String winHandle : driver.getWindowHandles()) {
					driver.switchTo().window(winHandle); // switch focus of
					// WebDriver to the
					// next found window
					// handle
					// (that's your
					// newly
					// opened window)
					wait.until(ExpectedConditions.elementToBeClickable(
							previewEmail.findElement(By.xpath("..//button[contains(@class,'close')]"))));
					values.put("Sent_dts", driver.findElement(By.xpath(".//span[@id='preview-sent_dts']")).getText());
					LOGGER.info("Sent_dts in Email Preview is "
							+ driver.findElement(By.xpath(".//span[@id='preview-sent_dts']")).getText());
					values.put("Sent_to", driver.findElement(By.xpath(".//span[@id='preview-to_email']")).getText());
					LOGGER.info("Sent_to in Email Preview is "
							+ driver.findElement(By.xpath(".//span[@id='preview-to_email']")).getText());
					values.put("Status", driver.findElement(By.xpath(".//span[@id='preview-status']")).getText());
					LOGGER.info("Status in Email Preivew is "
							+ driver.findElement(By.xpath(".//span[@id='preview-status']")).getText());
					values.put("Subject", driver.findElement(By.xpath(".//span[@id='preview-subject']")).getText());
					LOGGER.info("Subject in Email Preview is "
							+ driver.findElement(By.xpath(".//span[@id='preview-subject']")).getText());
					values.put("Message", driver.findElement(By.xpath(".//span[@id='preview-message']")).getText());
					LOGGER.info("Message in Email Preview is "
							+ driver.findElement(By.xpath(".//span[@id='preview-message']")).getText());
					previewEmail.findElement(By.xpath("..//button[contains(@class,'close')]")).click();
					LOGGER.info("Clicked on close button for Preview Email Popup");
				}
				driver.switchTo().window(winHandleBefore);
			}
		} catch (InterruptedException e) {
			this.takeScreenshot("readMailHistory()");
			LOGGER.error("Exception is" + e.getMessage());
		}
		return values;

	}

	/**
	 * This funcation is for reading activity history from AdminVol page
	 */
	public String readActivityLog() {
		String activity = null;
		try {
			LOGGER.info("In readActivityLog() funcation");
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			if (driver.findElements(By.cssSelector("div#activity_head.right-menu-head-open")).size() == 0) {
				LOGGER.info("Expand Read Activity Link");
				driver.findElement(By.cssSelector("div#activity_head.right-menu-head")).click();
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(
					By.cssSelector("div#activity_head.right-menu-head.right-menu-head-open")));
			activity = driver.findElement(By.cssSelector("div#activity>div:first-child>div:last-child")).getText();
			LOGGER.info("Activity Log read is : " + activity);

		} catch (Exception e) {
			this.takeScreenshot("readActivityLog()");
			LOGGER.error("Exception is" + e.getMessage());
		}
		return activity;
	}

	@FindBy(css = "select#start_at")
	WebElement timeOfDay;

	@Step("Specify Time Of Day")
	public void specifyTimeOfday(String flag, String option) {
		if (flag.equalsIgnoreCase("Y") && isElementExists(By.cssSelector("select#start_at"))) {
			LOGGER.info("Flag" + flag);
			LOGGER.info("Option" + option);
			Select se = new Select(timeOfDay);
			se.selectByVisibleText(option);
		}
	}

	@FindBy(css = "label[for='end_date_check'] >input")
	WebElement isEndDate;

	@Step("Check Opportunity is more than One Day")
	public void isOppMoreThanOneDay(String flag) {
		LOGGER.info("Flag" + flag);
		if (flag.equalsIgnoreCase("Y") && isElementExists(By.cssSelector("label[for='end_date_check'] >input"))) {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(isEndDate));
			isEndDate.click();
			try {
				this.selectEndDates(this.getCurrentDate(2));
			} catch (Exception e) {
				LOGGER.error("Exception is" + e.getMessage());
				this.takeScreenshot("isOppMoreThanOneDay()");
			}
		}
	}

	private void setPhysicalVolAddress(String streetName, String cityName, String locality, String state,
			String postCode, String country) throws Exception {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		wait.until(ExpectedConditions.elementToBeClickable(physicalLocation));
		executor.executeScript("arguments[0].click();", physicalLocation);
		if (isElementPresent(By.cssSelector("a#manualAddressEntry"))) {
			wait.until(ExpectedConditions.elementToBeClickable(setAddressManuallyLink));
			setAddressManuallyLink.click();
			this.enterPhysicalAddress(streetName, cityName, locality, state, postCode, country);
		}
	}

	@Step("Set Work Address Bases On Address Type")
	public void setWorkAddress(String addressType, String streetName, String cityName, String locality, String state,
			String postCode, String country) throws Exception {
		if (addressType.equalsIgnoreCase("virtual")) {
			this.setVirtualVol();
		} else if (addressType.equalsIgnoreCase("physical")) {
			this.setPhysicalVolAddress(streetName, cityName, locality, state, postCode, country);
		}
	}

	@FindBy(css = "input#physical_location1")
	WebElement physicalLocation;

	@FindBy(css = "a#manualAddressEntry")
	WebElement setAddressManuallyLink;

	@FindBy(css = "input#street")
	WebElement streettxt;

	@FindBy(css = "input#town")
	WebElement townTxt;

	@FindBy(css = "input#locality")
	WebElement localityTxt;

	@FindBy(css = "input#county")
	WebElement countryTxt;

	@FindBy(css = "input#postcode")
	WebElement postCodeTxt;

	@FindBy(css = "select#country")
	WebElement countryDropDown;

	private void enterPhysicalAddress(String streetName, String cityName, String locality, String state,
			String postCode, String country) {
		LOGGER.info("street name" + streetName);
		LOGGER.info("City Name" + cityName);
		LOGGER.info("Locality" + locality);
		LOGGER.info("State" + state);
		LOGGER.info("Post Code" + postCode);
		LOGGER.info("Country" + country);
		streettxt.clear();
		streettxt.sendKeys(streetName);
		townTxt.clear();
		townTxt.sendKeys(cityName);
		localityTxt.clear();
		localityTxt.sendKeys(locality);
		countryTxt.clear();
		countryTxt.sendKeys(state);
		postCodeTxt.clear();
		postCodeTxt.sendKeys(postCode);
		Select se = new Select(countryDropDown);
		se.selectByVisibleText(country);
	}

	@Step("Click On Terms And Conditions Checkbox")

	public void clickOnTermsAndCondition() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		List<WebElement> list = driver.findElements(By.cssSelector("input[name='terms_conditions[]']"));
		LOGGER.info(list.size());
		if (list.size() != 0) {
			for (WebElement l : list) {
				if (!l.isSelected()) {
					wait.until(ExpectedConditions.elementToBeClickable(l));
					l.sendKeys("");
					l.click();
					Thread.sleep(200);

				}
			}
		}
	}

	@FindBy(css = "input#can_choose_when")
	WebElement canChooseWhenToVol;

	@Step("Click On When to Volunteer Button")
	public void clickOnWhenToVolBtn(String flag) {
		LOGGER.info("Flag" + flag);
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (flag.equalsIgnoreCase("Y") && isElementExists(By.cssSelector("input#can_choose_when"))) {
			wait.until(ExpectedConditions.elementToBeClickable(canChooseWhenToVol));
			canChooseWhenToVol.click();
		}
	}

	@FindBy(css = "input#start_time")
	WebElement StartTime;

	@FindBy(css = "input#end_time")
	WebElement EndTime;

	@FindBy(xpath = ".//input[@id='estimated_hours']")
	WebElement move;

	@Step("Entering Start and End TIme")
	public void enterStartEndTime(String stime, String etime, String start_at) throws InterruptedException {
		LOGGER.info("Inside enterStartEndTime");
		try {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			if (isElementExists(By.cssSelector("input#start_time"))
					&& start_at.equalsIgnoreCase("Specific start and end time")) {
				wait.until(ExpectedConditions.elementToBeClickable(StartTime));
				Thread.sleep(1000);
				if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
					StartTime.clear();
					StartTime.sendKeys("");
					StartTime.sendKeys(stime);
				} else {
					StartTime.clear();
					StartTime.sendKeys("");
					StartTime.sendKeys(stime);
				}
			}
			if (isElementExists(By.cssSelector("input#end_time"))
					&& start_at.equalsIgnoreCase("Specific start and end time")) {
				wait.until(ExpectedConditions.elementToBeClickable(EndTime));
				Thread.sleep(1000);
				if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
					EndTime.clear();
					EndTime.sendKeys("");
					EndTime.sendKeys(etime);
				} else {
					EndTime.clear();
					EndTime.sendKeys(etime);
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("enterStartEndTime");
		}
	}

	@FindBy(css = "a#lineManagerEmailLink")
	WebElement lineManagerEditLink;

	@FindBy(css = "input#line_manager_email ")
	WebElement lineManagerEmailtxt;

	@FindBy(css = "button#lineManagerEmailUpdate")
	WebElement updateBtn;

	@Step("Update Line Manager Email Address")
	public void updateLineManagerEmail(String mailId) {
		LOGGER.info("MailId" + mailId);
		if (isElementExists(By.cssSelector("a#lineManagerEmailLink"))) {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(lineManagerEditLink));
			lineManagerEditLink.click();
			wait.until(ExpectedConditions.visibilityOf(lineManagerEmailtxt));
			lineManagerEmailtxt.clear();
			lineManagerEmailtxt.sendKeys(mailId);
			wait.until(ExpectedConditions.elementToBeClickable(updateBtn));
			updateBtn.click();
		}
	}

	@FindBy(css = "input#max_applicants")
	WebElement maxApplicant;

	@Step("Enter Max Applicant No")
	public void enterMaxapplicants(String applicantNo) {
		LOGGER.info("Max Applicant No" + applicantNo);
		maxApplicant.sendKeys(applicantNo);
	}

	@FindBy(css = "input[value ='Next']")
	WebElement clickOnNext;

	@Step("Click on Next button")
	public void clickNext() {
		try {
			Assert.assertTrue(clickOnNext.isDisplayed());
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(clickOnNext));
			if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
				clickOnNext.sendKeys("");
				clickOnNext.click();
			} else {
				clickOnNext.click();
			}
			this.checkForClashPopUp();
		} catch (Exception e) {
			LOGGER.error("Exception is" + e);
			this.takeScreenshot("clickNext");
		}
	}

	@FindBy(xpath = ".//a[text()='Your volunteering']")
	WebElement yourVolLink;

	@Step("Clicking on Your Volunteering")
	public void clickOnYourVol() throws InterruptedException {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		wait.until(ExpectedConditions.visibilityOf(yourVolLink));
		yourVolLink.sendKeys("");
		yourVolLink.click();
	}

	@FindBy(css = "input#searchOpp")
	WebElement searchTxt;
	@FindBy(css = "input[name='Go']")
	WebElement clickOnGotoBtn;

	@Step("This function works only on 'search opp' and 'your favourites' pages")
	public void openSeachOppWithPagination(String opportunityName) throws Exception {

		LOGGER.info("Title  :" + opportunityName);
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		if (isElementExists(By.cssSelector("input#searchOpp"))) {
			searchTxt.sendKeys(opportunityName);
		}
		if (isElementExists(By.cssSelector("input[name='Go']"))) {
			wait.until(ExpectedConditions.elementToBeClickable(clickOnGotoBtn));
			clickOnGotoBtn.click();
		}
		WebElement record = driver.findElement(By.xpath("//*[contains(text(),'" + opportunityName + "')]"));
		wait.until(ExpectedConditions.elementToBeClickable(record));
		soft_assert.assertTrue(record.isDisplayed());
		if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
			record.sendKeys("");
			record.click();
		} else {
			record.click();
		}
		LOGGER.info("Clicked on vol-app-id");
		soft_assert.assertAll();
	}

	@Step("Check Actvity History")
	public void checkActivityHistory(String text) {
		LOGGER.info("Check if text:" + text + " is exists in Activity History");
		new WebDriverWait(driver, 1000);
		String activityHistory = this.readActivityLog();
		LOGGER.info("Activity history is :" + activityHistory);
		String temp = activityHistory.replaceAll("'", "");
		soft_assert.assertTrue(temp.toLowerCase().contains(text.toLowerCase()), "Text Found in activy history");
		soft_assert.assertAll();
	}

	public void checkMailTemplateInMail(String SearchCriteria, String EmailTemplate) {
		LOGGER.info("Check for Email Template in Mail Hog");
		MailClient mail = new MailClient();
		try {
			Thread.sleep(1000);
			mail.checkMailTemplate(SearchCriteria, EmailTemplate);
		} catch (InterruptedException e) {
			LOGGER.error("Exception Occured in  checkMailTemplateInMail", e);
		}
	}

	@Step("Accessability Testing")
	public void AccessablityTesting(WebDriver driver, String fileName, String urlName) throws IOException {
		LOGGER.info("FileName" + fileName);
		LOGGER.info("Accessability Flag" + TestConfig.getAccessibilityFlag());
		LOGGER.info("Current Page Url" + urlName);
		if (TestConfig.getAccessibilityFlag().equalsIgnoreCase("Y")) {
			ExcelWriter writer = new ExcelWriter();
			writer.writeErrorsAndWarningsToExcel(driver, fileName, urlName);
		}
	}

	@Step("Return Current Page Url")
	public String getCurrentPageUrl() {
		LOGGER.info("Page Current Url" + driver.getCurrentUrl());
		return driver.getCurrentUrl();
	}

	@FindBy(css = "input[name = 'tfaOtp']")
	WebElement verificationInput;

	@FindBy(xpath = "//*[@id='content']/div[3]/form/div/div[1]/div/span/input")
	WebElement veryButton;

	public void twoFactorAuth() {
		WebDriverWait wait = new WebDriverWait(driver, 1000);
		try {
			String twoFactorArea = GlobalSettings.getInstance().getSetting("two_factor_auth_area");
			String twoFactorMethod = GlobalSettings.getInstance().getSetting("two_factor_auth_methods");
			if (driver.findElements(By.cssSelector("input[name = 'tfaOtp']")).size() != 0) {
				LOGGER.info("Found Two factor authenication pup up");
				if (twoFactorArea.toLowerCase().contains("a") && twoFactorMethod.toLowerCase().contains("email")) {
					LOGGER.info("Found Two factor global setting two_factor_auth_area: " + twoFactorArea
							+ " And two_factor_auth_methods " + twoFactorMethod);
					if (isUserValidForTwoFactor()) {
						LOGGER.info("Logged In user found with tfa_mathod is mail");
						MailClient mail = new MailClient();
						String pwd = mail.getOneTimePassword();
						verificationInput.sendKeys(pwd);
						veryButton.sendKeys("");
						veryButton.click();
						wait.until(ExpectedConditions.elementToBeClickable(
								driver.findElement(By.cssSelector("a[href$='admin/index/switch']"))));
						soft_assert.assertTrue(
								driver.findElement(By.cssSelector("a[href$='admin/index/switch']")).isDisplayed(),
								"Two Factor Authentication is Successfull");

					}
				}
			}
		} catch (Exception e) {
			LOGGER.error("Exception in twoFactorAuth is" + e);
			this.takeScreenshot("twoFactorAuth");
		}
		soft_assert.assertAll();
	}

	public String getLoggedInUserID() {
		String loggedinuser;

		if (driver.findElements(By.cssSelector("a[href$='index/profile']:only-child")).size() != 0) {
			loggedinuser = driver.findElement(By.cssSelector("a[href$='index/profile']:only-child")).getText();
		} else {
			loggedinuser = driver.findElement(By.cssSelector("div.header.clearfix > div.account.col-md-3 > strong"))
					.getText();
		}

		return getUserID(loggedinuser);
	}

	/**
	 * This method return of the userid against user
	 */
	public String getUserID(String loggedinuser) {
		String userid = null;
		DBConnection db = new DBConnection();
		try {
			ResultSet rs = db.executeSelectQuery("SELECT user_id FROM `" + TestConfig.getClient()
					+ "`.`users` WHERE `user_search` LIKE '%%" + loggedinuser + "%%';");
			while (rs.next()) {
				userid = rs.getString(1);
			}
		} catch (SQLException e) {
			LOGGER.error("Exception in getLoggedInUserID is" + e);
			this.takeScreenshot("getLoggedInUserID");
		}
		return userid;
	}

	public boolean isUserValidForTwoFactor() {
		String tfa_method = null;
		DBConnection db = new DBConnection();
		String userid = getLoggedInUserID();
		boolean flag = false;
		ResultSet rs;
		try {
			rs = db.executeSelectQuery("select tfa_method from `" + TestConfig.getClient()
					+ "`.user_login where user_id =" + userid + ";");
			while (rs.next()) {
				tfa_method = rs.getString(1);
			}
			if (tfa_method.toLowerCase().contains("email")) {
				flag = true;
			}
		} catch (SQLException e) {
			LOGGER.error("Exception in isUserValidForTwoFactor is" + e);
			this.takeScreenshot("isUserValidForTwoFactor");
		}
		return flag;
	}

	/**
	 * This method used to check exception mail in DB
	 */
	private void checkExceptionMail() {
		SoftAssert soft_assert = new SoftAssert();
		ResultSet rs = null;
		try {
			DBConnection db = new DBConnection();
			LOGGER.info("DB Connection estabilshed");
			rs = db.executeSelectQuery("select * from `" + TestConfig.getClient()
					+ "_log`.`email_logs` where TIMESTAMPDIFF(MINUTE,sent_dts,NOW()) < 20;");
			while (rs.next()) {
				if (rs.getString(4).toLowerCase().contains("Application exception".toLowerCase())) {
					soft_assert.fail("APPLICATION EXCEPTION MAIL GENRATED");
				}
			}
		} catch (Exception e) {
			LOGGER.info("Exception found in getOneTimePassword () for Two Factor Authentication which is:" + e);
		}
		soft_assert.assertAll();
	}

	/**
	 * This method return email id from global setting
	 */
	public String getOppAdminMail() {
		String mailID = GlobalSettings.getInstance().getSetting("suggested_opp_admin_email");
		LOGGER.info("Admin mail id is " + mailID);
		return mailID;
	}

	/**
	 * This method return prefered mail id of the user.
	 */
	public String getUserPrefMailID(String loggedInUserID) {
		LOGGER.info("LoggedIn User id is " + loggedInUserID);
		String pref_email = null;
		DBConnection db = new DBConnection();
		try {
			ResultSet rs = db.executeSelectQuery(
					"select IF(userPre.pref_email = 'P', users.personal_email, users.work_email) as email from `"
							+ TestConfig.getClient() + "`.user_preferences userPre LEFT JOIN `" + TestConfig.getClient()
							+ "`.users  on users.user_id = userPre.user_id  where users.user_id = '" + loggedInUserID
							+ "';");
			while (rs.next()) {
				pref_email = rs.getString(1);
				LOGGER.info("Prefered mail id for user " + loggedInUserID + " is " + pref_email);
			}
		} catch (SQLException e) {
			LOGGER.error("Exception in getUserPrefMailID is" + e);
		}
		return pref_email;
	}

	/**
	 * This method return linemanager mail id.
	 */
	public String getuserLineMangerMailID(String loggedInUserID) {
		String lineMangagerID = null;
		String lineManagerMailID = null;
		DBConnection db = new DBConnection();
		try {
			ResultSet rs = db.executeSelectQuery("SELECT linemanager_user_id FROM `" + TestConfig.getClient()
					+ "`.`users` WHERE `user_id` = '" + loggedInUserID + "';");
			while (rs.next()) {
				lineMangagerID = rs.getString(1);
				LOGGER.info("Line Mangager ID for user " + loggedInUserID + " is " + lineMangagerID);
			}
			lineManagerMailID = getUserPrefMailID(lineMangagerID);
		} catch (SQLException e) {
			LOGGER.error("Exception in getUserPrefMailID is" + e);
		}
		return lineManagerMailID;
	}

	/**
	 * This method return mail id of the user
	 */
	public String getUserMailID(String userSearchTxt) {
		return this.getUserPrefMailID(this.getUserID(userSearchTxt));
	}

	@FindBy(xpath = "//*[@id='progRule']/div/div/div/div[2]/div[1]/label/input[1]")
	WebElement programRuleRadioBtn;

	@Step("Click On Program Rule CheckBox")
	public void clickOnProgramRuleRadioBtn() throws Exception {
		if (isElementPresent(By.xpath("//*[@id='progRule']/div/div/div/div[2]/div[1]/label/input[1]"))) {
			WebDriverWait wait = new WebDriverWait(driver, 1000);
			wait.until(ExpectedConditions.elementToBeClickable(programRuleRadioBtn));
			programRuleRadioBtn.click();
		}
	}


	@FindBy(xpath = "//*[@id='btnRevert']//following-sibling::input[@type='button' and @value='Save']")
	WebElement clickOnSaveBtn;

	public void clickOnSaveButton() throws Exception {
		((JavascriptExecutor) driver).executeScript("scroll(0,2000)");
		clickOnSaveBtn.click();
		this.clickOnEstimatedHrsPopUp();
		this.checkForClashPopUp();
	}

	@FindBy(css = "button#continue-button")
	WebElement continueBtn;

	public void clickOnEstimatedHrsPopUp() {
		try {
			if (isElementPresent(By.cssSelector("button#continue-button"))) {
				WebDriverWait wait = new WebDriverWait(driver, 1000);
				wait.until(ExpectedConditions.elementToBeClickable(continueBtn));
				continueBtn.click();
			}
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
		}
	}
	public void setAttribute( WebElement element, String attName, String attValue) {
		JavascriptExecutor executor = (JavascriptExecutor) driver;
		executor.executeScript("arguments[0].setAttribute(arguments[1], arguments[2]);",
				element, attName, attValue);
	}
	public String getMerchandiseMailID() {	
		String merchandiseMail = null;	
		DBConnection db = new DBConnection();
		try {
			
			ResultSet rs = db.executeSelectQuery("SELECT email FROM `" + TestConfig.getClient()
					+ "`.`merchandise_suppliers`");
			while (rs.next()) {
				merchandiseMail = rs.getString(1);
				LOGGER.info("Merchandise Mail ID is" + merchandiseMail );
			}
		
		} catch (SQLException e) {
			LOGGER.error("Exception in getMerchandiseMailID is" + e);
		}
		return merchandiseMail;
	}


    @Step("Execute file to get css of page")
    public void executeFileToGetCss(String url, String fileName) throws IOException, InterruptedException {
        String fullURL = "--url=" + url;
        String filePath = "--fileName=" + fileName;
        LOGGER.info("Full Url Of Page" + fullURL);
        LOGGER.info("File Path" + filePath);
        ProcessBuilder pb = new ProcessBuilder("node", "in.js", fullURL, filePath);
        pb.directory(new File("D:\\Appium"));
        pb.redirectOutput(ProcessBuilder.Redirect.INHERIT);
        pb.redirectError(ProcessBuilder.Redirect.INHERIT);
        Process p = pb.start();
        p.waitFor();
        if (p.isAlive()) {
            p.destroy();
        }
    }

    @FindBy(css = "input[name='Confirm']")
    WebElement confirmButton;

    @Step("Click on Submit & Signup button")
    public void clickSubmitAndFinish() throws InterruptedException {
        try {
            LOGGER.info("Inside click Submit And Finish Method");
            SoftAssert soft_assert = new SoftAssert();
            WebDriverWait wait = new WebDriverWait(driver, 1000);
            wait.until(ExpectedConditions.visibilityOf(confirmButton));
            soft_assert.assertTrue(confirmButton.isDisplayed());
            wait.until(ExpectedConditions.elementToBeClickable(confirmButton));
            if (TestConfig.getDriver().equalsIgnoreCase("ie")) {
                confirmButton.sendKeys("");
                confirmButton.click();
            } else {
                confirmButton.click();
            }
            soft_assert.assertAll();
            LOGGER.info("created opp");
        } catch (Exception e) {
            LOGGER.error("Exception in clickSubmitAndFinish() : " + e);
            this.takeScreenshot("clickSubmitAndFinish()");
        }
    }

    @FindBy(css = "input[name='continue']")
    WebElement continueButton;

    @Step("Click On Continue Button")
    public void clickOnContinueBtn() throws Exception {
        LOGGER.info("Inside Click On Continue Button Method");
        WebDriverWait wait = new WebDriverWait(driver, 1000);
        wait.until(ExpectedConditions.elementToBeClickable(continueButton));
        continueButton.click();
    }

}
