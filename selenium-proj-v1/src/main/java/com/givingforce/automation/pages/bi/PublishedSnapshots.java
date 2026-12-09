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
public class PublishedSnapshots extends BIHome {
	Logger LOGGER = Logger.getLogger(PublishedSnapshots.class);
	private Map<String, String> data;
	private WebDriver driver;
	private int timeout = 15;

	@FindBy(css = "div.noty_message")
	WebElement notymsg;

	public PublishedSnapshots() {
	}

	public PublishedSnapshots(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public PublishedSnapshots(WebDriver driver, Map<String, String> data) {
		this(driver);
		this.data = data;
	}

	public PublishedSnapshots(WebDriver driver, Map<String, String> data, int timeout) {
		this(driver, data);
		this.timeout = timeout;
	}



	@FindBy(xpath = "//*[@id='definitionModify']")
	WebElement modifyFields;

	@Step("Click on Publish snapshot")
	public void viewSnapshot(){
		new WebDriverWait(driver, 30);
		LOGGER.info("In publishSnapshot()");
		selectAction("view");
		//	WebDriverWait wait = new WebDriverWait(driver, 30);
		//	wait.until(ExpectedConditions.visibilityOf(modifyFields));
		//		System.out.println("Driver in ViewSnapshot "+driver);
		//		System.out.println("First : "+notymsg.getText());
		//		System.out.println("Second : "+notymsg.getAttribute("innerText"));
		//		System.out.println("Third : "+notymsg.getAttribute("textContent"));
		//		Assert.assertTrue(notymsg.getText().contains("published sucessfully"));
	}

	/**
	 * @param snap
	 */
	@FindBy(css="#search")
	private WebElement searchTxtBox;

	@FindBy(xpath ="//form/div[3]/input")
	private WebElement goButton1;
	public void searchPublishedSnapshot(String snapshot) {
		try{
			Thread.sleep(500);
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
				Assert.fail("In Record List No Record Founded");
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
		}

		catch (Exception e) {
			LOGGER.error("Error Occured in searchReport", e);
		}


	}

	/**
	 * This method verify if report open successfully on snapshot page.
	 */

	@FindBy(xpath ="//*[@id='editSnapshot']")
	private WebElement updateSnapshotBtn;
	public void verifyReportOnSnapshot() {
		try {
			Thread.sleep(500);
			Assert.assertTrue(modifyFields.isDisplayed(), "Snapshot is loadded sucessfully");
		} catch (InterruptedException e) {
			e.printStackTrace();
		}

	}

}
