package com.givingforce.automation.pages.common;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.givingforce.automation.pages.BasePage;

import ru.yandex.qatools.allure.annotations.Step;

public class Home extends BasePage {
	@FindBy(css = ".nameDate strong a")
	WebElement loggedInUserName;

	public Home(WebDriver driver) {
		this.driver = driver;
		System.out.println("Home Page Driver is "+driver);
		PageFactory.initElements(driver, this);
	}

	@Step("Check if log in is done")
	public String getLoggedInUserName() {
		return loggedInUserName.getText();
	}

}
