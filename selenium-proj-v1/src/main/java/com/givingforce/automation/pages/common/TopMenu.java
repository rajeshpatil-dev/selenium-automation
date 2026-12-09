package com.givingforce.automation.pages.common;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class TopMenu {
	public WebDriver driver;

	public TopMenu(WebDriver driver){
		this.driver = driver;
	}
	public void logout(){
		System.out.println("In Log out");
	}
	
}