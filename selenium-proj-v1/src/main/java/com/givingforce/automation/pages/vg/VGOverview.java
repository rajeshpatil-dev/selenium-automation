/**
 *
 */
package com.givingforce.automation.pages.vg;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.givingforce.automation.pages.BasePage;
import com.givingforce.automation.util.TestConfig;

import ru.yandex.qatools.allure.annotations.Step;

/**
 * @author rajeshpatil
 *
 */
public class VGOverview extends BasePage {
	Logger LOGGER = Logger.getLogger(VGOverview.class);

	public VGOverview(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(partialLinkText = "Grant")
	WebElement volGrantLink;

	@Step("Opening VG Overview Page")
	public VGOverview openVGOverviewPage() throws InterruptedException {
		LOGGER.info("Inside openVGOverviewPage ");
		try {
			WebDriverWait wait = new WebDriverWait(driver, 10);
			wait.until(ExpectedConditions.elementToBeClickable(volGrantLink));
			volGrantLink.click();
			Thread.sleep(1000);
		} catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clicked on VG Module");
		}
		return this;
	}

	@Step("Clicking on Volunteering Grant Application")
	public VGAdminApplication clickOnVGApplication() throws InterruptedException {
		try {
			LOGGER.info("Inside Volunteering Grant Application");
			driver.get(TestConfig.getProperty("application_url") + "/adminvg/app");
			Thread.sleep(1000);
			if (checkAccessWarningExists()) {
				verifyAccessArea();
			}
		}
		catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clicked on VG Overview");
		}
		return new VGAdminApplication(driver);
	}

	@Step("Clicking on Volunteering Grant Rule")
	public AdminRule clickOnVGRule() throws InterruptedException {
		try {
			LOGGER.info("Inside Volunteering Grant Rule");
			driver.get(TestConfig.getProperty("application_url") + "/adminvg/rule");
			Thread.sleep(1000);
		}
		catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clicked on VG Overview");
		}
		return new AdminRule(driver);
	}

	@Step("Clicking on Volunteering Grant Limit")
	public VGOverview clickOnVGLimit() throws InterruptedException {
		try {
			LOGGER.info("Inside Volunteering Grant Limit");
			driver.get(TestConfig.getProperty("application_url") + "/adminvg/rule/limit");
			Thread.sleep(1000);
		}
		catch (Exception e) {
			LOGGER.error("Exception is" + e.getMessage());
			this.takeScreenshot("clicked on VG Overview");
		}
		return new VGOverview(driver);
	}

	@Step("Navigating to create new VG program rule page")
	public AdminRule navigateToNewRule() {
		driver.get(TestConfig.getProperty("application_url") + "/adminvg/rule/add");
		if (checkAccessWarningExists()) {
			verifyAccessArea();
		}
		return new AdminRule(driver);
	}

	/**
	 * This method is used for click on Create New Link in VG.
	 * Written By: Rajesh Patil
	 * Date: 7/Jan/2019
	 */
	@Step("Clicking on VG Create New Link")
	public VGAdminApplication clickOnCreateNewVG() throws InterruptedException {
		try {
			LOGGER.info("Inside Volunteering Grant Create New");
			driver.get(TestConfig.getProperty("application_url") +"/adminvg/application");
			Thread.sleep(1000);
			if (checkAccessWarningExists()) {
				verifyAccessArea();
			}
		}
		catch (Exception e) {
			LOGGER.error("Exception is" +e.getMessage());
			this.takeScreenshot("clicked on VG Grant Create New");
		}
		return new VGAdminApplication(driver);
	}
}
