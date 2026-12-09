/**
 *
 */
package com.givingforce.automation.pages.bi;

import java.util.Map;

import org.apache.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

/**
 * @author rajeshpatil
 *
 */
public class BIDomain2 extends BIHome{
	Logger LOGGER = Logger.getLogger(BIDomain12.class);
	private Map<String, String> data;
	private WebDriver driver;
	private int timeout = 15;

	public BIDomain2() {
	}

	public BIDomain2(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	public BIDomain2(WebDriver driver, Map<String, String> data) {
		this(driver);
		this.data = data;
	}

	public BIDomain2(WebDriver driver, Map<String, String> data, int timeout) {
		this(driver, data);
		this.timeout = timeout;
	}


}
