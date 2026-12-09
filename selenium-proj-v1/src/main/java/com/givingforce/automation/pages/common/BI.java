package com.givingforce.automation.pages.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import com.givingforce.automation.pages.BasePage;

public class BI extends BasePage {
	@FindBy(css = ".nameDate strong a")
	WebElement loggedInUserName;

	public BI(WebDriver driver) {
		this.driver = driver;
		System.out.println("BI Page Driver is " + driver);
		// PageFactory.initElements(driver, this);
	}

}
