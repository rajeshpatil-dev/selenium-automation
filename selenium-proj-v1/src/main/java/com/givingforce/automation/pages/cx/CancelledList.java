package com.givingforce.automation.pages.cx;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import com.givingforce.automation.pages.BasePage;

public class CancelledList extends BasePage{
	Logger LOGGER = Logger.getLogger(CancelledList.class);
	public CancelledList(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}