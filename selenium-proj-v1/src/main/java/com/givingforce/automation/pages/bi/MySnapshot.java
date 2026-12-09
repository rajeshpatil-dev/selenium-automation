/**
 *
 */
package com.givingforce.automation.pages.bi;

import java.util.List;
import java.util.Map;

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

import ru.yandex.qatools.allure.annotations.Step;

/**
 * @author rajeshpatil
 *
 */
public class MySnapshot extends BIHome{
	Logger LOGGER = Logger.getLogger(MySnapshot.class);
	private Map<String, String> data;
	private WebDriver driver;



	//*[@id="noty_1087687061509534300"]/div
	//*[@id="noty_461396437002654660"]/div/span
	@FindBy(xpath = "//*[@class=noty_text]")
	WebElement notymsg;

	public MySnapshot() {
	}

	public MySnapshot(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	//	public MySnapshot(WebDriver driver, Map<String, String> data) {
	//		this(driver);
	//		this.data = data;
	//	}
	//
	//	public MySnapshot(WebDriver driver, Map<String, String> data, int timeout) {
	//		this(driver, data);
	//		this.timeout = timeout;
	//	}


	@FindBy(xpath ="//../../td[1]/div//img")
	private WebElement publishedImg;

	@Step("Click on Publish snapshot")
	public void publishSnapshot(){
		WebDriverWait wait = new WebDriverWait(driver, 2000);
		LOGGER.info("In publishSnapshot()");
		selectAction("publish");
		wait.until(ExpectedConditions.visibilityOf(publishedImg));
		Assert.assertTrue(publishedImg.isDisplayed());
	}

	/**
	 * @param snap
	 */

	@FindBy(css="#search")
	private WebElement searchTxtBox;

	@FindBy(xpath ="//form/div[3]/input")
	private WebElement goButton1;

	public void searchMySnapsShot(String snapshot) {
		//new MySnapshot().searchReport(snap);
		//new BIHome();
		//obj1.searchReport(snap);
		this.searchReport(snapshot);
		try{
			LOGGER.info("In searchSnapshot(): ");
			WebDriverWait wait = new WebDriverWait(driver, 30);
			wait.until((ExpectedConditions.elementToBeClickable(searchTxtBox)));
			driver.findElement(By.cssSelector("#search")).clear();
			driver.findElement(By.cssSelector("#search")).sendKeys(snapshot);
			Select module = new Select(driver.findElement(By.xpath("//*[@id='searchWithin']")));
			module.selectByVisibleText("All");
			goButton1.click();
			if (driver.findElements(By.xpath("//span[contains(@class,'f-label')]  [contains(text(),'No records were found')]")).size()!=0){
				LOGGER.info("In Record List No Record Founded");
				Assert.fail("No Snapshot Found in Search Snapshot List");
			}
			wait.until(ExpectedConditions.visibilityOf(driver.findElement(By.xpath("//*[contains(@class, 'results-table')]"))));
			List<WebElement> allSnapshot = driver.findElements(By.xpath("//table/tbody//td[3]/a"));
			for (WebElement a: allSnapshot){
				LOGGER.info("Checking all Columns as per checkboxes shows in Report");
				if (a.getText().trim().equalsIgnoreCase(snapshot)){
					a.findElement(By.xpath("//../../td[1]/div//*")).click();
					LOGGER.info("Get snapshot "+a.getText().trim().toLowerCase()+" is as per checked");
					return;
				}
				LOGGER.info("Snapshot name which is searching not found");
			}
			this.verifyPageLoaded();
		}

		catch (Exception e) {
			LOGGER.error("Error Occured in searchReport", e);
		}

	}
}
