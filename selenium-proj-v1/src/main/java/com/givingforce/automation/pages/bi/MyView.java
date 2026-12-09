/**
 *
 */
package com.givingforce.automation.pages.bi;

import java.util.List;
import java.util.Map;

import org.apache.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import ru.yandex.qatools.allure.annotations.Step;

/**
 * @author rajeshpatil
 *
 */
public class MyView  extends BIHome{
	Logger LOGGER = Logger.getLogger(MyView.class);
	private Map<String, String> data;
	private WebDriver driver;

	public MyView() {
	}

	public MyView(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	@FindBy(xpath="//div[contains(@class,'search')]/div/input")
	private WebElement searchTxtBox;

	@FindBy(xpath ="//form/div[3]/input")
	private WebElement goButton1;

	@Step("Search Records in My View")
	public void searchMyView(String snapshot) {
		this.searchReport(snapshot);
		try{
			LOGGER.info("In searchview(): ");
			WebDriverWait wait = new WebDriverWait(driver, 30);
			wait.until((ExpectedConditions.elementToBeClickable(searchTxtBox)));
			searchTxtBox.clear();
			searchTxtBox.sendKeys(snapshot);
			LOGGER.info("Entered view name "+snapshot);
			Select module = new Select(driver.findElement(By.xpath("//*[@id='searchWithin']")));
			module.selectByVisibleText("All");
			goButton1.click();
			LOGGER.info("Clicked on Go Button");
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
				LOGGER.info("View name which is searching not found");
			}
			this.verifyPageLoaded();
		}
		catch (Exception e) {
			LOGGER.error("Error Occured in searchReport", e);
		}
	}

	@FindBy(xpath ="//../../td[1]/div//img")
	private WebElement publishedImg;

	@Step("Click on Publish View")
	public void publishSnapshot(){
		WebDriverWait wait = new WebDriverWait(driver, 15);
		LOGGER.info("In View()");
		selectAction("publish");
		wait.until(ExpectedConditions.visibilityOf(publishedImg));
		//Assert.assertTrue(notymsg.getText().contains("published sucessfully"));
	}
}
