package com.givingforce.automation.pages.cd;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.givingforce.automation.pages.BasePage;

public class CdCancelledList extends BasePage{
	Logger LOGGER = Logger.getLogger(CdCancelledList.class);
	public CdCancelledList(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}